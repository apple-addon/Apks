package com.apple.android.music.library.fragments;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import com.apple.android.music.AppleMusicApplication;
import p638f9.C18423b;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12765v extends GridLayoutManager.AbstractC9388c {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f45264e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ LibraryDetailsPageFragment f45265f;

    public C12765v(LibraryDetailsPageFragment libraryDetailsPageFragment, int i10) {
        this.f45265f = libraryDetailsPageFragment;
        this.f45264e = i10;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC9388c
    /* JADX INFO: renamed from: f */
    public final int mo13363f(int i10) {
        Context contextM15193a;
        LibraryDetailsPageFragment libraryDetailsPageFragment = this.f45265f;
        if (!((C18423b) libraryDetailsPageFragment.f45030Y.f59541b).mo24581t(i10)) {
            return 1;
        }
        if (libraryDetailsPageFragment.getContext() != null) {
            contextM15193a = libraryDetailsPageFragment.getContext();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            contextM15193a = AppleMusicApplication.C10541a.m15193a();
        }
        return libraryDetailsPageFragment.m16477G1(this.f45264e, contextM15193a, libraryDetailsPageFragment.isTablet());
    }
}
