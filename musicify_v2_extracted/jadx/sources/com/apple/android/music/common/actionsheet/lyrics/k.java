package com.apple.android.music.common.actionsheet.lyrics;

import androidx.lifecycle.e0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ShareLyricsActionSheetFragment f41086a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ShareLyricsActionSheetFragment shareLyricsActionSheetFragment) {
        super(0);
        this.f41086a = shareLyricsActionSheetFragment;
    }

    @Override // p308oi.a
    public final e0.c invoke() {
        e0.c defaultViewModelProviderFactory = this.f41086a.requireActivity().getDefaultViewModelProviderFactory();
        kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
        return defaultViewModelProviderFactory;
    }
}
