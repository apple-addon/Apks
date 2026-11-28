package com.apple.android.music.library2;

/* JADX INFO: renamed from: com.apple.android.music.library2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/library2/b;", "Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3644b extends com.apple.android.music.library2.LibraryRecyclerContentFragment {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final /* synthetic */ int f44237f0 = 0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final p020ai.t f44238e0;

    public C3644b() {
            r2 = this;
            r2.<init>()
            Ck.p r0 = new Ck.p
            r1 = 4
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f44238e0 = r0
            return
    }

    @Override // com.apple.android.music.library2.LibraryRecyclerContentFragment, com.apple.android.music.library2.J
    public final java.lang.String b0() {
            r0 = this;
            java.lang.String r0 = "b"
            return r0
    }

    @Override // com.apple.android.music.library2.LibraryRecyclerContentFragment, com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final java.util.List<p160h8.a> getTitleScrollListenerViewBundles() {
            r0 = this;
            ai.t r0 = r0.f44238e0
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    @Override // com.apple.android.music.library2.LibraryRecyclerContentFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = 0
            r1.l(r2)
            return
    }

    @Override // com.apple.android.music.library2.LibraryRecyclerContentFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = 0
            r1.l(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.I0.b
    public final void onTitleViewScrolled(int r1, float r2) {
            r0 = this;
            r2 = 1065353216(0x3f800000, float:1.0)
            super.onTitleViewScrolled(r1, r2)
            return
    }

    @Override // com.apple.android.music.library2.LibraryRecyclerContentFragment
    public final com.apple.android.music.library2.LibraryMainContentEpoxyController x1() {
            r4 = this;
            com.apple.android.music.library2.LibraryDownloadsEpoxyController r0 = new com.apple.android.music.library2.LibraryDownloadsEpoxyController
            androidx.fragment.app.t r1 = r4.requireActivity()
            java.lang.String r2 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            androidx.lifecycle.C r2 = r4.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            com.apple.android.music.library2.LibraryViewModel r4 = r4.getLibraryViewModel()
            r0.<init>(r1, r2, r4)
            return r0
    }
}
