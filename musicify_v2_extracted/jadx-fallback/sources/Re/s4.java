package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s4 extends Re.Y3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f18108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.HashSet f18109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F.C1093a f18110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.Long f18111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.Long f18112h;

    @Override // Re.Y3
    public final boolean o() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final Re.u4 p(java.lang.Integer r3) {
            r2 = this;
            F.a r0 = r2.f18110f
            boolean r0 = r0.containsKey(r3)
            if (r0 == 0) goto L11
            F.a r2 = r2.f18110f
            java.lang.Object r2 = r2.get(r3)
            Re.u4 r2 = (Re.u4) r2
            return r2
        L11:
            Re.u4 r0 = new Re.u4
            java.lang.String r1 = r2.f18108d
            r0.<init>(r2, r1)
            F.a r2 = r2.f18110f
            r2.put(r3, r0)
            return r0
    }

    public final java.util.ArrayList q(java.lang.String r40, java.util.List r41, java.util.List r42, java.lang.Long r43, java.lang.Long r44, boolean r45) {
            r39 = this;
            r1 = r39
            java.lang.String r8 = "current_results"
            p283ne.C5538m.e(r40)
            p283ne.C5538m.h(r41)
            p283ne.C5538m.h(r42)
            r0 = r40
            r1.f18108d = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f18109e = r0
            F.a r0 = new F.a
            r0.<init>()
            r1.f18110f = r0
            r0 = r43
            r1.f18111g = r0
            r0 = r44
            r1.f18112h = r0
            java.util.Iterator r0 = r41.iterator()
        L2b:
            boolean r2 = r0.hasNext()
            r9 = 1
            r10 = 0
            if (r2 == 0) goto L47
            java.lang.Object r2 = r0.next()
            com.google.android.gms.internal.measurement.J1 r2 = (com.google.android.gms.internal.measurement.J1) r2
            java.lang.String r3 = "_s"
            java.lang.String r2 = r2.I()
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L2b
            r2 = r9
            goto L48
        L47:
            r2 = r10
        L48:
            com.google.android.gms.internal.measurement.Z4.a()
            Re.R0 r11 = r1.f18141a
            Re.j r0 = r11.f17595g
            java.lang.String r3 = r1.f18108d
            Re.S<java.lang.Boolean> r4 = Re.I.f17303D0
            boolean r12 = r0.r(r3, r4)
            com.google.android.gms.internal.measurement.Z4.a()
            Re.j r0 = r11.f17595g
            java.lang.String r3 = r1.f18108d
            Re.S<java.lang.Boolean> r4 = Re.I.f17301C0
            boolean r13 = r0.r(r3, r4)
            java.lang.String r14 = "events"
            if (r2 == 0) goto La3
            Re.o r3 = r1.i()
            java.lang.String r4 = r1.f18108d
            r3.m()
            r3.g()
            p283ne.C5538m.e(r4)
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r10)
            java.lang.String r6 = "current_session_count"
            r0.put(r6, r5)
            android.database.sqlite.SQLiteDatabase r5 = r3.p()     // Catch: android.database.sqlite.SQLiteException -> L93
            java.lang.String r6 = "app_id = ?"
            java.lang.String[] r7 = new java.lang.String[]{r4}     // Catch: android.database.sqlite.SQLiteException -> L93
            r5.update(r14, r0, r6, r7)     // Catch: android.database.sqlite.SQLiteException -> L93
            goto La3
        L93:
            r0 = move-exception
            Re.m0 r3 = r3.j()
            Re.n0 r4 = Re.C1947m0.m(r4)
            Re.o0 r3 = r3.f17991f
            java.lang.String r5 = "Error resetting session-scoped event counts. appId"
            r3.c(r5, r4, r0)
        La3:
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            java.lang.String r15 = "audience_id"
            if (r13 == 0) goto L159
            if (r12 == 0) goto L159
            Re.o r4 = r1.i()
            java.lang.String r5 = r1.f18108d
            p283ne.C5538m.e(r5)
            F.a r6 = new F.a
            r6.<init>()
            android.database.sqlite.SQLiteDatabase r16 = r4.p()
            java.lang.String r17 = "event_filters"
            java.lang.String r7 = "data"
            java.lang.String[] r18 = new java.lang.String[]{r15, r7}     // Catch: java.lang.Throwable -> L13e android.database.sqlite.SQLiteException -> L141
            java.lang.String r19 = "app_id=?"
            java.lang.String[] r20 = new java.lang.String[]{r5}     // Catch: java.lang.Throwable -> L13e android.database.sqlite.SQLiteException -> L141
            r21 = 0
            r22 = 0
            r23 = 0
            android.database.Cursor r7 = r16.query(r17, r18, r19, r20, r21, r22, r23)     // Catch: java.lang.Throwable -> L13e android.database.sqlite.SQLiteException -> L141
            boolean r16 = r7.moveToFirst()     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            if (r16 != 0) goto Le0
            r7.close()
            goto L159
        Le0:
            byte[] r0 = r7.getBlob(r9)     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            com.google.android.gms.internal.measurement.j1$a r3 = com.google.android.gms.internal.measurement.C4624j1.y()     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a java.io.IOException -> L120
            com.google.android.gms.internal.measurement.t3$b r0 = Re.j4.y(r3, r0)     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a java.io.IOException -> L120
            com.google.android.gms.internal.measurement.j1$a r0 = (com.google.android.gms.internal.measurement.C4624j1.a) r0     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a java.io.IOException -> L120
            com.google.android.gms.internal.measurement.t3 r0 = r0.i()     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a java.io.IOException -> L120
            com.google.android.gms.internal.measurement.j1 r0 = (com.google.android.gms.internal.measurement.C4624j1) r0     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a java.io.IOException -> L120
            boolean r3 = r0.G()     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            if (r3 == 0) goto L130
            int r3 = r7.getInt(r10)     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            java.lang.Object r9 = r6.get(r9)     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            if (r9 != 0) goto L11c
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            r9.<init>()     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            r6.put(r3, r9)     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            goto L11c
        L117:
            r0 = move-exception
            r3 = r7
            goto L15b
        L11a:
            r0 = move-exception
            goto L143
        L11c:
            r9.add(r0)     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            goto L130
        L120:
            r0 = move-exception
            Re.m0 r3 = r4.j()     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            Re.o0 r3 = r3.f17991f     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            java.lang.String r9 = "Failed to merge filter. appId"
            Re.n0 r10 = Re.C1947m0.m(r5)     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            r3.c(r9, r10, r0)     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
        L130:
            boolean r0 = r7.moveToNext()     // Catch: java.lang.Throwable -> L117 android.database.sqlite.SQLiteException -> L11a
            if (r0 != 0) goto L13b
            r7.close()
            r0 = r6
            goto L159
        L13b:
            r9 = 1
            r10 = 0
            goto Le0
        L13e:
            r0 = move-exception
            r3 = 0
            goto L15b
        L141:
            r0 = move-exception
            r7 = 0
        L143:
            Re.m0 r3 = r4.j()     // Catch: java.lang.Throwable -> L117
            Re.o0 r3 = r3.f17991f     // Catch: java.lang.Throwable -> L117
            java.lang.String r4 = "Database error querying filters. appId"
            Re.n0 r5 = Re.C1947m0.m(r5)     // Catch: java.lang.Throwable -> L117
            r3.c(r4, r5, r0)     // Catch: java.lang.Throwable -> L117
            java.util.Map r0 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L117
            if (r7 == 0) goto L159
            r7.close()
        L159:
            r9 = r0
            goto L161
        L15b:
            if (r3 == 0) goto L160
            r3.close()
        L160:
            throw r0
        L161:
            Re.o r3 = r1.i()
            java.lang.String r4 = r1.f18108d
            r3.m()
            r3.g()
            p283ne.C5538m.e(r4)
            android.database.sqlite.SQLiteDatabase r16 = r3.p()
            java.lang.String r17 = "audience_filter_values"
            java.lang.String[] r18 = new java.lang.String[]{r15, r8}     // Catch: java.lang.Throwable -> L1fb android.database.sqlite.SQLiteException -> L1ff
            java.lang.String r19 = "app_id=?"
            java.lang.String[] r20 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L1fb android.database.sqlite.SQLiteException -> L1ff
            r21 = 0
            r22 = 0
            r23 = 0
            android.database.Cursor r5 = r16.query(r17, r18, r19, r20, r21, r22, r23)     // Catch: java.lang.Throwable -> L1fb android.database.sqlite.SQLiteException -> L1ff
            boolean r0 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L19e
            if (r0 != 0) goto L1a4
            java.util.Map r0 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L19e
            r5.close()
            r10 = r0
            r16 = r2
            goto L21c
        L19a:
            r0 = move-exception
            r3 = r5
            goto Labb
        L19e:
            r0 = move-exception
            r16 = r2
        L1a1:
            r17 = r3
            goto L205
        L1a4:
            F.a r6 = new F.a     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L19e
            r6.<init>()     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L19e
        L1a9:
            r7 = 0
            int r10 = r5.getInt(r7)     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L19e
            r7 = 1
            byte[] r0 = r5.getBlob(r7)     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L19e
            com.google.android.gms.internal.measurement.Q1$a r7 = com.google.android.gms.internal.measurement.Q1.F()     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L19e java.io.IOException -> L1cf
            com.google.android.gms.internal.measurement.t3$b r0 = Re.j4.y(r7, r0)     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L19e java.io.IOException -> L1cf
            com.google.android.gms.internal.measurement.Q1$a r0 = (com.google.android.gms.internal.measurement.Q1.a) r0     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L19e java.io.IOException -> L1cf
            com.google.android.gms.internal.measurement.t3 r0 = r0.i()     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L19e java.io.IOException -> L1cf
            com.google.android.gms.internal.measurement.Q1 r0 = (com.google.android.gms.internal.measurement.Q1) r0     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L19e java.io.IOException -> L1cf
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L19e
            r6.put(r7, r0)     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L19e
            r16 = r2
            r17 = r3
            goto L1e7
        L1cf:
            r0 = move-exception
            Re.m0 r7 = r3.j()     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L19e
            Re.o0 r7 = r7.f17991f     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L19e
            r16 = r2
            java.lang.String r2 = "Failed to merge filter results. appId, audienceId, error"
            r17 = r3
            Re.n0 r3 = Re.C1947m0.m(r4)     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L1f7
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L1f7
            r7.d(r2, r3, r10, r0)     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L1f7
        L1e7:
            boolean r0 = r5.moveToNext()     // Catch: java.lang.Throwable -> L19a android.database.sqlite.SQLiteException -> L1f7
            if (r0 != 0) goto L1f2
            r5.close()
            r10 = r6
            goto L21c
        L1f2:
            r2 = r16
            r3 = r17
            goto L1a9
        L1f7:
            r0 = move-exception
            goto L205
        L1f9:
            r0 = move-exception
            goto L1a1
        L1fb:
            r0 = move-exception
            r3 = 0
            goto Labb
        L1ff:
            r0 = move-exception
            r16 = r2
            r17 = r3
            r5 = 0
        L205:
            Re.m0 r2 = r17.j()     // Catch: java.lang.Throwable -> L19a
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L19a
            java.lang.String r3 = "Database error querying filter results. appId"
            Re.n0 r4 = Re.C1947m0.m(r4)     // Catch: java.lang.Throwable -> L19a
            r2.c(r3, r4, r0)     // Catch: java.lang.Throwable -> L19a
            java.util.Map r0 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L19a
            if (r5 == 0) goto L21b
            r5.close()
        L21b:
            r10 = r0
        L21c:
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto L5b4
            java.util.HashSet r2 = new java.util.HashSet
            java.util.Set r0 = r10.keySet()
            r2.<init>(r0)
            if (r16 == 0) goto L40d
            java.lang.String r3 = r1.f18108d
            Re.o r4 = r1.i()
            java.lang.String r5 = r1.f18108d
            r4.m()
            r4.g()
            p283ne.C5538m.e(r5)
            F.a r0 = new F.a
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r6 = r4.p()
            java.lang.String r7 = "select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;"
            r16 = r2
            java.lang.String[] r2 = new java.lang.String[]{r5, r5}     // Catch: java.lang.Throwable -> L298 android.database.sqlite.SQLiteException -> L29c
            android.database.Cursor r2 = r6.rawQuery(r7, r2)     // Catch: java.lang.Throwable -> L298 android.database.sqlite.SQLiteException -> L29c
            boolean r6 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L25f android.database.sqlite.SQLiteException -> L263
            if (r6 != 0) goto L265
            java.util.Map r0 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L25f android.database.sqlite.SQLiteException -> L263
            r2.close()
            goto L2b9
        L25f:
            r0 = move-exception
            r3 = r2
            goto L407
        L263:
            r0 = move-exception
            goto L2a3
        L265:
            r7 = 0
            int r6 = r2.getInt(r7)     // Catch: java.lang.Throwable -> L25f android.database.sqlite.SQLiteException -> L263
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L25f android.database.sqlite.SQLiteException -> L263
            java.lang.Object r7 = r0.get(r7)     // Catch: java.lang.Throwable -> L25f android.database.sqlite.SQLiteException -> L263
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> L25f android.database.sqlite.SQLiteException -> L263
            if (r7 != 0) goto L282
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L25f android.database.sqlite.SQLiteException -> L263
            r7.<init>()     // Catch: java.lang.Throwable -> L25f android.database.sqlite.SQLiteException -> L263
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L25f android.database.sqlite.SQLiteException -> L263
            r0.put(r6, r7)     // Catch: java.lang.Throwable -> L25f android.database.sqlite.SQLiteException -> L263
        L282:
            r6 = 1
            int r17 = r2.getInt(r6)     // Catch: java.lang.Throwable -> L25f android.database.sqlite.SQLiteException -> L263
            java.lang.Integer r6 = java.lang.Integer.valueOf(r17)     // Catch: java.lang.Throwable -> L25f android.database.sqlite.SQLiteException -> L263
            r7.add(r6)     // Catch: java.lang.Throwable -> L25f android.database.sqlite.SQLiteException -> L263
            boolean r6 = r2.moveToNext()     // Catch: java.lang.Throwable -> L25f android.database.sqlite.SQLiteException -> L263
            if (r6 != 0) goto L265
            r2.close()
            goto L2b9
        L298:
            r0 = move-exception
            r3 = 0
            goto L407
        L29c:
            r0 = move-exception
        L29d:
            r2 = 0
            goto L2a3
        L29f:
            r0 = move-exception
            r16 = r2
            goto L29d
        L2a3:
            Re.m0 r4 = r4.j()     // Catch: java.lang.Throwable -> L25f
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> L25f
            java.lang.String r6 = "Database error querying scoped filters. appId"
            Re.n0 r5 = Re.C1947m0.m(r5)     // Catch: java.lang.Throwable -> L25f
            r4.c(r6, r5, r0)     // Catch: java.lang.Throwable -> L25f
            java.util.Map r0 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L25f
            if (r2 == 0) goto L2b9
            r2.close()
        L2b9:
            p283ne.C5538m.e(r3)
            F.a r2 = new F.a
            r2.<init>()
            boolean r3 = r10.isEmpty()
            if (r3 != 0) goto L403
            java.util.Set r3 = r10.keySet()
            java.util.Iterator r3 = r3.iterator()
        L2cf:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L403
            java.lang.Object r4 = r3.next()
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            java.lang.Object r5 = r10.get(r4)
            com.google.android.gms.internal.measurement.Q1 r5 = (com.google.android.gms.internal.measurement.Q1) r5
            java.lang.Object r6 = r0.get(r4)
            java.util.List r6 = (java.util.List) r6
            if (r6 == 0) goto L2f2
            boolean r7 = r6.isEmpty()
            if (r7 == 0) goto L2fa
        L2f2:
            r18 = r0
            r19 = r3
            r21 = r12
            goto L3ff
        L2fa:
            Re.j4 r7 = r1.h()
            java.util.List r17 = r5.J()
            r18 = r0
            r0 = r17
            com.google.android.gms.internal.measurement.z3 r0 = (com.google.android.gms.internal.measurement.InterfaceC4737z3) r0
            java.util.List r0 = r7.D(r0, r6)
            boolean r7 = r0.isEmpty()
            if (r7 != 0) goto L3fb
            com.google.android.gms.internal.measurement.t3$b r7 = r5.p()
            com.google.android.gms.internal.measurement.Q1$a r7 = (com.google.android.gms.internal.measurement.Q1.a) r7
            r7.k()
            r17 = r0
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r7.f53885b
            com.google.android.gms.internal.measurement.Q1 r0 = (com.google.android.gms.internal.measurement.Q1) r0
            com.google.android.gms.internal.measurement.Q1.x(r0)
            r0 = r17
            java.util.List r0 = (java.util.List) r0
            r7.k()
            r17 = r0
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r7.f53885b
            com.google.android.gms.internal.measurement.Q1 r0 = (com.google.android.gms.internal.measurement.Q1) r0
            r19 = r3
            r3 = r17
            java.util.List r3 = (java.util.List) r3
            com.google.android.gms.internal.measurement.Q1.y(r0, r3)
            Re.j4 r0 = r1.h()
            java.util.List r3 = r5.L()
            com.google.android.gms.internal.measurement.z3 r3 = (com.google.android.gms.internal.measurement.InterfaceC4737z3) r3
            java.util.List r0 = r0.D(r3, r6)
            r7.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r7.f53885b
            com.google.android.gms.internal.measurement.Q1 r3 = (com.google.android.gms.internal.measurement.Q1) r3
            com.google.android.gms.internal.measurement.Q1.D(r3)
            java.util.List r0 = (java.util.List) r0
            r7.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r7.f53885b
            com.google.android.gms.internal.measurement.Q1 r3 = (com.google.android.gms.internal.measurement.Q1) r3
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.measurement.Q1.E(r3, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.android.gms.internal.measurement.C3 r3 = r5.I()
            java.util.Iterator r3 = r3.iterator()
        L36d:
            boolean r17 = r3.hasNext()
            if (r17 == 0) goto L395
            java.lang.Object r17 = r3.next()
            r20 = r3
            r3 = r17
            com.google.android.gms.internal.measurement.I1 r3 = (com.google.android.gms.internal.measurement.I1) r3
            int r17 = r3.t()
            r21 = r12
            java.lang.Integer r12 = java.lang.Integer.valueOf(r17)
            boolean r12 = r6.contains(r12)
            if (r12 != 0) goto L390
            r0.add(r3)
        L390:
            r3 = r20
            r12 = r21
            goto L36d
        L395:
            r21 = r12
            r7.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r7.f53885b
            com.google.android.gms.internal.measurement.Q1 r3 = (com.google.android.gms.internal.measurement.Q1) r3
            com.google.android.gms.internal.measurement.Q1.u(r3)
            r7.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r7.f53885b
            com.google.android.gms.internal.measurement.Q1 r3 = (com.google.android.gms.internal.measurement.Q1) r3
            com.google.android.gms.internal.measurement.Q1.v(r3, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.android.gms.internal.measurement.C3 r3 = r5.K()
            java.util.Iterator r3 = r3.iterator()
        L3b8:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L3d6
            java.lang.Object r5 = r3.next()
            com.google.android.gms.internal.measurement.R1 r5 = (com.google.android.gms.internal.measurement.R1) r5
            int r12 = r5.x()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            boolean r12 = r6.contains(r12)
            if (r12 != 0) goto L3b8
            r0.add(r5)
            goto L3b8
        L3d6:
            r7.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r7.f53885b
            com.google.android.gms.internal.measurement.Q1 r3 = (com.google.android.gms.internal.measurement.Q1) r3
            com.google.android.gms.internal.measurement.Q1.A(r3)
            r7.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r7.f53885b
            com.google.android.gms.internal.measurement.Q1 r3 = (com.google.android.gms.internal.measurement.Q1) r3
            com.google.android.gms.internal.measurement.Q1.B(r3, r0)
            com.google.android.gms.internal.measurement.t3 r0 = r7.i()
            com.google.android.gms.internal.measurement.Q1 r0 = (com.google.android.gms.internal.measurement.Q1) r0
            r2.put(r4, r0)
        L3f3:
            r0 = r18
            r3 = r19
            r12 = r21
            goto L2cf
        L3fb:
            r0 = r18
            goto L2cf
        L3ff:
            r2.put(r4, r5)
            goto L3f3
        L403:
            r21 = r12
            r12 = r2
            goto L412
        L407:
            if (r3 == 0) goto L40c
            r3.close()
        L40c:
            throw r0
        L40d:
            r16 = r2
            r21 = r12
            r12 = r10
        L412:
            java.util.Iterator r16 = r16.iterator()
        L416:
            boolean r0 = r16.hasNext()
            if (r0 == 0) goto L5b4
            java.lang.Object r0 = r16.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r0.getClass()
            java.lang.Object r2 = r12.get(r0)
            com.google.android.gms.internal.measurement.Q1 r2 = (com.google.android.gms.internal.measurement.Q1) r2
            java.util.BitSet r4 = new java.util.BitSet
            r4.<init>()
            java.util.BitSet r5 = new java.util.BitSet
            r5.<init>()
            F.a r6 = new F.a
            r6.<init>()
            if (r2 == 0) goto L480
            int r3 = r2.t()
            if (r3 != 0) goto L443
            goto L480
        L443:
            com.google.android.gms.internal.measurement.C3 r3 = r2.I()
            java.util.Iterator r3 = r3.iterator()
        L44b:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto L480
            java.lang.Object r7 = r3.next()
            com.google.android.gms.internal.measurement.I1 r7 = (com.google.android.gms.internal.measurement.I1) r7
            boolean r17 = r7.A()
            if (r17 == 0) goto L47b
            int r17 = r7.t()
            r18 = r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r17)
            boolean r17 = r7.z()
            if (r17 == 0) goto L476
            long r19 = r7.w()
            java.lang.Long r7 = java.lang.Long.valueOf(r19)
            goto L477
        L476:
            r7 = 0
        L477:
            r6.put(r2, r7)
            goto L47d
        L47b:
            r18 = r2
        L47d:
            r2 = r18
            goto L44b
        L480:
            r18 = r2
            F.a r7 = new F.a
            r7.<init>()
            if (r18 == 0) goto L4d9
            int r2 = r18.z()
            if (r2 != 0) goto L490
            goto L4d9
        L490:
            com.google.android.gms.internal.measurement.C3 r2 = r18.K()
            java.util.Iterator r2 = r2.iterator()
        L498:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L4d9
            java.lang.Object r3 = r2.next()
            com.google.android.gms.internal.measurement.R1 r3 = (com.google.android.gms.internal.measurement.R1) r3
            boolean r17 = r3.B()
            if (r17 == 0) goto L4d0
            int r17 = r3.t()
            if (r17 <= 0) goto L4d0
            int r17 = r3.x()
            r19 = r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r17)
            int r17 = r3.t()
            r22 = r12
            r20 = 1
            int r12 = r17 + (-1)
            long r23 = r3.u(r12)
            java.lang.Long r3 = java.lang.Long.valueOf(r23)
            r7.put(r2, r3)
            goto L4d4
        L4d0:
            r19 = r2
            r22 = r12
        L4d4:
            r2 = r19
            r12 = r22
            goto L498
        L4d9:
            r22 = r12
            if (r18 == 0) goto L524
            r2 = 0
        L4de:
            int r3 = r18.C()
            int r3 = r3 << 6
            if (r2 >= r3) goto L524
            java.util.List r3 = r18.L()
            com.google.android.gms.internal.measurement.z3 r3 = (com.google.android.gms.internal.measurement.InterfaceC4737z3) r3
            boolean r3 = Re.j4.Q(r3, r2)
            if (r3 == 0) goto L516
            Re.m0 r3 = r1.j()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r2)
            Re.o0 r3 = r3.f17987H
            r17 = r13
            java.lang.String r13 = "Filter already evaluated. audience ID, filter ID"
            r3.c(r13, r0, r12)
            r5.set(r2)
            java.util.List r3 = r18.J()
            com.google.android.gms.internal.measurement.z3 r3 = (com.google.android.gms.internal.measurement.InterfaceC4737z3) r3
            boolean r3 = Re.j4.Q(r3, r2)
            if (r3 == 0) goto L518
            r4.set(r2)
            goto L51f
        L516:
            r17 = r13
        L518:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r6.remove(r3)
        L51f:
            int r2 = r2 + 1
            r13 = r17
            goto L4de
        L524:
            r17 = r13
            java.lang.Object r2 = r10.get(r0)
            r3 = r2
            com.google.android.gms.internal.measurement.Q1 r3 = (com.google.android.gms.internal.measurement.Q1) r3
            if (r17 == 0) goto L59d
            if (r21 == 0) goto L59d
            java.lang.Object r2 = r9.get(r0)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L59d
            java.lang.Long r12 = r1.f18112h
            if (r12 == 0) goto L59d
            java.lang.Long r12 = r1.f18111g
            if (r12 != 0) goto L542
            goto L59d
        L542:
            java.util.Iterator r2 = r2.iterator()
        L546:
            boolean r12 = r2.hasNext()
            if (r12 == 0) goto L59d
            java.lang.Object r12 = r2.next()
            com.google.android.gms.internal.measurement.j1 r12 = (com.google.android.gms.internal.measurement.C4624j1) r12
            int r13 = r12.x()
            r18 = r0
            java.lang.Long r0 = r1.f18112h
            long r19 = r0.longValue()
            r23 = 1000(0x3e8, double:4.94E-321)
            long r19 = r19 / r23
            boolean r0 = r12.E()
            if (r0 == 0) goto L570
            java.lang.Long r0 = r1.f18111g
            long r19 = r0.longValue()
            long r19 = r19 / r23
        L570:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
            boolean r0 = r6.containsKey(r0)
            if (r0 == 0) goto L585
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
            java.lang.Long r12 = java.lang.Long.valueOf(r19)
            r6.put(r0, r12)
        L585:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
            boolean r0 = r7.containsKey(r0)
            if (r0 == 0) goto L59a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
            java.lang.Long r12 = java.lang.Long.valueOf(r19)
            r7.put(r0, r12)
        L59a:
            r0 = r18
            goto L546
        L59d:
            r18 = r0
            Re.u4 r0 = new Re.u4
            java.lang.String r2 = r1.f18108d
            r13 = r18
            r12 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            F.a r2 = r1.f18110f
            r2.put(r13, r0)
            r13 = r17
            r12 = r22
            goto L416
        L5b4:
            r12 = 0
            boolean r0 = r41.isEmpty()
            java.lang.String r2 = "Skipping failed audience ID"
            if (r0 != 0) goto L739
            Re.b r0 = new Re.b
            r0.<init>(r1)
            F.a r3 = new F.a
            r3.<init>()
            java.util.Iterator r4 = r41.iterator()
        L5cb:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L739
            java.lang.Object r5 = r4.next()
            com.google.android.gms.internal.measurement.J1 r5 = (com.google.android.gms.internal.measurement.J1) r5
            java.lang.String r6 = r1.f18108d
            com.google.android.gms.internal.measurement.J1 r19 = r0.a(r5, r6)
            if (r19 == 0) goto L5cb
            Re.o r6 = r1.i()
            java.lang.String r7 = r1.f18108d
            java.lang.String r9 = r19.I()
            java.lang.String r10 = r5.I()
            Re.C r10 = r6.g0(r14, r7, r10)
            if (r10 != 0) goto L630
            Re.m0 r10 = r6.j()
            Re.n0 r13 = Re.C1947m0.m(r7)
            Re.R0 r6 = r6.f18141a
            Re.f0 r6 = r6.f17603y
            java.lang.String r6 = r6.c(r9)
            Re.o0 r9 = r10.f17994j
            java.lang.String r10 = "Event aggregate wasn't created during raw event logging. appId, event"
            r9.c(r10, r13, r6)
            Re.C r20 = new Re.C
            java.lang.String r22 = r5.I()
            long r29 = r5.F()
            r33 = 0
            r34 = 0
            r23 = 1
            r25 = 1
            r27 = 1
            r31 = 0
            r35 = 0
            r36 = 0
            r21 = r7
            r20.<init>(r21, r22, r23, r25, r27, r29, r31, r33, r34, r35, r36)
            r38 = r0
            r41 = r4
            r0 = r20
            goto L669
        L630:
            Re.C r21 = new Re.C
            long r5 = r10.f17197c
            r16 = 1
            long r24 = r5 + r16
            long r5 = r10.f17198d
            long r26 = r5 + r16
            long r5 = r10.f17199e
            long r28 = r5 + r16
            java.lang.Long r5 = r10.f17202h
            java.lang.Long r6 = r10.f17203i
            java.lang.String r7 = r10.f17195a
            java.lang.String r9 = r10.f17196b
            long r12 = r10.f17200f
            r41 = r4
            r34 = r5
            long r4 = r10.f17201g
            r38 = r0
            java.lang.Long r0 = r10.f17204j
            java.lang.Boolean r10 = r10.f17205k
            r36 = r0
            r32 = r4
            r35 = r6
            r22 = r7
            r23 = r9
            r37 = r10
            r30 = r12
            r21.<init>(r22, r23, r24, r26, r28, r30, r32, r34, r35, r36, r37)
            r0 = r21
        L669:
            Re.o r4 = r1.i()
            r4.I(r14, r0)
            if (r45 != 0) goto L732
            java.lang.String r4 = r19.I()
            java.lang.Object r5 = r3.get(r4)
            java.util.Map r5 = (java.util.Map) r5
            if (r5 != 0) goto L68b
            Re.o r5 = r1.i()
            java.lang.String r6 = r1.f18108d
            java.util.Map r5 = r5.k0(r6, r4)
            r3.put(r4, r5)
        L68b:
            java.util.Set r4 = r5.keySet()
            java.util.Iterator r4 = r4.iterator()
        L693:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L732
            java.lang.Object r6 = r4.next()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r7 = r6.intValue()
            java.util.HashSet r9 = r1.f18109e
            boolean r9 = r9.contains(r6)
            if (r9 == 0) goto L6b5
            Re.m0 r7 = r1.j()
            Re.o0 r7 = r7.f17987H
            r7.a(r6, r2)
            goto L693
        L6b5:
            java.lang.Object r9 = r5.get(r6)
            java.util.List r9 = (java.util.List) r9
            java.util.Iterator r9 = r9.iterator()
            r10 = 1
        L6c0:
            boolean r12 = r9.hasNext()
            if (r12 == 0) goto L71d
            java.lang.Object r10 = r9.next()
            com.google.android.gms.internal.measurement.j1 r10 = (com.google.android.gms.internal.measurement.C4624j1) r10
            Re.w4 r12 = new Re.w4
            java.lang.String r13 = r1.f18108d
            r12.<init>(r1, r13, r7, r10)
            java.lang.Long r13 = r1.f18111g
            r24 = r3
            java.lang.Long r3 = r1.f18112h
            int r10 = r10.x()
            r18 = r3
            F.a r3 = r1.f18110f
            java.lang.Object r3 = r3.get(r6)
            Re.u4 r3 = (Re.u4) r3
            if (r3 != 0) goto L6ee
            r23 = 0
        L6eb:
            r25 = r4
            goto L6f7
        L6ee:
            java.util.BitSet r3 = r3.f18147d
            boolean r3 = r3.get(r10)
            r23 = r3
            goto L6eb
        L6f7:
            long r3 = r0.f17197c
            r22 = r0
            r20 = r3
            r16 = r12
            r17 = r13
            boolean r10 = r16.h(r17, r18, r19, r20, r22, r23)
            r0 = r16
            if (r10 == 0) goto L717
            Re.u4 r3 = r1.p(r6)
            r3.a(r0)
            r0 = r22
            r3 = r24
            r4 = r25
            goto L6c0
        L717:
            java.util.HashSet r0 = r1.f18109e
            r0.add(r6)
            goto L723
        L71d:
            r22 = r0
            r24 = r3
            r25 = r4
        L723:
            if (r10 != 0) goto L72a
            java.util.HashSet r0 = r1.f18109e
            r0.add(r6)
        L72a:
            r0 = r22
            r3 = r24
            r4 = r25
            goto L693
        L732:
            r4 = r41
            r0 = r38
            r12 = 0
            goto L5cb
        L739:
            if (r45 == 0) goto L741
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        L741:
            boolean r0 = r42.isEmpty()
            if (r0 != 0) goto L8f8
            F.a r0 = new F.a
            r0.<init>()
            java.util.Iterator r3 = r42.iterator()
        L750:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L8f8
            java.lang.Object r4 = r3.next()
            com.google.android.gms.internal.measurement.T1 r4 = (com.google.android.gms.internal.measurement.T1) r4
            java.lang.String r5 = r4.H()
            java.lang.Object r6 = r0.get(r5)
            java.util.Map r6 = (java.util.Map) r6
            if (r6 != 0) goto L775
            Re.o r6 = r1.i()
            java.lang.String r7 = r1.f18108d
            java.util.Map r6 = r6.m0(r7, r5)
            r0.put(r5, r6)
        L775:
            java.util.Set r5 = r6.keySet()
            java.util.Iterator r5 = r5.iterator()
        L77d:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L750
            java.lang.Object r7 = r5.next()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r9 = r7.intValue()
            java.util.HashSet r10 = r1.f18109e
            boolean r10 = r10.contains(r7)
            if (r10 == 0) goto L79f
            Re.m0 r4 = r1.j()
            Re.o0 r4 = r4.f17987H
            r4.a(r7, r2)
            goto L750
        L79f:
            java.lang.Object r10 = r6.get(r7)
            java.util.List r10 = (java.util.List) r10
            java.util.Iterator r10 = r10.iterator()
            r12 = 1
        L7aa:
            boolean r13 = r10.hasNext()
            if (r13 == 0) goto L8dd
            java.lang.Object r12 = r10.next()
            com.google.android.gms.internal.measurement.m1 r12 = (com.google.android.gms.internal.measurement.C4645m1) r12
            Re.m0 r13 = r1.j()
            r14 = 2
            boolean r13 = r13.q(r14)
            if (r13 == 0) goto L85f
            Re.m0 r13 = r1.j()
            boolean r14 = r12.C()
            if (r14 == 0) goto L7d6
            int r14 = r12.t()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
        L7d3:
            r41 = r0
            goto L7d8
        L7d6:
            r14 = 0
            goto L7d3
        L7d8:
            Re.f0 r0 = r11.f17603y
            r16 = r2
            java.lang.String r2 = r12.y()
            java.lang.String r0 = r0.g(r2)
            Re.o0 r2 = r13.f17987H
            java.lang.String r13 = "Evaluating filter. audience, filter, property"
            r2.d(r13, r7, r14, r0)
            Re.m0 r0 = r1.j()
            Re.j4 r2 = r1.h()
            java.lang.String r13 = "\nproperty_filter {\n"
            java.lang.StringBuilder r13 = G3.f.c(r13)
            boolean r14 = r12.C()
            if (r14 == 0) goto L812
            int r14 = r12.t()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            r42 = r3
            java.lang.String r3 = "filter_id"
            r45 = r5
            r5 = 0
            Re.j4.E(r5, r14, r3, r13)
            goto L817
        L812:
            r42 = r3
            r45 = r5
            r5 = 0
        L817:
            Re.R0 r3 = r2.f18141a
            Re.f0 r3 = r3.f17603y
            java.lang.String r14 = r12.y()
            java.lang.String r3 = r3.g(r14)
            java.lang.String r14 = "property_name"
            Re.j4.E(r5, r3, r14, r13)
            boolean r3 = r12.z()
            boolean r14 = r12.A()
            boolean r5 = r12.B()
            java.lang.String r3 = Re.j4.A(r3, r14, r5)
            boolean r5 = r3.isEmpty()
            if (r5 != 0) goto L845
            java.lang.String r5 = "filter_type"
            r14 = 0
            Re.j4.E(r14, r3, r5, r13)
            goto L846
        L845:
            r14 = 0
        L846:
            com.google.android.gms.internal.measurement.k1 r3 = r12.v()
            r5 = 1
            r2.L(r13, r5, r3)
            java.lang.String r2 = "}\n"
            r13.append(r2)
            java.lang.String r2 = r13.toString()
            Re.o0 r0 = r0.f17987H
            java.lang.String r3 = "Filter definition"
            r0.a(r2, r3)
            goto L869
        L85f:
            r41 = r0
            r16 = r2
            r42 = r3
            r45 = r5
            r5 = 1
            r14 = 0
        L869:
            boolean r0 = r12.C()
            if (r0 == 0) goto L8b6
            int r0 = r12.t()
            r2 = 256(0x100, float:3.59E-43)
            if (r0 <= r2) goto L878
            goto L8b6
        L878:
            Re.c r0 = new Re.c
            java.lang.String r2 = r1.f18108d
            r0.<init>(r1, r2, r9, r12)
            java.lang.Long r2 = r1.f18111g
            java.lang.Long r3 = r1.f18112h
            int r12 = r12.t()
            F.a r13 = r1.f18110f
            java.lang.Object r13 = r13.get(r7)
            Re.u4 r13 = (Re.u4) r13
            if (r13 != 0) goto L893
            r12 = r14
            goto L899
        L893:
            java.util.BitSet r13 = r13.f18147d
            boolean r12 = r13.get(r12)
        L899:
            boolean r12 = r0.h(r2, r3, r4, r12)
            if (r12 == 0) goto L8b0
            Re.u4 r2 = r1.p(r7)
            r2.a(r0)
            r0 = r41
            r3 = r42
            r5 = r45
            r2 = r16
            goto L7aa
        L8b0:
            java.util.HashSet r0 = r1.f18109e
            r0.add(r7)
            goto L8e7
        L8b6:
            Re.m0 r0 = r1.j()
            java.lang.String r2 = r1.f18108d
            Re.n0 r2 = Re.C1947m0.m(r2)
            boolean r3 = r12.C()
            if (r3 == 0) goto L8cf
            int r3 = r12.t()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L8d0
        L8cf:
            r3 = 0
        L8d0:
            java.lang.String r3 = java.lang.String.valueOf(r3)
            Re.o0 r0 = r0.f17994j
            java.lang.String r9 = "Invalid property filter ID. appId, id"
            r0.c(r9, r2, r3)
            r12 = r14
            goto L8e7
        L8dd:
            r41 = r0
            r16 = r2
            r42 = r3
            r45 = r5
            r5 = 1
            r14 = 0
        L8e7:
            if (r12 != 0) goto L8ee
            java.util.HashSet r0 = r1.f18109e
            r0.add(r7)
        L8ee:
            r0 = r41
            r3 = r42
            r5 = r45
            r2 = r16
            goto L77d
        L8f8:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            F.a r0 = r1.f18110f
            java.util.Set r0 = r0.keySet()
            java.util.HashSet r3 = r1.f18109e
            F.a$c r0 = (F.C1093a.c) r0
            r0.removeAll(r3)
            java.util.Iterator r3 = r0.iterator()
        L90e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Laba
            java.lang.Object r0 = r3.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r4 = r0.intValue()
            F.a r5 = r1.f18110f
            java.lang.Object r5 = r5.get(r0)
            Re.u4 r5 = (Re.u4) r5
            p283ne.C5538m.h(r5)
            com.google.android.gms.internal.measurement.H1$a r6 = com.google.android.gms.internal.measurement.H1.x()
            r6.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r6.f53885b
            com.google.android.gms.internal.measurement.H1 r7 = (com.google.android.gms.internal.measurement.H1) r7
            com.google.android.gms.internal.measurement.H1.u(r7, r4)
            r6.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r6.f53885b
            com.google.android.gms.internal.measurement.H1 r4 = (com.google.android.gms.internal.measurement.H1) r4
            boolean r7 = r5.f18145b
            com.google.android.gms.internal.measurement.H1.w(r4, r7)
            com.google.android.gms.internal.measurement.Q1 r4 = r5.f18146c
            if (r4 == 0) goto L951
            r6.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r6.f53885b
            com.google.android.gms.internal.measurement.H1 r7 = (com.google.android.gms.internal.measurement.H1) r7
            com.google.android.gms.internal.measurement.H1.y(r7, r4)
        L951:
            com.google.android.gms.internal.measurement.Q1$a r4 = com.google.android.gms.internal.measurement.Q1.F()
            java.util.BitSet r7 = r5.f18147d
            java.util.ArrayList r7 = Re.j4.B(r7)
            r4.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r9 = r4.f53885b
            com.google.android.gms.internal.measurement.Q1 r9 = (com.google.android.gms.internal.measurement.Q1) r9
            com.google.android.gms.internal.measurement.Q1.y(r9, r7)
            java.util.BitSet r7 = r5.f18148e
            java.util.ArrayList r7 = Re.j4.B(r7)
            r4.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r9 = r4.f53885b
            com.google.android.gms.internal.measurement.Q1 r9 = (com.google.android.gms.internal.measurement.Q1) r9
            com.google.android.gms.internal.measurement.Q1.E(r9, r7)
            F.a r7 = r5.f18149f
            if (r7 != 0) goto L97b
            r9 = 0
            goto L9ca
        L97b:
            java.util.ArrayList r9 = new java.util.ArrayList
            int r10 = r7.f3590c
            r9.<init>(r10)
            java.util.Set r10 = r7.keySet()
            F.a$c r10 = (F.C1093a.c) r10
            java.util.Iterator r10 = r10.iterator()
        L98c:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L9ca
            java.lang.Object r11 = r10.next()
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r12 = r11.intValue()
            java.lang.Object r11 = r7.get(r11)
            java.lang.Long r11 = (java.lang.Long) r11
            if (r11 == 0) goto L98c
            com.google.android.gms.internal.measurement.I1$a r13 = com.google.android.gms.internal.measurement.I1.x()
            r13.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r14 = r13.f53885b
            com.google.android.gms.internal.measurement.I1 r14 = (com.google.android.gms.internal.measurement.I1) r14
            com.google.android.gms.internal.measurement.I1.u(r14, r12)
            long r11 = r11.longValue()
            r13.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r14 = r13.f53885b
            com.google.android.gms.internal.measurement.I1 r14 = (com.google.android.gms.internal.measurement.I1) r14
            com.google.android.gms.internal.measurement.I1.v(r14, r11)
            com.google.android.gms.internal.measurement.t3 r11 = r13.i()
            com.google.android.gms.internal.measurement.I1 r11 = (com.google.android.gms.internal.measurement.I1) r11
            r9.add(r11)
            goto L98c
        L9ca:
            if (r9 == 0) goto L9d6
            r4.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r4.f53885b
            com.google.android.gms.internal.measurement.Q1 r7 = (com.google.android.gms.internal.measurement.Q1) r7
            com.google.android.gms.internal.measurement.Q1.v(r7, r9)
        L9d6:
            F.a r5 = r5.f18150g
            if (r5 != 0) goto L9dd
            java.util.List r5 = java.util.Collections.EMPTY_LIST
            goto La31
        L9dd:
            java.util.ArrayList r7 = new java.util.ArrayList
            int r9 = r5.f3590c
            r7.<init>(r9)
            java.util.Set r9 = r5.keySet()
            F.a$c r9 = (F.C1093a.c) r9
            java.util.Iterator r9 = r9.iterator()
        L9ee:
            r10 = r9
            F.e r10 = (F.AbstractC1097e) r10
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto La30
            java.lang.Object r10 = r10.next()
            java.lang.Integer r10 = (java.lang.Integer) r10
            com.google.android.gms.internal.measurement.R1$a r11 = com.google.android.gms.internal.measurement.R1.y()
            int r12 = r10.intValue()
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r13 = r11.f53885b
            com.google.android.gms.internal.measurement.R1 r13 = (com.google.android.gms.internal.measurement.R1) r13
            com.google.android.gms.internal.measurement.R1.v(r13, r12)
            java.lang.Object r10 = r5.get(r10)
            java.util.List r10 = (java.util.List) r10
            if (r10 == 0) goto La26
            java.util.Collections.sort(r10)
            r11.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r12 = r11.f53885b
            com.google.android.gms.internal.measurement.R1 r12 = (com.google.android.gms.internal.measurement.R1) r12
            java.util.List r10 = (java.util.List) r10
            com.google.android.gms.internal.measurement.R1.w(r12, r10)
        La26:
            com.google.android.gms.internal.measurement.t3 r10 = r11.i()
            com.google.android.gms.internal.measurement.R1 r10 = (com.google.android.gms.internal.measurement.R1) r10
            r7.add(r10)
            goto L9ee
        La30:
            r5 = r7
        La31:
            java.util.List r5 = (java.util.List) r5
            r4.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r4.f53885b
            com.google.android.gms.internal.measurement.Q1 r7 = (com.google.android.gms.internal.measurement.Q1) r7
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.Q1.B(r7, r5)
            r6.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r6.f53885b
            com.google.android.gms.internal.measurement.H1 r5 = (com.google.android.gms.internal.measurement.H1) r5
            com.google.android.gms.internal.measurement.t3 r4 = r4.i()
            com.google.android.gms.internal.measurement.Q1 r4 = (com.google.android.gms.internal.measurement.Q1) r4
            com.google.android.gms.internal.measurement.H1.v(r5, r4)
            com.google.android.gms.internal.measurement.t3 r4 = r6.i()
            com.google.android.gms.internal.measurement.H1 r4 = (com.google.android.gms.internal.measurement.H1) r4
            r2.add(r4)
            Re.o r5 = r1.i()
            java.lang.String r6 = r1.f18108d
            com.google.android.gms.internal.measurement.Q1 r4 = r4.A()
            r5.m()
            r5.g()
            p283ne.C5538m.e(r6)
            p283ne.C5538m.h(r4)
            byte[] r4 = r4.j()
            android.content.ContentValues r7 = new android.content.ContentValues
            r7.<init>()
            java.lang.String r9 = "app_id"
            r7.put(r9, r6)
            r7.put(r15, r0)
            r7.put(r8, r4)
            android.database.sqlite.SQLiteDatabase r0 = r5.p()     // Catch: android.database.sqlite.SQLiteException -> Laa7
            java.lang.String r4 = "audience_filter_values"
            r9 = 5
            r12 = 0
            long r9 = r0.insertWithOnConflict(r4, r12, r7, r9)     // Catch: android.database.sqlite.SQLiteException -> Laa5
            r13 = -1
            int r0 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r0 != 0) goto L90e
            Re.m0 r0 = r5.j()     // Catch: android.database.sqlite.SQLiteException -> Laa5
            Re.o0 r0 = r0.f17991f     // Catch: android.database.sqlite.SQLiteException -> Laa5
            java.lang.String r4 = "Failed to insert filter results (got -1). appId"
            Re.n0 r7 = Re.C1947m0.m(r6)     // Catch: android.database.sqlite.SQLiteException -> Laa5
            r0.a(r7, r4)     // Catch: android.database.sqlite.SQLiteException -> Laa5
            goto L90e
        Laa5:
            r0 = move-exception
            goto Laa9
        Laa7:
            r0 = move-exception
            r12 = 0
        Laa9:
            Re.m0 r4 = r5.j()
            Re.n0 r5 = Re.C1947m0.m(r6)
            Re.o0 r4 = r4.f17991f
            java.lang.String r6 = "Error storing filter results. appId"
            r4.c(r6, r5, r0)
            goto L90e
        Laba:
            return r2
        Labb:
            if (r3 == 0) goto Lac0
            r3.close()
        Lac0:
            throw r0
    }
}
