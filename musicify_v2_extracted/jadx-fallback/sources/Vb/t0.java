package Vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class t0 implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24060c;

    public /* synthetic */ t0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f24058a = r2
            r0.f24059b = r1
            r0.f24060c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
            r9 = this;
            int r0 = r9.f24058a
            switch(r0) {
                case 0: goto L99;
                default: goto L5;
            }
        L5:
            S.A r10 = (S.A) r10
            z0.n r11 = (p506z0.InterfaceC6988n) r11
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            java.lang.String r0 = "$this$GroupedSection"
            kotlin.jvm.internal.l.g(r10, r0)
            r10 = r12 & 17
            r12 = 16
            if (r10 != r12) goto L26
            boolean r10 = r11.j()
            if (r10 != 0) goto L21
            goto L26
        L21:
            r11.I()
            goto L96
        L26:
            java.lang.Object r10 = r9.f24059b
            Sa.d0 r10 = (Sa.d0) r10
            java.lang.Object r12 = r10.f19279g
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
            r0 = 0
            r1 = r0
        L34:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L96
            java.lang.Object r2 = r12.next()
            int r3 = r1 + 1
            if (r1 < 0) goto L91
            Sa.O r2 = (Sa.O) r2
            java.lang.Object r4 = r10.f19279g
            int r5 = r4.size()
            r6 = 1
            if (r5 <= r6) goto L4e
            goto L4f
        L4e:
            r6 = r0
        L4f:
            r5 = -1711866194(0xffffffff99f6feae, float:-2.5538668E-23)
            r11.P(r5)
            boolean r5 = r11.O(r2)
            java.lang.Object r7 = r9.f24060c
            Sb.w r7 = (Sb.C2305w) r7
            boolean r8 = r11.O(r7)
            r5 = r5 | r8
            java.lang.Object r8 = r11.A()
            if (r5 != 0) goto L6c
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r5) goto L75
        L6c:
            F7.z r8 = new F7.z
            r5 = 2
            r8.<init>(r2, r5, r7)
            r11.t(r8)
        L75:
            oi.a r8 = (p308oi.a) r8
            r11.J()
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.c(r2, r6, r8, r11, r0)
            r2 = 2066961222(0x7b335346, float:9.311101E35)
            r11.P(r2)
            int r2 = p042bi.o.s(r4)
            if (r1 == r2) goto L8c
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.d(r11, r0)
        L8c:
            r11.J()
            r1 = r3
            goto L34
        L91:
            p042bi.o.z()
            r9 = 0
            throw r9
        L96:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L99:
            S.v r10 = (S.InterfaceC2095v) r10
            r4 = r11
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r12 = (java.lang.Number) r12
            int r11 = r12.intValue()
            java.lang.String r12 = "$this$BoxWithConstraints"
            kotlin.jvm.internal.l.g(r10, r12)
            r12 = r11 & 6
            if (r12 != 0) goto Lb7
            boolean r12 = r4.O(r10)
            if (r12 == 0) goto Lb5
            r12 = 4
            goto Lb6
        Lb5:
            r12 = 2
        Lb6:
            r11 = r11 | r12
        Lb7:
            r11 = r11 & 19
            r12 = 18
            if (r11 != r12) goto Lc8
            boolean r11 = r4.j()
            if (r11 != 0) goto Lc4
            goto Lc8
        Lc4:
            r4.I()
            goto Ldb
        Lc8:
            float r2 = r10.d()
            java.lang.Object r10 = r9.f24059b
            r0 = r10
            java.lang.String r0 = (java.lang.String) r0
            r5 = 0
            java.lang.Object r9 = r9.f24060c
            r1 = r9
            java.lang.String r1 = (java.lang.String) r1
            r3 = 0
            Sb.C2301v2.a(r0, r1, r2, r3, r4, r5)
        Ldb:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
