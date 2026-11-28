package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14600b;

    public /* synthetic */ D(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f14599a = r2
            r0.f14600b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            r1 = 0
            r2 = 3
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r5 = 32
            r6 = 0
            java.lang.Object r7 = r0.f14600b
            int r0 = r0.f14599a
            switch(r0) {
                case 0: goto L19b;
                case 1: goto L18c;
                case 2: goto L12e;
                case 3: goto L11e;
                case 4: goto L113;
                case 5: goto Le2;
                case 6: goto Ld3;
                case 7: goto L60;
                case 8: goto L55;
                case 9: goto L24;
                default: goto L13;
            }
        L13:
            r0 = r19
            X0.e r0 = (X0.e) r0
            java.lang.String r1 = "$this$record"
            kotlin.jvm.internal.l.g(r0, r1)
            X0.c r7 = (X0.c) r7
            r7.Z1()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L24:
            r0 = r19
            X0.e r0 = (X0.e) r0
            X0.a$b r1 = r0.E1()
            V0.x r1 = r1.a()
            long r8 = r0.c()
            long r8 = r8 >> r5
            int r2 = (int) r8
            float r2 = java.lang.Float.intBitsToFloat(r2)
            int r2 = (int) r2
            long r8 = r0.c()
            long r3 = r3 & r8
            int r0 = (int) r3
            float r0 = java.lang.Float.intBitsToFloat(r0)
            int r0 = (int) r0
            android.graphics.drawable.Drawable r7 = (android.graphics.drawable.Drawable) r7
            r7.setBounds(r6, r6, r2, r0)
            android.graphics.Canvas r0 = V0.C2537c.b(r1)
            r7.draw(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L55:
            oi.p r7 = (p308oi.p) r7
            r0 = r19
            H.q r0 = (H.InterfaceC1183q) r0
            H.b0 r0 = com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt.c(r7, r0)
            return r0
        L60:
            r0 = r19
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$c r0 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.c) r0
            java.lang.String r3 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r7 = (com.apple.android.music.player.fragment.PlayerLyricsViewFragment) r7
            java.lang.String r11 = r0.f47120a
            boolean r3 = r0.f47122c
            int r12 = r0.f47121b
            if (r3 == 0) goto L9d
            J4.x r0 = r7.getMediaBrowser()
            if (r0 == 0) goto L99
            androidx.fragment.app.o r3 = r7.getParentFragment()
            androidx.lifecycle.C r3 = r3.getViewLifecycleOwner()
            if (r3 == 0) goto L8d
            androidx.lifecycle.x r3 = E.a.g(r3)
            com.apple.android.music.utils.m0 r4 = new com.apple.android.music.utils.m0
            r4.<init>(r0, r11, r12, r1)
            Nj.J0 r1 = Nj.C1699g.c(r3, r1, r1, r4, r2)
        L8d:
            if (r1 == 0) goto Ld0
            Dc.a r0 = new Dc.a
            r2 = 7
            r0.<init>(r2)
            r1.G(r0)
            goto Ld0
        L99:
            C3.C0993k.e()
            goto Ld0
        L9d:
            com.apple.android.music.player.fragment.S r14 = new com.apple.android.music.player.fragment.S
            r14.<init>(r7)
            q8.X4 r0 = r7.f46566l0
            androidx.recyclerview.widget.RecyclerView r13 = r0.f71504d0
            androidx.fragment.app.t r9 = r7.getActivity()
            androidx.lifecycle.C r10 = r7.getViewLifecycleOwner()
            java.lang.String r0 = "recycler"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r10, r0)
            if (r9 == 0) goto Ld0
            androidx.lifecycle.x r0 = E.a.g(r10)
            com.apple.android.music.utils.p0 r8 = new com.apple.android.music.utils.p0
            r15 = 0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            Nj.J0 r0 = Nj.C1699g.c(r0, r1, r1, r8, r2)
            I.h1 r1 = new I.h1
            r1.<init>(r2)
            r0.G(r1)
        Ld0:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Ld3:
            com.apple.android.music.library2.LibraryTabbedContentFragment r7 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r7
            r0 = r19
            android.view.MenuItem r0 = (android.view.MenuItem) r0
            boolean r0 = com.apple.android.music.library2.LibraryTabbedContentFragment.r1(r7, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        Le2:
            r0 = r19
            java.util.List r0 = (java.util.List) r0
            com.apple.android.music.common.views.EmojiSearchFragment r7 = (com.apple.android.music.common.views.EmojiSearchFragment) r7
            r0.size()
            java.lang.Object r2 = p042bi.v.e0(r6, r0)
            com.apple.android.music.data.emoji.db.entities.Emoji r2 = (com.apple.android.music.data.emoji.db.entities.Emoji) r2
            if (r2 == 0) goto Lf6
            r2.getName()
        Lf6:
            com.apple.android.music.common.views.X r2 = r7.f42299b
            if (r2 == 0) goto L10d
            r2.f42541e = r0
            r2.g()
            q8.w3 r0 = r7.f42298a
            if (r0 == 0) goto L10a
            androidx.recyclerview.widget.RecyclerView r0 = r0.f73736X
            if (r0 == 0) goto L10a
            r0.q0(r6)
        L10a:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L10d:
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.l.m(r0)
            throw r1
        L113:
            com.apple.android.music.common.BaseActivityFragment r7 = (com.apple.android.music.common.BaseActivityFragment) r7
            r0 = r19
            Ba.l0 r0 = (Ba.l0) r0
            kotlin.Unit r0 = com.apple.android.music.common.BaseActivityFragment.k1(r7, r0)
            return r0
        L11e:
            r0 = r19
            J9.a r0 = (J9.a) r0
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            r1 = 56
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r7 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r7
            r7.notifyActivityOfEvent(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L12e:
            r0 = r19
            m1.y0$a r0 = (m1.y0.a) r0
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            int r1 = r7.size()
            r2 = r6
        L139:
            if (r2 >= r1) goto L189
            java.lang.Object r8 = r7.get(r2)
            X.l r8 = (X.C2685l) r8
            int r9 = r8.l
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r9 == r10) goto L148
            goto L14d
        L148:
            java.lang.String r9 = "position() should be called first"
            R.d.a(r9)
        L14d:
            java.util.List<m1.y0> r9 = r8.f25316b
            int r10 = r9.size()
            r11 = r6
        L154:
            if (r11 >= r10) goto L184
            java.lang.Object r12 = r9.get(r11)
            m1.y0 r12 = (p252m1.y0) r12
            int r13 = r11 * 2
            int[] r14 = r8.f25324j
            r15 = r14[r13]
            int r13 = r13 + 1
            r13 = r14[r13]
            long r14 = (long) r15
            long r14 = r14 << r5
            r16 = r3
            long r3 = (long) r13
            long r3 = r3 & r16
            long r3 = r3 | r14
            long r13 = r8.f25317c
            long r3 = O1.j.d(r3, r13)
            boolean r13 = r8.f25322h
            if (r13 == 0) goto L17c
            m1.y0.a.q(r0, r12, r3)
            goto L17f
        L17c:
            m1.y0.a.m(r0, r12, r3)
        L17f:
            int r11 = r11 + 1
            r3 = r16
            goto L154
        L184:
            r16 = r3
            int r2 = r2 + 1
            goto L139
        L189:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L18c:
            r0 = r19
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel r7 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel) r7
            kotlin.Unit r0 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.g(r7, r0)
            return r0
        L19b:
            r0 = r19
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "argName"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "source"
            android.os.Bundle r7 = (android.os.Bundle) r7
            kotlin.jvm.internal.l.g(r7, r1)
            boolean r0 = r7.containsKey(r0)
            r0 = r0 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
