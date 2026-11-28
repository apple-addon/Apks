package com.apple.android.music.library2;

import androidx.lifecycle.f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F extends kotlin.jvm.internal.n implements p308oi.a<f0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryTabbedContentFragment f44057a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(LibraryTabbedContentFragment libraryTabbedContentFragment) {
        super(0);
        this.f44057a = libraryTabbedContentFragment;
    }

    @Override // p308oi.a
    public final f0 invoke() {
        return this.f44057a.requireActivity().getViewModelStore();
    }
}
