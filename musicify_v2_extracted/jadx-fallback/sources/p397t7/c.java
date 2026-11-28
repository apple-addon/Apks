package p397t7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f76115b;

    public /* synthetic */ c(int r1, p308oi.a r2) {
            r0 = this;
            r0.f76114a = r1
            r0.f76115b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f76114a
            switch(r0) {
                case 0: goto L3a;
                default: goto L5;
            }
        L5:
            w1.L r4 = (p447w1.L) r4
            oi.a r3 = r3.f76115b
            java.lang.Object r3 = r3.invoke()
            r0 = r3
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L1b
            goto L1c
        L1b:
            r3 = 0
        L1c:
            java.lang.Float r3 = (java.lang.Float) r3
            r0 = 0
            if (r3 == 0) goto L26
            float r3 = r3.floatValue()
            goto L27
        L26:
            r3 = r0
        L27:
            ui.a r1 = new ui.a
            r2 = 1065353216(0x3f800000, float:1.0)
            r1.<init>(r0, r2)
            w1.k r0 = new w1.k
            r2 = 0
            r0.<init>(r3, r1, r2)
            p447w1.H.m(r4, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L3a:
            V0.M r4 = (V0.M) r4
            java.lang.String r0 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r4, r0)
            oi.a r3 = r3.f76115b
            java.lang.Object r3 = r3.invoke()
            t7.b r3 = (p397t7.b) r3
            float r0 = r3.f76110a
            r4.F(r0)
            float r3 = r3.f76111b
            r4.r0(r3)
            r4.f1(r3)
            r3 = 1056964608(0x3f000000, float:0.5)
            r0 = 0
            long r0 = V0.C2551q.a(r3, r0)
            r4.y0(r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
