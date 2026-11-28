package com.apple.android.music.library3;

import android.view.View;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3690i implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f44640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f44641c;

    public /* synthetic */ C3690i(LibraryComposeContentFragment libraryComposeContentFragment, InterfaceC7000t0 interfaceC7000t0) {
        this.f44639a = 0;
        this.f44640b = libraryComposeContentFragment;
        this.f44641c = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f44640b;
        Object obj4 = this.f44641c;
        switch (this.f44639a) {
            case 0:
                MediaEntity mediaEntity = (MediaEntity) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i10 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
                LibraryState libraryState = (LibraryState) ((InterfaceC7000t0) obj4).getValue();
                LibraryState libraryState2 = LibraryState.LIBRARY_EDIT_PINS;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj3;
                if (libraryState == libraryState2 && libraryComposeContentFragment.getLibraryViewModel().getCurrentLibraryState() == libraryState2) {
                    LibraryViewModel libraryViewModel = libraryComposeContentFragment.getLibraryViewModel();
                    LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(LibraryState.NORMAL);
                    kotlin.jvm.internal.l.f(stateGenerateState, "generateState(...)");
                    libraryViewModel.notifyModeChanged(stateGenerateState);
                }
                libraryComposeContentFragment.setPlayActivityFeatureName("library / recently_added");
                C3492t0 c3492t0 = libraryComposeContentFragment.f44384M;
                if (c3492t0 != null) {
                    View viewRequireView = libraryComposeContentFragment.requireView();
                    kotlin.jvm.internal.l.f(viewRequireView, "requireView(...)");
                    c3492t0.j(mediaEntity, viewRequireView, iIntValue, null);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                com.apple.android.music.ui.modal.U.a((com.apple.android.music.ui.modal.V) obj3, (p308oi.a) obj4, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            default:
                ((Integer) obj2).getClass();
                O0.i iVar = (O0.i) obj3;
                p311p0.c0.a(iVar, (H0.h) obj4, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(49));
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C3690i(Object obj, InterfaceC2826f interfaceC2826f, int i10, int i11) {
        this.f44639a = i11;
        this.f44640b = obj;
        this.f44641c = interfaceC2826f;
    }
}
