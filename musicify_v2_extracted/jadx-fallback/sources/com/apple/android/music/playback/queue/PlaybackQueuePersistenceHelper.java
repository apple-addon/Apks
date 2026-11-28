package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PlaybackQueuePersistenceHelper {
    private static final java.lang.String ITEMS_FILE_NAME = "queue_items";
    private static final java.lang.String PROPERTIES_FILE_NAME = "queue_properties";
    private static final java.lang.String TAG = "QueuePersistenceHelper";
    private static final int VERSION = 1;
    private final com.apple.android.music.playback.queue.LocalPlaybackQueueManager playbackQueueManager;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;

    public PlaybackQueuePersistenceHelper(com.apple.android.music.playback.player.MediaPlayerContext r1, com.apple.android.music.playback.queue.LocalPlaybackQueueManager r2) {
            r0 = this;
            r0.<init>()
            r0.playerContext = r1
            r0.playbackQueueManager = r2
            return
    }

    private void loadQueueItems(java.io.File r3) throws java.io.IOException, java.lang.ClassNotFoundException {
            r2 = this;
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "queue_items"
            r0.<init>(r3, r1)
            r0.exists()
            boolean r3 = r0.exists()
            if (r3 == 0) goto L4d
            android.util.AtomicFile r3 = new android.util.AtomicFile
            r3.<init>(r0)
            r0 = 0
            java.io.ObjectInputStream r1 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L45
            java.io.FileInputStream r3 = r3.openRead()     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L45
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L43 java.lang.Throwable -> L45
            int r3 = r1.readInt()     // Catch: java.lang.Throwable -> L34 java.lang.Throwable -> L37
            r0 = 1
            if (r3 == r0) goto L3a
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r2 = r2.playbackQueueManager     // Catch: java.lang.Throwable -> L34 java.lang.Throwable -> L37
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L34 java.lang.Throwable -> L37
            r3.<init>()     // Catch: java.lang.Throwable -> L34 java.lang.Throwable -> L37
            r2.onStateLoadError(r3)     // Catch: java.lang.Throwable -> L34 java.lang.Throwable -> L37
            r1.close()     // Catch: java.io.IOException -> L33
        L33:
            return
        L34:
            r2 = move-exception
            r0 = r1
            goto L47
        L37:
            r2 = move-exception
            r0 = r1
            goto L46
        L3a:
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r2 = r2.playbackQueueManager     // Catch: java.lang.Throwable -> L34 java.lang.Throwable -> L37 java.lang.Throwable -> L37
            r2.readQueueItems(r1)     // Catch: java.lang.Throwable -> L34 java.lang.Throwable -> L37 java.lang.Throwable -> L37
            r1.close()     // Catch: java.io.IOException -> L4d
            goto L4d
        L43:
            r2 = move-exception
            goto L47
        L45:
            r2 = move-exception
        L46:
            throw r2     // Catch: java.lang.Throwable -> L43
        L47:
            if (r0 == 0) goto L4c
            r0.close()     // Catch: java.io.IOException -> L4c
        L4c:
            throw r2
        L4d:
            return
    }

    private void loadQueueProperties(java.io.File r3) throws java.io.IOException {
            r2 = this;
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "queue_properties"
            r0.<init>(r3, r1)
            boolean r3 = r0.exists()
            if (r3 != 0) goto Le
            return
        Le:
            android.util.AtomicFile r3 = new android.util.AtomicFile
            r3.<init>(r0)
            r0 = 0
            java.io.ObjectInputStream r1 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.io.FileInputStream r3 = r3.openRead()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            int r3 = r1.readInt()     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L35
            r0 = 1
            if (r3 == r0) goto L38
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r2 = r2.playbackQueueManager     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L35
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L35
            r3.<init>()     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L35
            r2.onStateLoadError(r3)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L35
            r1.close()     // Catch: java.io.IOException -> L31
        L31:
            return
        L32:
            r2 = move-exception
            r0 = r1
            goto L45
        L35:
            r2 = move-exception
            r0 = r1
            goto L44
        L38:
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r2 = r2.playbackQueueManager     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L35
            r2.readQueueProperties(r1)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L35
            r1.close()     // Catch: java.io.IOException -> L40
        L40:
            return
        L41:
            r2 = move-exception
            goto L45
        L43:
            r2 = move-exception
        L44:
            throw r2     // Catch: java.lang.Throwable -> L41
        L45:
            if (r0 == 0) goto L4a
            r0.close()     // Catch: java.io.IOException -> L4a
        L4a:
            throw r2
    }

    public void loadState() {
            r2 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r2.playerContext
            java.io.File r0 = r0.getPlaybackQueueStorageDirectory()
            if (r0 == 0) goto L21
            boolean r1 = r0.canRead()
            if (r1 == 0) goto L21
            r2.loadQueueItems(r0)     // Catch: java.lang.Throwable -> L1a
            r2.loadQueueProperties(r0)     // Catch: java.lang.Throwable -> L1a
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r0 = r2.playbackQueueManager     // Catch: java.lang.Throwable -> L1a
            r0.onStateLoadCompleted()     // Catch: java.lang.Throwable -> L1a
            goto L30
        L1a:
            r0 = move-exception
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r2 = r2.playbackQueueManager
            r2.onStateLoadError(r0)
            goto L30
        L21:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException
            java.lang.String r1 = "Invalid directory for playback queue storage"
            r0.<init>(r1)
            p080dc.c.c(r0)
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r2 = r2.playbackQueueManager
            r2.onStateLoadCompleted()
        L30:
            return
    }

    public void saveQueueItems() {
            r4 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r4.playerContext
            java.io.File r0 = r0.getPlaybackQueueStorageDirectory()
            if (r0 == 0) goto L37
            boolean r1 = r0.canWrite()
            if (r1 == 0) goto L37
            android.util.AtomicFile r1 = new android.util.AtomicFile
            java.io.File r2 = new java.io.File
            java.lang.String r3 = "queue_items"
            r2.<init>(r0, r3)
            r1.<init>(r2)
            java.io.FileOutputStream r0 = r1.startWrite()     // Catch: java.io.IOException -> L33
            java.io.ObjectOutputStream r2 = new java.io.ObjectOutputStream     // Catch: java.io.IOException -> L34
            r2.<init>(r0)     // Catch: java.io.IOException -> L34
            r3 = 1
            r2.writeInt(r3)     // Catch: java.io.IOException -> L34
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r4 = r4.playbackQueueManager     // Catch: java.io.IOException -> L34
            r4.writeQueueItems(r2)     // Catch: java.io.IOException -> L34
            r2.flush()     // Catch: java.io.IOException -> L34
            r1.finishWrite(r0)     // Catch: java.io.IOException -> L34
            return
        L33:
            r0 = 0
        L34:
            r1.failWrite(r0)
        L37:
            return
    }

    public void saveQueueProperties() {
            r4 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r4.playerContext
            java.io.File r0 = r0.getPlaybackQueueStorageDirectory()
            if (r0 == 0) goto L37
            boolean r1 = r0.canWrite()
            if (r1 == 0) goto L37
            android.util.AtomicFile r1 = new android.util.AtomicFile
            java.io.File r2 = new java.io.File
            java.lang.String r3 = "queue_properties"
            r2.<init>(r0, r3)
            r1.<init>(r2)
            java.io.FileOutputStream r0 = r1.startWrite()     // Catch: java.io.IOException -> L33
            java.io.ObjectOutputStream r2 = new java.io.ObjectOutputStream     // Catch: java.io.IOException -> L34
            r2.<init>(r0)     // Catch: java.io.IOException -> L34
            r3 = 1
            r2.writeInt(r3)     // Catch: java.io.IOException -> L34
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r4 = r4.playbackQueueManager     // Catch: java.io.IOException -> L34
            r4.writeQueueProperties(r2)     // Catch: java.io.IOException -> L34
            r2.flush()     // Catch: java.io.IOException -> L34
            r1.finishWrite(r0)     // Catch: java.io.IOException -> L34
            return
        L33:
            r0 = 0
        L34:
            r1.failWrite(r0)
        L37:
            return
    }
}
