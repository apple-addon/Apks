package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/library3/LibraryDownloadsComposeContentFragment;", "Lcom/apple/android/music/library3/LibraryComposeContentFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryDownloadsComposeContentFragment extends com.apple.android.music.library3.LibraryComposeContentFragment {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.apple.android.music.library2.C3655m {

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public final /* synthetic */ boolean f44478c0;

        public a(boolean r1, android.content.Context r2, androidx.lifecycle.C r3, com.apple.android.music.library2.LibraryViewModel r4) {
                r0 = this;
                r0.f44478c0 = r1
                kotlin.jvm.internal.l.d(r2)
                kotlin.jvm.internal.l.d(r3)
                r0.<init>(r2, r3, r4)
                F9.a$b r1 = new F9.a$b
                r1.<init>()
                r2 = 1
                r1.f4110a = r2
                F9.a r2 = new F9.a
                r2.<init>(r1)
                r0.f41704x = r2
                return
        }

        @Override // com.apple.android.music.common.r
        public final boolean S() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // com.apple.android.music.common.C3492t0, com.apple.android.music.common.r
        public final boolean p0() {
                r0 = this;
                boolean r0 = r0.f44478c0
                return r0
        }
    }

    public LibraryDownloadsComposeContentFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment
    public final java.lang.String B1() {
            r1 = this;
            r0 = 2132019298(0x7f140862, float:1.9676927E38)
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment
    public final boolean C1(Q7.e r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment, com.apple.android.music.library2.J
    public final java.lang.String b0() {
            r0 = this;
            java.lang.String r0 = "LibraryDownloadsComposeContentFragment"
            return r0
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = 0
            r1.l(r2)
            return
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = 0
            r1.l(r2)
            return
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            com.apple.android.music.common.MainActivityViewModel r2 = r1.getMainViewModel()
            androidx.lifecycle.MutableLiveData r2 = r2.getLibraryTabName()
            r3 = 2132018311(0x7f140487, float:1.9674925E38)
            java.lang.String r1 = r1.getString(r3)
            com.apple.android.music.utils.ExtensionsKt.x(r2, r1)
            return
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment
    public final com.apple.android.music.common.C3492t0 z1(boolean r4) {
            r3 = this;
            android.content.Context r0 = r3.requireContext()
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.library2.LibraryViewModel r3 = r3.getLibraryViewModel()
            com.apple.android.music.library3.LibraryDownloadsComposeContentFragment$a r2 = new com.apple.android.music.library3.LibraryDownloadsComposeContentFragment$a
            r2.<init>(r4, r0, r1, r3)
            return r2
    }
}
