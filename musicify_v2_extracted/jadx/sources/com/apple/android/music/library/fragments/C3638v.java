package com.apple.android.music.library.fragments;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import com.apple.android.music.AppleMusicApplication;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3638v extends GridLayoutManager.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f44038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LibraryDetailsPageFragment f44039f;

    public C3638v(LibraryDetailsPageFragment libraryDetailsPageFragment, int i10) {
        this.f44039f = libraryDetailsPageFragment;
        this.f44038e = i10;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.c
    public final int f(int i10) {
        Context contextA;
        LibraryDetailsPageFragment libraryDetailsPageFragment = this.f44039f;
        if (!((p120f9.b) libraryDetailsPageFragment.f43804Y.f57998b).t(i10)) {
            return 1;
        }
        if (libraryDetailsPageFragment.getContext() != null) {
            contextA = libraryDetailsPageFragment.getContext();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            contextA = AppleMusicApplication.a.a();
        }
        return libraryDetailsPageFragment.G1(this.f44038e, contextA, libraryDetailsPageFragment.isTablet());
    }
}
