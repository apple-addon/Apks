package com.apple.android.music.library.fragments;

import androidx.viewpager.widget.ViewPager;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12744d0 implements ViewPager.InterfaceC9524j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryShowsDetailBaseFragment f45219a;

    public C12744d0(LibraryShowsDetailBaseFragment libraryShowsDetailBaseFragment) {
        this.f45219a = libraryShowsDetailBaseFragment;
    }

    @Override // androidx.viewpager.widget.ViewPager.InterfaceC9524j
    /* JADX INFO: renamed from: c */
    public final void mo13902c(int i10) {
        String str;
        LibraryShowsDetailBaseFragment libraryShowsDetailBaseFragment = this.f45219a;
        libraryShowsDetailBaseFragment.f45160b.getClass();
        if (i10 != 0) {
            str = i10 != 1 ? null : "movies";
        } else {
            str = "episodes";
        }
        libraryShowsDetailBaseFragment.pushPlayActivityFeatureName(str);
        libraryShowsDetailBaseFragment.onFragmentChange(false);
    }

    @Override // androidx.viewpager.widget.ViewPager.InterfaceC9524j
    /* JADX INFO: renamed from: b */
    public final void mo13901b(int i10) {
    }

    @Override // androidx.viewpager.widget.ViewPager.InterfaceC9524j
    /* JADX INFO: renamed from: a */
    public final void mo13900a(float f10, int i10, int i11) {
    }
}
