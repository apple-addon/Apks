package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Od.m.a, C3.InterfaceC0997o, androidx.car.app.utils.RemoteUtils.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15036c;

    public /* synthetic */ l(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            r0.f15034a = r1
            r0.f15035b = r2
            r0.f15036c = r3
            r0.<init>()
            return
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r4) {
            r3 = this;
            R3.z r4 = (R3.z) r4
            java.lang.Object r0 = r3.f15034a
            R3.z$a r0 = (R3.z.a) r0
            int r1 = r0.f16842a
            java.lang.Object r2 = r3.f15035b
            R3.q r2 = (R3.C1867q) r2
            java.lang.Object r3 = r3.f15036c
            R3.t r3 = (R3.C1869t) r3
            R3.v$b r0 = r0.f16843b
            r4.i(r1, r0, r2, r3)
            return
    }

    @Override // Od.m.a
    public java.lang.Object apply(java.lang.Object r8) {
            r7 = this;
            android.database.Cursor r8 = (android.database.Cursor) r8
            java.lang.Object r0 = r7.f15034a
            Od.m r0 = (Od.m) r0
            r0.getClass()
        L9:
            boolean r1 = r8.moveToNext()
            java.lang.Object r2 = r7.f15035b
            java.util.HashMap r2 = (java.util.HashMap) r2
            r3 = 0
            if (r1 == 0) goto L8b
            java.lang.String r1 = r8.getString(r3)
            r3 = 1
            int r3 = r8.getInt(r3)
            Kd.c$a r4 = Kd.c.a.REASON_UNKNOWN
            int r5 = r4.getNumber()
            if (r3 != r5) goto L26
            goto L68
        L26:
            Kd.c$a r5 = Kd.c.a.MESSAGE_TOO_OLD
            int r6 = r5.getNumber()
            if (r3 != r6) goto L30
        L2e:
            r4 = r5
            goto L68
        L30:
            Kd.c$a r5 = Kd.c.a.CACHE_FULL
            int r6 = r5.getNumber()
            if (r3 != r6) goto L39
            goto L2e
        L39:
            Kd.c$a r5 = Kd.c.a.PAYLOAD_TOO_BIG
            int r6 = r5.getNumber()
            if (r3 != r6) goto L42
            goto L2e
        L42:
            Kd.c$a r5 = Kd.c.a.MAX_RETRIES_REACHED
            int r6 = r5.getNumber()
            if (r3 != r6) goto L4b
            goto L2e
        L4b:
            Kd.c$a r5 = Kd.c.a.INVALID_PAYLOD
            int r6 = r5.getNumber()
            if (r3 != r6) goto L54
            goto L2e
        L54:
            Kd.c$a r5 = Kd.c.a.SERVER_ERROR
            int r6 = r5.getNumber()
            if (r3 != r6) goto L5d
            goto L2e
        L5d:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r5 = "SQLiteEventStore"
            java.lang.String r6 = "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN"
            Ld.a.a(r5, r6, r3)
        L68:
            r3 = 2
            long r5 = r8.getLong(r3)
            boolean r3 = r2.containsKey(r1)
            if (r3 != 0) goto L7b
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.put(r1, r3)
        L7b:
            java.lang.Object r1 = r2.get(r1)
            java.util.List r1 = (java.util.List) r1
            Kd.c r2 = new Kd.c
            r2.<init>(r5, r4)
            r1.add(r2)
            goto L9
        L8b:
            java.util.Set r8 = r2.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L93:
            boolean r1 = r8.hasNext()
            java.lang.Object r2 = r7.f15036c
            Kd.a$a r2 = (Kd.a.C0096a) r2
            if (r1 == 0) goto Lc5
            java.lang.Object r1 = r8.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            int r4 = Kd.d.f10973c
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.Object r4 = r1.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            Kd.d r5 = new Kd.d
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            r5.<init>(r4, r1)
            java.util.ArrayList r1 = r2.f10967b
            r1.add(r5)
            goto L93
        Lc5:
            Qd.a r7 = r0.f15039b
            long r7 = r7.b()
            android.database.sqlite.SQLiteDatabase r1 = r0.i()
            r1.beginTransaction()
            java.lang.String[] r4 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L13a
            java.lang.String r5 = "SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1"
            android.database.Cursor r4 = r1.rawQuery(r5, r4)     // Catch: java.lang.Throwable -> L13a
            r4.moveToNext()     // Catch: java.lang.Throwable -> L13c
            long r5 = r4.getLong(r3)     // Catch: java.lang.Throwable -> L13c
            Kd.f r3 = new Kd.f     // Catch: java.lang.Throwable -> L13c
            r3.<init>(r5, r7)     // Catch: java.lang.Throwable -> L13c
            r4.close()     // Catch: java.lang.Throwable -> L13a
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L13a
            r1.endTransaction()
            r2.f10966a = r3
            android.database.sqlite.SQLiteDatabase r7 = r0.i()
            java.lang.String r8 = "PRAGMA page_count"
            android.database.sqlite.SQLiteStatement r7 = r7.compileStatement(r8)
            long r7 = r7.simpleQueryForLong()
            android.database.sqlite.SQLiteDatabase r1 = r0.i()
            java.lang.String r3 = "PRAGMA page_size"
            android.database.sqlite.SQLiteStatement r1 = r1.compileStatement(r3)
            long r3 = r1.simpleQueryForLong()
            long r3 = r3 * r7
            Od.a r7 = Od.e.f15019a
            long r7 = r7.f15011b
            Kd.e r1 = new Kd.e
            r1.<init>(r3, r7)
            Kd.b r7 = new Kd.b
            r7.<init>(r1)
            r2.f10968c = r7
            Zh.a<java.lang.String> r7 = r0.f15042e
            java.lang.Object r7 = r7.get()
            java.lang.String r7 = (java.lang.String) r7
            r2.f10969d = r7
            Kd.a r7 = new Kd.a
            Kd.f r8 = r2.f10966a
            java.util.ArrayList r0 = r2.f10967b
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            Kd.b r1 = r2.f10968c
            java.lang.String r2 = r2.f10969d
            r7.<init>(r8, r0, r1, r2)
            return r7
        L13a:
            r7 = move-exception
            goto L141
        L13c:
            r7 = move-exception
            r4.close()     // Catch: java.lang.Throwable -> L13a
            throw r7     // Catch: java.lang.Throwable -> L13a
        L141:
            r1.endTransaction()
            throw r7
    }

    @Override // androidx.car.app.utils.RemoteUtils.b
    public java.lang.Object call() {
            r4 = this;
            r0 = 0
            java.lang.Object r1 = r4.f15034a
            androidx.car.app.IOnDoneCallback r1 = (androidx.car.app.IOnDoneCallback) r1
            java.lang.Object r2 = r4.f15035b
            if (r2 != 0) goto Lb
            r3 = r0
            goto L10
        Lb:
            A.a r3 = new A.a     // Catch: A.f -> L14
            r3.<init>(r2)     // Catch: A.f -> L14
        L10:
            r1.onSuccess(r3)     // Catch: A.f -> L14
            return r0
        L14:
            r2 = move-exception
            java.lang.Object r4 = r4.f15036c
            java.lang.String r4 = (java.lang.String) r4
            androidx.car.app.utils.RemoteUtils.e(r1, r2, r4)
            return r0
    }
}
