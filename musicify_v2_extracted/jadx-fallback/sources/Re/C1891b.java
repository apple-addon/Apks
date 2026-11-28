package Re;

/* JADX INFO: renamed from: Re.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1891b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.J1 f17707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f17708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.s4 f17710d;

    public C1891b(Re.s4 r1) {
            r0 = this;
            r0.<init>()
            r0.f17710d = r1
            return
    }

    public final com.google.android.gms.internal.measurement.J1 a(com.google.android.gms.internal.measurement.J1 r19, java.lang.String r20) {
            r18 = this;
            r1 = r18
            r5 = r19
            r7 = r20
            java.lang.String r6 = r5.I()
            com.google.android.gms.internal.measurement.C3 r12 = r5.J()
            Re.s4 r2 = r1.f17710d
            r2.h()
            java.lang.String r3 = "_eid"
            java.io.Serializable r0 = Re.j4.R(r5, r3)
            r8 = r0
            java.lang.Long r8 = (java.lang.Long) r8
            r0 = 0
            r4 = 1
            if (r8 == 0) goto L22
            r9 = r4
            goto L23
        L22:
            r9 = r0
        L23:
            r10 = 0
            if (r9 == 0) goto L1b7
            java.lang.String r13 = "_ep"
            boolean r13 = r6.equals(r13)
            if (r13 == 0) goto L1b7
            p283ne.C5538m.h(r8)
            r2.h()
            java.lang.String r6 = "_en"
            java.io.Serializable r6 = Re.j4.R(r5, r6)
            r13 = r6
            java.lang.String r13 = (java.lang.String) r13
            boolean r6 = android.text.TextUtils.isEmpty(r13)
            r9 = 0
            if (r6 == 0) goto L51
            Re.m0 r0 = r2.j()
            java.lang.String r1 = "Extra parameter without an event name. eventId"
            Re.o0 r0 = r0.f17992g
            r0.a(r8, r1)
            return r9
        L51:
            com.google.android.gms.internal.measurement.J1 r6 = r1.f17707a
            if (r6 == 0) goto L67
            java.lang.Long r6 = r1.f17708b
            if (r6 == 0) goto L67
            long r14 = r8.longValue()
            java.lang.Long r6 = r1.f17708b
            long r16 = r6.longValue()
            int r6 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r6 == 0) goto L11e
        L67:
            Re.o r6 = r2.i()
            r6.g()
            r6.m()
            android.database.sqlite.SQLiteDatabase r14 = r6.p()     // Catch: java.lang.Throwable -> Le2 android.database.sqlite.SQLiteException -> Le7
            java.lang.String r15 = "select main_event, children_to_process from main_event_params where app_id=? and event_id=?"
            r16 = r9
            java.lang.String r9 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> Ld9 android.database.sqlite.SQLiteException -> Lde
            java.lang.String[] r9 = new java.lang.String[]{r7, r9}     // Catch: java.lang.Throwable -> Ld9 android.database.sqlite.SQLiteException -> Lde
            android.database.Cursor r9 = r14.rawQuery(r15, r9)     // Catch: java.lang.Throwable -> Ld9 android.database.sqlite.SQLiteException -> Lde
            boolean r14 = r9.moveToFirst()     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f
            if (r14 != 0) goto La1
            Re.m0 r0 = r6.j()     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f
            Re.o0 r0 = r0.f17987H     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f
            java.lang.String r4 = "Main event not found"
            r0.b(r4)     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f
            r9.close()
        L99:
            r0 = r16
            goto Lfb
        L9c:
            r0 = move-exception
            goto L1b1
        L9f:
            r0 = move-exception
            goto Lea
        La1:
            byte[] r0 = r9.getBlob(r0)     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f
            long r14 = r9.getLong(r4)     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f
            java.lang.Long r4 = java.lang.Long.valueOf(r14)     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f
            com.google.android.gms.internal.measurement.J1$a r14 = com.google.android.gms.internal.measurement.J1.G()     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f java.io.IOException -> Lc5
            com.google.android.gms.internal.measurement.t3$b r0 = Re.j4.y(r14, r0)     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f java.io.IOException -> Lc5
            com.google.android.gms.internal.measurement.J1$a r0 = (com.google.android.gms.internal.measurement.J1.a) r0     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f java.io.IOException -> Lc5
            com.google.android.gms.internal.measurement.t3 r0 = r0.i()     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f java.io.IOException -> Lc5
            com.google.android.gms.internal.measurement.J1 r0 = (com.google.android.gms.internal.measurement.J1) r0     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f java.io.IOException -> Lc5
            android.util.Pair r0 = android.util.Pair.create(r0, r4)     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f
            r9.close()
            goto Lfb
        Lc5:
            r0 = move-exception
            Re.m0 r4 = r6.j()     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f
            java.lang.String r14 = "Failed to merge main event. appId, eventId"
            Re.n0 r15 = Re.C1947m0.m(r7)     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f
            r4.d(r14, r15, r8, r0)     // Catch: java.lang.Throwable -> L9c android.database.sqlite.SQLiteException -> L9f
            r9.close()
            goto L99
        Ld9:
            r0 = move-exception
            r9 = r16
            goto L1b1
        Lde:
            r0 = move-exception
            r9 = r16
            goto Lea
        Le2:
            r0 = move-exception
            r16 = r9
            goto L1b1
        Le7:
            r0 = move-exception
            r16 = r9
        Lea:
            Re.m0 r4 = r6.j()     // Catch: java.lang.Throwable -> L9c
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> L9c
            java.lang.String r6 = "Error selecting main event"
            r4.a(r0, r6)     // Catch: java.lang.Throwable -> L9c
            if (r9 == 0) goto L99
            r9.close()
            goto L99
        Lfb:
            if (r0 == 0) goto L1a5
            java.lang.Object r4 = r0.first
            if (r4 != 0) goto L103
            goto L1a5
        L103:
            com.google.android.gms.internal.measurement.J1 r4 = (com.google.android.gms.internal.measurement.J1) r4
            r1.f17707a = r4
            java.lang.Object r0 = r0.second
            java.lang.Long r0 = (java.lang.Long) r0
            long r14 = r0.longValue()
            r1.f17709c = r14
            r2.h()
            com.google.android.gms.internal.measurement.J1 r0 = r1.f17707a
            java.io.Serializable r0 = Re.j4.R(r0, r3)
            java.lang.Long r0 = (java.lang.Long) r0
            r1.f17708b = r0
        L11e:
            long r3 = r1.f17709c
            r14 = 1
            long r3 = r3 - r14
            r1.f17709c = r3
            int r0 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r0 > 0) goto L156
            Re.o r3 = r2.i()
            r3.g()
            Re.m0 r0 = r3.j()
            java.lang.String r4 = "Clearing complex main event info. appId"
            Re.o0 r0 = r0.f17987H
            r0.a(r7, r4)
            android.database.sqlite.SQLiteDatabase r0 = r3.p()     // Catch: android.database.sqlite.SQLiteException -> L149
            java.lang.String r4 = "delete from main_event_params where app_id=?"
            java.lang.String[] r6 = new java.lang.String[]{r7}     // Catch: android.database.sqlite.SQLiteException -> L149
            r0.execSQL(r4, r6)     // Catch: android.database.sqlite.SQLiteException -> L149
            goto L161
        L149:
            r0 = move-exception
            Re.m0 r3 = r3.j()
            java.lang.String r4 = "Error clearing complex main event"
            Re.o0 r3 = r3.f17991f
            r3.a(r0, r4)
            goto L161
        L156:
            Re.o r6 = r2.i()
            long r9 = r1.f17709c
            com.google.android.gms.internal.measurement.J1 r11 = r1.f17707a
            r6.L(r7, r8, r9, r11)
        L161:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.android.gms.internal.measurement.J1 r1 = r1.f17707a
            com.google.android.gms.internal.measurement.C3 r1 = r1.J()
            java.util.Iterator r1 = r1.iterator()
        L170:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L18d
            java.lang.Object r3 = r1.next()
            com.google.android.gms.internal.measurement.L1 r3 = (com.google.android.gms.internal.measurement.L1) r3
            r2.h()
            java.lang.String r4 = r3.J()
            com.google.android.gms.internal.measurement.L1 r4 = Re.j4.x(r5, r4)
            if (r4 != 0) goto L170
            r0.add(r3)
            goto L170
        L18d:
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L199
            r0.addAll(r12)
            r12 = r0
        L197:
            r6 = r13
            goto L1f5
        L199:
            Re.m0 r0 = r2.j()
            java.lang.String r1 = "No unique parameters in main event. eventName"
            Re.o0 r0 = r0.f17992g
            r0.a(r13, r1)
            goto L197
        L1a5:
            Re.m0 r0 = r2.j()
            java.lang.String r1 = "Extra parameter without existing main event. eventName, eventId"
            Re.o0 r0 = r0.f17992g
            r0.c(r1, r13, r8)
            return r16
        L1b1:
            if (r9 == 0) goto L1b6
            r9.close()
        L1b6:
            throw r0
        L1b7:
            if (r9 == 0) goto L1f5
            r1.f17708b = r8
            r1.f17707a = r5
            r2.h()
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            java.lang.String r3 = "_epc"
            java.io.Serializable r3 = Re.j4.R(r5, r3)
            if (r3 != 0) goto L1cd
            goto L1ce
        L1cd:
            r0 = r3
        L1ce:
            java.lang.Long r0 = (java.lang.Long) r0
            long r3 = r0.longValue()
            r1.f17709c = r3
            int r0 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r0 > 0) goto L1e6
            Re.m0 r0 = r2.j()
            java.lang.String r1 = "Complex event with zero extra param count. eventName"
            Re.o0 r0 = r0.f17992g
            r0.a(r6, r1)
            goto L1f5
        L1e6:
            Re.o r0 = r2.i()
            p283ne.C5538m.h(r8)
            long r3 = r1.f17709c
            r1 = r20
            r2 = r8
            r0.L(r1, r2, r3, r5)
        L1f5:
            com.google.android.gms.internal.measurement.t3$b r0 = r19.p()
            com.google.android.gms.internal.measurement.J1$a r0 = (com.google.android.gms.internal.measurement.J1.a) r0
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r0.f53885b
            com.google.android.gms.internal.measurement.J1 r1 = (com.google.android.gms.internal.measurement.J1) r1
            com.google.android.gms.internal.measurement.J1.B(r1, r6)
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r0.f53885b
            com.google.android.gms.internal.measurement.J1 r1 = (com.google.android.gms.internal.measurement.J1) r1
            com.google.android.gms.internal.measurement.J1.x(r1)
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r0.f53885b
            com.google.android.gms.internal.measurement.J1 r1 = (com.google.android.gms.internal.measurement.J1) r1
            com.google.android.gms.internal.measurement.J1.A(r1, r12)
            com.google.android.gms.internal.measurement.t3 r0 = r0.i()
            com.google.android.gms.internal.measurement.J1 r0 = (com.google.android.gms.internal.measurement.J1) r0
            return r0
    }
}
