package com.google.android.exoplayer2.upstream.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class CacheFileMetadataIndex {
    private static final java.lang.String[] COLUMNS = null;
    private static final int COLUMN_INDEX_LAST_TOUCH_TIMESTAMP = 2;
    private static final int COLUMN_INDEX_LENGTH = 1;
    private static final int COLUMN_INDEX_NAME = 0;
    private static final java.lang.String COLUMN_LAST_TOUCH_TIMESTAMP = "last_touch_timestamp";
    private static final java.lang.String COLUMN_LENGTH = "length";
    private static final java.lang.String COLUMN_NAME = "name";
    private static final java.lang.String TABLE_PREFIX = "ExoPlayerCacheFileMetadata";
    private static final java.lang.String TABLE_SCHEMA = "(name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)";
    private static final int TABLE_VERSION = 1;
    private static final java.lang.String WHERE_NAME_EQUALS = "name = ?";
    private final com.google.android.exoplayer2.database.DatabaseProvider databaseProvider;
    private java.lang.String tableName;

    static {
            java.lang.String r0 = "length"
            java.lang.String r1 = "last_touch_timestamp"
            java.lang.String r2 = "name"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex.COLUMNS = r0
            return
    }

    public CacheFileMetadataIndex(com.google.android.exoplayer2.database.DatabaseProvider r1) {
            r0 = this;
            r0.<init>()
            r0.databaseProvider = r1
            return
    }

    public static void delete(com.google.android.exoplayer2.database.DatabaseProvider r1, long r2) throws com.google.android.exoplayer2.database.DatabaseIOException {
            java.lang.String r2 = java.lang.Long.toHexString(r2)
            java.lang.String r3 = getTableName(r2)     // Catch: android.database.SQLException -> L22
            android.database.sqlite.SQLiteDatabase r1 = r1.getWritableDatabase()     // Catch: android.database.SQLException -> L22
            r1.beginTransactionNonExclusive()     // Catch: android.database.SQLException -> L22
            r0 = 2
            com.google.android.exoplayer2.database.VersionTable.removeVersion(r1, r0, r2)     // Catch: java.lang.Throwable -> L1d
            dropTable(r1, r3)     // Catch: java.lang.Throwable -> L1d
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L1d
            r1.endTransaction()     // Catch: android.database.SQLException -> L22
            return
        L1d:
            r2 = move-exception
            r1.endTransaction()     // Catch: android.database.SQLException -> L22
            throw r2     // Catch: android.database.SQLException -> L22
        L22:
            r1 = move-exception
            com.google.android.exoplayer2.database.DatabaseIOException r2 = new com.google.android.exoplayer2.database.DatabaseIOException
            r2.<init>(r1)
            throw r2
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
            java.lang.String r0 = r9.tableName
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.database.DatabaseProvider r0 = r9.databaseProvider
            android.database.sqlite.SQLiteDatabase r1 = r0.getReadableDatabase()
            java.lang.String r2 = r9.tableName
            java.lang.String[] r3 = com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex.COLUMNS
            r7 = 0
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r9 = r1.query(r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    private static java.lang.String getTableName(java.lang.String r1) {
            java.lang.String r0 = "ExoPlayerCacheFileMetadata"
            java.lang.String r1 = A.b.e(r0, r1)
            return r1
    }

    public java.util.Map<java.lang.String, com.google.android.exoplayer2.upstream.cache.CacheFileMetadata> getAll() throws com.google.android.exoplayer2.database.DatabaseIOException {
            r7 = this;
            android.database.Cursor r7 = r7.getCursor()     // Catch: android.database.SQLException -> L3c
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> L2b
            int r1 = r7.getCount()     // Catch: java.lang.Throwable -> L2b
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2b
        Ld:
            boolean r1 = r7.moveToNext()     // Catch: java.lang.Throwable -> L2b
            if (r1 == 0) goto L2d
            r1 = 0
            java.lang.String r1 = r7.getString(r1)     // Catch: java.lang.Throwable -> L2b
            r2 = 1
            long r2 = r7.getLong(r2)     // Catch: java.lang.Throwable -> L2b
            r4 = 2
            long r4 = r7.getLong(r4)     // Catch: java.lang.Throwable -> L2b
            com.google.android.exoplayer2.upstream.cache.CacheFileMetadata r6 = new com.google.android.exoplayer2.upstream.cache.CacheFileMetadata     // Catch: java.lang.Throwable -> L2b
            r6.<init>(r2, r4)     // Catch: java.lang.Throwable -> L2b
            r0.put(r1, r6)     // Catch: java.lang.Throwable -> L2b
            goto Ld
        L2b:
            r0 = move-exception
            goto L31
        L2d:
            r7.close()     // Catch: android.database.SQLException -> L3c
            return r0
        L31:
            if (r7 == 0) goto L3b
            r7.close()     // Catch: java.lang.Throwable -> L37
            goto L3b
        L37:
            r7 = move-exception
            r0.addSuppressed(r7)     // Catch: android.database.SQLException -> L3c
        L3b:
            throw r0     // Catch: android.database.SQLException -> L3c
        L3c:
            r7 = move-exception
            com.google.android.exoplayer2.database.DatabaseIOException r0 = new com.google.android.exoplayer2.database.DatabaseIOException
            r0.<init>(r7)
            throw r0
    }

    public void initialize(long r5) throws com.google.android.exoplayer2.database.DatabaseIOException {
            r4 = this;
            java.lang.String r0 = " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)"
            java.lang.String r1 = "CREATE TABLE "
            java.lang.String r5 = java.lang.Long.toHexString(r5)     // Catch: android.database.SQLException -> L4e
            java.lang.String r6 = getTableName(r5)     // Catch: android.database.SQLException -> L4e
            r4.tableName = r6     // Catch: android.database.SQLException -> L4e
            com.google.android.exoplayer2.database.DatabaseProvider r6 = r4.databaseProvider     // Catch: android.database.SQLException -> L4e
            android.database.sqlite.SQLiteDatabase r6 = r6.getReadableDatabase()     // Catch: android.database.SQLException -> L4e
            r2 = 2
            int r6 = com.google.android.exoplayer2.database.VersionTable.getVersion(r6, r2, r5)     // Catch: android.database.SQLException -> L4e
            r3 = 1
            if (r6 == r3) goto L4d
            com.google.android.exoplayer2.database.DatabaseProvider r6 = r4.databaseProvider     // Catch: android.database.SQLException -> L4e
            android.database.sqlite.SQLiteDatabase r6 = r6.getWritableDatabase()     // Catch: android.database.SQLException -> L4e
            r6.beginTransactionNonExclusive()     // Catch: android.database.SQLException -> L4e
            com.google.android.exoplayer2.database.VersionTable.setVersion(r6, r2, r5, r3)     // Catch: java.lang.Throwable -> L48
            java.lang.String r5 = r4.tableName     // Catch: java.lang.Throwable -> L48
            dropTable(r6, r5)     // Catch: java.lang.Throwable -> L48
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L48
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L48
            java.lang.String r4 = r4.tableName     // Catch: java.lang.Throwable -> L48
            r5.append(r4)     // Catch: java.lang.Throwable -> L48
            r5.append(r0)     // Catch: java.lang.Throwable -> L48
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L48
            r6.execSQL(r4)     // Catch: java.lang.Throwable -> L48
            r6.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L48
            r6.endTransaction()     // Catch: android.database.SQLException -> L4e
            return
        L48:
            r4 = move-exception
            r6.endTransaction()     // Catch: android.database.SQLException -> L4e
            throw r4     // Catch: android.database.SQLException -> L4e
        L4d:
            return
        L4e:
            r4 = move-exception
            com.google.android.exoplayer2.database.DatabaseIOException r5 = new com.google.android.exoplayer2.database.DatabaseIOException
            r5.<init>(r4)
            throw r5
    }

    public void remove(java.lang.String r3) throws com.google.android.exoplayer2.database.DatabaseIOException {
            r2 = this;
            java.lang.String r0 = r2.tableName
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.database.DatabaseProvider r0 = r2.databaseProvider     // Catch: android.database.SQLException -> L17
            android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()     // Catch: android.database.SQLException -> L17
            java.lang.String r2 = r2.tableName     // Catch: android.database.SQLException -> L17
            java.lang.String r1 = "name = ?"
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: android.database.SQLException -> L17
            r0.delete(r2, r1, r3)     // Catch: android.database.SQLException -> L17
            return
        L17:
            r2 = move-exception
            com.google.android.exoplayer2.database.DatabaseIOException r3 = new com.google.android.exoplayer2.database.DatabaseIOException
            r3.<init>(r2)
            throw r3
    }

    public void removeAll(java.util.Set<java.lang.String> r5) throws com.google.android.exoplayer2.database.DatabaseIOException {
            r4 = this;
            java.lang.String r0 = r4.tableName
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.database.DatabaseProvider r0 = r4.databaseProvider     // Catch: android.database.SQLException -> L37
            android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()     // Catch: android.database.SQLException -> L37
            r0.beginTransactionNonExclusive()     // Catch: android.database.SQLException -> L37
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L2a
        L12:
            boolean r1 = r5.hasNext()     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r5.next()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L2a
            java.lang.String r2 = r4.tableName     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = "name = ?"
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch: java.lang.Throwable -> L2a
            r0.delete(r2, r3, r1)     // Catch: java.lang.Throwable -> L2a
            goto L12
        L2a:
            r4 = move-exception
            goto L33
        L2c:
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L2a
            r0.endTransaction()     // Catch: android.database.SQLException -> L37
            return
        L33:
            r0.endTransaction()     // Catch: android.database.SQLException -> L37
            throw r4     // Catch: android.database.SQLException -> L37
        L37:
            r4 = move-exception
            com.google.android.exoplayer2.database.DatabaseIOException r5 = new com.google.android.exoplayer2.database.DatabaseIOException
            r5.<init>(r4)
            throw r5
    }

    public void set(java.lang.String r4, long r5, long r7) throws com.google.android.exoplayer2.database.DatabaseIOException {
            r3 = this;
            java.lang.String r0 = r3.tableName
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.database.DatabaseProvider r0 = r3.databaseProvider     // Catch: android.database.SQLException -> L2e
            android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()     // Catch: android.database.SQLException -> L2e
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch: android.database.SQLException -> L2e
            r1.<init>()     // Catch: android.database.SQLException -> L2e
            java.lang.String r2 = "name"
            r1.put(r2, r4)     // Catch: android.database.SQLException -> L2e
            java.lang.String r4 = "length"
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: android.database.SQLException -> L2e
            r1.put(r4, r5)     // Catch: android.database.SQLException -> L2e
            java.lang.String r4 = "last_touch_timestamp"
            java.lang.Long r5 = java.lang.Long.valueOf(r7)     // Catch: android.database.SQLException -> L2e
            r1.put(r4, r5)     // Catch: android.database.SQLException -> L2e
            java.lang.String r3 = r3.tableName     // Catch: android.database.SQLException -> L2e
            r4 = 0
            r0.replaceOrThrow(r3, r4, r1)     // Catch: android.database.SQLException -> L2e
            return
        L2e:
            r3 = move-exception
            com.google.android.exoplayer2.database.DatabaseIOException r4 = new com.google.android.exoplayer2.database.DatabaseIOException
            r4.<init>(r3)
            throw r4
    }
}
