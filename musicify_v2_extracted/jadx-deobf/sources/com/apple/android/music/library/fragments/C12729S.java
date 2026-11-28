package com.apple.android.music.library.fragments;

import kotlin.Unit;
import p508Yb.AbstractC7972f;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12729S implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryPinsFragment f45186a;

    public C12729S(LibraryPinsFragment libraryPinsFragment) {
        this.f45186a = libraryPinsFragment;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        AbstractC7972f.dismissModalBottomSheet$default(this.f45186a, null, 1, null);
        return Unit.f64582a;
    }
}
