package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38997a;

    public S1(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f38997a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r20, java.lang.Integer r21) {
            r19 = this;
            r0 = 1
            r1 = 0
            r2 = 3
            r8 = r20
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            r3 = r21
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & r2
            r4 = 2
            if (r3 != r4) goto L1f
            boolean r3 = r8.j()
            if (r3 != 0) goto L1a
            goto L1f
        L1a:
            r8.I()
            goto L242
        L1f:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r3 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            r3 = r19
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r3 = r3.f38997a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r4 = r3.B1()
            androidx.lifecycle.H r4 = r4.getObservablePlaylist()
            z0.t0 r4 = com.apple.android.music.library3.librarypin.j.g(r4, r8)
            r5 = 1748485991(0x6837c767, float:3.4714856E24)
            r8.P(r5)
            java.lang.Object r5 = r4.getValue()
            com.apple.android.music.mediaapi.models.Playlist r5 = (com.apple.android.music.mediaapi.models.Playlist) r5
            r6 = 0
            if (r5 == 0) goto L45
            java.lang.String r5 = r5.getId()
            goto L46
        L45:
            r5 = r6
        L46:
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 == 0) goto L50
            int r5 = r5.length()
            if (r5 != 0) goto L62
        L50:
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.mediaapi.models.Playlist r4 = (com.apple.android.music.mediaapi.models.Playlist) r4
            if (r4 == 0) goto L5d
            java.lang.Long r4 = r4.getPersistentId()
            goto L5e
        L5d:
            r4 = r6
        L5e:
            if (r4 != 0) goto L62
            r5 = r6
            goto L82
        L62:
            r4 = 1748491572(0x6837dd34, float:3.4730942E24)
            r8.P(r4)
            boolean r4 = r8.C(r3)
            java.lang.Object r5 = r8.A()
            if (r4 != 0) goto L74
            if (r5 != r7) goto L7d
        L74:
            G5.f r5 = new G5.f
            r4 = 6
            r5.<init>(r3, r4)
            r8.t(r5)
        L7d:
            oi.a r5 = (p308oi.a) r5
            r8.J()
        L82:
            r8.J()
            Ba.C r4 = Ba.C.f988a
            r9 = -1246975622(0xffffffffb5aca97a, float:-1.2864323E-6)
            r8.P(r9)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r9 = r3.B1()
            androidx.lifecycle.H r9 = r9.getObservablePlaylist()
            z0.t0 r9 = com.apple.android.music.library3.librarypin.j.g(r9, r8)
            java.lang.Object r10 = r9.getValue()
            com.apple.android.music.mediaapi.models.Playlist r10 = (com.apple.android.music.mediaapi.models.Playlist) r10
            if (r10 == 0) goto La6
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r10.getLibraryAttributes()
            goto La7
        La6:
            r10 = r6
        La7:
            boolean r11 = r10 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r11 == 0) goto Lae
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r10 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r10
            goto Laf
        Lae:
            r10 = r6
        Laf:
            java.lang.Object r11 = r9.getValue()
            com.apple.android.music.mediaapi.models.Playlist r11 = (com.apple.android.music.mediaapi.models.Playlist) r11
            if (r11 == 0) goto Lba
            r11.getTitle()
        Lba:
            if (r10 == 0) goto Lbf
            r10.isOwner()
        Lbf:
            java.lang.Object r11 = r9.getValue()
            com.apple.android.music.mediaapi.models.Playlist r11 = (com.apple.android.music.mediaapi.models.Playlist) r11
            if (r11 == 0) goto Lca
            r11.isCollaborated()
        Lca:
            boolean r11 = com.apple.android.music.utils.C4153i.t()
            if (r11 == 0) goto L103
            android.content.Context r11 = r3.requireContext()
            java.lang.String r12 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r11, r12)
            boolean r11 = com.apple.android.music.utils.C4153i.y(r11)
            if (r11 != 0) goto L103
            if (r10 == 0) goto Lf3
            boolean r11 = r10.isOwner()
            if (r11 != r0) goto Lf3
            boolean r11 = r10.isSmart()
            if (r11 != 0) goto Lf3
            boolean r10 = r10.isSmartGenius()
            if (r10 == 0) goto L101
        Lf3:
            java.lang.Object r10 = r9.getValue()
            com.apple.android.music.mediaapi.models.Playlist r10 = (com.apple.android.music.mediaapi.models.Playlist) r10
            if (r10 == 0) goto L103
            boolean r10 = r10.hasValidCollaboration()
            if (r10 != r0) goto L103
        L101:
            r10 = r0
            goto L104
        L103:
            r10 = r1
        L104:
            r11 = 1408620353(0x53f5d741, float:2.1117567E12)
            r8.P(r11)
            if (r10 == 0) goto L141
            java.lang.Object r11 = r9.getValue()
            com.apple.android.music.mediaapi.models.Playlist r11 = (com.apple.android.music.mediaapi.models.Playlist) r11
            if (r11 == 0) goto L119
            java.lang.String r11 = r11.getId()
            goto L11a
        L119:
            r11 = r6
        L11a:
            r12 = 1408622389(0x53f5df35, float:2.1120236E12)
            r8.P(r12)
            boolean r12 = r8.C(r3)
            boolean r13 = r8.O(r9)
            r12 = r12 | r13
            java.lang.Object r13 = r8.A()
            if (r12 != 0) goto L131
            if (r13 != r7) goto L139
        L131:
            com.apple.android.music.collection.mediaapi.fragment.J1 r13 = new com.apple.android.music.collection.mediaapi.fragment.J1
            r13.<init>(r3, r1, r9)
            r8.t(r13)
        L139:
            oi.l r13 = (p308oi.l) r13
            r8.J()
            p506z0.V.c(r11, r13, r8)
        L141:
            r8.J()
            z0.J r11 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r11 = r8.y(r11)
            android.content.res.Resources r11 = (android.content.res.Resources) r11
            java.lang.Object r12 = r9.getValue()
            com.apple.android.music.mediaapi.models.Playlist r12 = (com.apple.android.music.mediaapi.models.Playlist) r12
            if (r12 == 0) goto L159
            java.lang.String r12 = r12.getId()
            goto L15a
        L159:
            r12 = r6
        L15a:
            if (r12 == 0) goto L162
            int r12 = r12.length()
            if (r12 != 0) goto L163
        L162:
            r1 = r0
        L163:
            r12 = 1408638796(0x53f61f4c, float:2.114174E12)
            r8.P(r12)
            boolean r12 = r8.c(r10)
            boolean r1 = r8.c(r1)
            r1 = r1 | r12
            boolean r12 = r8.O(r11)
            r1 = r1 | r12
            java.lang.Object r12 = r8.A()
            if (r1 != 0) goto L17f
            if (r12 != r7) goto L22f
        L17f:
            F7.k r1 = new F7.k
            r1.<init>(r2)
            ai.t r1 = p020ai.l.b(r1)
            java.lang.String r7 = "getString(...)"
            if (r10 == 0) goto L1e0
            java.lang.Object r10 = r1.getValue()
            java.util.List r10 = (java.util.List) r10
            Ba.C$d r12 = new Ba.C$d
            r13 = 2132017971(0x7f140333, float:1.9674235E38)
            java.lang.String r13 = r11.getString(r13)
            kotlin.jvm.internal.l.f(r13, r7)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r14 = r3.B1()
            boolean r15 = r14.getHasPendingInvitees()
            if (r15 == 0) goto L1ac
            r14 = 2131231744(0x7f080400, float:1.8079578E38)
            goto L1bf
        L1ac:
            com.apple.android.music.mediaapi.models.Playlist r14 = r14.getData()
            if (r14 == 0) goto L1bc
            boolean r14 = r14.isCollaborated()
            if (r14 != 0) goto L1bc
            r14 = 2131231745(0x7f080401, float:1.807958E38)
            goto L1bf
        L1bc:
            r14 = 2131231743(0x7f0803ff, float:1.8079576E38)
        L1bf:
            boolean r15 = r3.O1()
            if (r15 == 0) goto L1cd
            U5.G r15 = new U5.G
            r15.<init>(r3, r0)
            r16 = r15
            goto L1cf
        L1cd:
            r16 = r6
        L1cf:
            F7.m r0 = new F7.m
            r15 = 5
            r0.<init>(r3, r15)
            r18 = 4
            r15 = 0
            r17 = r0
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r10.add(r12)
        L1e0:
            java.lang.Object r0 = r9.getValue()
            com.apple.android.music.mediaapi.models.Playlist r0 = (com.apple.android.music.mediaapi.models.Playlist) r0
            if (r0 == 0) goto L1ed
            java.lang.String r0 = r0.getId()
            goto L1ee
        L1ed:
            r0 = r6
        L1ee:
            if (r0 == 0) goto L21e
            int r0 = r0.length()
            if (r0 != 0) goto L1f7
            goto L21e
        L1f7:
            java.lang.Object r0 = r1.getValue()
            java.util.List r0 = (java.util.List) r0
            Ba.C$d r12 = new Ba.C$d
            r9 = 2132019620(0x7f1409a4, float:1.967758E38)
            java.lang.String r13 = r11.getString(r9)
            kotlin.jvm.internal.l.f(r13, r7)
            F7.n r7 = new F7.n
            r7.<init>(r3, r2)
            r14 = 2131231957(0x7f0804d5, float:1.808001E38)
            r18 = 12
            r15 = 0
            r16 = 0
            r17 = r7
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r0.add(r12)
        L21e:
            boolean r0 = r1.isInitialized()
            if (r0 == 0) goto L22b
            java.lang.Object r0 = r1.getValue()
            r6 = r0
            java.util.List r6 = (java.util.List) r6
        L22b:
            r8.t(r6)
            r12 = r6
        L22f:
            java.util.List r12 = (java.util.List) r12
            r8.J()
            r8.J()
            r9 = 24576(0x6000, float:3.4438E-41)
            r10 = 12
            r6 = 0
            r7 = 0
            r3 = r4
            r4 = r12
            r3.a(r4, r5, r6, r7, r8, r9, r10)
        L242:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
