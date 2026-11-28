package com.apple.android.music.library.fragments;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import com.apple.android.music.AppleMusicApplication;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12766w extends GridLayoutManager.AbstractC9388c {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f45266e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ LibraryDetailsPageFragment f45267f;

    public C12766w(LibraryDetailsPageFragment libraryDetailsPageFragment, int i10) {
        this.f45267f = libraryDetailsPageFragment;
        this.f45266e = i10;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC9388c
    /* JADX INFO: renamed from: f */
    public final int mo13363f(int i10) {
        Context contextM15193a;
        LibraryDetailsPageFragment libraryDetailsPageFragment = this.f45267f;
        boolean zIsSubHeaderPosition = libraryDetailsPageFragment.f45036e0.isSubHeaderPosition(i10);
        int i11 = this.f45266e;
        if (!zIsSubHeaderPosition) {
            return (i11 == 2 && libraryDetailsPageFragment.isTablet()) ? 2 : 1;
        }
        if (libraryDetailsPageFragment.getContext() != null) {
            contextM15193a = libraryDetailsPageFragment.getContext();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            contextM15193a = AppleMusicApplication.C10541a.m15193a();
        }
        return libraryDetailsPageFragment.m16477G1(i11, contextM15193a, libraryDetailsPageFragment.isTablet());
    }
}
