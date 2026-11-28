package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6728a;

    public /* synthetic */ c1(int r1) {
            r0 = this;
            r0.f6728a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            r1 = 0
            int r5 = r5.f6728a
            switch(r5) {
                case 0: goto L99;
                case 1: goto L82;
                case 2: goto L76;
                case 3: goto L69;
                case 4: goto L5f;
                case 5: goto L54;
                case 6: goto L4d;
                case 7: goto L48;
                default: goto L7;
            }
        L7:
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"
            kotlin.jvm.internal.l.e(r6, r5)
            java.util.List r6 = (java.util.List) r6
            K1.m r5 = new K1.m
            r2 = 0
            java.lang.Object r2 = r6.get(r2)
            O1.r[] r3 = O1.p.f14408b
            z1.I r3 = p507z1.H.f86268x
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            kotlin.jvm.internal.l.c(r2, r4)
            oi.l<java.lang.Object, java.lang.Object> r3 = r3.f86275b
            if (r2 == 0) goto L29
            java.lang.Object r2 = r3.invoke(r2)
            O1.p r2 = (O1.p) r2
            goto L2a
        L29:
            r2 = r1
        L2a:
            kotlin.jvm.internal.l.d(r2)
            java.lang.Object r6 = r6.get(r0)
            kotlin.jvm.internal.l.c(r6, r4)
            if (r6 == 0) goto L3d
            java.lang.Object r6 = r3.invoke(r6)
            r1 = r6
            O1.p r1 = (O1.p) r1
        L3d:
            kotlin.jvm.internal.l.d(r1)
            long r0 = r1.f14410a
            long r2 = r2.f14410a
            r5.<init>(r2, r0)
            return r5
        L48:
            w1.L r6 = (p447w1.L) r6
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L4d:
            com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent r6 = (com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent) r6
            kotlin.Unit r5 = com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.b(r6)
            return r5
        L54:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            java.lang.CharSequence r5 = com.apple.android.music.data.emoji.db.dao.EmojiGroupDao.b(r5)
            return r5
        L5f:
            w1.L r6 = (p447w1.L) r6
            java.lang.String r5 = "$this$clearAndSetSemantics"
            kotlin.jvm.internal.l.g(r6, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L69:
            V0.M r6 = (V0.M) r6
            java.lang.String r5 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r6, r5)
            r6.P(r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L76:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            int r5 = -r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            return r5
        L82:
            O4.G r6 = (O4.G) r6
            java.lang.String r5 = "destination"
            kotlin.jvm.internal.l.g(r6, r5)
            O4.H r5 = r6.f14634c
            if (r5 == 0) goto L98
            R4.q r0 = r5.f14644g
            int r0 = r0.f16926c
            R4.o r6 = r6.f14633b
            int r6 = r6.f16919e
            if (r0 != r6) goto L98
            r1 = r5
        L98:
            return r1
        L99:
            I.p r6 = (I.C1257p) r6
            float r5 = r6.f6814a
            float r6 = r6.f6815b
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r0 = (long) r5
            int r5 = java.lang.Float.floatToRawIntBits(r6)
            long r5 = (long) r5
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r2
            long r5 = r5 | r0
            U0.c r0 = new U0.c
            r0.<init>(r5)
            return r0
    }
}
