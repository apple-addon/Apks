package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.LibraryTabbedContentFragment f44057a;

    public F(com.apple.android.music.library2.LibraryTabbedContentFragment r1) {
            r0 = this;
            r0.f44057a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final androidx.lifecycle.f0 invoke() {
            r0 = this;
            com.apple.android.music.library2.LibraryTabbedContentFragment r0 = r0.f44057a
            androidx.fragment.app.t r0 = r0.requireActivity()
            androidx.lifecycle.f0 r0 = r0.getViewModelStore()
            return r0
    }
}
