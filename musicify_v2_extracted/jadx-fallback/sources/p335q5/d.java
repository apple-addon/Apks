package p335q5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements p316p5.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String[] f69371b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String[] f69372c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.Object f69373d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.Object f69374e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.database.sqlite.SQLiteDatabase f69375a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            java.lang.String r2 = " OR ABORT "
            java.lang.String r3 = " OR FAIL "
            java.lang.String r0 = ""
            java.lang.String r1 = " OR ROLLBACK "
            java.lang.String r4 = " OR IGNORE "
            java.lang.String r5 = " OR REPLACE "
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3, r4, r5}
            p335q5.d.f69371b = r0
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            p335q5.d.f69372c = r0
            ai.m r0 = p020ai.m.NONE
            O.H r1 = new O.H
            r2 = 7
            r1.<init>(r2)
            ai.k r1 = p020ai.l.a(r0, r1)
            p335q5.d.f69373d = r1
            Ck.v0 r1 = new Ck.v0
            r2 = 10
            r1.<init>(r2)
            ai.k r0 = p020ai.l.a(r0, r1)
            p335q5.d.f69374e = r0
            return
    }

    public d(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            r0.<init>()
            r0.f69375a = r1
            return
    }

    @Override // p316p5.b
    public final android.database.Cursor B0(p316p5.e r4) {
            r3 = this;
            q5.b r0 = new q5.b
            r0.<init>(r4)
            q5.c r1 = new q5.c
            r1.<init>(r0)
            java.lang.String r4 = r4.b()
            java.lang.String[] r0 = p335q5.d.f69372c
            android.database.sqlite.SQLiteDatabase r3 = r3.f69375a
            r2 = 0
            android.database.Cursor r3 = r3.rawQueryWithFactory(r1, r4, r0, r2)
            java.lang.String r4 = "rawQueryWithFactory(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
    }

    @Override // p316p5.b
    public final boolean C0() {
            r0 = this;
            android.database.sqlite.SQLiteDatabase r0 = r0.f69375a
            boolean r0 = r0.inTransaction()
            return r0
    }

    @Override // p316p5.b
    public final void D() {
            r0 = this;
            android.database.sqlite.SQLiteDatabase r0 = r0.f69375a
            r0.beginTransaction()
            return
    }

    @Override // p316p5.b
    public final boolean E0() {
            r0 = this;
            android.database.sqlite.SQLiteDatabase r0 = r0.f69375a
            boolean r0 = r0.isWriteAheadLoggingEnabled()
            return r0
    }

    @Override // p316p5.b
    public final void F(java.lang.String r2) throws android.database.SQLException {
            r1 = this;
            java.lang.String r0 = "sql"
            kotlin.jvm.internal.l.g(r2, r0)
            android.database.sqlite.SQLiteDatabase r1 = r1.f69375a
            r1.execSQL(r2)
            return
    }

    @Override // p316p5.b
    public final int I0(android.content.ContentValues r9, java.lang.Object[] r10) {
            r8 = this;
            int r0 = r9.size()
            if (r0 == 0) goto L80
            int r0 = r9.size()
            int r1 = r10.length
            int r1 = r1 + r0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "UPDATE "
            r3.<init>(r4)
            java.lang.String[] r4 = p335q5.d.f69371b
            r5 = 3
            r4 = r4[r5]
            r3.append(r4)
            java.lang.String r4 = "WorkSpec SET "
            r3.append(r4)
            java.util.Set r4 = r9.keySet()
            java.util.Iterator r4 = r4.iterator()
            r5 = 0
        L2b:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L53
            java.lang.Object r6 = r4.next()
            java.lang.String r6 = (java.lang.String) r6
            if (r5 <= 0) goto L3c
            java.lang.String r7 = ","
            goto L3e
        L3c:
            java.lang.String r7 = ""
        L3e:
            r3.append(r7)
            r3.append(r6)
            int r7 = r5 + 1
            java.lang.Object r6 = r9.get(r6)
            r2[r5] = r6
            java.lang.String r5 = "=?"
            r3.append(r5)
            r5 = r7
            goto L2b
        L53:
            r9 = r0
        L54:
            if (r9 >= r1) goto L5f
            int r4 = r9 - r0
            r4 = r10[r4]
            r2[r9] = r4
            int r9 = r9 + 1
            goto L54
        L5f:
            java.lang.String r9 = "last_enqueue_time = 0 AND interval_duration <> 0 "
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            if (r9 != 0) goto L6c
            java.lang.String r9 = " WHERE last_enqueue_time = 0 AND interval_duration <> 0 "
            r3.append(r9)
        L6c:
            java.lang.String r9 = r3.toString()
            p5.f r8 = r8.g0(r9)
            p316p5.a.C0798a.a(r8, r2)
            q5.i r8 = (p335q5.i) r8
            android.database.sqlite.SQLiteStatement r8 = r8.f69398b
            int r8 = r8.executeUpdateDelete()
            return r8
        L80:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Empty values"
            r8.<init>(r9)
            throw r8
    }

    @Override // p316p5.b
    public final void K() {
            r0 = this;
            android.database.sqlite.SQLiteDatabase r0 = r0.f69375a
            r0.setTransactionSuccessful()
            return
    }

    @Override // p316p5.b
    public final void M() {
            r0 = this;
            android.database.sqlite.SQLiteDatabase r0 = r0.f69375a
            r0.beginTransactionNonExclusive()
            return
    }

    @Override // p316p5.b
    public final android.database.Cursor O(p316p5.e r7, android.os.CancellationSignal r8) {
            r6 = this;
            q5.a r1 = new q5.a
            r1.<init>(r7)
            java.lang.String r2 = r7.b()
            java.lang.String[] r3 = p335q5.d.f69372c
            android.database.sqlite.SQLiteDatabase r0 = r6.f69375a
            r4 = 0
            r5 = r8
            android.database.Cursor r6 = r0.rawQueryWithFactory(r1, r2, r3, r4, r5)
            java.lang.String r7 = "rawQueryWithFactory(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            return r6
    }

    @Override // p316p5.b
    public final void Q() {
            r0 = this;
            android.database.sqlite.SQLiteDatabase r0 = r0.f69375a
            r0.endTransaction()
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
            r0 = this;
            android.database.sqlite.SQLiteDatabase r0 = r0.f69375a
            r0.close()
            return
    }

    @Override // p316p5.b
    public final p316p5.f g0(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "sql"
            kotlin.jvm.internal.l.g(r2, r0)
            q5.i r0 = new q5.i
            android.database.sqlite.SQLiteDatabase r1 = r1.f69375a
            android.database.sqlite.SQLiteStatement r1 = r1.compileStatement(r2)
            java.lang.String r2 = "compileStatement(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.<init>(r1)
            return r0
    }

    @Override // p316p5.b
    public final boolean isOpen() {
            r0 = this;
            android.database.sqlite.SQLiteDatabase r0 = r0.f69375a
            boolean r0 = r0.isOpen()
            return r0
    }

    @Override // p316p5.b
    public final void j0() {
            r4 = this;
            java.lang.Object r0 = p335q5.d.f69374e
            java.lang.Object r1 = r0.getValue()
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1
            if (r1 == 0) goto L4a
            java.lang.Object r1 = p335q5.d.f69373d
            java.lang.Object r2 = r1.getValue()
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2
            if (r2 == 0) goto L4a
            java.lang.Object r0 = r0.getValue()
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0
            kotlin.jvm.internal.l.d(r0)
            java.lang.Object r1 = r1.getValue()
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1
            kotlin.jvm.internal.l.d(r1)
            r2 = 0
            java.lang.Object[] r3 = new java.lang.Object[r2]
            android.database.sqlite.SQLiteDatabase r4 = r4.f69375a
            java.lang.Object r4 = r1.invoke(r4, r3)
            if (r4 == 0) goto L42
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 0
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r3, r2, r3}
            r0.invoke(r4, r1)
            return
        L42:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Required value was null."
            r4.<init>(r0)
            throw r4
        L4a:
            r4.D()
            return
    }

    @Override // p316p5.b
    public final void q0(java.lang.Object[] r2) throws android.database.SQLException {
            r1 = this;
            android.database.sqlite.SQLiteDatabase r1 = r1.f69375a
            java.lang.String r0 = "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)"
            r1.execSQL(r0, r2)
            return
    }
}
