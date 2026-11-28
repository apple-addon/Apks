package com.apple.android.music.library.fragments;

import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.listennow.ListenNowFragment;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12762s implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45260a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivityFragment f45261b;

    public /* synthetic */ C12762s(BaseActivityFragment baseActivityFragment, int i10) {
        this.f45260a = i10;
        this.f45261b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        BaseActivityFragment baseActivityFragment = this.f45261b;
        switch (this.f45260a) {
            case 0:
                Boolean bool = (Boolean) obj;
                int i10 = LibraryDetailsPageFragment.f45021w0;
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) baseActivityFragment;
                libraryDetailsPageFragment.getClass();
                if (bool.booleanValue()) {
                    libraryDetailsPageFragment.f45035d0.m16163e(true);
                } else {
                    libraryDetailsPageFragment.f45035d0.m16160b();
                }
                libraryDetailsPageFragment.f45035d0.setVisibility(bool.booleanValue() ? 0 : 8);
                break;
            default:
                ListenNowFragment.m16824x1((ListenNowFragment) baseActivityFragment, (C11590T0) obj);
                break;
        }
    }
}
