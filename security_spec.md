# Security Specification for Retro Golf 3x3

## Data Invariants
1. A user can only edit their own profile.
2. A game can only be accessed or modified by its players (player1_id or player2_id).
3. Moves, cards, and messages belong to a game and can only be modified by the game's players.
4. Game status transitions must be valid (waiting -> active -> finished).
5. Room codes must be unique (enforced via client logic and exists() checks if needed, but Firestore doesn't support unique constraints easily across documents without a dedicated collection).

## The Dirty Dozen (Payloads to Block)
1. **Identity Spoofing**: User A trying to update User B's profile.
2. **Game Hijacking**: User C (not in game) trying to join a full game.
3. **Move Forgery**: User B trying to make a move when it's User A's turn.
4. **Card Peek**: User B trying to read User A's face-down cards (if we implement field-level visibility, though Firestore usually is document-level).
5. **Time Travel**: Submitting a move with a future timestamp.
6. **Score Tampering**: Directly updating total score without a valid move.
7. **Room Code Stealing**: Creating a game with a room code that already exists.
8. **Admin Escalation**: Setting `is_admin: 1` on own profile.
9. **Chat Spam**: Sending 1MB of text in a message.
10. **State Skipping**: Setting a game from `waiting` directly to `finished`.
11. **Orphaned Moves**: Creating a move for a non-existent game.
12. **Mass Deletion**: Trying to delete the `games` collection.

## Test Strategy
We will use rules that ensure `request.auth.uid` matches the relevant ID fields.
We will use `affectedKeys().hasOnly()` for updates to ensure only specific fields change.
We will validate types and sizes of all fields.
