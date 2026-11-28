package com.apple.android.music.library2;

import androidx.lifecycle.C9165e0;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.library2.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12781G extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryTabbedContentFragment f45284a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12781G(LibraryTabbedContentFragment libraryTabbedContentFragment) {
        super(0);
        this.f45284a = libraryTabbedContentFragment;
    }

    @Override // p803oi.InterfaceC21222a
    public final C9165e0.c invoke() {
        C9165e0.c defaultViewModelProviderFactory = this.f45284a.requireActivity().getDefaultViewModelProviderFactory();
        C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
        return defaultViewModelProviderFactory;
    }
}
