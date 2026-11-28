package com.apple.android.music.library.fragments;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import com.apple.android.music.AppleMusicApplication;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3639w extends GridLayoutManager.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f44040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LibraryDetailsPageFragment f44041f;

    public C3639w(LibraryDetailsPageFragment libraryDetailsPageFragment, int i10) {
        this.f44041f = libraryDetailsPageFragment;
        this.f44040e = i10;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.c
    public final int f(int i10) {
        Context contextA;
        LibraryDetailsPageFragment libraryDetailsPageFragment = this.f44041f;
        boolean zIsSubHeaderPosition = libraryDetailsPageFragment.f43810e0.isSubHeaderPosition(i10);
        int i11 = this.f44040e;
        if (!zIsSubHeaderPosition) {
            return (i11 == 2 && libraryDetailsPageFragment.isTablet()) ? 2 : 1;
        }
        if (libraryDetailsPageFragment.getContext() != null) {
            contextA = libraryDetailsPageFragment.getContext();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            contextA = AppleMusicApplication.a.a();
        }
        return libraryDetailsPageFragment.G1(i11, contextA, libraryDetailsPageFragment.isTablet());
    }
}
