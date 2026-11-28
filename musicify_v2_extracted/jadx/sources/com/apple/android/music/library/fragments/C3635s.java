package com.apple.android.music.library.fragments;

import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.T0;
import com.apple.android.music.listennow.ListenNowFragment;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3635s implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivityFragment f44035b;

    public /* synthetic */ C3635s(BaseActivityFragment baseActivityFragment, int i10) {
        this.f44034a = i10;
        this.f44035b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        BaseActivityFragment baseActivityFragment = this.f44035b;
        switch (this.f44034a) {
            case 0:
                Boolean bool = (Boolean) obj;
                int i10 = LibraryDetailsPageFragment.f43795w0;
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) baseActivityFragment;
                libraryDetailsPageFragment.getClass();
                if (bool.booleanValue()) {
                    libraryDetailsPageFragment.f43809d0.e(true);
                } else {
                    libraryDetailsPageFragment.f43809d0.b();
                }
                libraryDetailsPageFragment.f43809d0.setVisibility(bool.booleanValue() ? 0 : 8);
                break;
            default:
                ListenNowFragment.x1((ListenNowFragment) baseActivityFragment, (T0) obj);
                break;
        }
    }
}
