package com.apple.android.music.library2;

import androidx.lifecycle.C9167f0;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.library2.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12780F extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryTabbedContentFragment f45283a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12780F(LibraryTabbedContentFragment libraryTabbedContentFragment) {
        super(0);
        this.f45283a = libraryTabbedContentFragment;
    }

    @Override // p803oi.InterfaceC21222a
    public final C9167f0 invoke() {
        return this.f45283a.requireActivity().getViewModelStore();
    }
}
