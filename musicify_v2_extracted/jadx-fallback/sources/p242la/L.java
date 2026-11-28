package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ p242la.C5328d f63615H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f63616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N8.d f63617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Relationship f63620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f63621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f63623h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f63624j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Relationship f63625k;
    public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Relationship l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63626x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.util.List<java.lang.String>> f63627y;

    public L(boolean r1, N8.d r2, int r3, java.lang.String r4, com.apple.android.music.mediaapi.models.internals.Relationship r5, int r6, java.lang.String r7, com.apple.android.music.mediaapi.models.MediaEntity r8, com.apple.android.music.mediaapi.models.MediaEntity r9, com.apple.android.music.mediaapi.models.internals.Relationship r10, com.apple.android.music.mediaapi.models.internals.Relationship r11, java.lang.String r12, java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> r13, p242la.C5328d r14) {
            r0 = this;
            r0.<init>()
            r0.f63616a = r1
            r0.f63617b = r2
            r0.f63618c = r3
            r0.f63619d = r4
            r0.f63620e = r5
            r0.f63621f = r6
            r0.f63622g = r7
            r0.f63623h = r8
            r0.f63624j = r9
            r0.f63625k = r10
            r0.l = r11
            r0.f63626x = r12
            r0.f63627y = r13
            r0.f63615H = r14
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r27, p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
            r26 = this;
            r0 = r26
            r1 = r27
            U.d r1 = (U.InterfaceC2404d) r1
            r6 = r28
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r2 = r29
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$item"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L29
            boolean r1 = r6.j()
            if (r1 != 0) goto L24
            goto L29
        L24:
            r6.I()
            goto L11c
        L29:
            r1 = -50613124(0xfffffffffcfbb47c, float:-1.04554174E37)
            r6.P(r1)
            boolean r1 = r0.f63616a
            int r8 = r0.f63618c
            if (r1 == 0) goto L45
            java.lang.String r1 = "featured/FEATURED_CONTENT#"
            java.lang.String r3 = F9.c.a(r8, r1)
            N8.d r2 = r0.f63617b
            int r4 = r0.f63618c
            java.lang.String r5 = r0.f63619d
            r7 = 0
            p242la.I.f(r2, r3, r4, r5, r6, r7)
        L45:
            r6.J()
            r1 = -50604092(0xfffffffffcfbd7c4, float:-1.0461142E37)
            r6.P(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = r0.f63620e
            boolean r2 = p242la.I.i(r1)
            int r9 = r0.f63621f
            if (r2 == 0) goto L66
            java.lang.String r3 = p242la.I.n(r9)
            N8.d r2 = r0.f63617b
            int r4 = r0.f63621f
            java.lang.String r5 = r0.f63622g
            r7 = 0
            p242la.I.f(r2, r3, r4, r5, r6, r7)
        L66:
            r6.J()
            r2 = -50594888(0xfffffffffcfbfbb8, float:-1.0466976E37)
            r6.P(r2)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.f63623h
            boolean r2 = r6.O(r2)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r0.f63624j
            boolean r3 = r6.O(r3)
            r2 = r2 | r3
            boolean r3 = r6.e(r8)
            r2 = r2 | r3
            boolean r3 = r6.e(r9)
            r2 = r2 | r3
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = r0.f63625k
            boolean r4 = r6.O(r3)
            r2 = r2 | r4
            boolean r1 = r6.O(r1)
            r1 = r1 | r2
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = r0.l
            boolean r2 = r6.O(r2)
            r1 = r1 | r2
            java.lang.String r2 = r0.f63626x
            boolean r2 = r6.O(r2)
            r1 = r1 | r2
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r2 = r0.f63627y
            boolean r4 = r6.O(r2)
            r1 = r1 | r4
            java.lang.Object r4 = r6.A()
            r5 = 0
            if (r1 != 0) goto Lb2
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r1) goto L114
        Lb2:
            com.apple.android.music.mediaapi.models.internals.Relationship r12 = r0.f63620e
            java.lang.String r15 = r0.f63626x
            boolean r1 = p242la.I.l(r12, r15, r5, r5)
            la.d r11 = r0.f63615H
            java.lang.String r14 = r0.f63622g
            if (r1 == 0) goto Lcc
            la.J r10 = new la.J
            com.apple.android.music.mediaapi.models.internals.Relationship r13 = r0.l
            r16 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16)
        Lc9:
            r24 = r10
            goto Lce
        Lcc:
            r10 = 0
            goto Lc9
        Lce:
            la.k2 r15 = new la.k2
            a9.q r1 = new a9.q
            java.lang.String r2 = r0.f63619d
            r1.<init>(r11, r2, r8)
            cb.b1 r2 = new cb.b1
            r2.<init>(r11, r8, r3)
            U5.G r3 = new U5.G
            r4 = 10
            r3.<init>(r11, r4)
            F7.m r4 = new F7.m
            r7 = 12
            r4.<init>(r11, r7)
            Z2.c r7 = new Z2.c
            r8 = 2
            r7.<init>(r9, r8, r11, r14)
            la.K r8 = new la.K
            r8.<init>(r11, r9, r12)
            java.lang.String r25 = p242la.I.n(r9)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r0.f63623h
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f63624j
            r17 = r0
            r18 = r1
            r19 = r2
            r20 = r3
            r21 = r4
            r22 = r7
            r23 = r8
            r16 = r9
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r6.t(r15)
            r4 = r15
        L114:
            la.k2 r4 = (p242la.k2) r4
            r6.J()
            p242la.f2.e(r4, r6, r5)
        L11c:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
