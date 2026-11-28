package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@javax.inject.Singleton
public final class m implements Od.d, Pd.b, Od.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ed.c f15037f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Od.v f15038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qd.a f15039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Qd.a f15040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Od.e f15041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Zh.a<java.lang.String> f15042e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a<T, U> {
        U apply(T r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f15043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f15044b;

        public b(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f15043a = r1
                r0.f15044b = r2
                return
        }
    }

    static {
            Ed.c r0 = new Ed.c
            java.lang.String r1 = "proto"
            r0.<init>(r1)
            Od.m.f15037f = r0
            return
    }

    @javax.inject.Inject
    public m(Qd.a r1, Qd.a r2, Od.e r3, Od.v r4, @javax.inject.Named Zh.a<java.lang.String> r5) {
            r0 = this;
            r0.<init>()
            r0.f15038a = r4
            r0.f15039b = r1
            r0.f15040c = r2
            r0.f15041d = r3
            r0.f15042e = r5
            return
    }

    public static java.lang.Long j(android.database.sqlite.SQLiteDatabase r11, Hd.l r12) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "backend_name = ? and priority = ?"
            r0.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            Ed.e r2 = r12.f6275c
            int r2 = Rd.a.a(r2)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = r12.f6273a
            java.lang.String[] r2 = new java.lang.String[]{r3, r2}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.<init>(r2)
            r2 = 0
            byte[] r12 = r12.f6274b
            if (r12 == 0) goto L32
            java.lang.String r3 = " and extras = ?"
            r0.append(r3)
            java.lang.String r12 = android.util.Base64.encodeToString(r12, r2)
            r1.add(r12)
            goto L37
        L32:
            java.lang.String r12 = " and extras is null"
            r0.append(r12)
        L37:
            java.lang.String r12 = "_id"
            java.lang.String[] r5 = new java.lang.String[]{r12}
            java.lang.String r6 = r0.toString()
            java.lang.String[] r12 = new java.lang.String[r2]
            java.lang.Object[] r12 = r1.toArray(r12)
            r7 = r12
            java.lang.String[] r7 = (java.lang.String[]) r7
            java.lang.String r4 = "transport_contexts"
            r8 = 0
            r9 = 0
            r10 = 0
            r3 = r11
            android.database.Cursor r11 = r3.query(r4, r5, r6, r7, r8, r9, r10)
            boolean r12 = r11.moveToNext()     // Catch: java.lang.Throwable -> L68
            if (r12 != 0) goto L5c
            r12 = 0
            goto L64
        L5c:
            long r0 = r11.getLong(r2)     // Catch: java.lang.Throwable -> L68
            java.lang.Long r12 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L68
        L64:
            r11.close()
            return r12
        L68:
            r0 = move-exception
            r12 = r0
            r11.close()
            throw r12
    }

    public static java.lang.String m(java.lang.Iterable<Od.f> r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "("
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        Lb:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2a
            java.lang.Object r1 = r3.next()
            Od.f r1 = (Od.f) r1
            long r1 = r1.b()
            r0.append(r1)
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto Lb
            r1 = 44
            r0.append(r1)
            goto Lb
        L2a:
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    public static <T> T n(android.database.Cursor r0, Od.m.a<android.database.Cursor, T> r1) {
            java.lang.Object r1 = r1.apply(r0)     // Catch: java.lang.Throwable -> L8
            r0.close()
            return r1
        L8:
            r1 = move-exception
            r0.close()
            throw r1
    }

    @Override // Od.d
    public final void E(java.lang.Iterable<Od.f> r3) {
            r2 = this;
            java.util.Iterator r0 = r3.iterator()
            boolean r0 = r0.hasNext()
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DELETE FROM events WHERE _id in "
            r0.<init>(r1)
            java.lang.String r3 = m(r3)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            android.database.sqlite.SQLiteDatabase r2 = r2.i()
            android.database.sqlite.SQLiteStatement r2 = r2.compileStatement(r3)
            r2.execute()
            return
    }

    @Override // Od.d
    public final long G0(Hd.u r3) {
            r2 = this;
            android.database.sqlite.SQLiteDatabase r2 = r2.i()
            java.lang.String r0 = r3.b()
            Ed.e r3 = r3.d()
            int r3 = Rd.a.a(r3)
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String[] r3 = new java.lang.String[]{r0, r3}
            java.lang.String r0 = "SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?"
            android.database.Cursor r2 = r2.rawQuery(r0, r3)
            boolean r3 = r2.moveToNext()     // Catch: java.lang.Throwable -> L3c
            if (r3 == 0) goto L2e
            r3 = 0
            long r0 = r2.getLong(r3)     // Catch: java.lang.Throwable -> L3c
            java.lang.Long r3 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L3c
            goto L34
        L2e:
            r0 = 0
            java.lang.Long r3 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L3c
        L34:
            r2.close()
            long r2 = r3.longValue()
            return r2
        L3c:
            r3 = move-exception
            r2.close()
            throw r3
    }

    @Override // Od.d
    public final void H(long r2, Hd.l r4) {
            r1 = this;
            Od.i r0 = new Od.i
            r0.<init>(r2, r4)
            r1.k(r0)
            return
    }

    @Override // Od.d
    public final java.lang.Iterable<Hd.u> I() {
            r1 = this;
            J3.x r0 = new J3.x
            r0.<init>()
            java.lang.Object r1 = r1.k(r0)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            return r1
    }

    @Override // Od.d
    public final boolean U(Hd.l r3) {
            r2 = this;
            android.database.sqlite.SQLiteDatabase r0 = r2.i()
            r0.beginTransaction()
            java.lang.Long r3 = j(r0, r3)     // Catch: java.lang.Throwable -> L39
            if (r3 != 0) goto L10
            java.lang.Boolean r2 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L39
            goto L2e
        L10:
            android.database.sqlite.SQLiteDatabase r2 = r2.i()     // Catch: java.lang.Throwable -> L39
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L39
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L39
            java.lang.String r1 = "SELECT 1 FROM events WHERE context_id = ? LIMIT 1"
            android.database.Cursor r2 = r2.rawQuery(r1, r3)     // Catch: java.lang.Throwable -> L39
            boolean r3 = r2.moveToNext()     // Catch: java.lang.Throwable -> L3b
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L3b
            r2.close()     // Catch: java.lang.Throwable -> L39
            r2 = r3
        L2e:
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L39
            r0.endTransaction()
            boolean r2 = r2.booleanValue()
            return r2
        L39:
            r2 = move-exception
            goto L40
        L3b:
            r3 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> L39
            throw r3     // Catch: java.lang.Throwable -> L39
        L40:
            r0.endTransaction()
            throw r2
    }

    @Override // Od.d
    public final java.lang.Iterable V(Hd.l r2) {
            r1 = this;
            Od.h r0 = new Od.h
            r0.<init>(r1, r2)
            java.lang.Object r1 = r1.k(r0)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            return r1
    }

    @Override // Od.d
    public final void Y(java.lang.Iterable<Od.f> r6) {
            r5 = this;
            java.util.Iterator r0 = r6.iterator()
            boolean r0 = r0.hasNext()
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in "
            r0.<init>(r1)
            java.lang.String r6 = m(r6)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name"
            android.database.sqlite.SQLiteDatabase r1 = r5.i()
            r1.beginTransaction()
            android.database.sqlite.SQLiteStatement r6 = r1.compileStatement(r6)     // Catch: java.lang.Throwable -> L5c
            r6.execute()     // Catch: java.lang.Throwable -> L5c
            r6 = 0
            android.database.Cursor r6 = r1.rawQuery(r0, r6)     // Catch: java.lang.Throwable -> L5c
        L32:
            boolean r0 = r6.moveToNext()     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L49
            r0 = 0
            int r0 = r6.getInt(r0)     // Catch: java.lang.Throwable -> L5e
            r2 = 1
            java.lang.String r2 = r6.getString(r2)     // Catch: java.lang.Throwable -> L5e
            long r3 = (long) r0     // Catch: java.lang.Throwable -> L5e
            Kd.c$a r0 = Kd.c.a.MAX_RETRIES_REACHED     // Catch: java.lang.Throwable -> L5e
            r5.h(r3, r0, r2)     // Catch: java.lang.Throwable -> L5e
            goto L32
        L49:
            r6.close()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r5 = "DELETE FROM events WHERE num_attempts >= 16"
            android.database.sqlite.SQLiteStatement r5 = r1.compileStatement(r5)     // Catch: java.lang.Throwable -> L5c
            r5.execute()     // Catch: java.lang.Throwable -> L5c
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L5c
            r1.endTransaction()
            return
        L5c:
            r5 = move-exception
            goto L63
        L5e:
            r5 = move-exception
            r6.close()     // Catch: java.lang.Throwable -> L5c
            throw r5     // Catch: java.lang.Throwable -> L5c
        L63:
            r1.endTransaction()
            throw r5
    }

    @Override // Od.c
    public final void a() {
            r4 = this;
            android.database.sqlite.SQLiteDatabase r0 = r4.i()
            r0.beginTransaction()
            java.lang.String r1 = "DELETE FROM log_event_dropped"
            android.database.sqlite.SQLiteStatement r1 = r0.compileStatement(r1)     // Catch: java.lang.Throwable -> L32
            r1.execute()     // Catch: java.lang.Throwable -> L32
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L32
            java.lang.String r2 = "UPDATE global_log_event_state SET last_metrics_upload_ms="
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L32
            Qd.a r4 = r4.f15039b     // Catch: java.lang.Throwable -> L32
            long r2 = r4.b()     // Catch: java.lang.Throwable -> L32
            r1.append(r2)     // Catch: java.lang.Throwable -> L32
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L32
            android.database.sqlite.SQLiteStatement r4 = r0.compileStatement(r4)     // Catch: java.lang.Throwable -> L32
            r4.execute()     // Catch: java.lang.Throwable -> L32
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L32
            r0.endTransaction()
            return
        L32:
            r4 = move-exception
            r0.endTransaction()
            throw r4
    }

    @Override // Pd.b
    public final <T> T b(Pd.b.a<T> r10) {
            r9 = this;
            android.database.sqlite.SQLiteDatabase r0 = r9.i()
            Qd.a r1 = r9.f15040c
            long r2 = r1.b()
        La:
            r0.beginTransaction()     // Catch: android.database.sqlite.SQLiteDatabaseLockedException -> L1d
            java.lang.Object r9 = r10.d()     // Catch: java.lang.Throwable -> L18
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L18
            r0.endTransaction()
            return r9
        L18:
            r9 = move-exception
            r0.endTransaction()
            throw r9
        L1d:
            r4 = move-exception
            long r5 = r1.b()
            Od.e r7 = r9.f15041d
            int r7 = r7.a()
            long r7 = (long) r7
            long r7 = r7 + r2
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 >= 0) goto L34
            r4 = 50
            android.os.SystemClock.sleep(r4)
            goto La
        L34:
            Pd.a r9 = new Pd.a
            java.lang.String r10 = "Timed out while trying to acquire the lock."
            r9.<init>(r10, r4)
            throw r9
    }

    @Override // Od.c
    public final Kd.a c() {
            r5 = this;
            int r0 = Kd.a.f10961e
            Kd.a$a r0 = new Kd.a$a
            r0.<init>()
            r1 = 0
            r0.f10966a = r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f10967b = r2
            r0.f10968c = r1
            java.lang.String r1 = ""
            r0.f10969d = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r2 = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped"
            android.database.sqlite.SQLiteDatabase r3 = r5.i()
            r3.beginTransaction()
            r4 = 0
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L3e
            android.database.Cursor r2 = r3.rawQuery(r2, r4)     // Catch: java.lang.Throwable -> L3e
            Od.l r4 = new Od.l     // Catch: java.lang.Throwable -> L3e
            r4.<init>(r5, r1, r0)     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r5 = n(r2, r4)     // Catch: java.lang.Throwable -> L3e
            Kd.a r5 = (Kd.a) r5     // Catch: java.lang.Throwable -> L3e
            r3.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L3e
            r3.endTransaction()
            return r5
        L3e:
            r5 = move-exception
            r3.endTransaction()
            throw r5
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r0 = this;
            Od.v r0 = r0.f15038a
            r0.close()
            return
    }

    @Override // Od.d
    public final int e() {
            r7 = this;
            Qd.a r0 = r7.f15039b
            long r0 = r0.b()
            Od.e r2 = r7.f15041d
            long r2 = r2.b()
            long r0 = r0 - r2
            android.database.sqlite.SQLiteDatabase r2 = r7.i()
            r2.beginTransaction()
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L4b
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = "SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name"
            android.database.Cursor r1 = r2.rawQuery(r1, r0)     // Catch: java.lang.Throwable -> L4b
        L22:
            boolean r3 = r1.moveToNext()     // Catch: java.lang.Throwable -> L4d
            if (r3 == 0) goto L39
            r3 = 0
            int r3 = r1.getInt(r3)     // Catch: java.lang.Throwable -> L4d
            r4 = 1
            java.lang.String r4 = r1.getString(r4)     // Catch: java.lang.Throwable -> L4d
            long r5 = (long) r3     // Catch: java.lang.Throwable -> L4d
            Kd.c$a r3 = Kd.c.a.MESSAGE_TOO_OLD     // Catch: java.lang.Throwable -> L4d
            r7.h(r5, r3, r4)     // Catch: java.lang.Throwable -> L4d
            goto L22
        L39:
            r1.close()     // Catch: java.lang.Throwable -> L4b
            java.lang.String r7 = "events"
            java.lang.String r1 = "timestamp_ms < ?"
            int r7 = r2.delete(r7, r1, r0)     // Catch: java.lang.Throwable -> L4b
            r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L4b
            r2.endTransaction()
            return r7
        L4b:
            r7 = move-exception
            goto L52
        L4d:
            r7 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L4b
            throw r7     // Catch: java.lang.Throwable -> L4b
        L52:
            r2.endTransaction()
            throw r7
    }

    @Override // Od.c
    public final void h(long r2, Kd.c.a r4, java.lang.String r5) {
            r1 = this;
            Od.j r0 = new Od.j
            r0.<init>(r2, r4, r5)
            r1.k(r0)
            return
    }

    public final android.database.sqlite.SQLiteDatabase i() {
            r9 = this;
            Od.v r0 = r9.f15038a
            java.util.Objects.requireNonNull(r0)
            Qd.a r1 = r9.f15040c
            long r2 = r1.b()
        Lb:
            android.database.sqlite.SQLiteDatabase r9 = r0.getWritableDatabase()     // Catch: android.database.sqlite.SQLiteDatabaseLockedException -> L10
            return r9
        L10:
            r4 = move-exception
            long r5 = r1.b()
            Od.e r7 = r9.f15041d
            int r7 = r7.a()
            long r7 = (long) r7
            long r7 = r7 + r2
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 >= 0) goto L27
            r4 = 50
            android.os.SystemClock.sleep(r4)
            goto Lb
        L27:
            Pd.a r9 = new Pd.a
            java.lang.String r0 = "Timed out while trying to open db."
            r9.<init>(r0, r4)
            throw r9
    }

    public final <T> T k(Od.m.a<android.database.sqlite.SQLiteDatabase, T> r1) {
            r0 = this;
            android.database.sqlite.SQLiteDatabase r0 = r0.i()
            r0.beginTransaction()
            java.lang.Object r1 = r1.apply(r0)     // Catch: java.lang.Throwable -> L12
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L12
            r0.endTransaction()
            return r1
        L12:
            r1 = move-exception
            r0.endTransaction()
            throw r1
    }

    public final java.util.ArrayList l(android.database.sqlite.SQLiteDatabase r24, Hd.l r25, int r26) {
            r23 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Long r1 = j(r24, r25)
            if (r1 != 0) goto Lc
            return r0
        Lc:
            java.lang.String r10 = "product_id"
            java.lang.String r11 = "pseudonymous_id"
            java.lang.String r2 = "_id"
            java.lang.String r3 = "transport_name"
            java.lang.String r4 = "timestamp_ms"
            java.lang.String r5 = "uptime_ms"
            java.lang.String r6 = "payload_encoding"
            java.lang.String r7 = "payload"
            java.lang.String r8 = "code"
            java.lang.String r9 = "inline"
            java.lang.String r12 = "experiment_ids_clear_blob"
            java.lang.String r13 = "experiment_ids_encrypted_blob"
            java.lang.String[] r16 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
            java.lang.String r1 = r1.toString()
            java.lang.String[] r18 = new java.lang.String[]{r1}
            java.lang.String r22 = java.lang.String.valueOf(r26)
            r19 = 0
            r20 = 0
            java.lang.String r15 = "events"
            java.lang.String r17 = "context_id = ?"
            r21 = 0
            r14 = r24
            android.database.Cursor r1 = r14.query(r15, r16, r17, r18, r19, r20, r21, r22)
            Od.k r2 = new Od.k
            r3 = 0
            r4 = r23
            r5 = r25
            r2.<init>(r4, r0, r5, r3)
            n(r1, r2)
            return r0
    }

    @Override // Od.d
    public final Od.b u0(Hd.l r5, Hd.p r6) {
            r4 = this;
            r6.k()
            java.lang.String r0 = "TRuntime."
            java.lang.String r1 = "SQLiteEventStore"
            java.lang.String r0 = r0.concat(r1)
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 == 0) goto L1e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Storing event with priority="
            r0.<init>(r1)
            Ed.e r1 = r5.f6275c
            r0.append(r1)
        L1e:
            Od.g r0 = new Od.g
            r0.<init>(r4, r6, r5)
            java.lang.Object r4 = r4.k(r0)
            java.lang.Long r4 = (java.lang.Long) r4
            long r0 = r4.longValue()
            r2 = 1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L35
            r4 = 0
            return r4
        L35:
            Od.b r4 = new Od.b
            r4.<init>(r0, r5, r6)
            return r4
    }
}
