package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ p242la.C5328d f63816H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N8.d f63817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Relationship f63822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Relationship f63823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63824h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.util.List<java.lang.String>> f63825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f63826k;
    public final /* synthetic */ W8.c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f63827x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f63828y;

    public Y(N8.d r1, java.lang.String r2, int r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mediaapi.models.internals.Relationship r6, com.apple.android.music.mediaapi.models.internals.Relationship r7, java.lang.String r8, java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> r9, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r10, W8.c r11, int r12, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r13, p242la.C5328d r14) {
            r0 = this;
            r0.<init>()
            r0.f63817a = r1
            r0.f63818b = r2
            r0.f63819c = r3
            r0.f63820d = r4
            r0.f63821e = r5
            r0.f63822f = r6
            r0.f63823g = r7
            r0.f63824h = r8
            r0.f63825j = r9
            r0.f63826k = r10
            r0.l = r11
            r0.f63827x = r12
            r0.f63828y = r13
            r0.f63816H = r14
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r22, p506z0.InterfaceC6988n r23, java.lang.Integer r24) {
            r21 = this;
            r0 = r21
            r1 = r22
            U.d r1 = (U.InterfaceC2404d) r1
            r17 = r23
            z0.n r17 = (p506z0.InterfaceC6988n) r17
            r2 = r24
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$item"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L29
            boolean r1 = r17.j()
            if (r1 != 0) goto L24
            goto L29
        L24:
            r17.I()
            goto L147
        L29:
            java.lang.String r1 = r0.f63818b
            if (r1 != 0) goto L31
            java.lang.String r2 = ""
            r3 = r2
            goto L32
        L31:
            r3 = r1
        L32:
            N8.d r2 = r0.f63817a
            int r4 = r0.f63819c
            java.lang.String r5 = r0.f63820d
            r7 = 0
            r6 = r17
            p242la.I.f(r2, r3, r4, r5, r6, r7)
            r2 = 766414760(0x2dae8fa8, float:1.9845306E-11)
            r6.P(r2)
            java.lang.String r9 = r0.f63821e
            boolean r2 = r6.O(r9)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = r0.f63822f
            boolean r4 = r6.O(r3)
            r2 = r2 | r4
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = r0.f63823g
            boolean r4 = r6.O(r4)
            r2 = r2 | r4
            java.lang.String r4 = r0.f63820d
            boolean r5 = r6.O(r4)
            r2 = r2 | r5
            java.lang.String r5 = r0.f63824h
            boolean r7 = r6.O(r5)
            r2 = r2 | r7
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r15 = r0.f63825j
            boolean r7 = r6.O(r15)
            r2 = r2 | r7
            java.lang.Object r7 = r6.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != 0) goto L7a
            if (r7 != r8) goto L78
            goto L7a
        L78:
            r2 = r8
            goto L8f
        L7a:
            la.V r7 = new la.V
            com.apple.android.music.mediaapi.models.internals.Relationship r11 = r0.f63823g
            java.lang.String r12 = r0.f63820d
            r2 = r8
            la.d r8 = r0.f63816H
            com.apple.android.music.mediaapi.models.internals.Relationship r10 = r0.f63822f
            java.lang.String r13 = r0.f63824h
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r14 = r0.f63825j
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            r6.t(r7)
        L8f:
            oi.a r7 = (p308oi.a) r7
            r6.J()
            r8 = 766423887(0x2daeb34f, float:1.9861139E-11)
            r6.P(r8)
            boolean r8 = r6.O(r9)
            boolean r10 = r6.O(r4)
            r8 = r8 | r10
            int r10 = r0.f63819c
            boolean r11 = r6.e(r10)
            r8 = r8 | r11
            java.lang.Object r11 = r6.A()
            la.d r12 = r0.f63816H
            if (r8 != 0) goto Lb4
            if (r11 != r2) goto Lbc
        Lb4:
            la.W r11 = new la.W
            r11.<init>(r12, r9, r4, r10)
            r6.t(r11)
        Lbc:
            r14 = r11
            oi.q r14 = (p308oi.q) r14
            r6.J()
            r4 = 766433342(0x2daed83e, float:1.987754E-11)
            r6.P(r4)
            boolean r4 = r6.e(r10)
            boolean r8 = r6.O(r3)
            r4 = r4 | r8
            java.lang.Object r8 = r6.A()
            if (r4 != 0) goto Ld9
            if (r8 != r2) goto Le1
        Ld9:
            la.X r8 = new la.X
            r8.<init>(r12, r10, r3)
            r6.t(r8)
        Le1:
            oi.p r8 = (p308oi.p) r8
            r6.J()
            r4 = 766442116(0x2daefa84, float:1.9892761E-11)
            r6.P(r4)
            boolean r4 = r6.O(r9)
            boolean r10 = r6.O(r15)
            r4 = r4 | r10
            java.lang.Object r10 = r6.A()
            if (r4 != 0) goto Lfd
            if (r10 != r2) goto L105
        Lfd:
            Rb.A r10 = new Rb.A
            r10.<init>(r9, r15)
            r6.t(r10)
        L105:
            r12 = r10
            Rb.A r12 = (Rb.A) r12
            r6.J()
            java.lang.String r2 = "MORE_TO_HEAR"
            boolean r2 = r9.equals(r2)
            if (r1 != 0) goto L115
            r11 = r9
            goto L116
        L115:
            r11 = r1
        L116:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r0.f63826k
            int r4 = r1.size()
            java.lang.Object r9 = r0.f63828y
            int r9 = r9.size()
            boolean r3 = p242la.I.l(r3, r5, r4, r9)
            if (r3 == 0) goto L12c
        L128:
            r17 = r6
            r13 = r7
            goto L12e
        L12c:
            r7 = 0
            goto L128
        L12e:
            W8.c r6 = r0.l
            r19 = 0
            r20 = 33293(0x820d, float:4.6653E-41)
            r15 = r8
            r8 = r2
            r2 = 0
            java.lang.String r3 = r0.f63820d
            r4 = 0
            int r7 = r0.f63827x
            r9 = 0
            r10 = 0
            r16 = 0
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            r5 = r1
            Sb.I4.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
        L147:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
