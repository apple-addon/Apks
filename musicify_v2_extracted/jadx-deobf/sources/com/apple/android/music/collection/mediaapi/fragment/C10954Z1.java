package com.apple.android.music.collection.mediaapi.fragment;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.Z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10954Z1 implements RecyclerView.InterfaceC9417r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistFragment f40251a;

    public C10954Z1(PlaylistFragment playlistFragment) {
        this.f40251a = playlistFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
    /* JADX INFO: renamed from: a */
    public final void mo13605a(RecyclerView recyclerView, MotionEvent e10) {
        C19981l.m26525g(e10, "e");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
    /* JADX INFO: renamed from: c */
    public final boolean mo13606c(RecyclerView rv, MotionEvent e10) {
        C19981l.m26525g(rv, "rv");
        C19981l.m26525g(e10, "e");
        this.f40251a.dismissKeyboard();
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
    /* JADX INFO: renamed from: e */
    public final void mo13607e(boolean z10) {
    }
}
