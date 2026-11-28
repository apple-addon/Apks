package com.apple.android.music.common.actionsheet.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f41083b;

    public /* synthetic */ i(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f41082a = r2
            r0.f41083b = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f41082a
            switch(r0) {
                case 0: goto L12;
                default: goto L5;
            }
        L5:
            androidx.fragment.app.o r1 = r1.f41083b
            com.apple.android.music.library2.LibraryTabbedContentFragment r1 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r1
            androidx.fragment.app.t r1 = r1.requireActivity()
            androidx.lifecycle.f0 r1 = r1.getViewModelStore()
            return r1
        L12:
            androidx.fragment.app.o r1 = r1.f41083b
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1 = (com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment) r1
            androidx.fragment.app.t r1 = r1.requireActivity()
            androidx.lifecycle.f0 r1 = r1.getViewModelStore()
            return r1
    }
}
