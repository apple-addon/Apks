package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryShowsDetailBaseFragment extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.common.views.ViewPagerSlidingTab f43933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment.a f43934b;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.fragment.app.L {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f43935g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment f43936h;

        public a(com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment r1, androidx.fragment.app.G r2) {
                r0 = this;
                r0.f43936h = r1
                r0.<init>(r2)
                r1 = 2
                r0.f43935g = r1
                return
        }

        @Override // p491y5.a
        public final int c() {
                r0 = this;
                int r0 = r0.f43935g
                return r0
        }

        @Override // p491y5.a
        public final java.lang.String e(int r1) {
                r0 = this;
                com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment r0 = r0.f43936h
                if (r1 != 0) goto Lc
                r1 = 2132019723(0x7f140a0b, float:1.9677789E38)
                java.lang.String r0 = r0.getString(r1)
                return r0
            Lc:
                r1 = 2132018948(0x7f140704, float:1.9676217E38)
                java.lang.String r0 = r0.getString(r1)
                return r0
        }
    }

    public LibraryShowsDetailBaseFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 2131689482(0x7f0f000a, float:1.900798E38)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            super.onCreateView(r2, r3, r4)
            r4 = 2131558970(0x7f0d023a, float:1.874327E38)
            r0 = 0
            android.view.View r2 = r2.inflate(r4, r3, r0)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r1.rootView = r2
            r3 = 2131363982(0x7f0a088e, float:1.8347788E38)
            android.view.View r3 = r2.findViewById(r3)
            androidx.viewpager.widget.ViewPager r3 = (androidx.viewpager.widget.ViewPager) r3
            r4 = 2131363984(0x7f0a0890, float:1.8347792E38)
            android.view.View r2 = r2.findViewById(r4)
            com.apple.android.music.common.views.ViewPagerSlidingTab r2 = (com.apple.android.music.common.views.ViewPagerSlidingTab) r2
            r1.f43933a = r2
            r4 = 1
            r2.setNonAlphaUnselectedTab(r4)
            com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment$a r2 = r1.f43934b
            if (r2 != 0) goto L36
            com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment$a r2 = new com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment$a
            androidx.fragment.app.G r0 = r1.getChildFragmentManager()
            r2.<init>(r1, r0)
            r1.f43934b = r2
        L36:
            com.apple.android.music.library.fragments.d0 r2 = new com.apple.android.music.library.fragments.d0
            r2.<init>(r1)
            r3.b(r2)
            y5.a r2 = r3.getAdapter()
            if (r2 != 0) goto L5d
            com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment$a r2 = r1.f43934b
            if (r2 == 0) goto L5d
            r3.setAdapter(r2)
            com.apple.android.music.common.views.ViewPagerSlidingTab r2 = r1.f43933a
            r2.setViewPager(r3)
            com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment$a r2 = r1.f43934b
            int r2 = r2.f43935g
            if (r2 > r4) goto L5d
            com.apple.android.music.common.views.ViewPagerSlidingTab r2 = r1.f43933a
            r3 = 8
            r2.setVisibility(r3)
        L5d:
            com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment$a r2 = r1.f43934b
            r2.getClass()
            java.lang.String r2 = "episodes"
            r1.pushPlayActivityFeatureName(r2)
            android.os.Bundle r2 = r1.getArguments()
            java.lang.String r3 = "num"
            r2.getInt(r3)
            android.os.Bundle r2 = r1.getArguments()
            java.lang.String r3 = "intent_key_library_detail_title"
            r2.getString(r3)
            android.view.ViewGroup r1 = r1.rootView
            return r1
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r3) {
            r2 = this;
            int r0 = r3.getItemId()
            r1 = 2131363532(0x7f0a06cc, float:1.8346875E38)
            if (r0 != r1) goto Le
            r3 = 1
            r2.setIsShowLibrarySectionEditMode(r3)
            return r3
        Le:
            boolean r2 = super.onOptionsItemSelected(r3)
            return r2
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(android.view.Menu r2) {
            r1 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto L23
            boolean r0 = r1.isDownloadedMusicMode()
            if (r0 != 0) goto L23
            androidx.fragment.app.t r1 = r1.getActivity()
            boolean r1 = com.apple.android.music.utils.f1.j(r1)
            if (r1 == 0) goto L23
            r1 = 2131363532(0x7f0a06cc, float:1.8346875E38)
            android.view.MenuItem r1 = r2.findItem(r1)
            if (r1 == 0) goto L23
            r2 = 1
            r1.setVisible(r2)
        L23:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r1, android.os.Bundle r2) {
            r0 = this;
            super.onViewCreated(r1, r2)
            com.apple.android.music.library.fragments.h r1 = com.apple.android.music.library.fragments.C3625h.f44011a
            android.view.View r0 = r0.getView()
            if (r0 == 0) goto L20
            r1 = 2131362804(0x7f0a03f4, float:1.8345399E38)
            android.view.View r0 = r0.findViewById(r1)
            androidx.compose.ui.platform.ComposeView r0 = (androidx.compose.ui.platform.ComposeView) r0
            if (r0 == 0) goto L20
            p1.i1$c r1 = p1.i1.c.f67935a
            r0.setViewCompositionStrategy(r1)
            H0.h r1 = com.apple.android.music.library.fragments.C3618a.f43980b
            r0.setContent(r1)
        L20:
            return
    }
}
