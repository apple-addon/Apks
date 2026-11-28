package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R1 implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Relationship f62155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f62156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f62157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<java.lang.String, java.lang.String, kotlin.Unit> f62160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> f62162h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> f62163j;

    public R1(com.apple.android.music.mediaapi.models.internals.Relationship r1, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2, int r3, java.lang.String r4, java.lang.String r5, p308oi.p<? super java.lang.String, ? super java.lang.String, kotlin.Unit> r6, java.lang.String r7, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super android.os.Bundle, kotlin.Unit> r8, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super android.os.Bundle, kotlin.Unit> r9) {
            r0 = this;
            r0.<init>()
            r0.f62155a = r1
            r0.f62156b = r2
            r0.f62157c = r3
            r0.f62158d = r4
            r0.f62159e = r5
            r0.f62160f = r6
            r0.f62161g = r7
            r0.f62162h = r8
            r0.f62163j = r9
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r22, p506z0.InterfaceC6988n r23, java.lang.Integer r24) {
            r21 = this;
            r0 = r21
            r1 = r22
            U.d r1 = (U.InterfaceC2404d) r1
            r2 = r23
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            r3 = r24
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "$this$item"
            kotlin.jvm.internal.l.g(r1, r4)
            r1 = r3 & 17
            r3 = 16
            if (r1 != r3) goto L29
            boolean r1 = r2.j()
            if (r1 != 0) goto L24
            goto L29
        L24:
            r2.I()
            goto Leb
        L29:
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = r0.f62155a
            java.lang.String r3 = r1.getTitle()
            int r1 = r0.f62157c
            if (r1 != 0) goto L37
            W8.c r4 = W8.c.f24810d
        L35:
            r6 = r4
            goto L40
        L37:
            r4 = 1
            if (r1 != r4) goto L3d
            W8.c r4 = W8.c.f24807b
            goto L35
        L3d:
            W8.c r4 = W8.c.f24807b
            goto L35
        L40:
            r4 = -1007028575(0xffffffffc3f9f6a1, float:-499.9268)
            r2.P(r4)
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            java.lang.String r5 = r0.f62159e
            if (r5 == 0) goto L83
            int r7 = r5.length()
            if (r7 != 0) goto L53
            goto L83
        L53:
            r7 = -1007026676(0xffffffffc3f9fe0c, float:-499.98474)
            r2.P(r7)
            oi.p<java.lang.String, java.lang.String, kotlin.Unit> r7 = r0.f62160f
            boolean r8 = r2.O(r7)
            java.lang.String r9 = r0.f62161g
            boolean r10 = r2.O(r9)
            r8 = r8 | r10
            boolean r10 = r2.O(r5)
            r8 = r8 | r10
            java.lang.Object r10 = r2.A()
            if (r8 != 0) goto L73
            if (r10 != r4) goto L7c
        L73:
            b0.P1 r10 = new b0.P1
            r8 = 2
            r10.<init>(r7, r9, r5, r8)
            r2.t(r10)
        L7c:
            oi.a r10 = (p308oi.a) r10
            r2.J()
        L81:
            r13 = r10
            goto L85
        L83:
            r10 = 0
            goto L81
        L85:
            r2.J()
            r5 = -1007019826(0xffffffffc3fa18ce, float:-500.1938)
            r2.P(r5)
            boolean r5 = r2.e(r1)
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r7 = r0.f62162h
            boolean r8 = r2.O(r7)
            r5 = r5 | r8
            java.lang.Object r8 = r2.A()
            if (r5 != 0) goto La1
            if (r8 != r4) goto La9
        La1:
            k8.Q1 r8 = new k8.Q1
            r8.<init>(r7, r1)
            r2.t(r8)
        La9:
            r14 = r8
            oi.q r14 = (p308oi.q) r14
            r2.J()
            r1 = -1007004865(0xffffffffc3fa533f, float:-500.65036)
            r2.P(r1)
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r1 = r0.f62163j
            boolean r5 = r2.O(r1)
            java.lang.Object r7 = r2.A()
            if (r5 != 0) goto Lc3
            if (r7 != r4) goto Lcc
        Lc3:
            b0.R1 r7 = new b0.R1
            r4 = 2
            r7.<init>(r1, r4)
            r2.t(r7)
        Lcc:
            r15 = r7
            oi.p r15 = (p308oi.p) r15
            r2.J()
            r19 = 0
            r20 = 35789(0x8bcd, float:5.0151E-41)
            r17 = r2
            r2 = 0
            r4 = 0
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r5 = r0.f62156b
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            java.lang.String r11 = r0.f62158d
            r12 = 0
            r16 = 0
            r18 = 0
            Sb.I4.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
        Leb:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
