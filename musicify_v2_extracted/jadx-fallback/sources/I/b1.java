package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6714a;

    public /* synthetic */ b1(int r1) {
            r0 = this;
            r0.f6714a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            r0 = 32
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r10 = r10.f6714a
            switch(r10) {
                case 0: goto L9d;
                case 1: goto L91;
                case 2: goto L8c;
                case 3: goto L82;
                case 4: goto L7b;
                case 5: goto L63;
                case 6: goto L5c;
                default: goto Lc;
            }
        Lc:
            X0.c r11 = (X0.c) r11
            java.lang.String r10 = "$this$drawWithContent"
            kotlin.jvm.internal.l.g(r11, r10)
            long r3 = r11.c()
            long r3 = r3 & r1
            int r10 = (int) r3
            float r10 = java.lang.Float.intBitsToFloat(r10)
            float r10 = -r10
            r3 = 1073741824(0x40000000, float:2.0)
            float r6 = r10 * r3
            long r3 = r11.c()
            long r1 = r1 & r3
            int r10 = (int) r1
            float r8 = java.lang.Float.intBitsToFloat(r10)
            long r1 = r11.c()
            long r0 = r1 >> r0
            int r10 = (int) r0
            float r7 = java.lang.Float.intBitsToFloat(r10)
            X0.a$b r10 = r11.E1()
            long r1 = r10.d()
            V0.x r0 = r10.a()
            r0.save()
            X0.b r4 = r10.f25374a     // Catch: java.lang.Throwable -> L56
            r5 = 0
            r9 = 1
            r4.g(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L56
            r11.Z1()     // Catch: java.lang.Throwable -> L56
            H.C1151a.i(r10, r1)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L56:
            r0 = move-exception
            r11 = r0
            H.C1151a.i(r10, r1)
            throw r11
        L5c:
            com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent r11 = (com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent) r11
            kotlin.Unit r10 = com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent.c(r11)
            return r10
        L63:
            w1.L r11 = (p447w1.L) r11
            java.lang.String r10 = "$this$semantics"
            kotlin.jvm.internal.l.g(r11, r10)
            vi.l<java.lang.Object>[] r10 = p447w1.I.f80112a
            w1.K<java.lang.Boolean> r10 = p447w1.E.f80105a
            vi.l<java.lang.Object>[] r0 = p447w1.I.f80112a
            r1 = 0
            r0 = r0[r1]
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r11.d(r10, r0)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L7b:
            java.lang.String r11 = (java.lang.String) r11
            java.lang.CharSequence r10 = com.apple.android.music.data.emoji.db.dao.EmojiGroupDao.a(r11)
            return r10
        L82:
            db.d r11 = (p079db.d) r11
            java.lang.String r10 = "it"
            kotlin.jvm.internal.l.g(r11, r10)
            java.lang.String r10 = r11.f56706a
            return r10
        L8c:
            m1.y0$a r11 = (m1.y0.a) r11
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L91:
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            K.p1 r11 = new K.p1
            r11.<init>(r10)
            return r11
        L9d:
            U0.c r11 = (U0.c) r11
            I.p r10 = new I.p
            long r3 = r11.f21743a
            long r3 = r3 >> r0
            int r0 = (int) r3
            float r0 = java.lang.Float.intBitsToFloat(r0)
            long r3 = r11.f21743a
            long r1 = r1 & r3
            int r11 = (int) r1
            float r11 = java.lang.Float.intBitsToFloat(r11)
            r10.<init>(r0, r11)
            return r10
    }
}
