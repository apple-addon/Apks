package com.apple.android.music.library3;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.library2.C3655m;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/library3/LibraryDownloadsComposeContentFragment;", "Lcom/apple/android/music/library3/LibraryComposeContentFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryDownloadsComposeContentFragment extends LibraryComposeContentFragment {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C3655m {

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public final /* synthetic */ boolean f44478c0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, Context context, androidx.lifecycle.C c10, LibraryViewModel libraryViewModel) {
            super(context, c10, libraryViewModel);
            this.f44478c0 = z10;
            kotlin.jvm.internal.l.d(context);
            kotlin.jvm.internal.l.d(c10);
            F9.a.b bVar = new F9.a.b();
            bVar.f4110a = true;
            this.f41704x = new F9.a(bVar);
        }

        @Override // com.apple.android.music.common.r
        public final boolean S() {
            return true;
        }

        @Override // com.apple.android.music.common.C3492t0, com.apple.android.music.common.r
        public final boolean p0() {
            return this.f44478c0;
        }
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment
    public final String B1() {
        String string = getString(R.string.recently_downloaded);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return string;
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment
    public final boolean C1(Q7.e eVar) {
        return false;
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment, com.apple.android.music.library2.J
    public final String b0() {
        return "LibraryDownloadsComposeContentFragment";
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        l(false);
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        l(false);
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        ExtensionsKt.x(getMainViewModel().getLibraryTabName(), getString(R.string.downloaded_music));
    }

    @Override // com.apple.android.music.library3.LibraryComposeContentFragment
    public final C3492t0 z1(boolean z10) {
        return new a(z10, requireContext(), getViewLifecycleOwner(), getLibraryViewModel());
    }
}
