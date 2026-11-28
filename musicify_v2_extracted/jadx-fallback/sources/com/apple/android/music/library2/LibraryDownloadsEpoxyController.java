package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/apple/android/music/library2/LibraryDownloadsEpoxyController;", "Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;", "Le/i;", "context", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Lcom/apple/android/music/library2/LibraryViewModel;", "viewModel", "<init>", "(Le/i;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;)V", "Lcom/apple/android/music/library2/I;", "titles", "", "buildPageTitleModel", "(Lcom/apple/android/music/library2/I;)V", "", "getRecentsSectionTitle", "()Ljava/lang/String;", "Lcom/apple/android/music/common/t0;", "createViewController", "()Lcom/apple/android/music/common/t0;", "LQ7/e;", "banner", "", "shouldShowActionBanner", "(LQ7/e;)Z", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryDownloadsEpoxyController extends com.apple.android.music.library2.LibraryMainContentEpoxyController {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.apple.android.music.library2.C3655m {
    }

    public LibraryDownloadsEpoxyController(p089e.i r10, androidx.lifecycle.C r11, com.apple.android.music.library2.LibraryViewModel r12) {
            r9 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "viewLifecycleOwner"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r12, r0)
            r7 = 24
            r8 = 0
            r5 = 0
            r6 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // com.apple.android.music.library2.LibraryMainContentEpoxyController
    public void buildPageTitleModel(com.apple.android.music.library2.I r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.library2.LibraryMainContentEpoxyController
    public com.apple.android.music.common.C3492t0 createViewController() {
            r3 = this;
            e.i r0 = r3.getContext()
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.library2.LibraryViewModel r3 = r3.getViewModel()
            com.apple.android.music.library2.LibraryDownloadsEpoxyController$a r2 = new com.apple.android.music.library2.LibraryDownloadsEpoxyController$a
            r2.<init>(r0, r1, r3)
            F9.a$b r3 = new F9.a$b
            r3.<init>()
            r0 = 1
            r3.f4110a = r0
            F9.a r0 = new F9.a
            r0.<init>(r3)
            r2.f41704x = r0
            return r2
    }

    @Override // com.apple.android.music.library2.LibraryMainContentEpoxyController
    public java.lang.String getRecentsSectionTitle() {
            r1 = this;
            e.i r1 = r1.getContext()
            r0 = 2132019298(0x7f140862, float:1.9676927E38)
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.library2.LibraryMainContentEpoxyController
    public boolean shouldShowActionBanner(Q7.e r1) {
            r0 = this;
            r0 = 0
            return r0
    }
}
