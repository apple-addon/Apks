package com.google.android.exoplayer2.upstream.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class CachedContentIndex {
    static final java.lang.String FILE_NAME_ATOMIC = "cached_content_index.exi";
    private static final int INCREMENTAL_METADATA_READ_LENGTH = 10485760;
    private final android.util.SparseArray<java.lang.String> idToKey;
    private final java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> keyToContent;
    private final android.util.SparseBooleanArray newIds;
    private com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage previousStorage;
    private final android.util.SparseBooleanArray removedIds;
    private com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage storage;

    /* JADX INFO: compiled from: MusicApp */
    public static final class DatabaseStorage implements com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage {
        private static final java.lang.String[] COLUMNS = null;
        private static final java.lang.String COLUMN_ID = "id";
        private static final int COLUMN_INDEX_ID = 0;
        private static final int COLUMN_INDEX_KEY = 1;
        private static final int COLUMN_INDEX_METADATA = 2;
        private static final java.lang.String COLUMN_KEY = "key";
        private static final java.lang.String COLUMN_METADATA = "metadata";
        private static final java.lang.String TABLE_PREFIX = "ExoPlayerCacheIndex";
        private static final java.lang.String TABLE_SCHEMA = "(id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)";
        private static final int TABLE_VERSION = 1;
        private static final java.lang.String WHERE_ID_EQUALS = "id = ?";
        private final com.google.android.exoplayer2.database.DatabaseProvider databaseProvider;
        private java.lang.String hexUid;
        private final android.util.SparseArray<com.google.android.exoplayer2.upstream.cache.CachedContent> pendingUpdates;
        private java.lang.String tableName;

        static {
                java.lang.String r0 = "key"
                java.lang.String r1 = "metadata"
                java.lang.String r2 = "id"
                java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
                com.google.android.exoplayer2.upstream.cache.CachedContentIndex.DatabaseStorage.COLUMNS = r0
                return
        }

        public DatabaseStorage(com.google.android.exoplayer2.database.DatabaseProvider r1) {
                r0 = this;
                r0.<init>()
                r0.databaseProvider = r1
                android.util.SparseArray r1 = new android.util.SparseArray
                r1.<init>()
                r0.pendingUpdates = r1
                return
        }

        private void addOrUpdateRow(android.database.sqlite.SQLiteDatabase r5, com.google.android.exoplayer2.upstream.cache.CachedContent r6) throws java.io.IOException {
                r4 = this;
                java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
                r0.<init>()
                com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r1 = r6.getMetadata()
                java.io.DataOutputStream r2 = new java.io.DataOutputStream
                r2.<init>(r0)
                com.google.android.exoplayer2.upstream.cache.CachedContentIndex.access$200(r1, r2)
                byte[] r0 = r0.toByteArray()
                android.content.ContentValues r1 = new android.content.ContentValues
                r1.<init>()
                int r2 = r6.f52591id
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.String r3 = "id"
                r1.put(r3, r2)
                java.lang.String r2 = "key"
                java.lang.String r6 = r6.key
                r1.put(r2, r6)
                java.lang.String r6 = "metadata"
                r1.put(r6, r0)
                java.lang.String r4 = r4.tableName
                r6 = 0
                r5.replaceOrThrow(r4, r6, r1)
                return
        }

        public static void delete(com.google.android.exoplayer2.database.DatabaseProvider r0, long r1) throws com.google.android.exoplayer2.database.DatabaseIOException {
                java.lang.String r1 = java.lang.Long.toHexString(r1)
                delete(r0, r1)
                return
        }

        private static void delete(com.google.android.exoplayer2.database.DatabaseProvider r2, java.lang.String r3) throws com.google.android.exoplayer2.database.DatabaseIOException {
                java.lang.String r0 = getTableName(r3)     // Catch: android.database.SQLException -> L1e
                android.database.sqlite.SQLiteDatabase r2 = r2.getWritableDatabase()     // Catch: android.database.SQLException -> L1e
                r2.beginTransactionNonExclusive()     // Catch: android.database.SQLException -> L1e
                r1 = 1
                com.google.android.exoplayer2.database.VersionTable.removeVersion(r2, r1, r3)     // Catch: java.lang.Throwable -> L19
                dropTable(r2, r0)     // Catch: java.lang.Throwable -> L19
                r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L19
                r2.endTransaction()     // Catch: android.database.SQLException -> L1e
                return
            L19:
                r3 = move-exception
                r2.endTransaction()     // Catch: android.database.SQLException -> L1e
                throw r3     // Catch: android.database.SQLException -> L1e
            L1e:
                r2 = move-exception
                com.google.android.exoplayer2.database.DatabaseIOException r3 = new com.google.android.exoplayer2.database.DatabaseIOException
                r3.<init>(r2)
                throw r3
        }

        private void deleteRow(android.database.sqlite.SQLiteDatabase r2, int r3) {
                r1 = this;
                java.lang.String r1 = r1.tableName
                java.lang.String r3 = java.lang.Integer.toString(r3)
                java.lang.String[] r3 = new java.lang.String[]{r3}
                java.lang.String r0 = "id = ?"
                r2.delete(r1, r0, r3)
                return
        }

        private static void dropTable(android.database.sqlite.SQLiteDatabase r2, java.lang.String r3) {
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DROP TABLE IF EXISTS "
                r0.<init>(r1)
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                r2.execSQL(r3)
                return
        }

        private android.database.Cursor getCursor() {
                r9 = this;
                com.google.android.exoplayer2.database.DatabaseProvider r0 = r9.databaseProvider
                android.database.sqlite.SQLiteDatabase r1 = r0.getReadableDatabase()
                java.lang.String r2 = r9.tableName
                java.lang.String[] r3 = com.google.android.exoplayer2.upstream.cache.CachedContentIndex.DatabaseStorage.COLUMNS
                r7 = 0
                r8 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                android.database.Cursor r9 = r1.query(r2, r3, r4, r5, r6, r7, r8)
                return r9
        }

        private static java.lang.String getTableName(java.lang.String r1) {
                java.lang.String r0 = "ExoPlayerCacheIndex"
                java.lang.String r1 = A.b.e(r0, r1)
                return r1
        }

        private void initializeTable(android.database.sqlite.SQLiteDatabase r3) throws com.google.android.exoplayer2.database.DatabaseIOException {
                r2 = this;
                r0 = 1
                java.lang.String r1 = r2.hexUid
                com.google.android.exoplayer2.database.VersionTable.setVersion(r3, r0, r1, r0)
                java.lang.String r0 = r2.tableName
                dropTable(r3, r0)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "CREATE TABLE "
                r0.<init>(r1)
                java.lang.String r2 = r2.tableName
                r0.append(r2)
                java.lang.String r2 = " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                r3.execSQL(r2)
                return
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void delete() throws com.google.android.exoplayer2.database.DatabaseIOException {
                r1 = this;
                com.google.android.exoplayer2.database.DatabaseProvider r0 = r1.databaseProvider
                java.lang.String r1 = r1.hexUid
                delete(r0, r1)
                return
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public boolean exists() throws com.google.android.exoplayer2.database.DatabaseIOException {
                r2 = this;
                com.google.android.exoplayer2.database.DatabaseProvider r0 = r2.databaseProvider
                android.database.sqlite.SQLiteDatabase r0 = r0.getReadableDatabase()
                java.lang.String r2 = r2.hexUid
                r1 = 1
                int r2 = com.google.android.exoplayer2.database.VersionTable.getVersion(r0, r1, r2)
                r0 = -1
                if (r2 == r0) goto L11
                return r1
            L11:
                r2 = 0
                return r2
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void initialize(long r1) {
                r0 = this;
                java.lang.String r1 = java.lang.Long.toHexString(r1)
                r0.hexUid = r1
                java.lang.String r1 = getTableName(r1)
                r0.tableName = r1
                return
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void load(java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r7, android.util.SparseArray<java.lang.String> r8) throws java.io.IOException {
                r6 = this;
                android.util.SparseArray<com.google.android.exoplayer2.upstream.cache.CachedContent> r0 = r6.pendingUpdates
                int r0 = r0.size()
                r1 = 0
                r2 = 1
                if (r0 != 0) goto Lc
                r0 = r2
                goto Ld
            Lc:
                r0 = r1
            Ld:
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                com.google.android.exoplayer2.database.DatabaseProvider r0 = r6.databaseProvider     // Catch: android.database.sqlite.SQLiteException -> L31
                android.database.sqlite.SQLiteDatabase r0 = r0.getReadableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L31
                java.lang.String r3 = r6.hexUid     // Catch: android.database.sqlite.SQLiteException -> L31
                int r0 = com.google.android.exoplayer2.database.VersionTable.getVersion(r0, r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L31
                if (r0 == r2) goto L38
                com.google.android.exoplayer2.database.DatabaseProvider r0 = r6.databaseProvider     // Catch: android.database.sqlite.SQLiteException -> L31
                android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L31
                r0.beginTransactionNonExclusive()     // Catch: android.database.sqlite.SQLiteException -> L31
                r6.initializeTable(r0)     // Catch: java.lang.Throwable -> L33
                r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L33
                r0.endTransaction()     // Catch: android.database.sqlite.SQLiteException -> L31
                goto L38
            L31:
                r6 = move-exception
                goto L80
            L33:
                r6 = move-exception
                r0.endTransaction()     // Catch: android.database.sqlite.SQLiteException -> L31
                throw r6     // Catch: android.database.sqlite.SQLiteException -> L31
            L38:
                android.database.Cursor r6 = r6.getCursor()     // Catch: android.database.sqlite.SQLiteException -> L31
            L3c:
                boolean r0 = r6.moveToNext()     // Catch: java.lang.Throwable -> L6f
                if (r0 == 0) goto L71
                int r0 = r6.getInt(r1)     // Catch: java.lang.Throwable -> L6f
                java.lang.String r3 = r6.getString(r2)     // Catch: java.lang.Throwable -> L6f
                r4 = 2
                byte[] r4 = r6.getBlob(r4)     // Catch: java.lang.Throwable -> L6f
                java.io.ByteArrayInputStream r5 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L6f
                r5.<init>(r4)     // Catch: java.lang.Throwable -> L6f
                java.io.DataInputStream r4 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> L6f
                r4.<init>(r5)     // Catch: java.lang.Throwable -> L6f
                com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r4 = com.google.android.exoplayer2.upstream.cache.CachedContentIndex.access$100(r4)     // Catch: java.lang.Throwable -> L6f
                com.google.android.exoplayer2.upstream.cache.CachedContent r5 = new com.google.android.exoplayer2.upstream.cache.CachedContent     // Catch: java.lang.Throwable -> L6f
                r5.<init>(r0, r3, r4)     // Catch: java.lang.Throwable -> L6f
                java.lang.String r0 = r5.key     // Catch: java.lang.Throwable -> L6f
                r7.put(r0, r5)     // Catch: java.lang.Throwable -> L6f
                int r0 = r5.f52591id     // Catch: java.lang.Throwable -> L6f
                java.lang.String r3 = r5.key     // Catch: java.lang.Throwable -> L6f
                r8.put(r0, r3)     // Catch: java.lang.Throwable -> L6f
                goto L3c
            L6f:
                r0 = move-exception
                goto L75
            L71:
                r6.close()     // Catch: android.database.sqlite.SQLiteException -> L31
                return
            L75:
                if (r6 == 0) goto L7f
                r6.close()     // Catch: java.lang.Throwable -> L7b
                goto L7f
            L7b:
                r6 = move-exception
                r0.addSuppressed(r6)     // Catch: android.database.sqlite.SQLiteException -> L31
            L7f:
                throw r0     // Catch: android.database.sqlite.SQLiteException -> L31
            L80:
                r7.clear()
                r8.clear()
                com.google.android.exoplayer2.database.DatabaseIOException r7 = new com.google.android.exoplayer2.database.DatabaseIOException
                r7.<init>(r6)
                throw r7
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void onRemove(com.google.android.exoplayer2.upstream.cache.CachedContent r1, boolean r2) {
                r0 = this;
                if (r2 == 0) goto La
                android.util.SparseArray<com.google.android.exoplayer2.upstream.cache.CachedContent> r0 = r0.pendingUpdates
                int r1 = r1.f52591id
                r0.delete(r1)
                return
            La:
                android.util.SparseArray<com.google.android.exoplayer2.upstream.cache.CachedContent> r0 = r0.pendingUpdates
                int r1 = r1.f52591id
                r2 = 0
                r0.put(r1, r2)
                return
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void onUpdate(com.google.android.exoplayer2.upstream.cache.CachedContent r2) {
                r1 = this;
                android.util.SparseArray<com.google.android.exoplayer2.upstream.cache.CachedContent> r1 = r1.pendingUpdates
                int r0 = r2.f52591id
                r1.put(r0, r2)
                return
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void storeFully(java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r3) throws java.io.IOException {
                r2 = this;
                com.google.android.exoplayer2.database.DatabaseProvider r0 = r2.databaseProvider     // Catch: android.database.SQLException -> L36
                android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()     // Catch: android.database.SQLException -> L36
                r0.beginTransactionNonExclusive()     // Catch: android.database.SQLException -> L36
                r2.initializeTable(r0)     // Catch: java.lang.Throwable -> L24
                java.util.Collection r3 = r3.values()     // Catch: java.lang.Throwable -> L24
                java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L24
            L14:
                boolean r1 = r3.hasNext()     // Catch: java.lang.Throwable -> L24
                if (r1 == 0) goto L26
                java.lang.Object r1 = r3.next()     // Catch: java.lang.Throwable -> L24
                com.google.android.exoplayer2.upstream.cache.CachedContent r1 = (com.google.android.exoplayer2.upstream.cache.CachedContent) r1     // Catch: java.lang.Throwable -> L24
                r2.addOrUpdateRow(r0, r1)     // Catch: java.lang.Throwable -> L24
                goto L14
            L24:
                r2 = move-exception
                goto L32
            L26:
                r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L24
                android.util.SparseArray<com.google.android.exoplayer2.upstream.cache.CachedContent> r2 = r2.pendingUpdates     // Catch: java.lang.Throwable -> L24
                r2.clear()     // Catch: java.lang.Throwable -> L24
                r0.endTransaction()     // Catch: android.database.SQLException -> L36
                return
            L32:
                r0.endTransaction()     // Catch: android.database.SQLException -> L36
                throw r2     // Catch: android.database.SQLException -> L36
            L36:
                r2 = move-exception
                com.google.android.exoplayer2.database.DatabaseIOException r3 = new com.google.android.exoplayer2.database.DatabaseIOException
                r3.<init>(r2)
                throw r3
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void storeIncremental(java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r3) throws java.io.IOException {
                r2 = this;
                android.util.SparseArray<com.google.android.exoplayer2.upstream.cache.CachedContent> r3 = r2.pendingUpdates
                int r3 = r3.size()
                if (r3 != 0) goto L9
                return
            L9:
                com.google.android.exoplayer2.database.DatabaseProvider r3 = r2.databaseProvider     // Catch: android.database.SQLException -> L47
                android.database.sqlite.SQLiteDatabase r3 = r3.getWritableDatabase()     // Catch: android.database.SQLException -> L47
                r3.beginTransactionNonExclusive()     // Catch: android.database.SQLException -> L47
                r0 = 0
            L13:
                android.util.SparseArray<com.google.android.exoplayer2.upstream.cache.CachedContent> r1 = r2.pendingUpdates     // Catch: java.lang.Throwable -> L2f
                int r1 = r1.size()     // Catch: java.lang.Throwable -> L2f
                if (r0 >= r1) goto L37
                android.util.SparseArray<com.google.android.exoplayer2.upstream.cache.CachedContent> r1 = r2.pendingUpdates     // Catch: java.lang.Throwable -> L2f
                java.lang.Object r1 = r1.valueAt(r0)     // Catch: java.lang.Throwable -> L2f
                com.google.android.exoplayer2.upstream.cache.CachedContent r1 = (com.google.android.exoplayer2.upstream.cache.CachedContent) r1     // Catch: java.lang.Throwable -> L2f
                if (r1 != 0) goto L31
                android.util.SparseArray<com.google.android.exoplayer2.upstream.cache.CachedContent> r1 = r2.pendingUpdates     // Catch: java.lang.Throwable -> L2f
                int r1 = r1.keyAt(r0)     // Catch: java.lang.Throwable -> L2f
                r2.deleteRow(r3, r1)     // Catch: java.lang.Throwable -> L2f
                goto L34
            L2f:
                r2 = move-exception
                goto L43
            L31:
                r2.addOrUpdateRow(r3, r1)     // Catch: java.lang.Throwable -> L2f
            L34:
                int r0 = r0 + 1
                goto L13
            L37:
                r3.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L2f
                android.util.SparseArray<com.google.android.exoplayer2.upstream.cache.CachedContent> r2 = r2.pendingUpdates     // Catch: java.lang.Throwable -> L2f
                r2.clear()     // Catch: java.lang.Throwable -> L2f
                r3.endTransaction()     // Catch: android.database.SQLException -> L47
                return
            L43:
                r3.endTransaction()     // Catch: android.database.SQLException -> L47
                throw r2     // Catch: android.database.SQLException -> L47
            L47:
                r2 = move-exception
                com.google.android.exoplayer2.database.DatabaseIOException r3 = new com.google.android.exoplayer2.database.DatabaseIOException
                r3.<init>(r2)
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class LegacyStorage implements com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage {
        private static final int FLAG_ENCRYPTED_INDEX = 1;
        private static final int VERSION = 2;
        private static final int VERSION_METADATA_INTRODUCED = 2;
        private final com.google.android.exoplayer2.util.AtomicFile atomicFile;
        private com.google.android.exoplayer2.util.ReusableBufferedOutputStream bufferedOutputStream;
        private boolean changed;
        private final javax.crypto.Cipher cipher;
        private final boolean encrypt;
        private final java.util.Random random;
        private final javax.crypto.spec.SecretKeySpec secretKeySpec;

        public LegacyStorage(java.io.File r5, byte[] r6, boolean r7) {
                r4 = this;
                r4.<init>()
                r0 = 0
                if (r6 == 0) goto L24
                int r1 = r6.length
                r2 = 16
                if (r1 != r2) goto Ld
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                com.google.android.exoplayer2.util.Assertions.checkArgument(r1)
                javax.crypto.Cipher r1 = com.google.android.exoplayer2.upstream.cache.CachedContentIndex.access$000()     // Catch: java.lang.Throwable -> L1d
                javax.crypto.spec.SecretKeySpec r2 = new javax.crypto.spec.SecretKeySpec     // Catch: java.lang.Throwable -> L1d
                java.lang.String r3 = "AES"
                r2.<init>(r6, r3)     // Catch: java.lang.Throwable -> L1d
                goto L2b
            L1d:
                r4 = move-exception
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                r5.<init>(r4)
                throw r5
            L24:
                r6 = r7 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkArgument(r6)
                r1 = r0
                r2 = r1
            L2b:
                r4.encrypt = r7
                r4.cipher = r1
                r4.secretKeySpec = r2
                if (r7 == 0) goto L38
                java.util.Random r0 = new java.util.Random
                r0.<init>()
            L38:
                r4.random = r0
                com.google.android.exoplayer2.util.AtomicFile r6 = new com.google.android.exoplayer2.util.AtomicFile
                r6.<init>(r5)
                r4.atomicFile = r6
                return
        }

        private int hashCachedContent(com.google.android.exoplayer2.upstream.cache.CachedContent r4, int r5) {
                r3 = this;
                int r3 = r4.f52591id
                int r3 = r3 * 31
                java.lang.String r0 = r4.key
                int r0 = r0.hashCode()
                int r0 = r0 + r3
                r3 = 2
                if (r5 >= r3) goto L20
                com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r3 = r4.getMetadata()
                long r3 = com.google.android.exoplayer2.upstream.cache.ContentMetadata.getContentLength(r3)
                int r0 = r0 * 31
                r5 = 32
                long r1 = r3 >>> r5
                long r3 = r3 ^ r1
                int r3 = (int) r3
                int r0 = r0 + r3
                return r0
            L20:
                int r0 = r0 * 31
                com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r3 = r4.getMetadata()
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        private com.google.android.exoplayer2.upstream.cache.CachedContent readCachedContent(int r3, java.io.DataInputStream r4) throws java.io.IOException {
                r2 = this;
                int r2 = r4.readInt()
                java.lang.String r0 = r4.readUTF()
                r1 = 2
                if (r3 >= r1) goto L1e
                long r3 = r4.readLong()
                com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations r1 = new com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations
                r1.<init>()
                com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations.setContentLength(r1, r3)
                com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r3 = com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata.EMPTY
                com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r3 = r3.copyWithMutationsApplied(r1)
                goto L22
            L1e:
                com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r3 = com.google.android.exoplayer2.upstream.cache.CachedContentIndex.access$100(r4)
            L22:
                com.google.android.exoplayer2.upstream.cache.CachedContent r4 = new com.google.android.exoplayer2.upstream.cache.CachedContent
                r4.<init>(r2, r0, r3)
                return r4
        }

        private boolean readFile(java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r11, android.util.SparseArray<java.lang.String> r12) {
                r10 = this;
                com.google.android.exoplayer2.util.AtomicFile r0 = r10.atomicFile
                boolean r0 = r0.exists()
                r1 = 1
                if (r0 != 0) goto La
                return r1
            La:
                r0 = 0
                r2 = 0
                java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> La8 java.io.IOException -> Laf
                com.google.android.exoplayer2.util.AtomicFile r4 = r10.atomicFile     // Catch: java.lang.Throwable -> La8 java.io.IOException -> Laf
                java.io.InputStream r4 = r4.openRead()     // Catch: java.lang.Throwable -> La8 java.io.IOException -> Laf
                r3.<init>(r4)     // Catch: java.lang.Throwable -> La8 java.io.IOException -> Laf
                java.io.DataInputStream r4 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> La8 java.io.IOException -> Laf
                r4.<init>(r3)     // Catch: java.lang.Throwable -> La8 java.io.IOException -> Laf
                int r2 = r4.readInt()     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                if (r2 < 0) goto La4
                r5 = 2
                if (r2 <= r5) goto L27
                goto La4
            L27:
                int r6 = r4.readInt()     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                r6 = r6 & r1
                if (r6 == 0) goto L63
                javax.crypto.Cipher r6 = r10.cipher     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                if (r6 != 0) goto L36
                com.google.android.exoplayer2.util.Util.closeQuietly(r4)
                return r0
            L36:
                r6 = 16
                byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                r4.readFully(r6)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                javax.crypto.spec.IvParameterSpec r7 = new javax.crypto.spec.IvParameterSpec     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                r7.<init>(r6)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                javax.crypto.Cipher r6 = r10.cipher     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a java.lang.Throwable -> L5c
                javax.crypto.spec.SecretKeySpec r8 = r10.secretKeySpec     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a java.lang.Throwable -> L5c
                r6.init(r5, r8, r7)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a java.lang.Throwable -> L5c
                java.io.DataInputStream r5 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                javax.crypto.CipherInputStream r6 = new javax.crypto.CipherInputStream     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                javax.crypto.Cipher r7 = r10.cipher     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                r6.<init>(r3, r7)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                r5.<init>(r6)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                r4 = r5
                goto L69
            L57:
                r10 = move-exception
                r2 = r4
                goto La9
            L5a:
                r2 = r4
                goto Laf
            L5c:
                r10 = move-exception
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                r11.<init>(r10)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                throw r11     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
            L63:
                boolean r3 = r10.encrypt     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                if (r3 == 0) goto L69
                r10.changed = r1     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
            L69:
                int r3 = r4.readInt()     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                r5 = r0
                r6 = r5
            L6f:
                if (r5 >= r3) goto L89
                com.google.android.exoplayer2.upstream.cache.CachedContent r7 = r10.readCachedContent(r2, r4)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                java.lang.String r8 = r7.key     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                r11.put(r8, r7)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                int r8 = r7.f52591id     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                java.lang.String r9 = r7.key     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                r12.put(r8, r9)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                int r7 = r10.hashCachedContent(r7, r2)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                int r6 = r6 + r7
                int r5 = r5 + 1
                goto L6f
            L89:
                int r10 = r4.readInt()     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                int r11 = r4.read()     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a
                r12 = -1
                if (r11 != r12) goto L96
                r11 = r1
                goto L97
            L96:
                r11 = r0
            L97:
                if (r10 != r6) goto La0
                if (r11 != 0) goto L9c
                goto La0
            L9c:
                com.google.android.exoplayer2.util.Util.closeQuietly(r4)
                return r1
            La0:
                com.google.android.exoplayer2.util.Util.closeQuietly(r4)
                return r0
            La4:
                com.google.android.exoplayer2.util.Util.closeQuietly(r4)
                return r0
            La8:
                r10 = move-exception
            La9:
                if (r2 == 0) goto Lae
                com.google.android.exoplayer2.util.Util.closeQuietly(r2)
            Lae:
                throw r10
            Laf:
                if (r2 == 0) goto Lb4
                com.google.android.exoplayer2.util.Util.closeQuietly(r2)
            Lb4:
                return r0
        }

        private void writeCachedContent(com.google.android.exoplayer2.upstream.cache.CachedContent r1, java.io.DataOutputStream r2) throws java.io.IOException {
                r0 = this;
                int r0 = r1.f52591id
                r2.writeInt(r0)
                java.lang.String r0 = r1.key
                r2.writeUTF(r0)
                com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r0 = r1.getMetadata()
                com.google.android.exoplayer2.upstream.cache.CachedContentIndex.access$200(r0, r2)
                return
        }

        private void writeFile(java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r9) throws java.io.IOException {
                r8 = this;
                r0 = 0
                com.google.android.exoplayer2.util.AtomicFile r1 = r8.atomicFile     // Catch: java.lang.Throwable -> L13
                java.io.OutputStream r1 = r1.startWrite()     // Catch: java.lang.Throwable -> L13
                com.google.android.exoplayer2.util.ReusableBufferedOutputStream r2 = r8.bufferedOutputStream     // Catch: java.lang.Throwable -> L13
                if (r2 != 0) goto L16
                com.google.android.exoplayer2.util.ReusableBufferedOutputStream r2 = new com.google.android.exoplayer2.util.ReusableBufferedOutputStream     // Catch: java.lang.Throwable -> L13
                r2.<init>(r1)     // Catch: java.lang.Throwable -> L13
                r8.bufferedOutputStream = r2     // Catch: java.lang.Throwable -> L13
                goto L19
            L13:
                r8 = move-exception
                goto L94
            L16:
                r2.reset(r1)     // Catch: java.lang.Throwable -> L13
            L19:
                java.io.DataOutputStream r1 = new java.io.DataOutputStream     // Catch: java.lang.Throwable -> L13
                com.google.android.exoplayer2.util.ReusableBufferedOutputStream r2 = r8.bufferedOutputStream     // Catch: java.lang.Throwable -> L13
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L13
                r2 = 2
                r1.writeInt(r2)     // Catch: java.lang.Throwable -> L5a
                boolean r3 = r8.encrypt     // Catch: java.lang.Throwable -> L5a
                r4 = 0
                r5 = 1
                r1.writeInt(r3)     // Catch: java.lang.Throwable -> L5a
                boolean r3 = r8.encrypt     // Catch: java.lang.Throwable -> L5a
                if (r3 == 0) goto L64
                r3 = 16
                byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L5a
                java.util.Random r6 = r8.random     // Catch: java.lang.Throwable -> L5a
                r6.nextBytes(r3)     // Catch: java.lang.Throwable -> L5a
                r1.write(r3)     // Catch: java.lang.Throwable -> L5a
                javax.crypto.spec.IvParameterSpec r6 = new javax.crypto.spec.IvParameterSpec     // Catch: java.lang.Throwable -> L5a
                r6.<init>(r3)     // Catch: java.lang.Throwable -> L5a
                javax.crypto.Cipher r3 = r8.cipher     // Catch: java.lang.Throwable -> L5a java.lang.Throwable -> L5d
                javax.crypto.spec.SecretKeySpec r7 = r8.secretKeySpec     // Catch: java.lang.Throwable -> L5a java.lang.Throwable -> L5d
                r3.init(r5, r7, r6)     // Catch: java.lang.Throwable -> L5a java.lang.Throwable -> L5d
                r1.flush()     // Catch: java.lang.Throwable -> L5a
                java.io.DataOutputStream r3 = new java.io.DataOutputStream     // Catch: java.lang.Throwable -> L5a
                javax.crypto.CipherOutputStream r5 = new javax.crypto.CipherOutputStream     // Catch: java.lang.Throwable -> L5a
                com.google.android.exoplayer2.util.ReusableBufferedOutputStream r6 = r8.bufferedOutputStream     // Catch: java.lang.Throwable -> L5a
                javax.crypto.Cipher r7 = r8.cipher     // Catch: java.lang.Throwable -> L5a
                r5.<init>(r6, r7)     // Catch: java.lang.Throwable -> L5a
                r3.<init>(r5)     // Catch: java.lang.Throwable -> L5a
                r1 = r3
                goto L64
            L5a:
                r8 = move-exception
                r0 = r1
                goto L94
            L5d:
                r8 = move-exception
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L5a
                r9.<init>(r8)     // Catch: java.lang.Throwable -> L5a
                throw r9     // Catch: java.lang.Throwable -> L5a
            L64:
                int r3 = r9.size()     // Catch: java.lang.Throwable -> L5a
                r1.writeInt(r3)     // Catch: java.lang.Throwable -> L5a
                java.util.Collection r9 = r9.values()     // Catch: java.lang.Throwable -> L5a
                java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L5a
            L73:
                boolean r3 = r9.hasNext()     // Catch: java.lang.Throwable -> L5a
                if (r3 == 0) goto L88
                java.lang.Object r3 = r9.next()     // Catch: java.lang.Throwable -> L5a
                com.google.android.exoplayer2.upstream.cache.CachedContent r3 = (com.google.android.exoplayer2.upstream.cache.CachedContent) r3     // Catch: java.lang.Throwable -> L5a
                r8.writeCachedContent(r3, r1)     // Catch: java.lang.Throwable -> L5a
                int r3 = r8.hashCachedContent(r3, r2)     // Catch: java.lang.Throwable -> L5a
                int r4 = r4 + r3
                goto L73
            L88:
                r1.writeInt(r4)     // Catch: java.lang.Throwable -> L5a
                com.google.android.exoplayer2.util.AtomicFile r8 = r8.atomicFile     // Catch: java.lang.Throwable -> L5a
                r8.endWrite(r1)     // Catch: java.lang.Throwable -> L5a
                com.google.android.exoplayer2.util.Util.closeQuietly(r0)
                return
            L94:
                com.google.android.exoplayer2.util.Util.closeQuietly(r0)
                throw r8
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void delete() {
                r0 = this;
                com.google.android.exoplayer2.util.AtomicFile r0 = r0.atomicFile
                r0.delete()
                return
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public boolean exists() {
                r0 = this;
                com.google.android.exoplayer2.util.AtomicFile r0 = r0.atomicFile
                boolean r0 = r0.exists()
                return r0
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void initialize(long r1) {
                r0 = this;
                return
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void load(java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r2, android.util.SparseArray<java.lang.String> r3) {
                r1 = this;
                boolean r0 = r1.changed
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                boolean r0 = r1.readFile(r2, r3)
                if (r0 != 0) goto L18
                r2.clear()
                r3.clear()
                com.google.android.exoplayer2.util.AtomicFile r1 = r1.atomicFile
                r1.delete()
            L18:
                return
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void onRemove(com.google.android.exoplayer2.upstream.cache.CachedContent r1, boolean r2) {
                r0 = this;
                r1 = 1
                r0.changed = r1
                return
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void onUpdate(com.google.android.exoplayer2.upstream.cache.CachedContent r1) {
                r0 = this;
                r1 = 1
                r0.changed = r1
                return
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void storeFully(java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r1) throws java.io.IOException {
                r0 = this;
                r0.writeFile(r1)
                r1 = 0
                r0.changed = r1
                return
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void storeIncremental(java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r2) throws java.io.IOException {
                r1 = this;
                boolean r0 = r1.changed
                if (r0 != 0) goto L5
                return
            L5:
                r1.storeFully(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Storage {
        void delete() throws java.io.IOException;

        boolean exists() throws java.io.IOException;

        void initialize(long r1);

        void load(java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r1, android.util.SparseArray<java.lang.String> r2) throws java.io.IOException;

        void onRemove(com.google.android.exoplayer2.upstream.cache.CachedContent r1, boolean r2);

        void onUpdate(com.google.android.exoplayer2.upstream.cache.CachedContent r1);

        void storeFully(java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r1) throws java.io.IOException;

        void storeIncremental(java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r1) throws java.io.IOException;
    }

    public CachedContentIndex(com.google.android.exoplayer2.database.DatabaseProvider r7) {
            r6 = this;
            r4 = 0
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public CachedContentIndex(com.google.android.exoplayer2.database.DatabaseProvider r4, java.io.File r5, byte[] r6, boolean r7, boolean r8) {
            r3 = this;
            r3.<init>()
            if (r4 != 0) goto La
            if (r5 == 0) goto L8
            goto La
        L8:
            r0 = 0
            goto Lb
        La:
            r0 = 1
        Lb:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r3.keyToContent = r0
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r3.idToKey = r0
            android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
            r0.<init>()
            r3.removedIds = r0
            android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
            r0.<init>()
            r3.newIds = r0
            r0 = 0
            if (r4 == 0) goto L33
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex$DatabaseStorage r1 = new com.google.android.exoplayer2.upstream.cache.CachedContentIndex$DatabaseStorage
            r1.<init>(r4)
            goto L34
        L33:
            r1 = r0
        L34:
            if (r5 == 0) goto L42
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex$LegacyStorage r0 = new com.google.android.exoplayer2.upstream.cache.CachedContentIndex$LegacyStorage
            java.io.File r4 = new java.io.File
            java.lang.String r2 = "cached_content_index.exi"
            r4.<init>(r5, r2)
            r0.<init>(r4, r6, r7)
        L42:
            if (r1 == 0) goto L4e
            if (r0 == 0) goto L49
            if (r8 == 0) goto L49
            goto L4e
        L49:
            r3.storage = r1
            r3.previousStorage = r0
            return
        L4e:
            r3.storage = r0
            r3.previousStorage = r1
            return
    }

    public static /* synthetic */ javax.crypto.Cipher access$000() throws javax.crypto.NoSuchPaddingException, java.security.NoSuchAlgorithmException {
            javax.crypto.Cipher r0 = getCipher()
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata access$100(java.io.DataInputStream r0) throws java.io.IOException {
            com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r0 = readContentMetadata(r0)
            return r0
    }

    public static /* synthetic */ void access$200(com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r0, java.io.DataOutputStream r1) throws java.io.IOException {
            writeContentMetadata(r0, r1)
            return
    }

    private com.google.android.exoplayer2.upstream.cache.CachedContent addNew(java.lang.String r4) {
            r3 = this;
            android.util.SparseArray<java.lang.String> r0 = r3.idToKey
            int r0 = getNewId(r0)
            com.google.android.exoplayer2.upstream.cache.CachedContent r1 = new com.google.android.exoplayer2.upstream.cache.CachedContent
            r1.<init>(r0, r4)
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r2 = r3.keyToContent
            r2.put(r4, r1)
            android.util.SparseArray<java.lang.String> r2 = r3.idToKey
            r2.put(r0, r4)
            android.util.SparseBooleanArray r4 = r3.newIds
            r2 = 1
            r4.put(r0, r2)
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex$Storage r3 = r3.storage
            r3.onUpdate(r1)
            return r1
    }

    public static void delete(com.google.android.exoplayer2.database.DatabaseProvider r0, long r1) throws com.google.android.exoplayer2.database.DatabaseIOException {
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex.DatabaseStorage.delete(r0, r1)
            return
    }

    @android.annotation.SuppressLint({"GetInstance"})
    private static javax.crypto.Cipher getCipher() throws javax.crypto.NoSuchPaddingException, java.security.NoSuchAlgorithmException {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 18
            java.lang.String r2 = "AES/CBC/PKCS5PADDING"
            if (r0 != r1) goto Lf
            java.lang.String r0 = "BC"
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r2, r0)     // Catch: java.lang.Throwable -> Lf
            return r0
        Lf:
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r2)
            return r0
    }

    public static int getNewId(android.util.SparseArray<java.lang.String> r3) {
            int r0 = r3.size()
            r1 = 0
            if (r0 != 0) goto L9
            r2 = r1
            goto L11
        L9:
            int r2 = r0 + (-1)
            int r2 = r3.keyAt(r2)
            int r2 = r2 + 1
        L11:
            if (r2 >= 0) goto L20
        L13:
            if (r1 >= r0) goto L1f
            int r2 = r3.keyAt(r1)
            if (r1 == r2) goto L1c
            goto L1f
        L1c:
            int r1 = r1 + 1
            goto L13
        L1f:
            return r1
        L20:
            return r2
    }

    public static boolean isIndexFile(java.lang.String r1) {
            java.lang.String r0 = "cached_content_index.exi"
            boolean r1 = r1.startsWith(r0)
            return r1
    }

    private static com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata readContentMetadata(java.io.DataInputStream r11) throws java.io.IOException {
            int r0 = r11.readInt()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2 = 0
            r3 = r2
        Lb:
            if (r3 >= r0) goto L45
            java.lang.String r4 = r11.readUTF()
            int r5 = r11.readInt()
            if (r5 < 0) goto L39
            r6 = 10485760(0xa00000, float:1.469368E-38)
            int r7 = java.lang.Math.min(r5, r6)
            byte[] r8 = com.google.android.exoplayer2.util.Util.EMPTY_BYTE_ARRAY
            r9 = r2
        L20:
            if (r9 == r5) goto L33
            int r10 = r9 + r7
            byte[] r8 = java.util.Arrays.copyOf(r8, r10)
            r11.readFully(r8, r9, r7)
            int r7 = r5 - r10
            int r7 = java.lang.Math.min(r7, r6)
            r9 = r10
            goto L20
        L33:
            r1.put(r4, r8)
            int r3 = r3 + 1
            goto Lb
        L39:
            java.io.IOException r11 = new java.io.IOException
            java.lang.String r0 = "Invalid value size: "
            java.lang.String r0 = F9.c.a(r5, r0)
            r11.<init>(r0)
            throw r11
        L45:
            com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r11 = new com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata
            r11.<init>(r1)
            return r11
    }

    private static void writeContentMetadata(com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r2, java.io.DataOutputStream r3) throws java.io.IOException {
            java.util.Set r2 = r2.entrySet()
            int r0 = r2.size()
            r3.writeInt(r0)
            java.util.Iterator r2 = r2.iterator()
        Lf:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            r3.writeUTF(r1)
            java.lang.Object r0 = r0.getValue()
            byte[] r0 = (byte[]) r0
            int r1 = r0.length
            r3.writeInt(r1)
            r3.write(r0)
            goto Lf
        L32:
            return
    }

    public void applyContentMetadataMutations(java.lang.String r1, com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations r2) {
            r0 = this;
            com.google.android.exoplayer2.upstream.cache.CachedContent r1 = r0.getOrAdd(r1)
            boolean r2 = r1.applyMetadataMutations(r2)
            if (r2 == 0) goto Lf
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex$Storage r0 = r0.storage
            r0.onUpdate(r1)
        Lf:
            return
    }

    public int assignIdForKey(java.lang.String r1) {
            r0 = this;
            com.google.android.exoplayer2.upstream.cache.CachedContent r0 = r0.getOrAdd(r1)
            int r0 = r0.f52591id
            return r0
    }

    public com.google.android.exoplayer2.upstream.cache.CachedContent get(java.lang.String r1) {
            r0 = this;
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r0 = r0.keyToContent
            java.lang.Object r0 = r0.get(r1)
            com.google.android.exoplayer2.upstream.cache.CachedContent r0 = (com.google.android.exoplayer2.upstream.cache.CachedContent) r0
            return r0
    }

    public java.util.Collection<com.google.android.exoplayer2.upstream.cache.CachedContent> getAll() {
            r0 = this;
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r0 = r0.keyToContent
            java.util.Collection r0 = r0.values()
            return r0
    }

    public com.google.android.exoplayer2.upstream.cache.ContentMetadata getContentMetadata(java.lang.String r1) {
            r0 = this;
            com.google.android.exoplayer2.upstream.cache.CachedContent r0 = r0.get(r1)
            if (r0 == 0) goto Lb
            com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r0 = r0.getMetadata()
            return r0
        Lb:
            com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r0 = com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata.EMPTY
            return r0
    }

    public java.lang.String getKeyForId(int r1) {
            r0 = this;
            android.util.SparseArray<java.lang.String> r0 = r0.idToKey
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public java.util.Set<java.lang.String> getKeys() {
            r0 = this;
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r0 = r0.keyToContent
            java.util.Set r0 = r0.keySet()
            return r0
    }

    public com.google.android.exoplayer2.upstream.cache.CachedContent getOrAdd(java.lang.String r2) {
            r1 = this;
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r0 = r1.keyToContent
            java.lang.Object r0 = r0.get(r2)
            com.google.android.exoplayer2.upstream.cache.CachedContent r0 = (com.google.android.exoplayer2.upstream.cache.CachedContent) r0
            if (r0 != 0) goto Lf
            com.google.android.exoplayer2.upstream.cache.CachedContent r1 = r1.addNew(r2)
            return r1
        Lf:
            return r0
    }

    public void initialize(long r2) throws java.io.IOException {
            r1 = this;
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex$Storage r0 = r1.storage
            r0.initialize(r2)
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex$Storage r0 = r1.previousStorage
            if (r0 == 0) goto Lc
            r0.initialize(r2)
        Lc:
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex$Storage r2 = r1.storage
            boolean r2 = r2.exists()
            if (r2 != 0) goto L2f
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex$Storage r2 = r1.previousStorage
            if (r2 == 0) goto L2f
            boolean r2 = r2.exists()
            if (r2 == 0) goto L2f
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex$Storage r2 = r1.previousStorage
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r3 = r1.keyToContent
            android.util.SparseArray<java.lang.String> r0 = r1.idToKey
            r2.load(r3, r0)
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex$Storage r2 = r1.storage
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r3 = r1.keyToContent
            r2.storeFully(r3)
            goto L38
        L2f:
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex$Storage r2 = r1.storage
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r3 = r1.keyToContent
            android.util.SparseArray<java.lang.String> r0 = r1.idToKey
            r2.load(r3, r0)
        L38:
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex$Storage r2 = r1.previousStorage
            if (r2 == 0) goto L42
            r2.delete()
            r2 = 0
            r1.previousStorage = r2
        L42:
            return
    }

    public void maybeRemove(java.lang.String r4) {
            r3 = this;
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r0 = r3.keyToContent
            java.lang.Object r0 = r0.get(r4)
            com.google.android.exoplayer2.upstream.cache.CachedContent r0 = (com.google.android.exoplayer2.upstream.cache.CachedContent) r0
            if (r0 == 0) goto L41
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L41
            boolean r1 = r0.isLocked()
            if (r1 != 0) goto L41
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r1 = r3.keyToContent
            r1.remove(r4)
            int r4 = r0.f52591id
            android.util.SparseBooleanArray r1 = r3.newIds
            boolean r1 = r1.get(r4)
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex$Storage r2 = r3.storage
            r2.onRemove(r0, r1)
            if (r1 == 0) goto L35
            android.util.SparseArray<java.lang.String> r0 = r3.idToKey
            r0.remove(r4)
            android.util.SparseBooleanArray r3 = r3.newIds
            r3.delete(r4)
            return
        L35:
            android.util.SparseArray<java.lang.String> r0 = r3.idToKey
            r1 = 0
            r0.put(r4, r1)
            android.util.SparseBooleanArray r3 = r3.removedIds
            r0 = 1
            r3.put(r4, r0)
        L41:
            return
    }

    public void removeEmpty() {
            r4 = this;
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r0 = r4.keyToContent
            int r0 = r0.size()
            java.lang.String[] r1 = new java.lang.String[r0]
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r2 = r4.keyToContent
            java.util.Set r2 = r2.keySet()
            r2.toArray(r1)
            r2 = 0
        L12:
            if (r2 >= r0) goto L1c
            r3 = r1[r2]
            r4.maybeRemove(r3)
            int r2 = r2 + 1
            goto L12
        L1c:
            return
    }

    public void store() throws java.io.IOException {
            r4 = this;
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex$Storage r0 = r4.storage
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.upstream.cache.CachedContent> r1 = r4.keyToContent
            r0.storeIncremental(r1)
            android.util.SparseBooleanArray r0 = r4.removedIds
            int r0 = r0.size()
            r1 = 0
        Le:
            if (r1 >= r0) goto L1e
            android.util.SparseArray<java.lang.String> r2 = r4.idToKey
            android.util.SparseBooleanArray r3 = r4.removedIds
            int r3 = r3.keyAt(r1)
            r2.remove(r3)
            int r1 = r1 + 1
            goto Le
        L1e:
            android.util.SparseBooleanArray r0 = r4.removedIds
            r0.clear()
            android.util.SparseBooleanArray r4 = r4.newIds
            r4.clear()
            return
    }
}
