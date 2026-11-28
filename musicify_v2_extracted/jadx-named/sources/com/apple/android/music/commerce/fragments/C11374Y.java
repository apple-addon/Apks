package com.apple.android.music.commerce.fragments;

import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library2.C12865o;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11374Y implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41388a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f41389b;

    public /* synthetic */ C11374Y(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f41388a = i10;
        this.f41389b = componentCallbacksC9028o;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f41389b;
        switch (this.f41388a) {
            case 0:
                Integer num = (Integer) obj;
                WelcomeUpsellFragment welcomeUpsellFragment = (WelcomeUpsellFragment) componentCallbacksC9028o;
                if (num != null && num.intValue() == 0) {
                    welcomeUpsellFragment.showLoader(false, false);
                }
                if (num != null && num.intValue() == 1) {
                    welcomeUpsellFragment.showLoader(true, false);
                }
                break;
            case 1:
                LibraryState libraryState = (LibraryState) obj;
                int i10 = LibraryPinsFragment.f45101Q;
                LibraryPinsFragment libraryPinsFragment = (LibraryPinsFragment) componentCallbacksC9028o;
                if (libraryPinsFragment.m16518z1().getCurrentLibraryState() != libraryState) {
                    libraryPinsFragment.m16518z1().setCurrentLibraryState(libraryState);
                    libraryPinsFragment.loadData();
                }
                break;
            default:
                List recents = (List) obj;
                int i11 = LibraryRecyclerContentFragment.f45328d0;
                C19981l.m26525g(recents, "recents");
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) componentCallbacksC9028o;
                libraryRecyclerContentFragment.showLoader(false);
                libraryRecyclerContentFragment.m16043t1(new C12865o(libraryRecyclerContentFragment, libraryRecyclerContentFragment.getLibraryViewModel().getTitlesLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getHeadersLiveResult().getValue(), recents, libraryRecyclerContentFragment.getLibraryViewModel().getBannerProgressLiveResult().getValue(), libraryRecyclerContentFragment.m16630y1().getActionBannerLiveResult().getValue()));
                break;
        }
    }
}
