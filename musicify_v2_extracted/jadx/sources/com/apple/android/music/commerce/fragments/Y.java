package com.apple.android.music.commerce.fragments;

import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library2.C3657o;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Y implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f40206b;

    public /* synthetic */ Y(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f40205a = i10;
        this.f40206b = componentCallbacksC2867o;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f40206b;
        switch (this.f40205a) {
            case 0:
                Integer num = (Integer) obj;
                WelcomeUpsellFragment welcomeUpsellFragment = (WelcomeUpsellFragment) componentCallbacksC2867o;
                if (num != null && num.intValue() == 0) {
                    welcomeUpsellFragment.showLoader(false, false);
                }
                if (num != null && num.intValue() == 1) {
                    welcomeUpsellFragment.showLoader(true, false);
                }
                break;
            case 1:
                LibraryState libraryState = (LibraryState) obj;
                int i10 = LibraryPinsFragment.f43875Q;
                LibraryPinsFragment libraryPinsFragment = (LibraryPinsFragment) componentCallbacksC2867o;
                if (libraryPinsFragment.z1().getCurrentLibraryState() != libraryState) {
                    libraryPinsFragment.z1().setCurrentLibraryState(libraryState);
                    libraryPinsFragment.loadData();
                }
                break;
            default:
                List recents = (List) obj;
                int i11 = LibraryRecyclerContentFragment.f44101d0;
                kotlin.jvm.internal.l.g(recents, "recents");
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) componentCallbacksC2867o;
                libraryRecyclerContentFragment.showLoader(false);
                libraryRecyclerContentFragment.t1(new C3657o(libraryRecyclerContentFragment, libraryRecyclerContentFragment.getLibraryViewModel().getTitlesLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getHeadersLiveResult().getValue(), recents, libraryRecyclerContentFragment.getLibraryViewModel().getBannerProgressLiveResult().getValue(), libraryRecyclerContentFragment.y1().getActionBannerLiveResult().getValue()));
                break;
        }
    }
}
