package com.apple.android.music.library2;

import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.common.C11950t0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1355a;
import p343Q7.C4746e;
import p609e.ActivityC18198i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m26487d2 = {"Lcom/apple/android/music/library2/LibraryDownloadsEpoxyController;", "Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;", "Le/i;", "context", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Lcom/apple/android/music/library2/LibraryViewModel;", "viewModel", "<init>", "(Le/i;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;)V", "Lcom/apple/android/music/library2/I;", "titles", "", "buildPageTitleModel", "(Lcom/apple/android/music/library2/I;)V", "", "getRecentsSectionTitle", "()Ljava/lang/String;", "Lcom/apple/android/music/common/t0;", "createViewController", "()Lcom/apple/android/music/common/t0;", "LQ7/e;", "banner", "", "shouldShowActionBanner", "(LQ7/e;)Z", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LibraryDownloadsEpoxyController extends LibraryMainContentEpoxyController {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryDownloadsEpoxyController$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12787a extends C12863m {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibraryDownloadsEpoxyController(ActivityC18198i context, InterfaceC9131C viewLifecycleOwner, LibraryViewModel viewModel) {
        super(context, viewLifecycleOwner, viewModel, null, null, 24, null);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        C19981l.m26525g(viewModel, "viewModel");
    }

    @Override // com.apple.android.music.library2.LibraryMainContentEpoxyController
    public C11950t0 createViewController() {
        C12787a c12787a = new C12787a(getContext(), getViewLifecycleOwner(), getViewModel());
        C1355a.b bVar = new C1355a.b();
        bVar.f4125a = true;
        c12787a.f42898x = new C1355a(bVar);
        return c12787a;
    }

    @Override // com.apple.android.music.library2.LibraryMainContentEpoxyController
    public String getRecentsSectionTitle() {
        String string = getContext().getString(R.string.recently_downloaded);
        C19981l.m26524f(string, "getString(...)");
        return string;
    }

    @Override // com.apple.android.music.library2.LibraryMainContentEpoxyController
    public boolean shouldShowActionBanner(C4746e banner) {
        return false;
    }

    @Override // com.apple.android.music.library2.LibraryMainContentEpoxyController
    public void buildPageTitleModel(C12783I titles) {
    }
}
