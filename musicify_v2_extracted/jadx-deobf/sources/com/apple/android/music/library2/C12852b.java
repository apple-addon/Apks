package com.apple.android.music.library2;

import ai.C8535l;
import ai.C8543t;
import ai.InterfaceC8527d;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0708p;
import p669h8.C18884a;

/* JADX INFO: renamed from: com.apple.android.music.library2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/library2/b;", "Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C12852b extends LibraryRecyclerContentFragment {

    /* JADX INFO: renamed from: f0 */
    public static final /* synthetic */ int f45466f0 = 0;

    /* JADX INFO: renamed from: e0 */
    public final C8543t f45467e0 = C8535l.m11031b(new C0708p(4));

    @Override // com.apple.android.music.library2.LibraryRecyclerContentFragment, com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: b0 */
    public final String mo16572b0() {
        return "b";
    }

    @Override // com.apple.android.music.library2.LibraryRecyclerContentFragment, com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final List<C18884a> getTitleScrollListenerViewBundles() {
        return (List) this.f45467e0.getValue();
    }

    @Override // com.apple.android.music.library2.LibraryRecyclerContentFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        m16583l(false);
    }

    @Override // com.apple.android.music.library2.LibraryRecyclerContentFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        m16583l(false);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.C11507I0.b
    public final void onTitleViewScrolled(int i10, float f10) {
        super.onTitleViewScrolled(i10, 1.0f);
    }

    @Override // com.apple.android.music.library2.LibraryRecyclerContentFragment
    /* JADX INFO: renamed from: x1 */
    public final LibraryMainContentEpoxyController mo16629x1() {
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        return new LibraryDownloadsEpoxyController(activityC9033tRequireActivity, viewLifecycleOwner, getLibraryViewModel());
    }
}
