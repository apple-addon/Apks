package com.apple.android.music.library.fragments;

import androidx.viewpager.widget.ViewPager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 implements ViewPager.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryShowsDetailBaseFragment f43993a;

    public d0(LibraryShowsDetailBaseFragment libraryShowsDetailBaseFragment) {
        this.f43993a = libraryShowsDetailBaseFragment;
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public final void c(int i10) {
        String str;
        LibraryShowsDetailBaseFragment libraryShowsDetailBaseFragment = this.f43993a;
        libraryShowsDetailBaseFragment.f43934b.getClass();
        if (i10 != 0) {
            str = i10 != 1 ? null : "movies";
        } else {
            str = "episodes";
        }
        libraryShowsDetailBaseFragment.pushPlayActivityFeatureName(str);
        libraryShowsDetailBaseFragment.onFragmentChange(false);
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public final void b(int i10) {
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public final void a(float f10, int i10, int i11) {
    }
}
