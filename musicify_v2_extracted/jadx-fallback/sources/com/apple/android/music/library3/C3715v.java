package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3715v implements p308oi.r<Ck.InterfaceC1032q, java.lang.Boolean, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Sb.F5 f44792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f44793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f44794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f44795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f44796g;

    public C3715v(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.library3.LibraryComposeContentFragment r2, Sb.F5 r3, p308oi.a r4, boolean r5, int r6, java.util.List r7) {
            r0 = this;
            r0.<init>()
            r0.f44790a = r1
            r0.f44791b = r2
            r0.f44792c = r3
            r0.f44793d = r4
            r0.f44794e = r5
            r0.f44795f = r6
            r0.f44796g = r7
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(Ck.InterfaceC1032q r12, java.lang.Boolean r13, p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
            r11 = this;
            r0 = 3
            r1 = r12
            Ck.q r1 = (Ck.InterfaceC1032q) r1
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            r13.getClass()
            r8 = r14
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Number r15 = (java.lang.Number) r15
            int r12 = r15.intValue()
            java.lang.String r13 = "$this$ReorderableItem"
            kotlin.jvm.internal.l.g(r1, r13)
            r13 = r12 & 6
            if (r13 != 0) goto L25
            boolean r13 = r8.O(r1)
            if (r13 == 0) goto L23
            r13 = 4
            goto L24
        L23:
            r13 = 2
        L24:
            r12 = r12 | r13
        L25:
            r13 = r12 & 131(0x83, float:1.84E-43)
            r14 = 130(0x82, float:1.82E-43)
            if (r13 != r14) goto L37
            boolean r13 = r8.j()
            if (r13 != 0) goto L32
            goto L37
        L32:
            r8.I()
            goto L1a7
        L37:
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r11.f44790a
            java.lang.String r13 = r2.getId()
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            r14 = 703850836(0x29f3e954, float:1.0831844E-13)
            r8.P(r14)
            java.lang.Object r14 = r8.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r14 != r15) goto L54
            com.apple.android.music.library3.u r14 = com.apple.android.music.library3.C3713u.f44786a
            r8.t(r14)
        L54:
            oi.a r14 = (p308oi.a) r14
            r8.J()
            r3 = 48
            java.lang.Object r13 = L0.d.d(r13, r14, r8, r3)
            z0.t0 r13 = (p506z0.InterfaceC7000t0) r13
            O0.i$a r14 = O0.i.a.f14365a
            O0.e r3 = O0.c.a.f14339a
            r4 = 0
            m1.a0 r3 = S.C2076l.d(r3, r4)
            long r4 = r8.m()
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r8.q()
            O0.i r14 = O0.h.c(r14, r8)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r7 = r8.k()
            if (r7 == 0) goto L1aa
            r8.G()
            boolean r7 = r8.g()
            if (r7 == 0) goto L94
            r8.H(r6)
            goto L97
        L94:
            r8.r()
        L97:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r6, r8)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r14, r3, r8)
            r14 = -1354283271(0xffffffffaf4746f9, float:-1.8124159E-10)
            r8.P(r14)
            java.lang.Object r14 = r13.getValue()
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            Sb.F5 r6 = r11.f44792c
            com.apple.android.music.library3.LibraryComposeContentFragment r5 = r11.f44791b
            if (r14 == 0) goto L123
            com.apple.android.music.library2.LibraryViewModel r3 = r5.getLibraryViewModel()
            com.apple.android.music.common.t0 r4 = r5.f44384M
            r14 = -1354273549(0xffffffffaf476cf3, float:-1.8137651E-10)
            r8.P(r14)
            boolean r14 = r8.C(r5)
            java.lang.Object r7 = r8.A()
            if (r14 != 0) goto Le2
            if (r7 != r15) goto Lea
        Le2:
            Hi.G r7 = new Hi.G
            r7.<init>(r5, r0)
            r8.t(r7)
        Lea:
            oi.a r7 = (p308oi.a) r7
            r8.J()
            r14 = -1354267382(0xffffffffaf47850a, float:-1.814621E-10)
            r8.P(r14)
            boolean r14 = r8.C(r5)
            java.lang.Object r9 = r8.A()
            if (r14 != 0) goto L101
            if (r9 != r15) goto L109
        L101:
            Ri.F r9 = new Ri.F
            r9.<init>(r5, r0)
            r8.t(r9)
        L109:
            oi.l r9 = (p308oi.l) r9
            r8.J()
            r10 = r8
            r8 = r5
            r5 = r7
            r7 = r9
            r9 = r10
            com.apple.android.music.ui.modal.O0 r14 = com.apple.android.music.library3.librarypin.k.b(r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = r6
            r5 = r8
            r8 = r9
            r5.showModalBottomSheet(r14)
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            r13.setValue(r14)
            goto L124
        L123:
            r0 = r6
        L124:
            r8.J()
            int r14 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            r2.getImageUrl()
            r2.getFetchableArtworkToken()
            r14 = -1354241168(0xffffffffaf47eb70, float:-1.8182589E-10)
            r8.P(r14)
            boolean r14 = r8.C(r2)
            boolean r4 = r11.f44794e
            boolean r3 = r8.c(r4)
            r14 = r14 | r3
            boolean r3 = r8.C(r5)
            r14 = r14 | r3
            int r6 = r11.f44795f
            boolean r3 = r8.e(r6)
            r14 = r14 | r3
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r7 = r11.f44796g
            boolean r3 = r8.C(r7)
            r14 = r14 | r3
            java.lang.Object r3 = r8.A()
            if (r14 != 0) goto L15b
            if (r3 != r15) goto L15d
        L15b:
            r3 = r2
            goto L161
        L15d:
            r10 = r3
            r3 = r2
            r2 = r10
            goto L169
        L161:
            com.apple.android.music.library3.s r2 = new com.apple.android.music.library3.s
            r2.<init>(r3, r4, r5, r6, r7)
            r8.t(r2)
        L169:
            oi.a r2 = (p308oi.a) r2
            r8.J()
            r14 = -1354213966(0xffffffffaf4855b2, float:-1.8220339E-10)
            r8.P(r14)
            boolean r14 = r8.C(r5)
            boolean r6 = r8.c(r4)
            r14 = r14 | r6
            boolean r6 = r8.O(r13)
            r14 = r14 | r6
            java.lang.Object r6 = r8.A()
            if (r14 != 0) goto L18a
            if (r6 != r15) goto L192
        L18a:
            com.apple.android.music.library3.t r6 = new com.apple.android.music.library3.t
            r6.<init>(r5, r13, r4)
            r8.t(r6)
        L192:
            r5 = r6
            oi.a r5 = (p308oi.a) r5
            r8.J()
            r9 = r12 & 14
            oi.a<kotlin.Unit> r11 = r11.f44793d
            r7 = r0
            r6 = r4
            r4 = r2
            r2 = r3
            r3 = r11
            com.apple.android.music.library3.librarypin.LibraryPinKt.b(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r8.u()
        L1a7:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L1aa:
            Nj.K.g()
            r11 = 0
            throw r11
    }
}
