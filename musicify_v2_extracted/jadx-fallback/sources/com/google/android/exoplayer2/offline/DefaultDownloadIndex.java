package com.google.android.exoplayer2.offline;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultDownloadIndex implements com.google.android.exoplayer2.offline.WritableDownloadIndex {
    private static final java.lang.String[] COLUMNS = null;
    private static final java.lang.String COLUMN_BYTES_DOWNLOADED = "bytes_downloaded";
    private static final java.lang.String COLUMN_CONTENT_LENGTH = "content_length";
    private static final java.lang.String COLUMN_CUSTOM_CACHE_KEY = "custom_cache_key";
    private static final java.lang.String COLUMN_DATA = "data";
    private static final java.lang.String COLUMN_FAILURE_REASON = "failure_reason";
    private static final java.lang.String COLUMN_ID = "id";
    private static final int COLUMN_INDEX_BYTES_DOWNLOADED = 13;
    private static final int COLUMN_INDEX_CONTENT_LENGTH = 9;
    private static final int COLUMN_INDEX_CUSTOM_CACHE_KEY = 4;
    private static final int COLUMN_INDEX_DATA = 5;
    private static final int COLUMN_INDEX_FAILURE_REASON = 11;
    private static final int COLUMN_INDEX_ID = 0;
    private static final int COLUMN_INDEX_PERCENT_DOWNLOADED = 12;
    private static final int COLUMN_INDEX_START_TIME_MS = 7;
    private static final int COLUMN_INDEX_STATE = 6;
    private static final int COLUMN_INDEX_STOP_REASON = 10;
    private static final int COLUMN_INDEX_STREAM_KEYS = 3;
    private static final int COLUMN_INDEX_TYPE = 1;
    private static final int COLUMN_INDEX_UPDATE_TIME_MS = 8;
    private static final int COLUMN_INDEX_URI = 2;
    private static final java.lang.String COLUMN_PERCENT_DOWNLOADED = "percent_downloaded";
    private static final java.lang.String COLUMN_START_TIME_MS = "start_time_ms";
    private static final java.lang.String COLUMN_STATE = "state";
    private static final java.lang.String COLUMN_STOP_REASON = "stop_reason";
    private static final java.lang.String COLUMN_STREAM_KEYS = "stream_keys";
    private static final java.lang.String COLUMN_TYPE = "title";
    private static final java.lang.String COLUMN_UPDATE_TIME_MS = "update_time_ms";
    private static final java.lang.String COLUMN_URI = "uri";
    private static final java.lang.String TABLE_PREFIX = "ExoPlayerDownloads";
    private static final java.lang.String TABLE_SCHEMA = "(id TEXT PRIMARY KEY NOT NULL,title TEXT NOT NULL,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL)";
    static final int TABLE_VERSION = 2;
    private static final java.lang.String TRUE = "1";
    private static final java.lang.String WHERE_ID_EQUALS = "id = ?";
    private static final java.lang.String WHERE_STATE_IS_DOWNLOADING = "state = 2";
    private static final java.lang.String WHERE_STATE_IS_TERMINAL = null;
    private final com.google.android.exoplayer2.database.DatabaseProvider databaseProvider;
    private boolean initialized;
    private final java.lang.String name;
    private final java.lang.String tableName;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.offline.DefaultDownloadIndex$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class DownloadCursorImpl implements com.google.android.exoplayer2.offline.DownloadCursor {
        private final android.database.Cursor cursor;

        private DownloadCursorImpl(android.database.Cursor r1) {
                r0 = this;
                r0.<init>()
                r0.cursor = r1
                return
        }

        public /* synthetic */ DownloadCursorImpl(android.database.Cursor r1, com.google.android.exoplayer2.offline.DefaultDownloadIndex.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // com.google.android.exoplayer2.offline.DownloadCursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
                r0 = this;
                android.database.Cursor r0 = r0.cursor
                r0.close()
                return
        }

        @Override // com.google.android.exoplayer2.offline.DownloadCursor
        public int getCount() {
                r0 = this;
                android.database.Cursor r0 = r0.cursor
                int r0 = r0.getCount()
                return r0
        }

        @Override // com.google.android.exoplayer2.offline.DownloadCursor
        public com.google.android.exoplayer2.offline.Download getDownload() {
                r0 = this;
                android.database.Cursor r0 = r0.cursor
                com.google.android.exoplayer2.offline.Download r0 = com.google.android.exoplayer2.offline.DefaultDownloadIndex.access$100(r0)
                return r0
        }

        @Override // com.google.android.exoplayer2.offline.DownloadCursor
        public int getPosition() {
                r0 = this;
                android.database.Cursor r0 = r0.cursor
                int r0 = r0.getPosition()
                return r0
        }

        @Override // com.google.android.exoplayer2.offline.DownloadCursor
        public boolean isClosed() {
                r0 = this;
                android.database.Cursor r0 = r0.cursor
                boolean r0 = r0.isClosed()
                return r0
        }

        @Override // com.google.android.exoplayer2.offline.DownloadCursor
        public boolean moveToPosition(int r1) {
                r0 = this;
                android.database.Cursor r0 = r0.cursor
                boolean r0 = r0.moveToPosition(r1)
                return r0
        }
    }

    static {
            r0 = 3
            r1 = 4
            int[] r0 = new int[]{r0, r1}
            java.lang.String r0 = getStateQuery(r0)
            com.google.android.exoplayer2.offline.DefaultDownloadIndex.WHERE_STATE_IS_TERMINAL = r0
            java.lang.String r13 = "percent_downloaded"
            java.lang.String r14 = "bytes_downloaded"
            java.lang.String r1 = "id"
            java.lang.String r2 = "title"
            java.lang.String r3 = "uri"
            java.lang.String r4 = "stream_keys"
            java.lang.String r5 = "custom_cache_key"
            java.lang.String r6 = "data"
            java.lang.String r7 = "state"
            java.lang.String r8 = "start_time_ms"
            java.lang.String r9 = "update_time_ms"
            java.lang.String r10 = "content_length"
            java.lang.String r11 = "stop_reason"
            java.lang.String r12 = "failure_reason"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}
            com.google.android.exoplayer2.offline.DefaultDownloadIndex.COLUMNS = r0
            return
    }

    public DefaultDownloadIndex(com.google.android.exoplayer2.database.DatabaseProvider r2) {
            r1 = this;
            java.lang.String r0 = ""
            r1.<init>(r2, r0)
            return
    }

    public DefaultDownloadIndex(com.google.android.exoplayer2.database.DatabaseProvider r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.name = r2
            r0.databaseProvider = r1
            java.lang.String r1 = "ExoPlayerDownloads"
            java.lang.String r1 = A.b.e(r1, r2)
            r0.tableName = r1
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.offline.Download access$100(android.database.Cursor r0) {
            com.google.android.exoplayer2.offline.Download r0 = getDownloadForCurrentRow(r0)
            return r0
    }

    private static java.util.List<com.google.android.exoplayer2.offline.StreamKey> decodeStreamKeys(java.lang.String r9) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = r9.isEmpty()
            if (r1 == 0) goto Lc
            goto L48
        Lc:
            java.lang.String r1 = ","
            java.lang.String[] r9 = com.google.android.exoplayer2.util.Util.split(r9, r1)
            int r1 = r9.length
            r2 = 0
            r3 = r2
        L15:
            if (r3 >= r1) goto L48
            r4 = r9[r3]
            java.lang.String r5 = "\\."
            java.lang.String[] r4 = com.google.android.exoplayer2.util.Util.split(r4, r5)
            int r5 = r4.length
            r6 = 3
            r7 = 1
            if (r5 != r6) goto L26
            r5 = r7
            goto L27
        L26:
            r5 = r2
        L27:
            com.google.android.exoplayer2.util.Assertions.checkState(r5)
            com.google.android.exoplayer2.offline.StreamKey r5 = new com.google.android.exoplayer2.offline.StreamKey
            r6 = r4[r2]
            int r6 = java.lang.Integer.parseInt(r6)
            r7 = r4[r7]
            int r7 = java.lang.Integer.parseInt(r7)
            r8 = 2
            r4 = r4[r8]
            int r4 = java.lang.Integer.parseInt(r4)
            r5.<init>(r6, r7, r4)
            r0.add(r5)
            int r3 = r3 + 1
            goto L15
        L48:
            return r0
    }

    private static java.lang.String encodeStreamKeys(java.util.List<com.google.android.exoplayer2.offline.StreamKey> r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
        L6:
            int r2 = r5.size()
            if (r1 >= r2) goto L31
            java.lang.Object r2 = r5.get(r1)
            com.google.android.exoplayer2.offline.StreamKey r2 = (com.google.android.exoplayer2.offline.StreamKey) r2
            int r3 = r2.periodIndex
            r0.append(r3)
            r3 = 46
            r0.append(r3)
            int r4 = r2.groupIndex
            r0.append(r4)
            r0.append(r3)
            int r2 = r2.trackIndex
            r0.append(r2)
            r2 = 44
            r0.append(r2)
            int r1 = r1 + 1
            goto L6
        L31:
            int r5 = r0.length()
            if (r5 <= 0) goto L40
            int r5 = r0.length()
            int r5 = r5 + (-1)
            r0.setLength(r5)
        L40:
            java.lang.String r5 = r0.toString()
            return r5
    }

    private void ensureInitialized() throws com.google.android.exoplayer2.database.DatabaseIOException {
            r7 = this;
            java.lang.String r0 = " (id TEXT PRIMARY KEY NOT NULL,title TEXT NOT NULL,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL)"
            java.lang.String r1 = "CREATE TABLE "
            java.lang.String r2 = "DROP TABLE IF EXISTS "
            boolean r3 = r7.initialized
            if (r3 == 0) goto Lb
            return
        Lb:
            com.google.android.exoplayer2.database.DatabaseProvider r3 = r7.databaseProvider     // Catch: android.database.SQLException -> L5e
            android.database.sqlite.SQLiteDatabase r3 = r3.getReadableDatabase()     // Catch: android.database.SQLException -> L5e
            java.lang.String r4 = r7.name     // Catch: android.database.SQLException -> L5e
            r5 = 0
            int r3 = com.google.android.exoplayer2.database.VersionTable.getVersion(r3, r5, r4)     // Catch: android.database.SQLException -> L5e
            r4 = 2
            if (r3 == r4) goto L5a
            com.google.android.exoplayer2.database.DatabaseProvider r3 = r7.databaseProvider     // Catch: android.database.SQLException -> L5e
            android.database.sqlite.SQLiteDatabase r3 = r3.getWritableDatabase()     // Catch: android.database.SQLException -> L5e
            r3.beginTransactionNonExclusive()     // Catch: android.database.SQLException -> L5e
            java.lang.String r6 = r7.name     // Catch: java.lang.Throwable -> L55
            com.google.android.exoplayer2.database.VersionTable.setVersion(r3, r5, r6, r4)     // Catch: java.lang.Throwable -> L55
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L55
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L55
            java.lang.String r2 = r7.tableName     // Catch: java.lang.Throwable -> L55
            r4.append(r2)     // Catch: java.lang.Throwable -> L55
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> L55
            r3.execSQL(r2)     // Catch: java.lang.Throwable -> L55
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L55
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L55
            java.lang.String r1 = r7.tableName     // Catch: java.lang.Throwable -> L55
            r2.append(r1)     // Catch: java.lang.Throwable -> L55
            r2.append(r0)     // Catch: java.lang.Throwable -> L55
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L55
            r3.execSQL(r0)     // Catch: java.lang.Throwable -> L55
            r3.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L55
            r3.endTransaction()     // Catch: android.database.SQLException -> L5e
            goto L5a
        L55:
            r7 = move-exception
            r3.endTransaction()     // Catch: android.database.SQLException -> L5e
            throw r7     // Catch: android.database.SQLException -> L5e
        L5a:
            r0 = 1
            r7.initialized = r0     // Catch: android.database.SQLException -> L5e
            return
        L5e:
            r7 = move-exception
            com.google.android.exoplayer2.database.DatabaseIOException r0 = new com.google.android.exoplayer2.database.DatabaseIOException
            r0.<init>(r7)
            throw r0
    }

    private android.database.Cursor getCursor(java.lang.String r9, java.lang.String[] r10) throws com.google.android.exoplayer2.database.DatabaseIOException {
            r8 = this;
            java.lang.String r7 = "start_time_ms ASC"
            com.google.android.exoplayer2.database.DatabaseProvider r0 = r8.databaseProvider     // Catch: android.database.sqlite.SQLiteException -> L15
            android.database.sqlite.SQLiteDatabase r0 = r0.getReadableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L15
            java.lang.String r1 = r8.tableName     // Catch: android.database.sqlite.SQLiteException -> L15
            java.lang.String[] r2 = com.google.android.exoplayer2.offline.DefaultDownloadIndex.COLUMNS     // Catch: android.database.sqlite.SQLiteException -> L15
            r5 = 0
            r6 = 0
            r3 = r9
            r4 = r10
            android.database.Cursor r8 = r0.query(r1, r2, r3, r4, r5, r6, r7)     // Catch: android.database.sqlite.SQLiteException -> L15
            return r8
        L15:
            r0 = move-exception
            r8 = r0
            com.google.android.exoplayer2.database.DatabaseIOException r9 = new com.google.android.exoplayer2.database.DatabaseIOException
            r9.<init>(r8)
            throw r9
    }

    private static com.google.android.exoplayer2.offline.Download getDownloadForCurrentRow(android.database.Cursor r12) {
            com.google.android.exoplayer2.offline.DownloadRequest r0 = new com.google.android.exoplayer2.offline.DownloadRequest
            r7 = 0
            java.lang.String r1 = r12.getString(r7)
            r2 = 1
            java.lang.String r2 = r12.getString(r2)
            r3 = 2
            java.lang.String r3 = r12.getString(r3)
            android.net.Uri r3 = android.net.Uri.parse(r3)
            r4 = 3
            java.lang.String r4 = r12.getString(r4)
            java.util.List r4 = decodeStreamKeys(r4)
            r8 = 4
            java.lang.String r5 = r12.getString(r8)
            r6 = 5
            byte[] r6 = r12.getBlob(r6)
            r0.<init>(r1, r2, r3, r4, r5, r6)
            com.google.android.exoplayer2.offline.DownloadProgress r11 = new com.google.android.exoplayer2.offline.DownloadProgress
            r11.<init>()
            r1 = 13
            long r1 = r12.getLong(r1)
            r11.bytesDownloaded = r1
            r1 = 12
            float r1 = r12.getFloat(r1)
            r11.percentDownloaded = r1
            r1 = 6
            int r2 = r12.getInt(r1)
            if (r2 != r8) goto L4d
            r1 = 11
            int r7 = r12.getInt(r1)
        L4d:
            r1 = r0
            r10 = r7
            com.google.android.exoplayer2.offline.Download r0 = new com.google.android.exoplayer2.offline.Download
            r3 = 7
            long r3 = r12.getLong(r3)
            r5 = 8
            long r5 = r12.getLong(r5)
            r7 = 9
            long r7 = r12.getLong(r7)
            r9 = 10
            int r9 = r12.getInt(r9)
            r0.<init>(r1, r2, r3, r5, r7, r9, r10, r11)
            return r0
    }

    private static java.lang.String getStateQuery(int... r3) {
            int r0 = r3.length
            if (r0 != 0) goto L6
            java.lang.String r3 = "1"
            return r3
        L6:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "state IN ("
            r0.<init>(r1)
            r1 = 0
        Le:
            int r2 = r3.length
            if (r1 >= r2) goto L20
            if (r1 <= 0) goto L18
            r2 = 44
            r0.append(r2)
        L18:
            r2 = r3[r1]
            r0.append(r2)
            int r1 = r1 + 1
            goto Le
        L20:
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // com.google.android.exoplayer2.offline.DownloadIndex
    public com.google.android.exoplayer2.offline.Download getDownload(java.lang.String r2) throws com.google.android.exoplayer2.database.DatabaseIOException {
            r1 = this;
            r1.ensureInitialized()
            java.lang.String r0 = "id = ?"
            java.lang.String[] r2 = new java.lang.String[]{r2}     // Catch: android.database.sqlite.SQLiteException -> L2f
            android.database.Cursor r1 = r1.getCursor(r0, r2)     // Catch: android.database.sqlite.SQLiteException -> L2f
            int r2 = r1.getCount()     // Catch: java.lang.Throwable -> L23
            if (r2 != 0) goto L18
            r2 = 0
            r1.close()     // Catch: android.database.sqlite.SQLiteException -> L2f
            return r2
        L18:
            r1.moveToNext()     // Catch: java.lang.Throwable -> L23
            com.google.android.exoplayer2.offline.Download r2 = getDownloadForCurrentRow(r1)     // Catch: java.lang.Throwable -> L23
            r1.close()     // Catch: android.database.sqlite.SQLiteException -> L2f
            return r2
        L23:
            r2 = move-exception
            if (r1 == 0) goto L2e
            r1.close()     // Catch: java.lang.Throwable -> L2a
            goto L2e
        L2a:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch: android.database.sqlite.SQLiteException -> L2f
        L2e:
            throw r2     // Catch: android.database.sqlite.SQLiteException -> L2f
        L2f:
            r1 = move-exception
            com.google.android.exoplayer2.database.DatabaseIOException r2 = new com.google.android.exoplayer2.database.DatabaseIOException
            r2.<init>(r1)
            throw r2
    }

    @Override // com.google.android.exoplayer2.offline.DownloadIndex
    public com.google.android.exoplayer2.offline.DownloadCursor getDownloads(int... r2) throws com.google.android.exoplayer2.database.DatabaseIOException {
            r1 = this;
            r1.ensureInitialized()
            java.lang.String r2 = getStateQuery(r2)
            r0 = 0
            android.database.Cursor r1 = r1.getCursor(r2, r0)
            com.google.android.exoplayer2.offline.DefaultDownloadIndex$DownloadCursorImpl r2 = new com.google.android.exoplayer2.offline.DefaultDownloadIndex$DownloadCursorImpl
            r2.<init>(r1, r0)
            return r2
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    public void putDownload(com.google.android.exoplayer2.offline.Download r4) throws com.google.android.exoplayer2.database.DatabaseIOException {
            r3 = this;
            r3.ensureInitialized()
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            com.google.android.exoplayer2.offline.DownloadRequest r1 = r4.request
            java.lang.String r1 = r1.f52530id
            java.lang.String r2 = "id"
            r0.put(r2, r1)
            com.google.android.exoplayer2.offline.DownloadRequest r1 = r4.request
            java.lang.String r1 = r1.type
            java.lang.String r2 = "title"
            r0.put(r2, r1)
            com.google.android.exoplayer2.offline.DownloadRequest r1 = r4.request
            android.net.Uri r1 = r1.uri
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "uri"
            r0.put(r2, r1)
            com.google.android.exoplayer2.offline.DownloadRequest r1 = r4.request
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r1 = r1.streamKeys
            java.lang.String r1 = encodeStreamKeys(r1)
            java.lang.String r2 = "stream_keys"
            r0.put(r2, r1)
            com.google.android.exoplayer2.offline.DownloadRequest r1 = r4.request
            java.lang.String r1 = r1.customCacheKey
            java.lang.String r2 = "custom_cache_key"
            r0.put(r2, r1)
            com.google.android.exoplayer2.offline.DownloadRequest r1 = r4.request
            byte[] r1 = r1.data
            java.lang.String r2 = "data"
            r0.put(r2, r1)
            int r1 = r4.state
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "state"
            r0.put(r2, r1)
            long r1 = r4.startTimeMs
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "start_time_ms"
            r0.put(r2, r1)
            long r1 = r4.updateTimeMs
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "update_time_ms"
            r0.put(r2, r1)
            long r1 = r4.contentLength
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "content_length"
            r0.put(r2, r1)
            int r1 = r4.stopReason
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "stop_reason"
            r0.put(r2, r1)
            int r1 = r4.failureReason
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "failure_reason"
            r0.put(r2, r1)
            float r1 = r4.getPercentDownloaded()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r2 = "percent_downloaded"
            r0.put(r2, r1)
            long r1 = r4.getBytesDownloaded()
            java.lang.Long r4 = java.lang.Long.valueOf(r1)
            java.lang.String r1 = "bytes_downloaded"
            r0.put(r1, r4)
            com.google.android.exoplayer2.database.DatabaseProvider r4 = r3.databaseProvider     // Catch: android.database.sqlite.SQLiteException -> Laf
            android.database.sqlite.SQLiteDatabase r4 = r4.getWritableDatabase()     // Catch: android.database.sqlite.SQLiteException -> Laf
            java.lang.String r3 = r3.tableName     // Catch: android.database.sqlite.SQLiteException -> Laf
            r1 = 0
            r4.replaceOrThrow(r3, r1, r0)     // Catch: android.database.sqlite.SQLiteException -> Laf
            return
        Laf:
            r3 = move-exception
            com.google.android.exoplayer2.database.DatabaseIOException r4 = new com.google.android.exoplayer2.database.DatabaseIOException
            r4.<init>(r3)
            throw r4
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    public void removeDownload(java.lang.String r3) throws com.google.android.exoplayer2.database.DatabaseIOException {
            r2 = this;
            r2.ensureInitialized()
            com.google.android.exoplayer2.database.DatabaseProvider r0 = r2.databaseProvider     // Catch: android.database.sqlite.SQLiteException -> L15
            android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L15
            java.lang.String r2 = r2.tableName     // Catch: android.database.sqlite.SQLiteException -> L15
            java.lang.String r1 = "id = ?"
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: android.database.sqlite.SQLiteException -> L15
            r0.delete(r2, r1, r3)     // Catch: android.database.sqlite.SQLiteException -> L15
            return
        L15:
            r2 = move-exception
            com.google.android.exoplayer2.database.DatabaseIOException r3 = new com.google.android.exoplayer2.database.DatabaseIOException
            r3.<init>(r2)
            throw r3
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    public void setDownloadingStatesToQueued() throws com.google.android.exoplayer2.database.DatabaseIOException {
            r4 = this;
            r4.ensureInitialized()
            android.content.ContentValues r0 = new android.content.ContentValues     // Catch: android.database.SQLException -> L21
            r0.<init>()     // Catch: android.database.SQLException -> L21
            java.lang.String r1 = "state"
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: android.database.SQLException -> L21
            r0.put(r1, r2)     // Catch: android.database.SQLException -> L21
            com.google.android.exoplayer2.database.DatabaseProvider r1 = r4.databaseProvider     // Catch: android.database.SQLException -> L21
            android.database.sqlite.SQLiteDatabase r1 = r1.getWritableDatabase()     // Catch: android.database.SQLException -> L21
            java.lang.String r4 = r4.tableName     // Catch: android.database.SQLException -> L21
            java.lang.String r2 = "state = 2"
            r3 = 0
            r1.update(r4, r0, r2, r3)     // Catch: android.database.SQLException -> L21
            return
        L21:
            r4 = move-exception
            com.google.android.exoplayer2.database.DatabaseIOException r0 = new com.google.android.exoplayer2.database.DatabaseIOException
            r0.<init>(r4)
            throw r0
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    public void setStatesToRemoving() throws com.google.android.exoplayer2.database.DatabaseIOException {
            r3 = this;
            r3.ensureInitialized()
            android.content.ContentValues r0 = new android.content.ContentValues     // Catch: android.database.SQLException -> L29
            r0.<init>()     // Catch: android.database.SQLException -> L29
            java.lang.String r1 = "state"
            r2 = 5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: android.database.SQLException -> L29
            r0.put(r1, r2)     // Catch: android.database.SQLException -> L29
            java.lang.String r1 = "failure_reason"
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: android.database.SQLException -> L29
            r0.put(r1, r2)     // Catch: android.database.SQLException -> L29
            com.google.android.exoplayer2.database.DatabaseProvider r1 = r3.databaseProvider     // Catch: android.database.SQLException -> L29
            android.database.sqlite.SQLiteDatabase r1 = r1.getWritableDatabase()     // Catch: android.database.SQLException -> L29
            java.lang.String r3 = r3.tableName     // Catch: android.database.SQLException -> L29
            r2 = 0
            r1.update(r3, r0, r2, r2)     // Catch: android.database.SQLException -> L29
            return
        L29:
            r3 = move-exception
            com.google.android.exoplayer2.database.DatabaseIOException r0 = new com.google.android.exoplayer2.database.DatabaseIOException
            r0.<init>(r3)
            throw r0
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    public void setStopReason(int r4) throws com.google.android.exoplayer2.database.DatabaseIOException {
            r3 = this;
            r3.ensureInitialized()
            android.content.ContentValues r0 = new android.content.ContentValues     // Catch: android.database.SQLException -> L20
            r0.<init>()     // Catch: android.database.SQLException -> L20
            java.lang.String r1 = "stop_reason"
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: android.database.SQLException -> L20
            r0.put(r1, r4)     // Catch: android.database.SQLException -> L20
            com.google.android.exoplayer2.database.DatabaseProvider r4 = r3.databaseProvider     // Catch: android.database.SQLException -> L20
            android.database.sqlite.SQLiteDatabase r4 = r4.getWritableDatabase()     // Catch: android.database.SQLException -> L20
            java.lang.String r3 = r3.tableName     // Catch: android.database.SQLException -> L20
            java.lang.String r1 = com.google.android.exoplayer2.offline.DefaultDownloadIndex.WHERE_STATE_IS_TERMINAL     // Catch: android.database.SQLException -> L20
            r2 = 0
            r4.update(r3, r0, r1, r2)     // Catch: android.database.SQLException -> L20
            return
        L20:
            r3 = move-exception
            com.google.android.exoplayer2.database.DatabaseIOException r4 = new com.google.android.exoplayer2.database.DatabaseIOException
            r4.<init>(r3)
            throw r4
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    public void setStopReason(java.lang.String r5, int r6) throws com.google.android.exoplayer2.database.DatabaseIOException {
            r4 = this;
            java.lang.String r0 = " AND id = ?"
            r4.ensureInitialized()
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch: android.database.SQLException -> L34
            r1.<init>()     // Catch: android.database.SQLException -> L34
            java.lang.String r2 = "stop_reason"
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: android.database.SQLException -> L34
            r1.put(r2, r6)     // Catch: android.database.SQLException -> L34
            com.google.android.exoplayer2.database.DatabaseProvider r6 = r4.databaseProvider     // Catch: android.database.SQLException -> L34
            android.database.sqlite.SQLiteDatabase r6 = r6.getWritableDatabase()     // Catch: android.database.SQLException -> L34
            java.lang.String r4 = r4.tableName     // Catch: android.database.SQLException -> L34
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: android.database.SQLException -> L34
            r2.<init>()     // Catch: android.database.SQLException -> L34
            java.lang.String r3 = com.google.android.exoplayer2.offline.DefaultDownloadIndex.WHERE_STATE_IS_TERMINAL     // Catch: android.database.SQLException -> L34
            r2.append(r3)     // Catch: android.database.SQLException -> L34
            r2.append(r0)     // Catch: android.database.SQLException -> L34
            java.lang.String r0 = r2.toString()     // Catch: android.database.SQLException -> L34
            java.lang.String[] r5 = new java.lang.String[]{r5}     // Catch: android.database.SQLException -> L34
            r6.update(r4, r1, r0, r5)     // Catch: android.database.SQLException -> L34
            return
        L34:
            r4 = move-exception
            com.google.android.exoplayer2.database.DatabaseIOException r5 = new com.google.android.exoplayer2.database.DatabaseIOException
            r5.<init>(r4)
            throw r5
    }
}
