package com.apple.android.music.common.views;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12153q implements RecyclerView.InterfaceC9417r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f43839a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4111l f43840b;

    public C12153q(RecyclerView recyclerView, C4111l c4111l) {
        this.f43839a = recyclerView;
        this.f43840b = c4111l;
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
        int action = e10.getAction();
        C4111l c4111l = this.f43840b;
        RecyclerView recyclerView = this.f43839a;
        if (action == 1) {
            recyclerView.m13481k0(this);
            c4111l.resumeWith(Unit.f64582a);
            return false;
        }
        if (action != 3 && action != 1) {
            return false;
        }
        recyclerView.m13481k0(this);
        c4111l.mo6231q(new CancellationException("Touch Up or Cancel action received. The pressed gesture has finished. Cancel coroutine"));
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
    /* JADX INFO: renamed from: e */
    public final void mo13607e(boolean z10) {
    }
}
