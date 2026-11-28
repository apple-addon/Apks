package com.apple.android.music.library.fragments;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S implements p308oi.a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryPinsFragment f43960a;

    public S(LibraryPinsFragment libraryPinsFragment) {
        this.f43960a = libraryPinsFragment;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        Yb.f.dismissModalBottomSheet$default(this.f43960a, null, 1, null);
        return Unit.f62964a;
    }
}
