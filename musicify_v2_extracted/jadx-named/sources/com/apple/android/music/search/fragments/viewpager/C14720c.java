package com.apple.android.music.search.fragments.viewpager;

import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.common.views.Loader;
import kotlin.jvm.internal.C19981l;
import p394Sh.AbstractC6205a;
import p712ja.C19412Y;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14720c extends AbstractC6205a<UpdateLibraryEvent> {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Search2LibraryFragment f50370b;

    public C14720c(Search2LibraryFragment search2LibraryFragment) {
        this.f50370b = search2LibraryFragment;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
        int i10 = Search2LibraryFragment.f50250o0;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(Object obj) {
        UpdateLibraryEvent t9 = (UpdateLibraryEvent) obj;
        C19981l.m26525g(t9, "t");
        int i10 = Search2LibraryFragment.f50250o0;
        Search2LibraryFragment search2LibraryFragment = this.f50370b;
        int i11 = t9.f38354a;
        if (i11 != 22) {
            if (i11 == 50) {
                search2LibraryFragment.mo16470y1();
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                boolean zMo2670E = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).mo2670E() : false;
                boolean zMo15094r = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).mo15094r() : false;
                if (zMo2670E || zMo15094r) {
                    search2LibraryFragment.m18899L1();
                    return;
                } else {
                    search2LibraryFragment.f45016M.showErrorView(false);
                    return;
                }
            }
            if (i11 != 30 && i11 != 31) {
                switch (i11) {
                }
                return;
            }
        }
        Loader loader = search2LibraryFragment.f45018y;
        if (loader != null) {
            loader.m16160b();
        }
        search2LibraryFragment.mo16470y1();
        C19412Y.m25754x(true);
        search2LibraryFragment.m18899L1();
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable e10) {
        C19981l.m26525g(e10, "e");
        int i10 = Search2LibraryFragment.f50250o0;
    }
}
