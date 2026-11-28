package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, G3.i> f4594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.util.SparseArray<java.lang.String> f4595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.util.SparseBooleanArray f4596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.util.SparseBooleanArray f4597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G3.j.c f4598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public G3.j.c f4599f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements G3.j.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final java.lang.String[] f4600e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E3.b f4601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.util.SparseArray<G3.i> f4602b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f4603c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.String f4604d;

        static {
                java.lang.String r0 = "key"
                java.lang.String r1 = "metadata"
                java.lang.String r2 = "id"
                java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
                G3.j.a.f4600e = r0
                return
        }

        public a(E3.b r1) {
                r0 = this;
                r0.<init>()
                r0.f4601a = r1
                android.util.SparseArray r1 = new android.util.SparseArray
                r1.<init>()
                r0.f4602b = r1
                return
        }

        @Override // G3.j.c
        public final void a(G3.i r1, boolean r2) {
                r0 = this;
                android.util.SparseArray<G3.i> r0 = r0.f4602b
                int r1 = r1.f4587a
                if (r2 == 0) goto La
                r0.delete(r1)
                return
            La:
                r2 = 0
                r0.put(r1, r2)
                return
        }

        @Override // G3.j.c
        public final void b(G3.i r2) {
                r1 = this;
                android.util.SparseArray<G3.i> r1 = r1.f4602b
                int r0 = r2.f4587a
                r1.put(r0, r2)
                return
        }

        public final void c(android.database.sqlite.SQLiteDatabase r5, G3.i r6) throws java.io.IOException {
                r4 = this;
                java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
                r0.<init>()
                G3.m r1 = r6.f4591e
                java.io.DataOutputStream r2 = new java.io.DataOutputStream
                r2.<init>(r0)
                G3.j.b(r1, r2)
                byte[] r0 = r0.toByteArray()
                android.content.ContentValues r1 = new android.content.ContentValues
                r1.<init>()
                int r2 = r6.f4587a
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.String r3 = "id"
                r1.put(r3, r2)
                java.lang.String r2 = "key"
                java.lang.String r6 = r6.f4588b
                r1.put(r2, r6)
                java.lang.String r6 = "metadata"
                r1.put(r6, r0)
                java.lang.String r4 = r4.f4604d
                r4.getClass()
                r6 = 0
                r5.replaceOrThrow(r4, r6, r1)
                return
        }

        public final void d(android.database.sqlite.SQLiteDatabase r3) throws E3.a {
                r2 = this;
                java.lang.String r0 = r2.f4603c
                r0.getClass()
                r1 = 1
                E3.c.b(r3, r1, r0)
                java.lang.String r0 = r2.f4604d
                r0.getClass()
                java.lang.String r1 = "DROP TABLE IF EXISTS "
                java.lang.String r0 = r1.concat(r0)
                r3.execSQL(r0)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "CREATE TABLE "
                r0.<init>(r1)
                java.lang.String r2 = r2.f4604d
                r0.append(r2)
                java.lang.String r2 = " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                r3.execSQL(r2)
                return
        }

        @Override // G3.j.c
        public final void delete() throws E3.a {
                r7 = this;
                java.lang.String r0 = "ExoPlayerVersions"
                java.lang.String r1 = "ExoPlayerCacheIndex"
                E3.b r2 = r7.f4601a
                java.lang.String r7 = r7.f4603c
                r7.getClass()
                java.lang.String r1 = r1.concat(r7)     // Catch: android.database.SQLException -> L65
                android.database.sqlite.SQLiteDatabase r2 = r2.getWritableDatabase()     // Catch: android.database.SQLException -> L65
                r2.beginTransactionNonExclusive()     // Catch: android.database.SQLException -> L65
                int r3 = E3.c.f3175a     // Catch: java.lang.Throwable -> L58
                int r3 = C3.d0.f1720a     // Catch: java.lang.Throwable -> L58 android.database.SQLException -> L5a
                java.lang.String[] r3 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L58 android.database.SQLException -> L5a
                java.lang.String r4 = "sqlite_master"
                java.lang.String r5 = "tbl_name = ?"
                long r3 = android.database.DatabaseUtils.queryNumEntries(r2, r4, r5, r3)     // Catch: java.lang.Throwable -> L58 android.database.SQLException -> L5a
                r5 = 0
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                r4 = 1
                if (r3 <= 0) goto L2f
                r3 = r4
                goto L30
            L2f:
                r3 = 0
            L30:
                if (r3 != 0) goto L33
                goto L40
            L33:
                java.lang.String r3 = "feature = ? AND instance_uid = ?"
                java.lang.String r4 = java.lang.Integer.toString(r4)     // Catch: java.lang.Throwable -> L58 android.database.SQLException -> L5a
                java.lang.String[] r7 = new java.lang.String[]{r4, r7}     // Catch: java.lang.Throwable -> L58 android.database.SQLException -> L5a
                r2.delete(r0, r3, r7)     // Catch: java.lang.Throwable -> L58 android.database.SQLException -> L5a
            L40:
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L58
                java.lang.String r0 = "DROP TABLE IF EXISTS "
                r7.<init>(r0)     // Catch: java.lang.Throwable -> L58
                r7.append(r1)     // Catch: java.lang.Throwable -> L58
                java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L58
                r2.execSQL(r7)     // Catch: java.lang.Throwable -> L58
                r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L58
                r2.endTransaction()     // Catch: android.database.SQLException -> L65
                return
            L58:
                r7 = move-exception
                goto L61
            L5a:
                r7 = move-exception
                E3.a r0 = new E3.a     // Catch: java.lang.Throwable -> L58
                r0.<init>(r7)     // Catch: java.lang.Throwable -> L58
                throw r0     // Catch: java.lang.Throwable -> L58
            L61:
                r2.endTransaction()     // Catch: android.database.SQLException -> L65
                throw r7     // Catch: android.database.SQLException -> L65
            L65:
                r7 = move-exception
                E3.a r0 = new E3.a
                r0.<init>(r7)
                throw r0
        }

        @Override // G3.j.c
        public final boolean exists() throws E3.a {
                r2 = this;
                E3.b r0 = r2.f4601a     // Catch: android.database.SQLException -> L16
                android.database.sqlite.SQLiteDatabase r0 = r0.getReadableDatabase()     // Catch: android.database.SQLException -> L16
                java.lang.String r2 = r2.f4603c     // Catch: android.database.SQLException -> L16
                r2.getClass()     // Catch: android.database.SQLException -> L16
                r1 = 1
                int r2 = E3.c.a(r0, r1, r2)     // Catch: android.database.SQLException -> L16
                r0 = -1
                if (r2 == r0) goto L14
                return r1
            L14:
                r2 = 0
                return r2
            L16:
                r2 = move-exception
                E3.a r0 = new E3.a
                r0.<init>(r2)
                throw r0
        }

        @Override // G3.j.c
        public final void initialize(long r1) {
                r0 = this;
                java.lang.String r1 = java.lang.Long.toHexString(r1)
                r0.f4603c = r1
                java.lang.String r2 = "ExoPlayerCacheIndex"
                java.lang.String r1 = A.b.e(r2, r1)
                r0.f4604d = r1
                return
        }

        @Override // G3.j.c
        public final void load(java.util.HashMap<java.lang.String, G3.i> r13, android.util.SparseArray<java.lang.String> r14) throws java.io.IOException {
                r12 = this;
                E3.b r0 = r12.f4601a
                android.util.SparseArray<G3.i> r1 = r12.f4602b
                int r1 = r1.size()
                r2 = 0
                r3 = 1
                if (r1 != 0) goto Le
                r1 = r3
                goto Lf
            Le:
                r1 = r2
            Lf:
                F3.m.y(r1)
                android.database.sqlite.SQLiteDatabase r1 = r0.getReadableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L32
                java.lang.String r4 = r12.f4603c     // Catch: android.database.sqlite.SQLiteException -> L32
                r4.getClass()     // Catch: android.database.sqlite.SQLiteException -> L32
                int r1 = E3.c.a(r1, r3, r4)     // Catch: android.database.sqlite.SQLiteException -> L32
                if (r1 == r3) goto L3b
                android.database.sqlite.SQLiteDatabase r1 = r0.getWritableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L32
                r1.beginTransactionNonExclusive()     // Catch: android.database.sqlite.SQLiteException -> L32
                r12.d(r1)     // Catch: java.lang.Throwable -> L35
                r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L35
                r1.endTransaction()     // Catch: android.database.sqlite.SQLiteException -> L32
                goto L3b
            L32:
                r0 = move-exception
                r12 = r0
                goto L92
            L35:
                r0 = move-exception
                r12 = r0
                r1.endTransaction()     // Catch: android.database.sqlite.SQLiteException -> L32
                throw r12     // Catch: android.database.sqlite.SQLiteException -> L32
            L3b:
                android.database.sqlite.SQLiteDatabase r4 = r0.getReadableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L32
                java.lang.String r5 = r12.f4604d     // Catch: android.database.sqlite.SQLiteException -> L32
                r5.getClass()     // Catch: android.database.sqlite.SQLiteException -> L32
                java.lang.String[] r6 = G3.j.a.f4600e     // Catch: android.database.sqlite.SQLiteException -> L32
                r11 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                android.database.Cursor r12 = r4.query(r5, r6, r7, r8, r9, r10, r11)     // Catch: android.database.sqlite.SQLiteException -> L32
            L4f:
                boolean r0 = r12.moveToNext()     // Catch: java.lang.Throwable -> L7f
                if (r0 == 0) goto L82
                int r0 = r12.getInt(r2)     // Catch: java.lang.Throwable -> L7f
                java.lang.String r1 = r12.getString(r3)     // Catch: java.lang.Throwable -> L7f
                r1.getClass()     // Catch: java.lang.Throwable -> L7f
                r4 = 2
                byte[] r4 = r12.getBlob(r4)     // Catch: java.lang.Throwable -> L7f
                java.io.ByteArrayInputStream r5 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L7f
                r5.<init>(r4)     // Catch: java.lang.Throwable -> L7f
                java.io.DataInputStream r4 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> L7f
                r4.<init>(r5)     // Catch: java.lang.Throwable -> L7f
                G3.m r4 = G3.j.a(r4)     // Catch: java.lang.Throwable -> L7f
                G3.i r5 = new G3.i     // Catch: java.lang.Throwable -> L7f
                r5.<init>(r0, r1, r4)     // Catch: java.lang.Throwable -> L7f
                r13.put(r1, r5)     // Catch: java.lang.Throwable -> L7f
                r14.put(r0, r1)     // Catch: java.lang.Throwable -> L7f
                goto L4f
            L7f:
                r0 = move-exception
                r1 = r0
                goto L86
            L82:
                r12.close()     // Catch: android.database.sqlite.SQLiteException -> L32
                return
            L86:
                if (r12 == 0) goto L91
                r12.close()     // Catch: java.lang.Throwable -> L8c
                goto L91
            L8c:
                r0 = move-exception
                r12 = r0
                r1.addSuppressed(r12)     // Catch: android.database.sqlite.SQLiteException -> L32
            L91:
                throw r1     // Catch: android.database.sqlite.SQLiteException -> L32
            L92:
                r13.clear()
                r14.clear()
                E3.a r13 = new E3.a
                r13.<init>(r12)
                throw r13
        }

        @Override // G3.j.c
        public final void storeFully(java.util.HashMap<java.lang.String, G3.i> r3) throws java.io.IOException {
                r2 = this;
                E3.b r0 = r2.f4601a     // Catch: android.database.SQLException -> L36
                android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()     // Catch: android.database.SQLException -> L36
                r0.beginTransactionNonExclusive()     // Catch: android.database.SQLException -> L36
                r2.d(r0)     // Catch: java.lang.Throwable -> L24
                java.util.Collection r3 = r3.values()     // Catch: java.lang.Throwable -> L24
                java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L24
            L14:
                boolean r1 = r3.hasNext()     // Catch: java.lang.Throwable -> L24
                if (r1 == 0) goto L26
                java.lang.Object r1 = r3.next()     // Catch: java.lang.Throwable -> L24
                G3.i r1 = (G3.i) r1     // Catch: java.lang.Throwable -> L24
                r2.c(r0, r1)     // Catch: java.lang.Throwable -> L24
                goto L14
            L24:
                r2 = move-exception
                goto L32
            L26:
                r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L24
                android.util.SparseArray<G3.i> r2 = r2.f4602b     // Catch: java.lang.Throwable -> L24
                r2.clear()     // Catch: java.lang.Throwable -> L24
                r0.endTransaction()     // Catch: android.database.SQLException -> L36
                return
            L32:
                r0.endTransaction()     // Catch: android.database.SQLException -> L36
                throw r2     // Catch: android.database.SQLException -> L36
            L36:
                r2 = move-exception
                E3.a r3 = new E3.a
                r3.<init>(r2)
                throw r3
        }

        @Override // G3.j.c
        public final void storeIncremental(java.util.HashMap<java.lang.String, G3.i> r6) throws java.io.IOException {
                r5 = this;
                android.util.SparseArray<G3.i> r6 = r5.f4602b
                int r0 = r6.size()
                if (r0 != 0) goto L9
                return
            L9:
                E3.b r0 = r5.f4601a     // Catch: android.database.SQLException -> L4e
                android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()     // Catch: android.database.SQLException -> L4e
                r0.beginTransactionNonExclusive()     // Catch: android.database.SQLException -> L4e
                r1 = 0
            L13:
                int r2 = r6.size()     // Catch: java.lang.Throwable -> L38
                if (r1 >= r2) goto L40
                java.lang.Object r2 = r6.valueAt(r1)     // Catch: java.lang.Throwable -> L38
                G3.i r2 = (G3.i) r2     // Catch: java.lang.Throwable -> L38
                if (r2 != 0) goto L3a
                int r2 = r6.keyAt(r1)     // Catch: java.lang.Throwable -> L38
                java.lang.String r3 = r5.f4604d     // Catch: java.lang.Throwable -> L38
                r3.getClass()     // Catch: java.lang.Throwable -> L38
                java.lang.String r2 = java.lang.Integer.toString(r2)     // Catch: java.lang.Throwable -> L38
                java.lang.String[] r2 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L38
                java.lang.String r4 = "id = ?"
                r0.delete(r3, r4, r2)     // Catch: java.lang.Throwable -> L38
                goto L3d
            L38:
                r5 = move-exception
                goto L4a
            L3a:
                r5.c(r0, r2)     // Catch: java.lang.Throwable -> L38
            L3d:
                int r1 = r1 + 1
                goto L13
            L40:
                r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L38
                r6.clear()     // Catch: java.lang.Throwable -> L38
                r0.endTransaction()     // Catch: android.database.SQLException -> L4e
                return
            L4a:
                r0.endTransaction()     // Catch: android.database.SQLException -> L4e
                throw r5     // Catch: android.database.SQLException -> L4e
            L4e:
                r5 = move-exception
                E3.a r6 = new E3.a
                r6.<init>(r5)
                throw r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements G3.j.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final javax.crypto.Cipher f4605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final javax.crypto.spec.SecretKeySpec f4606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C3.C0983a f4607c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4608d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public G3.p f4609e;

        public b(java.io.File r2) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f4605a = r0
                r1.f4606b = r0
                C3.a r0 = new C3.a
                r0.<init>(r2)
                r1.f4607c = r0
                return
        }

        public static int c(G3.i r4, int r5) {
                int r0 = r4.f4587a
                int r0 = r0 * 31
                java.lang.String r1 = r4.f4588b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                r0 = 2
                if (r5 >= r0) goto L1e
                G3.m r4 = r4.f4591e
                long r4 = G3.k.a(r4)
                int r1 = r1 * 31
                r0 = 32
                long r2 = r4 >>> r0
                long r4 = r4 ^ r2
                int r4 = (int) r4
                int r1 = r1 + r4
                return r1
            L1e:
                int r1 = r1 * 31
                G3.m r4 = r4.f4591e
                int r4 = r4.hashCode()
                int r4 = r4 + r1
                return r4
        }

        public static G3.i d(int r3, java.io.DataInputStream r4) throws java.io.IOException {
                int r0 = r4.readInt()
                java.lang.String r1 = r4.readUTF()
                r2 = 2
                if (r3 >= r2) goto L24
                long r3 = r4.readLong()
                G3.l r2 = new G3.l
                r2.<init>()
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                java.lang.String r4 = "exo_len"
                r2.a(r3, r4)
                G3.m r3 = G3.m.f4612c
                G3.m r3 = r3.b(r2)
                goto L28
            L24:
                G3.m r3 = G3.j.a(r4)
            L28:
                G3.i r4 = new G3.i
                r4.<init>(r0, r1, r3)
                return r4
        }

        @Override // G3.j.c
        public final void a(G3.i r1, boolean r2) {
                r0 = this;
                r1 = 1
                r0.f4608d = r1
                return
        }

        @Override // G3.j.c
        public final void b(G3.i r1) {
                r0 = this;
                r1 = 1
                r0.f4608d = r1
                return
        }

        @Override // G3.j.c
        public final void delete() {
                r1 = this;
                C3.a r1 = r1.f4607c
                java.io.File r0 = r1.f1705a
                r0.delete()
                java.io.File r1 = r1.f1706b
                r1.delete()
                return
        }

        @Override // G3.j.c
        public final boolean exists() {
                r1 = this;
                C3.a r1 = r1.f4607c
                java.io.File r0 = r1.f1705a
                boolean r0 = r0.exists()
                if (r0 != 0) goto L15
                java.io.File r1 = r1.f1706b
                boolean r1 = r1.exists()
                if (r1 == 0) goto L13
                goto L15
            L13:
                r1 = 0
                return r1
            L15:
                r1 = 1
                return r1
        }

        @Override // G3.j.c
        public final void initialize(long r1) {
                r0 = this;
                return
        }

        @Override // G3.j.c
        public final void load(java.util.HashMap<java.lang.String, G3.i> r12, android.util.SparseArray<java.lang.String> r13) {
                r11 = this;
                r0 = 1
                boolean r1 = r11.f4608d
                r1 = r1 ^ r0
                F3.m.y(r1)
                C3.a r1 = r11.f4607c
                java.io.File r2 = r1.f1705a
                java.io.File r3 = r1.f1705a
                boolean r2 = r2.exists()
                java.io.File r1 = r1.f1706b
                if (r2 != 0) goto L1d
                boolean r2 = r1.exists()
                if (r2 == 0) goto L1c
                goto L1d
            L1c:
                return
            L1d:
                r2 = 0
                java.io.BufferedInputStream r4 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> Lbc java.io.IOException -> Lc3
                boolean r5 = r1.exists()     // Catch: java.lang.Throwable -> Lbc java.io.IOException -> Lc3
                if (r5 == 0) goto L2c
                r3.delete()     // Catch: java.lang.Throwable -> Lbc java.io.IOException -> Lc3
                r1.renameTo(r3)     // Catch: java.lang.Throwable -> Lbc java.io.IOException -> Lc3
            L2c:
                java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> Lbc java.io.IOException -> Lc3
                r5.<init>(r3)     // Catch: java.lang.Throwable -> Lbc java.io.IOException -> Lc3
                r4.<init>(r5)     // Catch: java.lang.Throwable -> Lbc java.io.IOException -> Lc3
                java.io.DataInputStream r5 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> Lbc java.io.IOException -> Lc3
                r5.<init>(r4)     // Catch: java.lang.Throwable -> Lbc java.io.IOException -> Lc3
                int r2 = r5.readInt()     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74
                if (r2 < 0) goto L4e
                r6 = 2
                if (r2 <= r6) goto L43
                goto L4e
            L43:
                int r7 = r5.readInt()     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74
                r7 = r7 & r0
                if (r7 == 0) goto L7d
                javax.crypto.Cipher r7 = r11.f4605a
                if (r7 != 0) goto L53
            L4e:
                C3.d0.h(r5)
                goto Lc8
            L53:
                r8 = 16
                byte[] r8 = new byte[r8]     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74
                r5.readFully(r8)     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74
                javax.crypto.spec.IvParameterSpec r9 = new javax.crypto.spec.IvParameterSpec     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74
                r9.<init>(r8)     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74
                javax.crypto.spec.SecretKeySpec r11 = r11.f4606b     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74 java.lang.Throwable -> L76
                int r8 = C3.d0.f1720a     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74 java.lang.Throwable -> L76
                r7.init(r6, r11, r9)     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74 java.lang.Throwable -> L76
                java.io.DataInputStream r11 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74
                javax.crypto.CipherInputStream r6 = new javax.crypto.CipherInputStream     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74
                r6.<init>(r4, r7)     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74
                r11.<init>(r6)     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74
                goto L7e
            L71:
                r11 = move-exception
                r2 = r5
                goto Lbd
            L74:
                r2 = r5
                goto Lc3
            L76:
                r11 = move-exception
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74
                r0.<init>(r11)     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74
                throw r0     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L74
            L7d:
                r11 = r5
            L7e:
                int r4 = r11.readInt()     // Catch: java.lang.Throwable -> L9c java.io.IOException -> La0
                r5 = 0
                r6 = r5
                r7 = r6
            L85:
                if (r6 >= r4) goto La2
                G3.i r8 = d(r2, r11)     // Catch: java.lang.Throwable -> L9c java.io.IOException -> La0
                java.lang.String r9 = r8.f4588b
                r12.put(r9, r8)     // Catch: java.lang.Throwable -> L9c java.io.IOException -> La0
                int r10 = r8.f4587a     // Catch: java.lang.Throwable -> L9c java.io.IOException -> La0
                r13.put(r10, r9)     // Catch: java.lang.Throwable -> L9c java.io.IOException -> La0
                int r8 = c(r8, r2)     // Catch: java.lang.Throwable -> L9c java.io.IOException -> La0
                int r7 = r7 + r8
                int r6 = r6 + r0
                goto L85
            L9c:
                r12 = move-exception
                r2 = r11
                r11 = r12
                goto Lbd
            La0:
                r2 = r11
                goto Lc3
            La2:
                int r2 = r11.readInt()     // Catch: java.lang.Throwable -> L9c java.io.IOException -> La0
                int r4 = r11.read()     // Catch: java.lang.Throwable -> L9c java.io.IOException -> La0
                r6 = -1
                if (r4 != r6) goto Lae
                goto Laf
            Lae:
                r0 = r5
            Laf:
                if (r2 != r7) goto Lb8
                if (r0 != 0) goto Lb4
                goto Lb8
            Lb4:
                C3.d0.h(r11)
                return
            Lb8:
                C3.d0.h(r11)
                goto Lc8
            Lbc:
                r11 = move-exception
            Lbd:
                if (r2 == 0) goto Lc2
                C3.d0.h(r2)
            Lc2:
                throw r11
            Lc3:
                if (r2 == 0) goto Lc8
                C3.d0.h(r2)
            Lc8:
                r12.clear()
                r13.clear()
                r3.delete()
                r1.delete()
                return
        }

        @Override // G3.j.c
        public final void storeFully(java.util.HashMap<java.lang.String, G3.i> r8) throws java.io.IOException {
                r7 = this;
                C3.a r0 = r7.f4607c
                r1 = 0
                C3.a$a r2 = r0.a()     // Catch: java.lang.Throwable -> L13
                G3.p r3 = r7.f4609e     // Catch: java.lang.Throwable -> L13
                if (r3 != 0) goto L15
                G3.p r3 = new G3.p     // Catch: java.lang.Throwable -> L13
                r3.<init>(r2)     // Catch: java.lang.Throwable -> L13
                r7.f4609e = r3     // Catch: java.lang.Throwable -> L13
                goto L18
            L13:
                r7 = move-exception
                goto L6b
            L15:
                r3.a(r2)     // Catch: java.lang.Throwable -> L13
            L18:
                G3.p r2 = r7.f4609e     // Catch: java.lang.Throwable -> L13
                java.io.DataOutputStream r3 = new java.io.DataOutputStream     // Catch: java.lang.Throwable -> L13
                r3.<init>(r2)     // Catch: java.lang.Throwable -> L13
                r1 = 2
                r3.writeInt(r1)     // Catch: java.lang.Throwable -> L58
                r2 = 0
                r3.writeInt(r2)     // Catch: java.lang.Throwable -> L58
                int r4 = r8.size()     // Catch: java.lang.Throwable -> L58
                r3.writeInt(r4)     // Catch: java.lang.Throwable -> L58
                java.util.Collection r8 = r8.values()     // Catch: java.lang.Throwable -> L58
                java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L58
                r4 = r2
            L37:
                boolean r5 = r8.hasNext()     // Catch: java.lang.Throwable -> L58
                if (r5 == 0) goto L5b
                java.lang.Object r5 = r8.next()     // Catch: java.lang.Throwable -> L58
                G3.i r5 = (G3.i) r5     // Catch: java.lang.Throwable -> L58
                int r6 = r5.f4587a     // Catch: java.lang.Throwable -> L58
                r3.writeInt(r6)     // Catch: java.lang.Throwable -> L58
                java.lang.String r6 = r5.f4588b     // Catch: java.lang.Throwable -> L58
                r3.writeUTF(r6)     // Catch: java.lang.Throwable -> L58
                G3.m r6 = r5.f4591e     // Catch: java.lang.Throwable -> L58
                G3.j.b(r6, r3)     // Catch: java.lang.Throwable -> L58
                int r5 = c(r5, r1)     // Catch: java.lang.Throwable -> L58
                int r4 = r4 + r5
                goto L37
            L58:
                r7 = move-exception
                r1 = r3
                goto L6b
            L5b:
                r3.writeInt(r4)     // Catch: java.lang.Throwable -> L58
                r3.close()     // Catch: java.lang.Throwable -> L58
                java.io.File r8 = r0.f1706b     // Catch: java.lang.Throwable -> L58
                r8.delete()     // Catch: java.lang.Throwable -> L58
                int r8 = C3.d0.f1720a
                r7.f4608d = r2
                return
            L6b:
                C3.d0.h(r1)
                throw r7
        }

        @Override // G3.j.c
        public final void storeIncremental(java.util.HashMap<java.lang.String, G3.i> r2) throws java.io.IOException {
                r1 = this;
                boolean r0 = r1.f4608d
                if (r0 != 0) goto L5
                return
            L5:
                r1.storeFully(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a(G3.i r1, boolean r2);

        void b(G3.i r1);

        void delete() throws java.io.IOException;

        boolean exists() throws java.io.IOException;

        void initialize(long r1);

        void load(java.util.HashMap<java.lang.String, G3.i> r1, android.util.SparseArray<java.lang.String> r2) throws java.io.IOException;

        void storeFully(java.util.HashMap<java.lang.String, G3.i> r1) throws java.io.IOException;

        void storeIncremental(java.util.HashMap<java.lang.String, G3.i> r1) throws java.io.IOException;
    }

    public j(E3.b r4, java.io.File r5) {
            r3 = this;
            r3.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r3.f4594a = r0
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r3.f4595b = r0
            android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
            r0.<init>()
            r3.f4596c = r0
            android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
            r0.<init>()
            r3.f4597d = r0
            if (r4 == 0) goto L27
            G3.j$a r0 = new G3.j$a
            r0.<init>(r4)
            goto L28
        L27:
            r0 = 0
        L28:
            G3.j$b r4 = new G3.j$b
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "cached_content_index.exi"
            r1.<init>(r5, r2)
            r4.<init>(r1)
            if (r0 == 0) goto L3b
            r3.f4598e = r0
            r3.f4599f = r4
            return
        L3b:
            int r5 = C3.d0.f1720a
            r3.f4598e = r4
            r3.f4599f = r0
            return
    }

    public static G3.m a(java.io.DataInputStream r11) throws java.io.IOException {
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
            byte[] r8 = C3.d0.f1725f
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
            G3.m r11 = new G3.m
            r11.<init>(r1)
            return r11
    }

    public static void b(G3.m r2, java.io.DataOutputStream r3) throws java.io.IOException {
            java.util.Map<java.lang.String, byte[]> r2 = r2.f4614b
            java.util.Set r2 = r2.entrySet()
            int r0 = r2.size()
            r3.writeInt(r0)
            java.util.Iterator r2 = r2.iterator()
        L11:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L34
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
            goto L11
        L34:
            return
    }

    public final G3.i c(java.lang.String r1) {
            r0 = this;
            java.util.HashMap<java.lang.String, G3.i> r0 = r0.f4594a
            java.lang.Object r0 = r0.get(r1)
            G3.i r0 = (G3.i) r0
            return r0
    }

    public final G3.i d(java.lang.String r7) {
            r6 = this;
            java.util.HashMap<java.lang.String, G3.i> r0 = r6.f4594a
            java.lang.Object r1 = r0.get(r7)
            G3.i r1 = (G3.i) r1
            if (r1 != 0) goto L44
            android.util.SparseArray<java.lang.String> r1 = r6.f4595b
            int r2 = r1.size()
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L16
            r5 = r4
            goto L1d
        L16:
            int r5 = r2 + (-1)
            int r5 = r1.keyAt(r5)
            int r5 = r5 + r3
        L1d:
            if (r5 >= 0) goto L2c
        L1f:
            if (r4 >= r2) goto L2b
            int r5 = r1.keyAt(r4)
            if (r4 == r5) goto L28
            goto L2b
        L28:
            int r4 = r4 + 1
            goto L1f
        L2b:
            r5 = r4
        L2c:
            G3.i r2 = new G3.i
            G3.m r4 = G3.m.f4612c
            r2.<init>(r5, r7, r4)
            r0.put(r7, r2)
            r1.put(r5, r7)
            android.util.SparseBooleanArray r7 = r6.f4597d
            r7.put(r5, r3)
            G3.j$c r6 = r6.f4598e
            r6.b(r2)
            return r2
        L44:
            return r1
    }

    public final void e(long r3) throws java.io.IOException {
            r2 = this;
            G3.j$c r0 = r2.f4598e
            r0.initialize(r3)
            G3.j$c r1 = r2.f4599f
            if (r1 == 0) goto Lc
            r1.initialize(r3)
        Lc:
            boolean r3 = r0.exists()
            android.util.SparseArray<java.lang.String> r4 = r2.f4595b
            java.util.HashMap<java.lang.String, G3.i> r1 = r2.f4594a
            if (r3 != 0) goto L29
            G3.j$c r3 = r2.f4599f
            if (r3 == 0) goto L29
            boolean r3 = r3.exists()
            if (r3 == 0) goto L29
            G3.j$c r3 = r2.f4599f
            r3.load(r1, r4)
            r0.storeFully(r1)
            goto L2c
        L29:
            r0.load(r1, r4)
        L2c:
            G3.j$c r3 = r2.f4599f
            if (r3 == 0) goto L36
            r3.delete()
            r3 = 0
            r2.f4599f = r3
        L36:
            return
    }

    public final void f(java.lang.String r5) {
            r4 = this;
            java.util.HashMap<java.lang.String, G3.i> r0 = r4.f4594a
            java.lang.Object r1 = r0.get(r5)
            G3.i r1 = (G3.i) r1
            if (r1 == 0) goto L3f
            java.util.TreeSet<G3.s> r2 = r1.f4589c
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L3f
            java.util.ArrayList<G3.i$a> r2 = r1.f4590d
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L3f
            r0.remove(r5)
            android.util.SparseBooleanArray r5 = r4.f4597d
            int r0 = r1.f4587a
            boolean r2 = r5.get(r0)
            G3.j$c r3 = r4.f4598e
            r3.a(r1, r2)
            android.util.SparseArray<java.lang.String> r1 = r4.f4595b
            if (r2 == 0) goto L35
            r1.remove(r0)
            r5.delete(r0)
            return
        L35:
            r5 = 0
            r1.put(r0, r5)
            android.util.SparseBooleanArray r4 = r4.f4596c
            r5 = 1
            r4.put(r0, r5)
        L3f:
            return
    }

    public final void g() throws java.io.IOException {
            r5 = this;
            java.util.HashMap<java.lang.String, G3.i> r0 = r5.f4594a
            G3.j$c r1 = r5.f4598e
            r1.storeIncremental(r0)
            android.util.SparseBooleanArray r0 = r5.f4596c
            int r1 = r0.size()
            r2 = 0
        Le:
            if (r2 >= r1) goto L1c
            android.util.SparseArray<java.lang.String> r3 = r5.f4595b
            int r4 = r0.keyAt(r2)
            r3.remove(r4)
            int r2 = r2 + 1
            goto Le
        L1c:
            r0.clear()
            android.util.SparseBooleanArray r5 = r5.f4597d
            r5.clear()
            return
    }
}
