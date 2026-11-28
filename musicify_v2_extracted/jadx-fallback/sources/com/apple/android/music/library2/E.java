package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.LibraryTabbedContentFragment f44056a;

    public E(com.apple.android.music.library2.LibraryTabbedContentFragment r1) {
            r0 = this;
            r0.f44056a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final androidx.lifecycle.e0.c invoke() {
            r1 = this;
            com.apple.android.music.library2.LibraryTabbedContentFragment r1 = r1.f44056a
            androidx.fragment.app.t r1 = r1.requireActivity()
            androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
            java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }
}
