package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List f80339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f80340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p337q7.k f80341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f80342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p337q7.j f80343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ck.r0 f80344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f80345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f80346h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p069d1.a f80347j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f80348k;
    public final /* synthetic */ p308oi.l l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6995q0 f80349x;

    public A(java.util.List r1, com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2, p337q7.k r3, p506z0.InterfaceC7000t0 r4, p337q7.j r5, Ck.r0 r6, p308oi.a r7, p308oi.a r8, p069d1.a r9, p506z0.InterfaceC7000t0 r10, p308oi.l r11, p506z0.InterfaceC6995q0 r12) {
            r0 = this;
            r0.<init>()
            r0.f80339a = r1
            r0.f80340b = r2
            r0.f80341c = r3
            r0.f80342d = r4
            r0.f80343e = r5
            r0.f80344f = r6
            r0.f80345g = r7
            r0.f80346h = r8
            r0.f80347j = r9
            r0.f80348k = r10
            r0.l = r11
            r0.f80349x = r12
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r18, java.lang.Integer r19, p506z0.InterfaceC6988n r20, java.lang.Integer r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            U.d r1 = (U.InterfaceC2404d) r1
            r2 = r19
            java.lang.Number r2 = (java.lang.Number) r2
            int r6 = r2.intValue()
            r15 = r20
            z0.n r15 = (p506z0.InterfaceC6988n) r15
            r2 = r21
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = r2 & 6
            if (r3 != 0) goto L29
            boolean r3 = r15.O(r1)
            if (r3 == 0) goto L26
            r3 = 4
            goto L27
        L26:
            r3 = 2
        L27:
            r3 = r3 | r2
            goto L2a
        L29:
            r3 = r2
        L2a:
            r2 = r2 & 48
            if (r2 != 0) goto L3a
            boolean r2 = r15.e(r6)
            if (r2 == 0) goto L37
            r2 = 32
            goto L39
        L37:
            r2 = 16
        L39:
            r3 = r3 | r2
        L3a:
            r2 = r3 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            r7 = 0
            if (r2 == r5) goto L43
            r2 = 1
            goto L44
        L43:
            r2 = r7
        L44:
            r5 = r3 & 1
            boolean r2 = r15.s(r5, r2)
            if (r2 == 0) goto L135
            java.util.List r2 = r0.f80339a
            java.lang.Object r2 = r2.get(r6)
            r5 = r3 & 126(0x7e, float:1.77E-43)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r8 = -1327379251(0xffffffffb0e1cccd, float:-1.6429113E-9)
            r15.P(r8)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r8 = r0.f80340b
            J9.a r8 = r8.getPlaylistSession()
            if (r8 == 0) goto L6d
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r8.k(r2)
            goto L6e
        L6d:
            r8 = 0
        L6e:
            r9 = -458456373(0xffffffffe4ac82cb, float:-2.5458117E22)
            r15.P(r9)
            if (r8 == 0) goto L12e
            r9 = -458454333(0xffffffffe4ac8ac3, float:-2.546271E22)
            r15.P(r9)
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            O0.i$a r10 = O0.i.a.f14365a
            if (r6 != 0) goto La2
            r11 = -458452073(0xffffffffe4ac9397, float:-2.54678E22)
            r15.P(r11)
            java.lang.Object r11 = r15.A()
            if (r11 != r9) goto L99
            Ki.n r11 = new Ki.n
            z0.q0 r12 = r0.f80349x
            r13 = 4
            r11.<init>(r12, r13)
            r15.t(r11)
        L99:
            oi.l r11 = (p308oi.l) r11
            r15.J()
            O0.i r10 = p252m1.C5460n0.a(r10, r11)
        La2:
            r15.J()
            r11 = r3
            q7.k r3 = r0.f80341c
            z0.t0 r12 = r0.f80342d
            boolean r13 = r3.f69510a
            if (r13 != 0) goto Lba
            java.lang.Object r14 = r12.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r4 = com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING
            if (r14 != r4) goto Lb7
            goto Lba
        Lb7:
            r4 = r12
            r12 = r7
            goto Lbc
        Lba:
            r4 = r12
            r12 = 1
        Lbc:
            if (r13 != 0) goto Lc9
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r13 = com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING
            if (r4 != r13) goto Lc7
            goto Lc9
        Lc7:
            r13 = r7
            goto Lca
        Lc9:
            r13 = 1
        Lca:
            r4 = -458430012(0xffffffffe4ace9c4, float:-2.5517477E22)
            r15.P(r4)
            oi.a r4 = r0.f80346h
            boolean r7 = r15.O(r4)
            java.lang.Object r14 = r15.A()
            if (r7 != 0) goto Lde
            if (r14 != r9) goto Le7
        Lde:
            Ri.h r14 = new Ri.h
            r7 = 1
            r14.<init>(r4, r7)
            r15.t(r14)
        Le7:
            oi.a r14 = (p308oi.a) r14
            r15.J()
            r4 = -458424279(0xffffffffe4ad0029, float:-2.5530386E22)
            r15.P(r4)
            z0.t0 r4 = r0.f80348k
            boolean r7 = r15.O(r4)
            r18 = r1
            java.lang.Object r1 = r15.A()
            if (r7 != 0) goto L102
            if (r1 != r9) goto L10b
        L102:
            Ri.j r1 = new Ri.j
            r7 = 2
            r1.<init>(r4, r7)
            r15.t(r1)
        L10b:
            oi.a r1 = (p308oi.a) r1
            r15.J()
            r4 = r11 & 14
            int r5 = r5 << 15
            r7 = 3670016(0x380000, float:5.142788E-39)
            r5 = r5 & r7
            r16 = r4 | r5
            Ck.r0 r4 = r0.f80344f
            r7 = r8
            oi.a r8 = r0.f80345g
            r5 = r2
            q7.j r2 = r0.f80343e
            r11 = r1
            r1 = r10
            d1.a r10 = r0.f80347j
            oi.l r0 = r0.l
            r9 = r14
            r14 = r0
            r0 = r18
            p453w7.W.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L12e:
            r15.J()
            r15.J()
            goto L138
        L135:
            r15.I()
        L138:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
