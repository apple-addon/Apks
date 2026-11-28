package com.apple.android.music.library3;

import ai.InterfaceC8529f;
import android.view.View;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.p586ui.modal.C15400U;
import com.apple.android.music.p586ui.modal.C15402V;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p807p0.C21327c0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12989i implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45870a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f45871b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f45872c;

    public /* synthetic */ C12989i(LibraryComposeContentFragment libraryComposeContentFragment, InterfaceC25623t0 interfaceC25623t0) {
        this.f45870a = 0;
        this.f45871b = libraryComposeContentFragment;
        this.f45872c = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f45871b;
        Object obj4 = this.f45872c;
        switch (this.f45870a) {
            case 0:
                MediaEntity mediaEntity = (MediaEntity) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i10 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(mediaEntity, "mediaEntity");
                LibraryState libraryState = (LibraryState) ((InterfaceC25623t0) obj4).getValue();
                LibraryState libraryState2 = LibraryState.LIBRARY_EDIT_PINS;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj3;
                if (libraryState == libraryState2 && libraryComposeContentFragment.getLibraryViewModel().getCurrentLibraryState() == libraryState2) {
                    LibraryViewModel libraryViewModel = libraryComposeContentFragment.getLibraryViewModel();
                    LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(LibraryState.NORMAL);
                    C19981l.m26524f(stateGenerateState, "generateState(...)");
                    libraryViewModel.notifyModeChanged(stateGenerateState);
                }
                libraryComposeContentFragment.setPlayActivityFeatureName("library / recently_added");
                C11950t0 c11950t0 = libraryComposeContentFragment.f45613M;
                if (c11950t0 != null) {
                    View viewRequireView = libraryComposeContentFragment.requireView();
                    C19981l.m26524f(viewRequireView, "requireView(...)");
                    c11950t0.mo2719j(mediaEntity, viewRequireView, iIntValue, null);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                C15400U.m19252a((C15402V) obj3, (InterfaceC21222a) obj4, (InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
            default:
                ((Integer) obj2).getClass();
                InterfaceC4280i interfaceC4280i = (InterfaceC4280i) obj3;
                C21327c0.m28083a(interfaceC4280i, (C1852h) obj4, (InterfaceC25604n) obj, C13017o.m16738m(49));
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C12989i(Object obj, InterfaceC8529f interfaceC8529f, int i10, int i11) {
        this.f45870a = i11;
        this.f45871b = obj;
        this.f45872c = interfaceC8529f;
    }
}
