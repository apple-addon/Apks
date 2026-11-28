package com.apple.android.music.library3;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.library2.C12863m;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1355a;
import p343Q7.C4746e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/library3/LibraryDownloadsComposeContentFragment;", "Lcom/apple/android/music/library3/LibraryComposeContentFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LibraryDownloadsComposeContentFragment extends LibraryComposeContentFragment {

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryDownloadsComposeContentFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12937a extends C12863m {

        /* JADX INFO: renamed from: c0 */
        public final /* synthetic */ boolean f45708c0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12937a(boolean z10, Context context, InterfaceC9131C interfaceC9131C, LibraryViewModel libraryViewModel) {
            super(context, interfaceC9131C, libraryViewModel);
            this.f45708c0 = z10;
            C19981l.m26522d(context);
            C19981l.m26522d(interfaceC9131C);
            C1355a.b bVar = new C1355a.b();
            bVar.f4125a = true;
            this.f42898x = new C1355a(bVar);
        }

        @Override // com.apple.android.music.common.C11931r
        /* JADX INFO: renamed from: S */
        public final boolean mo16071S() {
            return true;
        }

        @Override // com.apple.android.music.common.C11950t0, com.apple.android.music.common.C11931r
        /* JADX INFO: renamed from: p0 */
        public final boolean mo2720p0() {
            return this.f45708c0;
        }
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment
    /* JADX INFO: renamed from: B1 */
    public final String mo16647B1() {
        String string = getString(R.string.recently_downloaded);
        C19981l.m26524f(string, "getString(...)");
        return string;
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment
    /* JADX INFO: renamed from: C1 */
    public final boolean mo16648C1(C4746e c4746e) {
        return false;
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment, com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: b0 */
    public final String mo16572b0() {
        return "LibraryDownloadsComposeContentFragment";
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        m16583l(false);
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        m16583l(false);
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        ExtensionsKt.m19318x(getMainViewModel().getLibraryTabName(), getString(R.string.downloaded_music));
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment
    /* JADX INFO: renamed from: z1 */
    public final C11950t0 mo16655z1(boolean z10) {
        return new C12937a(z10, requireContext(), getViewLifecycleOwner(), getLibraryViewModel());
    }
}
