package L1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f11370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f11371c;

    public /* synthetic */ g(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f11369a = r2
            r0.f11370b = r1
            r0.f11371c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12) {
            r10 = this;
            r0 = 0
            java.lang.Object r1 = r10.f11371c
            java.lang.Object r2 = r10.f11370b
            int r10 = r10.f11369a
            switch(r10) {
                case 0: goto L22;
                default: goto La;
            }
        La:
            java.lang.Float r11 = (java.lang.Float) r11
            float r10 = r11.floatValue()
            java.lang.Float r12 = (java.lang.Float) r12
            float r11 = r12.floatValue()
            O.b r2 = (O.InterfaceC1739b) r2
            r2.a(r10, r11)
            kotlin.jvm.internal.C r1 = (kotlin.jvm.internal.C) r1
            r1.f62966a = r10
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L22:
            r8 = r11
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r10 = r12.intValue()
            int r11 = androidx.compose.ui.tooling.PreviewActivity.f30175W
            r11 = r10 & 3
            r12 = 2
            r3 = 1
            if (r11 == r12) goto L35
            r11 = r3
            goto L36
        L35:
            r11 = r0
        L36:
            r10 = r10 & r3
            boolean r10 = r8.s(r10, r11)
            if (r10 == 0) goto L66
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            boolean r10 = r8.C(r2)
            java.lang.Object r11 = r8.A()
            if (r10 != 0) goto L4d
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r11 != r10) goto L57
        L4d:
            L1.i r11 = new L1.i
            z0.r0 r1 = (p506z0.InterfaceC6996r0) r1
            r11.<init>(r1, r0, r2)
            r8.t(r11)
        L57:
            r0 = r11
            oi.a r0 = (p308oi.a) r0
            r5 = 0
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r9 = 6
            p331q0.C5752c0.a(r0, r1, r2, r3, r5, r7, r8, r9)
            goto L69
        L66:
            r8.I()
        L69:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
