package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryPinsFragment f43960a;

    public S(com.apple.android.music.library.fragments.LibraryPinsFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f43960a = r1
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r2 = this;
            r0 = 1
            com.apple.android.music.library.fragments.LibraryPinsFragment r2 = r2.f43960a
            r1 = 0
            Yb.f.dismissModalBottomSheet$default(r2, r1, r0, r1)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
