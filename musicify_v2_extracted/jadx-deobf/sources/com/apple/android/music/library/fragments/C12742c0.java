package com.apple.android.music.library.fragments;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.C10503a;
import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25925k;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12742c0 implements InterfaceC25925k<UpdateLibraryEvent> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12735Y f45217a;

    public C12742c0(C12735Y c12735y) {
        this.f45217a = c12735y;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: a */
    public final void mo1742a(InterfaceC0136b interfaceC0136b) {
        this.f45217a.f45200X.mo316c(interfaceC0136b);
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
        int i10 = C12735Y.f45191Z;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(UpdateLibraryEvent updateLibraryEvent) {
        UpdateLibraryEvent updateLibraryEvent2 = updateLibraryEvent;
        C12735Y c12735y = this.f45217a;
        if (C10503a.m15114d0() == null) {
            return;
        }
        SwipeRefreshLayout swipeRefreshLayout = c12735y.f45193L;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        int i10 = updateLibraryEvent2.f38354a;
        if (i10 != 30) {
            if (i10 == 50 || i10 == 51) {
                c12735y.f46620h.setVisibility(0);
                return;
            } else if (i10 != 60 && i10 != 61) {
                return;
            }
        }
        c12735y.loadData();
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable th2) {
        int i10 = C12735Y.f45191Z;
        th2.toString();
    }
}
