package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T implements p308oi.l<com.apple.android.music.ui.modal.O0, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryPinsFragment f43961a;

    public T(com.apple.android.music.library.fragments.LibraryPinsFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f43961a = r1
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(com.apple.android.music.ui.modal.O0 r3) {
            r2 = this;
            com.apple.android.music.ui.modal.O0 r3 = (com.apple.android.music.ui.modal.O0) r3
            java.lang.String r0 = "submenuActions"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            r1 = 1
            com.apple.android.music.library.fragments.LibraryPinsFragment r2 = r2.f43961a
            Yb.f.dismissModalBottomSheet$default(r2, r0, r1, r0)
            int r0 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
            r2.showModalBottomSheet(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
