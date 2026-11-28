package com.apple.android.music.playback.queue.persistence;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class StorePlaybackQueueItemProviderDao {
    private static final java.lang.String TAG = "QueueItemProviderDao";
    private final com.apple.android.music.playback.queue.PlaybackQueueManager playbackQueueManager;

    public StorePlaybackQueueItemProviderDao(com.apple.android.music.playback.queue.PlaybackQueueManager r1) {
            r0 = this;
            r0.<init>()
            r0.playbackQueueManager = r1
            return
    }

    public void deleteAllItems() {
            r2 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r2.playbackQueueManager     // Catch: java.lang.Exception -> Lc
            android.database.sqlite.SQLiteDatabase r2 = r2.getItemProviderWritableDatabase()     // Catch: java.lang.Exception -> Lc
            java.lang.String r0 = "provider_media_item"
            r1 = 0
            r2.delete(r0, r1, r1)     // Catch: java.lang.Exception -> Lc
        Lc:
            return
    }

    public void deleteItems(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3) {
            r2 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r2.playbackQueueManager     // Catch: java.lang.Exception -> L19
            android.database.sqlite.SQLiteDatabase r2 = r2.getItemProviderWritableDatabase()     // Catch: java.lang.Exception -> L19
            java.lang.String r0 = "provider_media_item"
            java.lang.String r1 = "provider_id = ?"
            int r3 = r3.getId()     // Catch: java.lang.Exception -> L19
            java.lang.String r3 = java.lang.Integer.toString(r3)     // Catch: java.lang.Exception -> L19
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: java.lang.Exception -> L19
            r2.delete(r0, r1, r3)     // Catch: java.lang.Exception -> L19
        L19:
            return
    }

    public int insertItems(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r3) {
            r1 = this;
            r0 = 0
            int r1 = r1.insertItems(r2, r3, r0)
            return r1
    }

    public int insertItems(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r6, java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r7, int r8) {
            r5 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r5 = r5.playbackQueueManager     // Catch: java.lang.Exception -> L3a
            android.database.sqlite.SQLiteDatabase r5 = r5.getItemProviderWritableDatabase()     // Catch: java.lang.Exception -> L3a
            if (r5 == 0) goto L39
            boolean r0 = r5.isOpen()     // Catch: java.lang.Exception -> L3a
            if (r0 == 0) goto L39
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Exception -> L3a
        L12:
            boolean r0 = r7.hasNext()     // Catch: java.lang.Exception -> L3a
            if (r0 == 0) goto L39
            java.lang.Object r0 = r7.next()     // Catch: java.lang.Exception -> L3a
            com.apple.android.music.playback.model.StoreMediaItem r0 = (com.apple.android.music.playback.model.StoreMediaItem) r0     // Catch: java.lang.Exception -> L3a
            android.content.ContentValues r1 = com.apple.android.music.playback.model.StoreMediaItemMapper.toContentValues(r0)     // Catch: java.lang.Exception -> L3a
            android.content.ContentValues r0 = com.apple.android.music.playback.queue.persistence.ProviderItemMapper.toContentValues(r6, r0, r8)     // Catch: java.lang.Exception -> L3a
            if (r1 == 0) goto L12
            if (r0 == 0) goto L12
            java.lang.String r2 = "media_item"
            r3 = 5
            r4 = 0
            r5.insertWithOnConflict(r2, r4, r1, r3)     // Catch: java.lang.Exception -> L3a
            java.lang.String r1 = "provider_media_item"
            r5.insertWithOnConflict(r1, r4, r0, r3)     // Catch: java.lang.Exception -> L3a
            int r8 = r8 + 1
            goto L12
        L39:
            return r8
        L3a:
            r5 = -1
            return r5
    }

    public android.database.Cursor queryItems(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r9) {
            r8 = this;
            r0 = 0
            com.apple.android.music.playback.queue.PlaybackQueueManager r8 = r8.playbackQueueManager     // Catch: java.lang.Exception -> L36
            android.database.sqlite.SQLiteDatabase r8 = r8.getItemProviderWritableDatabase()     // Catch: java.lang.Exception -> L36
            if (r8 == 0) goto L36
            boolean r1 = r8.isOpen()     // Catch: java.lang.Exception -> L36
            if (r1 == 0) goto L36
            java.lang.String r1 = "SELECT %1$s.* FROM %2$s, %1$s WHERE %2$s.%3$s = :providerId AND %1$s.%4$s = %2$s.%5$s ORDER BY %2$s.%6$s ASC"
            java.lang.String r2 = "media_item"
            java.lang.String r3 = "provider_media_item"
            java.lang.String r4 = "provider_id"
            java.lang.String r5 = "store_id"
            java.lang.String r6 = "media_item_id"
            java.lang.String r7 = "position"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r4, r5, r6, r7}     // Catch: java.lang.Exception -> L36
            java.lang.String r1 = java.lang.String.format(r1, r2)     // Catch: java.lang.Exception -> L36
            int r9 = r9.getId()     // Catch: java.lang.Exception -> L36
            java.lang.String r9 = java.lang.Integer.toString(r9)     // Catch: java.lang.Exception -> L36
            java.lang.String[] r9 = new java.lang.String[]{r9}     // Catch: java.lang.Exception -> L36
            android.database.Cursor r8 = r8.rawQuery(r1, r9)     // Catch: java.lang.Exception -> L36
            return r8
        L36:
            return r0
    }
}
