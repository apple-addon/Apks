package p300oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class v implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.EditorialElement f67228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f67229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f67230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f67231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p300oa.q f67232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> f67233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> f67234g;

    public v(com.apple.android.music.mediaapi.models.EditorialElement r1, java.lang.Integer r2, com.apple.android.music.mediaapi.models.MediaEntity r3, java.util.List r4, p300oa.q r5, p308oi.q r6, p308oi.q r7) {
            r0 = this;
            r0.<init>()
            r0.f67228a = r1
            r0.f67229b = r2
            r0.f67230c = r3
            r0.f67231d = r4
            r0.f67232e = r5
            r0.f67233f = r6
            r0.f67234g = r7
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
            r20 = this;
            r0 = r20
            r15 = r21
            z0.n r15 = (p506z0.InterfaceC6988n) r15
            r1 = r22
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = 3
            r1 = r1 & r2
            r3 = 2
            if (r1 != r3) goto L1f
            boolean r1 = r15.j()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r15.I()
            goto Ld1
        L1f:
            com.apple.android.music.mediaapi.models.EditorialElement r1 = r0.f67228a
            java.lang.String r3 = r1.getDisplayStyle()
            java.lang.String r4 = "expanded"
            boolean r6 = kotlin.jvm.internal.l.c(r3, r4)
            java.lang.String r3 = r1.getTitle()
            if (r3 != 0) goto L35
            java.lang.String r3 = r1.getEditorialTitle()
        L35:
            java.lang.String r5 = r1.getDisplayStyle()
            java.lang.Integer r7 = r0.f67229b
            r8 = 0
            W8.c r5 = com.apple.android.music.radio3.f.b(r7, r5, r8)
            java.lang.String r7 = r1.getDisplayStyle()
            boolean r4 = kotlin.jvm.internal.l.c(r7, r4)
            if (r4 == 0) goto L4b
            goto L4c
        L4b:
            r2 = 1
        L4c:
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r0.f67230c
            java.lang.String r9 = r4.getId()
            r4 = -1934458932(0xffffffff8cb27fcc, float:-2.7502157E-31)
            r15.P(r4)
            boolean r4 = r15.C(r1)
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r7 = r0.f67233f
            boolean r8 = r15.O(r7)
            r4 = r4 | r8
            java.lang.Object r8 = r15.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != 0) goto L6d
            if (r8 != r10) goto L76
        L6d:
            X.r r8 = new X.r
            r4 = 1
            r8.<init>(r7, r1, r4)
            r15.t(r8)
        L76:
            r12 = r8
            oi.q r12 = (p308oi.q) r12
            r15.J()
            r1 = -1934438443(0xffffffff8cb2cfd5, float:-2.7550327E-31)
            r15.P(r1)
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r1 = r0.f67234g
            boolean r4 = r15.O(r1)
            java.lang.Object r7 = r15.A()
            if (r4 != 0) goto L90
            if (r7 != r10) goto L99
        L90:
            oa.u r7 = new oa.u
            r4 = 0
            r7.<init>(r1, r4)
            r15.t(r7)
        L99:
            r13 = r7
            oi.p r13 = (p308oi.p) r13
            r15.J()
            r17 = 0
            r18 = 2829(0xb0d, float:3.964E-42)
            r1 = 0
            r4 = r5
            r5 = r2
            r2 = 0
            r7 = r1
            r1 = r3
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r0.f67231d
            r8 = r7
            r7 = 0
            r10 = r8
            r8 = 0
            r11 = r10
            r10 = 0
            oa.q r0 = r0.f67232e
            r16 = 0
            r14 = r6
            r19 = r11
            r11 = r0
            r0 = r19
            Sb.I4.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            O0.i$a r0 = O0.i.a.f14365a
            z0.E1 r1 = Rb.n.f17008c
            java.lang.Object r1 = r15.y(r1)
            bc.l r1 = (p036bc.l) r1
            float r1 = r1.f35823h
            O0.i r0 = S.C2062f1.f(r0, r1)
            E1.M.c(r0, r15)
        Ld1:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
