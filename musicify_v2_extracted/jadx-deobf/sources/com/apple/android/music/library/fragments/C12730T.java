package com.apple.android.music.library.fragments;

import com.apple.android.music.p586ui.modal.C15390O0;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p508Yb.AbstractC7972f;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12730T implements InterfaceC21233l<C15390O0, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryPinsFragment f45187a;

    public C12730T(LibraryPinsFragment libraryPinsFragment) {
        this.f45187a = libraryPinsFragment;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C15390O0 c15390o0) {
        C15390O0 submenuActions = c15390o0;
        C19981l.m26525g(submenuActions, "submenuActions");
        LibraryPinsFragment libraryPinsFragment = this.f45187a;
        AbstractC7972f.dismissModalBottomSheet$default(libraryPinsFragment, null, 1, null);
        int i10 = LibraryPinsFragment.f45101Q;
        libraryPinsFragment.showModalBottomSheet(submenuActions);
        return Unit.f64582a;
    }
}
