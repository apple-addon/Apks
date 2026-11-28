package com.apple.android.music.library.fragments;

import com.apple.android.music.ui.modal.O0;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T implements p308oi.l<O0, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryPinsFragment f43961a;

    public T(LibraryPinsFragment libraryPinsFragment) {
        this.f43961a = libraryPinsFragment;
    }

    @Override // p308oi.l
    public final Unit invoke(O0 o10) {
        O0 submenuActions = o10;
        kotlin.jvm.internal.l.g(submenuActions, "submenuActions");
        LibraryPinsFragment libraryPinsFragment = this.f43961a;
        Yb.f.dismissModalBottomSheet$default(libraryPinsFragment, null, 1, null);
        int i10 = LibraryPinsFragment.f43875Q;
        libraryPinsFragment.showModalBottomSheet(submenuActions);
        return Unit.f62964a;
    }
}
