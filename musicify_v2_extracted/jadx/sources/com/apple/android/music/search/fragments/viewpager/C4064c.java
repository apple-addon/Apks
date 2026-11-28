package com.apple.android.music.search.fragments.viewpager;

import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.common.views.Loader;
import p202ja.Y;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4064c extends Sh.a<UpdateLibraryEvent> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Search2LibraryFragment f49003b;

    public C4064c(Search2LibraryFragment search2LibraryFragment) {
        this.f49003b = search2LibraryFragment;
    }

    @Override // p522zh.k
    public final void b() {
        int i10 = Search2LibraryFragment.f48885o0;
    }

    @Override // p522zh.k
    public final void c(Object obj) {
        UpdateLibraryEvent t9 = (UpdateLibraryEvent) obj;
        kotlin.jvm.internal.l.g(t9, "t");
        int i10 = Search2LibraryFragment.f48885o0;
        Search2LibraryFragment search2LibraryFragment = this.f49003b;
        int i11 = t9.f37761a;
        if (i11 != 22) {
            if (i11 == 50) {
                search2LibraryFragment.y1();
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                boolean zE = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).E() : false;
                boolean zR = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r() : false;
                if (zE || zR) {
                    search2LibraryFragment.L1();
                    return;
                } else {
                    search2LibraryFragment.f43790M.showErrorView(false);
                    return;
                }
            }
            if (i11 != 30 && i11 != 31) {
                switch (i11) {
                }
                return;
            }
        }
        Loader loader = search2LibraryFragment.f43792y;
        if (loader != null) {
            loader.b();
        }
        search2LibraryFragment.y1();
        Y.x(true);
        search2LibraryFragment.L1();
    }

    @Override // p522zh.k
    public final void onError(Throwable e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        int i10 = Search2LibraryFragment.f48885o0;
    }
}
