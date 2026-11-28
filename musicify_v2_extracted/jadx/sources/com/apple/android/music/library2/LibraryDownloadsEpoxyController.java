package com.apple.android.music.library2;

import com.apple.android.music.R;
import com.apple.android.music.common.C3492t0;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/apple/android/music/library2/LibraryDownloadsEpoxyController;", "Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;", "Le/i;", "context", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Lcom/apple/android/music/library2/LibraryViewModel;", "viewModel", "<init>", "(Le/i;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;)V", "Lcom/apple/android/music/library2/I;", "titles", "", "buildPageTitleModel", "(Lcom/apple/android/music/library2/I;)V", "", "getRecentsSectionTitle", "()Ljava/lang/String;", "Lcom/apple/android/music/common/t0;", "createViewController", "()Lcom/apple/android/music/common/t0;", "LQ7/e;", "banner", "", "shouldShowActionBanner", "(LQ7/e;)Z", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryDownloadsEpoxyController extends LibraryMainContentEpoxyController {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C3655m {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibraryDownloadsEpoxyController(p089e.i context, androidx.lifecycle.C viewLifecycleOwner, LibraryViewModel viewModel) {
        super(context, viewLifecycleOwner, viewModel, null, null, 24, null);
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(viewLifecycleOwner, "viewLifecycleOwner");
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
    }

    @Override // com.apple.android.music.library2.LibraryMainContentEpoxyController
    public C3492t0 createViewController() {
        a aVar = new a(getContext(), getViewLifecycleOwner(), getViewModel());
        F9.a.b bVar = new F9.a.b();
        bVar.f4110a = true;
        aVar.f41704x = new F9.a(bVar);
        return aVar;
    }

    @Override // com.apple.android.music.library2.LibraryMainContentEpoxyController
    public String getRecentsSectionTitle() {
        String string = getContext().getString(R.string.recently_downloaded);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return string;
    }

    @Override // com.apple.android.music.library2.LibraryMainContentEpoxyController
    public boolean shouldShowActionBanner(Q7.e banner) {
        return false;
    }

    @Override // com.apple.android.music.library2.LibraryMainContentEpoxyController
    public void buildPageTitleModel(I titles) {
    }
}
