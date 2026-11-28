package com.apple.android.music.library2;

import Ck.C1031p;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import java.util.List;
import kotlin.Metadata;
import p020ai.InterfaceC2824d;

/* JADX INFO: renamed from: com.apple.android.music.library2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/library2/b;", "Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3644b extends LibraryRecyclerContentFragment {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final /* synthetic */ int f44237f0 = 0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final p020ai.t f44238e0 = p020ai.l.b(new C1031p(4));

    @Override // com.apple.android.music.library2.LibraryRecyclerContentFragment, com.apple.android.music.library2.J
    public final String b0() {
        return "b";
    }

    @Override // com.apple.android.music.library2.LibraryRecyclerContentFragment, com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final List<p160h8.a> getTitleScrollListenerViewBundles() {
        return (List) this.f44238e0.getValue();
    }

    @Override // com.apple.android.music.library2.LibraryRecyclerContentFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        l(false);
    }

    @Override // com.apple.android.music.library2.LibraryRecyclerContentFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        l(false);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.I0.b
    public final void onTitleViewScrolled(int i10, float f10) {
        super.onTitleViewScrolled(i10, 1.0f);
    }

    @Override // com.apple.android.music.library2.LibraryRecyclerContentFragment
    public final LibraryMainContentEpoxyController x1() {
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        return new LibraryDownloadsEpoxyController(activityC2871tRequireActivity, viewLifecycleOwner, getLibraryViewModel());
    }
}
