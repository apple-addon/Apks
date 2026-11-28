package O9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f14862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f14863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.EditorialElement f14864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<java.lang.String> f14865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f14866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> f14867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f14868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> f14869h;

    public m(boolean r1, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2, com.apple.android.music.mediaapi.models.EditorialElement r3, kotlin.jvm.internal.F<java.lang.String> r4, p308oi.a<kotlin.Unit> r5, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super android.os.Bundle, kotlin.Unit> r6, int r7, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super android.os.Bundle, kotlin.Unit> r8) {
            r0 = this;
            r0.<init>()
            r0.f14862a = r1
            r0.f14863b = r2
            r0.f14864c = r3
            r0.f14865d = r4
            r0.f14866e = r5
            r0.f14867f = r6
            r0.f14868g = r7
            r0.f14869h = r8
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
            if (r1 != r3) goto L19
            boolean r1 = r15.j()
            if (r1 != 0) goto L1b
        L19:
            r1 = r3
            goto L20
        L1b:
            r15.I()
            goto L11f
        L20:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r0.f14863b
            boolean r4 = r0.f14862a
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L3a
            java.lang.Object r4 = p042bi.v.d0(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            if (r4 == 0) goto L3a
            int r4 = r4.getContentType()
            r7 = 9
            if (r4 != r7) goto L3a
            r4 = r6
            goto L3b
        L3a:
            r4 = r5
        L3b:
            com.apple.android.music.mediaapi.models.EditorialElement r7 = r0.f14864c
            r8 = r1
            java.lang.String r1 = r7.getTitle()
            java.lang.Object r9 = p042bi.v.b0(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            java.lang.String r10 = r7.getKind()
            if (r10 == 0) goto L57
            int r10 = java.lang.Integer.parseInt(r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            goto L58
        L57:
            r10 = 0
        L58:
            r11 = 327(0x147, float:4.58E-43)
            if (r10 != 0) goto L5d
            goto L68
        L5d:
            int r12 = r10.intValue()
            r13 = 316(0x13c, float:4.43E-43)
            if (r12 != r13) goto L68
            W8.c r9 = W8.c.f24804a
            goto L99
        L68:
            if (r10 != 0) goto L6b
            goto L74
        L6b:
            int r10 = r10.intValue()
            if (r10 != r11) goto L74
            W8.c r9 = W8.c.f24804a
            goto L99
        L74:
            boolean r10 = p300oa.g.d(r7, r9)
            if (r10 != 0) goto L97
            boolean r10 = p300oa.g.f(r7, r9)
            if (r10 == 0) goto L81
            goto L97
        L81:
            java.lang.String r9 = r9.getType()
            com.apple.android.music.mediaapi.models.Type r10 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r10 = r10.getType()
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 == 0) goto L94
            W8.c r9 = W8.c.f24809c
            goto L99
        L94:
            W8.c r9 = W8.c.f24807b
            goto L99
        L97:
            W8.c r9 = W8.c.f24804a
        L99:
            java.lang.Object r10 = p042bi.v.b0(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            java.lang.String r12 = r7.getKind()
            if (r12 == 0) goto Lad
            int r12 = java.lang.Integer.parseInt(r12)
            if (r12 != r11) goto Lad
            r2 = 4
            goto Lca
        Lad:
            boolean r12 = p300oa.g.d(r7, r10)
            if (r12 == 0) goto Lb4
            goto Lca
        Lb4:
            boolean r10 = p300oa.g.f(r7, r10)
            if (r10 == 0) goto Lbb
            goto Lca
        Lbb:
            java.lang.String r2 = r7.getDisplayStyle()
            java.lang.String r10 = "expanded"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r10)
            if (r2 == 0) goto Lc9
            r2 = r8
            goto Lca
        Lc9:
            r2 = r6
        Lca:
            java.lang.String r8 = r7.getKind()
            if (r8 == 0) goto Ld7
            int r8 = java.lang.Integer.parseInt(r8)
            if (r8 != r11) goto Ld7
            goto Ld9
        Ld7:
            if (r4 == 0) goto Ldb
        Ld9:
            r4 = r6
            goto Ldd
        Ldb:
            r4 = r6
            r6 = r5
        Ldd:
            java.lang.String r7 = r7.getKind()
            if (r7 == 0) goto Leb
            int r7 = java.lang.Integer.parseInt(r7)
            if (r7 != r11) goto Leb
            r8 = r4
            goto Lec
        Leb:
            r8 = r5
        Lec:
            kotlin.jvm.internal.F<java.lang.String> r4 = r0.f14865d
            T r5 = r4.f62969a
            java.lang.String r5 = (java.lang.String) r5
            O9.k r12 = new O9.k
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r7 = r0.f14867f
            int r10 = r0.f14868g
            r12.<init>(r7, r10, r4)
            O9.l r13 = new O9.l
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r7 = r0.f14869h
            r13.<init>(r7, r4)
            r17 = 0
            r18 = 2317(0x90d, float:3.247E-42)
            r4 = 0
            r7 = r4
            r4 = r9
            r9 = r5
            r5 = r2
            r2 = 0
            r10 = r7
            r7 = 0
            r11 = r10
            r10 = 0
            r14 = r11
            oi.a<kotlin.Unit> r11 = r0.f14866e
            boolean r0 = r0.f14862a
            r16 = 0
            r19 = r14
            r14 = r0
            r0 = r19
            Sb.I4.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
        L11f:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
