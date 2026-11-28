package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PlayerPersistenceHelper {
    private static final java.lang.String PROPERTIES_FILE_NAME = "properties";
    private static final java.lang.String TAG = "PlayerPersistenceHelper";
    private static final long TIMESTAMP_DELTA = 43200000;
    private static final int VERSION = 1;

    public PlayerPersistenceHelper() {
            r0 = this;
            r0.<init>()
            return
    }

    public static long loadState(com.apple.android.music.playback.player.MediaPlayerContext r8, long r9) {
            r0 = -1
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 != 0) goto L7
            return r0
        L7:
            java.io.File r8 = r8.getPlayerStorageDirectory()
            if (r8 == 0) goto L7c
            boolean r2 = r8.canWrite()
            if (r2 != 0) goto L14
            goto L7c
        L14:
            android.util.AtomicFile r2 = new android.util.AtomicFile
            java.io.File r3 = new java.io.File
            java.lang.String r4 = "properties"
            r3.<init>(r8, r4)
            r2.<init>(r3)
            r8 = 0
            java.io.ObjectInputStream r3 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L6e java.io.IOException -> L77
            java.io.FileInputStream r2 = r2.openRead()     // Catch: java.lang.Throwable -> L6e java.io.IOException -> L77
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L6e java.io.IOException -> L77
            int r8 = r3.readInt()     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            r2 = 1
            if (r8 == r2) goto L35
            r3.close()     // Catch: java.io.IOException -> L34
        L34:
            return r0
        L35:
            long r4 = r3.readLong()     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            int r8 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r8 == 0) goto L52
            java.lang.String r8 = "invalid id: %d"
            java.lang.Long r9 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            java.lang.Object[] r9 = new java.lang.Object[]{r9}     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            java.lang.String.format(r8, r9)     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            r3.close()     // Catch: java.io.IOException -> L4d
        L4d:
            return r0
        L4e:
            r8 = move-exception
            goto L71
        L50:
            r8 = r3
            goto L77
        L52:
            long r8 = r3.readLong()     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            long r4 = r3.readLong()     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            long r6 = r6 - r4
            r4 = 43200000(0x2932e00, double:2.1343636E-316)
            int r10 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r10 <= 0) goto L6a
            r3.close()     // Catch: java.io.IOException -> L69
        L69:
            return r0
        L6a:
            r3.close()     // Catch: java.io.IOException -> L6d
        L6d:
            return r8
        L6e:
            r9 = move-exception
            r3 = r8
            r8 = r9
        L71:
            if (r3 == 0) goto L76
            r3.close()     // Catch: java.io.IOException -> L76
        L76:
            throw r8
        L77:
            if (r8 == 0) goto L7c
            r8.close()     // Catch: java.io.IOException -> L7c
        L7c:
            return r0
    }

    public static void saveState(com.apple.android.music.playback.player.MediaPlayerContext r5, long r6, long r8) {
            java.io.File r5 = r5.getPlayerStorageDirectory()
            if (r5 == 0) goto L4f
            boolean r0 = r5.canWrite()
            if (r0 != 0) goto Ld
            goto L4f
        Ld:
            android.util.AtomicFile r0 = new android.util.AtomicFile
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "properties"
            r1.<init>(r5, r2)
            r0.<init>(r1)
            java.io.FileOutputStream r5 = r0.startWrite()     // Catch: java.io.IOException -> L4b
            java.io.ObjectOutputStream r1 = new java.io.ObjectOutputStream     // Catch: java.io.IOException -> L4c
            r1.<init>(r5)     // Catch: java.io.IOException -> L4c
            r2 = 1
            r1.writeInt(r2)     // Catch: java.io.IOException -> L4c
            java.lang.String r2 = "saving: %d %d"
            java.lang.Long r3 = java.lang.Long.valueOf(r6)     // Catch: java.io.IOException -> L4c
            java.lang.Long r4 = java.lang.Long.valueOf(r8)     // Catch: java.io.IOException -> L4c
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}     // Catch: java.io.IOException -> L4c
            java.lang.String.format(r2, r3)     // Catch: java.io.IOException -> L4c
            r1.writeLong(r6)     // Catch: java.io.IOException -> L4c
            r1.writeLong(r8)     // Catch: java.io.IOException -> L4c
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.io.IOException -> L4c
            r1.writeLong(r6)     // Catch: java.io.IOException -> L4c
            r1.flush()     // Catch: java.io.IOException -> L4c
            r0.finishWrite(r5)     // Catch: java.io.IOException -> L4c
            return
        L4b:
            r5 = 0
        L4c:
            r0.failWrite(r5)
        L4f:
            return
    }
}
