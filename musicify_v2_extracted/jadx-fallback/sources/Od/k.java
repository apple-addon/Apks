package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Od.m.a, C3.InterfaceC0997o, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15033d;

    public /* synthetic */ k(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f15030a = r4
            r0.f15031b = r1
            r0.f15032c = r2
            r0.f15033d = r3
            r0.<init>()
            return
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r4) {
            r3 = this;
            java.lang.Object r0 = r3.f15033d
            java.lang.Object r1 = r3.f15032c
            java.lang.Object r2 = r3.f15031b
            int r3 = r3.f15030a
            switch(r3) {
                case 1: goto L21;
                default: goto Lb;
            }
        Lb:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            int r3 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
            com.apple.android.music.commerce.activities.StoreBaseActivity r2 = (com.apple.android.music.commerce.activities.StoreBaseActivity) r2
            r2.getClass()
            G7.a r1 = (G7.a) r1
            r1.getClass()
            r3 = 1
            r4 = 0
            java.lang.String r0 = (java.lang.String) r0
            r2.r0(r0, r3, r4)
            return
        L21:
            R3.z r4 = (R3.z) r4
            R3.z$a r2 = (R3.z.a) r2
            int r3 = r2.f16842a
            R3.q r1 = (R3.C1867q) r1
            R3.t r0 = (R3.C1869t) r0
            R3.v$b r2 = r2.f16843b
            r4.m(r3, r2, r1, r0)
            return
    }

    @Override // Od.m.a
    public java.lang.Object apply(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            android.database.Cursor r1 = (android.database.Cursor) r1
            java.lang.Object r2 = r0.f15031b
            Od.m r2 = (Od.m) r2
            r2.getClass()
        Ld:
            boolean r3 = r1.moveToNext()
            if (r3 == 0) goto L142
            r3 = 0
            long r4 = r1.getLong(r3)
            r6 = 7
            int r6 = r1.getInt(r6)
            r7 = 1
            if (r6 == 0) goto L22
            r6 = r7
            goto L23
        L22:
            r6 = r3
        L23:
            Hd.j$a r8 = new Hd.j$a
            r8.<init>()
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            r8.f6263f = r9
            java.lang.String r7 = r1.getString(r7)
            if (r7 == 0) goto L13a
            r8.f6258a = r7
            r7 = 2
            long r9 = r1.getLong(r7)
            java.lang.Long r7 = java.lang.Long.valueOf(r9)
            r8.f6261d = r7
            r7 = 3
            long r9 = r1.getLong(r7)
            java.lang.Long r7 = java.lang.Long.valueOf(r9)
            r8.f6262e = r7
            r7 = 4
            if (r6 == 0) goto L6c
            Hd.o r3 = new Hd.o
            java.lang.String r6 = r1.getString(r7)
            if (r6 != 0) goto L5b
            Ed.c r6 = Od.m.f15037f
            goto L61
        L5b:
            Ed.c r7 = new Ed.c
            r7.<init>(r6)
            r6 = r7
        L61:
            r7 = 5
            byte[] r7 = r1.getBlob(r7)
            r3.<init>(r6, r7)
            r8.f6260c = r3
            goto Ld2
        L6c:
            Hd.o r6 = new Hd.o
            java.lang.String r7 = r1.getString(r7)
            if (r7 != 0) goto L77
            Ed.c r7 = Od.m.f15037f
            goto L7d
        L77:
            Ed.c r9 = new Ed.c
            r9.<init>(r7)
            r7 = r9
        L7d:
            android.database.sqlite.SQLiteDatabase r9 = r2.i()
            java.lang.String r10 = "bytes"
            java.lang.String[] r11 = new java.lang.String[]{r10}
            java.lang.String r10 = java.lang.String.valueOf(r4)
            java.lang.String[] r13 = new java.lang.String[]{r10}
            r15 = 0
            java.lang.String r16 = "sequence_num"
            java.lang.String r10 = "event_payloads"
            java.lang.String r12 = "event_id = ?"
            r14 = 0
            android.database.Cursor r9 = r9.query(r10, r11, r12, r13, r14, r15, r16)
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L135
            r10.<init>()     // Catch: java.lang.Throwable -> L135
            r11 = r3
        La1:
            boolean r12 = r9.moveToNext()     // Catch: java.lang.Throwable -> L135
            if (r12 == 0) goto Lb1
            byte[] r12 = r9.getBlob(r3)     // Catch: java.lang.Throwable -> L135
            r10.add(r12)     // Catch: java.lang.Throwable -> L135
            int r12 = r12.length     // Catch: java.lang.Throwable -> L135
            int r11 = r11 + r12
            goto La1
        Lb1:
            byte[] r11 = new byte[r11]     // Catch: java.lang.Throwable -> L135
            r12 = r3
            r13 = r12
        Lb5:
            int r14 = r10.size()     // Catch: java.lang.Throwable -> L135
            if (r12 >= r14) goto Lca
            java.lang.Object r14 = r10.get(r12)     // Catch: java.lang.Throwable -> L135
            byte[] r14 = (byte[]) r14     // Catch: java.lang.Throwable -> L135
            int r15 = r14.length     // Catch: java.lang.Throwable -> L135
            java.lang.System.arraycopy(r14, r3, r11, r13, r15)     // Catch: java.lang.Throwable -> L135
            int r14 = r14.length     // Catch: java.lang.Throwable -> L135
            int r13 = r13 + r14
            int r12 = r12 + 1
            goto Lb5
        Lca:
            r9.close()
            r6.<init>(r7, r11)
            r8.f6260c = r6
        Ld2:
            r3 = 6
            boolean r6 = r1.isNull(r3)
            if (r6 != 0) goto Le3
            int r3 = r1.getInt(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r8.f6259b = r3
        Le3:
            r3 = 8
            boolean r6 = r1.isNull(r3)
            if (r6 != 0) goto Lf5
            int r3 = r1.getInt(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r8.f6264g = r3
        Lf5:
            r3 = 9
            boolean r6 = r1.isNull(r3)
            if (r6 != 0) goto L103
            java.lang.String r3 = r1.getString(r3)
            r8.f6265h = r3
        L103:
            r3 = 10
            boolean r6 = r1.isNull(r3)
            if (r6 != 0) goto L111
            byte[] r3 = r1.getBlob(r3)
            r8.f6266i = r3
        L111:
            r3 = 11
            boolean r6 = r1.isNull(r3)
            if (r6 != 0) goto L11f
            byte[] r3 = r1.getBlob(r3)
            r8.f6267j = r3
        L11f:
            Hd.j r3 = r8.b()
            Od.b r6 = new Od.b
            java.lang.Object r7 = r0.f15033d
            Hd.l r7 = (Hd.l) r7
            r6.<init>(r4, r7, r3)
            java.lang.Object r3 = r0.f15032c
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            r3.add(r6)
            goto Ld
        L135:
            r0 = move-exception
            r9.close()
            throw r0
        L13a:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null transportName"
            r0.<init>(r1)
            throw r0
        L142:
            r0 = 0
            return r0
    }
}
