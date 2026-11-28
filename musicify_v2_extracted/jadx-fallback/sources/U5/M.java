package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f22105b;

    public /* synthetic */ M(java.lang.String r1, int r2) {
            r0 = this;
            r0.f22104a = r2
            r0.f22105b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            int r1 = r0.f22104a
            switch(r1) {
                case 0: goto L10c;
                case 1: goto Lfb;
                default: goto L7;
            }
        L7:
            java.lang.String r1 = "<set-?>"
            java.lang.String r0 = r0.f22105b
            r2 = r19
            o5.a r2 = (p295o5.a) r2
            java.lang.String r3 = "_connection"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "SELECT * FROM cached_recommendation WHERE parentId = ?  ORDER BY `index` ASC"
            o5.c r2 = r2.J0(r3)
            r3 = 1
            r2.J(r3, r0)     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r0 = "id"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r3 = "type"
            int r3 = Bi.e.f(r2, r3)     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r4 = "parentId"
            int r4 = Bi.e.f(r2, r4)     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r5 = "index"
            int r5 = Bi.e.f(r2, r5)     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r6 = "urlParamsHash"
            int r6 = Bi.e.f(r2, r6)     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r7 = "expiration"
            int r7 = Bi.e.f(r2, r7)     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r8 = "parentExpiration"
            int r8 = Bi.e.f(r2, r8)     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r9 = "parentMeta"
            int r9 = Bi.e.f(r2, r9)     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r10 = "data"
            int r10 = Bi.e.f(r2, r10)     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r11 = "dataSize"
            int r11 = Bi.e.f(r2, r11)     // Catch: java.lang.Throwable -> Lf1
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lf1
            r12.<init>()     // Catch: java.lang.Throwable -> Lf1
        L5f:
            boolean r13 = r2.H0()     // Catch: java.lang.Throwable -> Lf1
            if (r13 == 0) goto Lf3
            p9.b r13 = new p9.b     // Catch: java.lang.Throwable -> Lf1
            r13.<init>()     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r14 = r2.y0(r0)     // Catch: java.lang.Throwable -> Lf1
            kotlin.jvm.internal.l.g(r14, r1)     // Catch: java.lang.Throwable -> Lf1
            r13.f68166a = r14     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r14 = r2.y0(r3)     // Catch: java.lang.Throwable -> Lf1
            kotlin.jvm.internal.l.g(r14, r1)     // Catch: java.lang.Throwable -> Lf1
            r13.f68167b = r14     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r14 = r2.y0(r4)     // Catch: java.lang.Throwable -> Lf1
            kotlin.jvm.internal.l.g(r14, r1)     // Catch: java.lang.Throwable -> Lf1
            r13.f68168c = r14     // Catch: java.lang.Throwable -> Lf1
            long r14 = r2.n0(r5)     // Catch: java.lang.Throwable -> Lf1
            int r14 = (int) r14     // Catch: java.lang.Throwable -> Lf1
            r13.f68169d = r14     // Catch: java.lang.Throwable -> Lf1
            long r14 = r2.n0(r6)     // Catch: java.lang.Throwable -> Lf1
            int r14 = (int) r14     // Catch: java.lang.Throwable -> Lf1
            r13.f68170e = r14     // Catch: java.lang.Throwable -> Lf1
            boolean r14 = r2.N(r7)     // Catch: java.lang.Throwable -> Lf1
            r15 = 0
            if (r14 == 0) goto L9d
            r13.f68171f = r15     // Catch: java.lang.Throwable -> Lf1
            goto La7
        L9d:
            long r16 = r2.n0(r7)     // Catch: java.lang.Throwable -> Lf1
            java.lang.Long r14 = java.lang.Long.valueOf(r16)     // Catch: java.lang.Throwable -> Lf1
            r13.f68171f = r14     // Catch: java.lang.Throwable -> Lf1
        La7:
            boolean r14 = r2.N(r8)     // Catch: java.lang.Throwable -> Lf1
            if (r14 == 0) goto Lb0
            r13.f68172g = r15     // Catch: java.lang.Throwable -> Lf1
            goto Lba
        Lb0:
            long r16 = r2.n0(r8)     // Catch: java.lang.Throwable -> Lf1
            java.lang.Long r14 = java.lang.Long.valueOf(r16)     // Catch: java.lang.Throwable -> Lf1
            r13.f68172g = r14     // Catch: java.lang.Throwable -> Lf1
        Lba:
            boolean r14 = r2.N(r9)     // Catch: java.lang.Throwable -> Lf1
            if (r14 == 0) goto Lc3
            r13.f68173h = r15     // Catch: java.lang.Throwable -> Lf1
            goto Lc9
        Lc3:
            java.lang.String r14 = r2.y0(r9)     // Catch: java.lang.Throwable -> Lf1
            r13.f68173h = r14     // Catch: java.lang.Throwable -> Lf1
        Lc9:
            boolean r14 = r2.N(r10)     // Catch: java.lang.Throwable -> Lf1
            if (r14 == 0) goto Ld2
            r13.f68174i = r15     // Catch: java.lang.Throwable -> Lf1
            goto Ld8
        Ld2:
            java.lang.String r14 = r2.y0(r10)     // Catch: java.lang.Throwable -> Lf1
            r13.f68174i = r14     // Catch: java.lang.Throwable -> Lf1
        Ld8:
            boolean r14 = r2.N(r11)     // Catch: java.lang.Throwable -> Lf1
            if (r14 == 0) goto Le1
            r13.f68175j = r15     // Catch: java.lang.Throwable -> Lf1
            goto Lec
        Le1:
            long r14 = r2.n0(r11)     // Catch: java.lang.Throwable -> Lf1
            int r14 = (int) r14     // Catch: java.lang.Throwable -> Lf1
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch: java.lang.Throwable -> Lf1
            r13.f68175j = r14     // Catch: java.lang.Throwable -> Lf1
        Lec:
            r12.add(r13)     // Catch: java.lang.Throwable -> Lf1
            goto L5f
        Lf1:
            r0 = move-exception
            goto Lf7
        Lf3:
            r2.close()
            return r12
        Lf7:
            r2.close()
            throw r0
        Lfb:
            r1 = r19
            w1.L r1 = (p447w1.L) r1
            java.lang.String r2 = "$this$semantics"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r0 = r0.f22105b
            p447w1.H.h(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L10c:
            java.lang.String r0 = r0.f22105b
            r1 = r19
            o5.a r1 = (p295o5.a) r1
            java.lang.String r2 = "_connection"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "UPDATE workspec SET period_count=period_count+1 WHERE id=?"
            o5.c r1 = r1.J0(r2)
            r2 = 1
            r1.J(r2, r0)     // Catch: java.lang.Throwable -> L12a
            r1.H0()     // Catch: java.lang.Throwable -> L12a
            r1.close()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L12a:
            r0 = move-exception
            r1.close()
            throw r0
    }
}
