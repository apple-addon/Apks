package com.apple.android.music.library.fragments;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements p522zh.k<UpdateLibraryEvent> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y f43991a;

    public c0(Y y10) {
        this.f43991a = y10;
    }

    @Override // p522zh.k
    public final void a(Ah.b bVar) {
        this.f43991a.f43974X.c(bVar);
    }

    @Override // p522zh.k
    public final void b() {
        int i10 = Y.f43965Z;
    }

    @Override // p522zh.k
    public final void c(UpdateLibraryEvent updateLibraryEvent) {
        UpdateLibraryEvent updateLibraryEvent2 = updateLibraryEvent;
        Y y10 = this.f43991a;
        if (com.apple.android.medialibrary.library.a.d0() == null) {
            return;
        }
        SwipeRefreshLayout swipeRefreshLayout = y10.f43967L;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        int i10 = updateLibraryEvent2.f37761a;
        if (i10 != 30) {
            if (i10 == 50 || i10 == 51) {
                y10.f45379h.setVisibility(0);
                return;
            } else if (i10 != 60 && i10 != 61) {
                return;
            }
        }
        y10.loadData();
    }

    @Override // p522zh.k
    public final void onError(Throwable th2) {
        int i10 = Y.f43965Z;
        th2.toString();
    }
}
