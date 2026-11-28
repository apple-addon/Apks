package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class U0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.V0 f17646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Re.k4 f17647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Re.C1916g f17648c;

    @Override // java.lang.Runnable
    public final void run() {
            r22 = this;
            r0 = r22
            Re.V0 r1 = r0.f17646a
            Re.c4 r2 = r1.f17654f
            r2.i0()
            Re.k4 r2 = r0.f17647b
            java.lang.String r2 = r2.f17942a
            p283ne.C5538m.h(r2)
            Re.c4 r1 = r1.f17654f
            Re.j r3 = r1.Y()
            Re.S<java.lang.Boolean> r4 = Re.I.f17325O0
            r5 = 0
            boolean r3 = r3.r(r5, r4)
            if (r3 != 0) goto L21
            goto L22f
        L21:
            F9.k.f(r1)
            Re.o r6 = r1.f17760c
            Re.c4.t(r6)
            Re.g r3 = r0.f17648c
            long r8 = r3.f17837a
            Re.R0 r0 = r6.f18141a
            Re.j r0 = r0.f17595g
            boolean r0 = r0.r(r5, r4)
            r4 = 1
            if (r0 != 0) goto L3d
        L38:
            r22 = r4
        L3a:
            r0 = r5
            goto Lea
        L3d:
            r6.g()
            r6.m()
            android.database.sqlite.SQLiteDatabase r10 = r6.p()     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> Ld0
            java.lang.String r11 = "upload_queue"
            java.lang.String r12 = "rowId"
            java.lang.String r13 = "app_id"
            java.lang.String r14 = "measurement_batch"
            java.lang.String r15 = "upload_uri"
            java.lang.String r16 = "upload_headers"
            java.lang.String r17 = "upload_type"
            java.lang.String r18 = "retry_count"
            java.lang.String r19 = "creation_timestamp"
            java.lang.String r20 = "associated_row_id"
            java.lang.String r21 = "last_upload_timestamp"
            java.lang.String[] r12 = new java.lang.String[]{r12, r13, r14, r15, r16, r17, r18, r19, r20, r21}     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> Ld0
            java.lang.String r13 = "rowId=?"
            java.lang.String r0 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> Ld0
            java.lang.String[] r14 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> Ld0
            java.lang.String r18 = "1"
            r16 = 0
            r17 = 0
            r15 = 0
            android.database.Cursor r7 = r10.query(r11, r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> Lcd android.database.sqlite.SQLiteException -> Ld0
            boolean r0 = r7.moveToFirst()     // Catch: java.lang.Throwable -> Lc3 android.database.sqlite.SQLiteException -> Lc9
            if (r0 != 0) goto L80
            r7.close()
            goto L38
        L80:
            java.lang.String r0 = r7.getString(r4)     // Catch: java.lang.Throwable -> Lc3 android.database.sqlite.SQLiteException -> Lc9
            p283ne.C5538m.h(r0)     // Catch: java.lang.Throwable -> Lc3 android.database.sqlite.SQLiteException -> Lc9
            r10 = 2
            byte[] r10 = r7.getBlob(r10)     // Catch: java.lang.Throwable -> Lc3 android.database.sqlite.SQLiteException -> Lc9
            r11 = 3
            java.lang.String r11 = r7.getString(r11)     // Catch: java.lang.Throwable -> Lc3 android.database.sqlite.SQLiteException -> Lc9
            r12 = 4
            java.lang.String r12 = r7.getString(r12)     // Catch: java.lang.Throwable -> Lc3 android.database.sqlite.SQLiteException -> Lc9
            r13 = 5
            int r13 = r7.getInt(r13)     // Catch: java.lang.Throwable -> Lc3 android.database.sqlite.SQLiteException -> Lc9
            r14 = 6
            int r14 = r7.getInt(r14)     // Catch: java.lang.Throwable -> Lc3 android.database.sqlite.SQLiteException -> Lc9
            r15 = 7
            r7.getLong(r15)     // Catch: java.lang.Throwable -> Lc3 android.database.sqlite.SQLiteException -> Lc9
            r15 = 8
            long r15 = r7.getLong(r15)     // Catch: java.lang.Throwable -> Lc3 android.database.sqlite.SQLiteException -> Lc9
            r22 = r4
            r4 = 9
            long r17 = r7.getLong(r4)     // Catch: java.lang.Throwable -> Lc3 android.database.sqlite.SQLiteException -> Lc6
            r4 = r7
            r7 = r0
            Re.h4 r0 = r6.x(r7, r8, r10, r11, r12, r13, r14, r15, r17)     // Catch: java.lang.Throwable -> Lbc android.database.sqlite.SQLiteException -> Lc0
            r4.close()
            goto Lea
        Lbc:
            r0 = move-exception
        Lbd:
            r5 = r4
            goto L232
        Lc0:
            r0 = move-exception
            r7 = r4
            goto Ld4
        Lc3:
            r0 = move-exception
            r4 = r7
            goto Lbd
        Lc6:
            r0 = move-exception
        Lc7:
            r4 = r7
            goto Ld4
        Lc9:
            r0 = move-exception
            r22 = r4
            goto Lc7
        Lcd:
            r0 = move-exception
            goto L232
        Ld0:
            r0 = move-exception
            r22 = r4
            r7 = r5
        Ld4:
            Re.m0 r4 = r6.j()     // Catch: java.lang.Throwable -> L230
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> L230
            java.lang.String r6 = "Error to querying MeasurementBatch from upload_queue. rowId"
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> L230
            r4.c(r6, r8, r0)     // Catch: java.lang.Throwable -> L230
            if (r7 == 0) goto L3a
            r7.close()
            goto L3a
        Lea:
            long r6 = r3.f17837a
            if (r0 != 0) goto Lff
            Re.m0 r0 = r1.j()
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            Re.o0 r0 = r0.f17994j
            java.lang.String r3 = "[sgtm] Queued batch doesn't exist. appId, rowId"
            r0.c(r3, r2, r1)
            goto L22f
        Lff:
            Re.C2 r4 = Re.C2.zzb
            int r4 = r4.a()
            java.util.HashMap r8 = r1.f17769g0
            java.lang.String r0 = r0.f17860c
            int r9 = r3.f17838b
            if (r9 != r4) goto L1cf
            boolean r4 = r8.containsKey(r0)
            if (r4 == 0) goto L116
            r8.remove(r0)
        L116:
            Re.o r0 = r1.f17760c
            Re.c4.t(r0)
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            r0.H(r4)
            Re.m0 r0 = r1.j()
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            Re.o0 r0 = r0.f17987H
            java.lang.String r6 = "[sgtm] queued batch deleted after successful client upload. appId, rowId"
            r0.c(r6, r2, r4)
            long r3 = r3.f17839c
            r6 = 0
            int r0 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r0 <= 0) goto L22f
            Re.o r6 = r1.f17760c
            Re.c4.t(r6)
            Re.R0 r0 = r6.f18141a
            Re.j r7 = r0.f17595g
            Re.S<java.lang.Boolean> r8 = Re.I.f17325O0
            boolean r5 = r7.r(r5, r8)
            if (r5 == 0) goto L1bc
            r6.g()
            r6.m()
            android.content.ContentValues r5 = new android.content.ContentValues
            r5.<init>()
            Re.B2 r7 = Re.B2.zzb
            int r7 = r7.a()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r8 = "upload_type"
            r5.put(r8, r7)
            se.a r0 = r0.f17572H
            r0.getClass()
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            java.lang.String r7 = "creation_timestamp"
            r5.put(r7, r0)
            android.database.sqlite.SQLiteDatabase r0 = r6.p()     // Catch: android.database.sqlite.SQLiteException -> L1ab
            java.lang.String r7 = "upload_queue"
            java.lang.String r8 = "rowid=? AND app_id=? AND upload_type=?"
            java.lang.String r9 = java.lang.String.valueOf(r3)     // Catch: android.database.sqlite.SQLiteException -> L1ab
            Re.B2 r10 = Re.B2.zze     // Catch: android.database.sqlite.SQLiteException -> L1ab
            int r10 = r10.a()     // Catch: android.database.sqlite.SQLiteException -> L1ab
            java.lang.String r10 = java.lang.String.valueOf(r10)     // Catch: android.database.sqlite.SQLiteException -> L1ab
            java.lang.String[] r9 = new java.lang.String[]{r9, r2, r10}     // Catch: android.database.sqlite.SQLiteException -> L1ab
            int r0 = r0.update(r7, r5, r8, r9)     // Catch: android.database.sqlite.SQLiteException -> L1ab
            long r7 = (long) r0     // Catch: android.database.sqlite.SQLiteException -> L1ab
            r9 = 1
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 == 0) goto L1bc
            Re.m0 r0 = r6.j()     // Catch: android.database.sqlite.SQLiteException -> L1ab
            Re.o0 r0 = r0.f17994j     // Catch: android.database.sqlite.SQLiteException -> L1ab
            java.lang.String r5 = "Google Signal pending batch not updated. appId, rowId"
            java.lang.Long r7 = java.lang.Long.valueOf(r3)     // Catch: android.database.sqlite.SQLiteException -> L1ab
            r0.c(r5, r2, r7)     // Catch: android.database.sqlite.SQLiteException -> L1ab
            goto L1bc
        L1ab:
            r0 = move-exception
            Re.m0 r1 = r6.j()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            Re.o0 r1 = r1.f17991f
            java.lang.String r4 = "Failed to update google Signal pending batch. appid, rowId"
            r1.d(r4, r2, r3, r0)
            throw r0
        L1bc:
            Re.m0 r0 = r1.j()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            Re.o0 r0 = r0.f17987H
            java.lang.String r4 = "[sgtm] queued Google Signal batch updated. appId, signalRowId"
            r0.c(r4, r2, r3)
            r1.Z(r2)
            goto L22f
        L1cf:
            Re.C2 r3 = Re.C2.zzd
            int r3 = r3.a()
            if (r9 != r3) goto L214
            java.lang.Object r3 = r8.get(r0)
            Re.c4$c r3 = (Re.c4.c) r3
            if (r3 != 0) goto L1e8
            Re.c4$c r3 = new Re.c4$c
            r3.<init>(r1)
            r8.put(r0, r3)
            goto L1f4
        L1e8:
            int r4 = r3.f17788b
            int r4 = r4 + 1
            r3.f17788b = r4
            long r4 = r3.a()
            r3.f17789c = r4
        L1f4:
            long r3 = r3.f17789c
            se.a r5 = r1.b()
            r5.getClass()
            long r8 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r8
            r8 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 / r8
            Re.m0 r5 = r1.j()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            Re.o0 r4 = r5.f17987H
            java.lang.String r5 = "[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds"
            r4.d(r5, r2, r0, r3)
        L214:
            Re.o r0 = r1.f17760c
            Re.c4.t(r0)
            java.lang.Long r3 = java.lang.Long.valueOf(r6)
            r0.b0(r3)
            Re.m0 r0 = r1.j()
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            Re.o0 r0 = r0.f17987H
            java.lang.String r3 = "[sgtm] increased batch retry count after failed client upload. appId, rowId"
            r0.c(r3, r2, r1)
        L22f:
            return
        L230:
            r0 = move-exception
            r5 = r7
        L232:
            if (r5 == 0) goto L237
            r5.close()
        L237:
            throw r0
    }
}
