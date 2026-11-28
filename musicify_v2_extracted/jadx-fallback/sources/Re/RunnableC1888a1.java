package Re;

/* JADX INFO: renamed from: Re.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC1888a1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.V0 f17695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ android.os.Bundle f17696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.String f17697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Re.k4 f17698d;

    @Override // java.lang.Runnable
    public final void run() {
            r15 = this;
            Re.V0 r0 = r15.f17695a
            Re.c4 r1 = r0.f17654f
            Re.j r1 = r1.Y()
            Re.S<java.lang.Boolean> r2 = Re.I.f17356c1
            r3 = 0
            boolean r1 = r1.r(r3, r2)
            Re.c4 r2 = r0.f17654f
            Re.j r0 = r2.Y()
            Re.S<java.lang.Boolean> r4 = Re.I.f17362e1
            boolean r4 = r0.r(r3, r4)
            android.os.Bundle r14 = r15.f17696b
            boolean r0 = r14.isEmpty()
            java.lang.String r8 = r15.f17697c
            if (r0 == 0) goto L4e
            if (r1 == 0) goto L4e
            Re.o r15 = r2.f17760c
            Re.c4.t(r15)
            r15.g()
            r15.m()
            android.database.sqlite.SQLiteDatabase r0 = r15.p()     // Catch: android.database.sqlite.SQLiteException -> L40
            java.lang.String r1 = "delete from default_event_params where app_id=?"
            java.lang.String[] r2 = new java.lang.String[]{r8}     // Catch: android.database.sqlite.SQLiteException -> L40
            r0.execSQL(r1, r2)     // Catch: android.database.sqlite.SQLiteException -> L40
            return
        L40:
            r0 = move-exception
            Re.m0 r15 = r15.j()
            java.lang.String r1 = "Error clearing default event params"
            Re.o0 r15 = r15.f17991f
            r15.a(r0, r1)
            goto L140
        L4e:
            Re.o r1 = r2.f17760c
            Re.c4.t(r1)
            r1.g()
            r1.m()
            Re.D r5 = new Re.D
            java.lang.String r7 = ""
            java.lang.String r9 = "dep"
            Re.R0 r6 = r1.f18141a
            r10 = 0
            r12 = 0
            r5.<init>(r6, r7, r8, r9, r10, r12, r14)
            Re.j4 r0 = r1.h()
            com.google.android.gms.internal.measurement.J1 r0 = r0.w(r5)
            byte[] r0 = r0.j()
            Re.m0 r5 = r1.j()
            Re.R0 r6 = r1.f18141a
            Re.f0 r6 = r6.f17603y
            java.lang.String r6 = r6.c(r8)
            int r7 = r0.length
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            Re.o0 r5 = r5.f17987H
            java.lang.String r9 = "Saving default event parameters, appId, data size"
            r5.c(r9, r6, r7)
            android.content.ContentValues r5 = new android.content.ContentValues
            r5.<init>()
            java.lang.String r6 = "app_id"
            r5.put(r6, r8)
            java.lang.String r6 = "parameters"
            r5.put(r6, r0)
            android.database.sqlite.SQLiteDatabase r0 = r1.p()     // Catch: android.database.sqlite.SQLiteException -> Lbc
            java.lang.String r6 = "default_event_params"
            r7 = 5
            long r5 = r0.insertWithOnConflict(r6, r3, r5, r7)     // Catch: android.database.sqlite.SQLiteException -> Lbc
            r9 = -1
            int r0 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r0 != 0) goto Lcc
            Re.m0 r0 = r1.j()     // Catch: android.database.sqlite.SQLiteException -> Lbc
            Re.o0 r0 = r0.f17991f     // Catch: android.database.sqlite.SQLiteException -> Lbc
            java.lang.String r5 = "Failed to insert default event parameters (got -1). appId"
            Re.n0 r6 = Re.C1947m0.m(r8)     // Catch: android.database.sqlite.SQLiteException -> Lbc
            r0.a(r6, r5)     // Catch: android.database.sqlite.SQLiteException -> Lbc
            goto Lcc
        Lbc:
            r0 = move-exception
            Re.m0 r1 = r1.j()
            Re.n0 r5 = Re.C1947m0.m(r8)
            Re.o0 r1 = r1.f17991f
            java.lang.String r6 = "Error storing default event parameters. appId"
            r1.c(r6, r5, r0)
        Lcc:
            Re.o r1 = r2.f17760c
            Re.c4.t(r1)
            Re.k4 r15 = r15.f17698d
            long r5 = r15.f17957h0
            Re.R0 r0 = r1.f18141a
            Re.j r7 = r0.f17595g
            Re.S<java.lang.Boolean> r9 = Re.I.f17362e1
            boolean r7 = r7.r(r3, r9)
            if (r7 != 0) goto Lf2
            se.a r0 = r0.f17572H
            r0.getClass()
            long r9 = java.lang.System.currentTimeMillis()
            r11 = 15000(0x3a98, double:7.411E-320)
            long r11 = r11 + r5
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 <= 0) goto Lf2
            goto L140
        Lf2:
            java.lang.String r0 = "select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;"
            java.lang.String r7 = java.lang.String.valueOf(r5)     // Catch: android.database.sqlite.SQLiteException -> L133
            java.lang.String[] r7 = new java.lang.String[]{r8, r7}     // Catch: android.database.sqlite.SQLiteException -> L133
            r9 = 0
            long r11 = r1.r(r9, r0, r7)     // Catch: android.database.sqlite.SQLiteException -> L133
            int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r0 <= 0) goto L107
            goto L140
        L107:
            java.lang.String r0 = "select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;"
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: android.database.sqlite.SQLiteException -> L133
            java.lang.String[] r5 = new java.lang.String[]{r8, r5}     // Catch: android.database.sqlite.SQLiteException -> L133
            long r0 = r1.r(r9, r0, r5)     // Catch: android.database.sqlite.SQLiteException -> L133
            int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r0 <= 0) goto L140
            if (r4 == 0) goto L12a
            Re.o r0 = r2.f17760c
            Re.c4.t(r0)
            long r1 = r15.f17957h0
            java.lang.Long r15 = java.lang.Long.valueOf(r1)
            r0.M(r8, r15, r3, r14)
            goto L140
        L12a:
            Re.o r15 = r2.f17760c
            Re.c4.t(r15)
            r15.M(r8, r3, r3, r14)
            goto L140
        L133:
            r0 = move-exception
            r15 = r0
            Re.m0 r0 = r1.j()
            java.lang.String r1 = "Error checking backfill conditions"
            Re.o0 r0 = r0.f17991f
            r0.a(r15, r1)
        L140:
            return
    }
}
