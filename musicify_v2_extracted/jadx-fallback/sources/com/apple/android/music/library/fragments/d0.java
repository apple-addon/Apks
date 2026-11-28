package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 implements androidx.viewpager.widget.ViewPager.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment f43993a;

    public d0(com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f43993a = r1
            return
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public final void a(float r1, int r2, int r3) {
            r0 = this;
            return
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public final void b(int r1) {
            r0 = this;
            return
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public final void c(int r2) {
            r1 = this;
            com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment r1 = r1.f43993a
            com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment$a r0 = r1.f43934b
            r0.getClass()
            if (r2 == 0) goto L11
            r0 = 1
            if (r2 == r0) goto Le
            r2 = 0
            goto L13
        Le:
            java.lang.String r2 = "movies"
            goto L13
        L11:
            java.lang.String r2 = "episodes"
        L13:
            r1.pushPlayActivityFeatureName(r2)
            r2 = 0
            r1.onFragmentChange(r2)
            return
    }
}
