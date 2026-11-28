package com.apple.android.music.common.views;

import Nj.C1709l;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.views.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3558q implements RecyclerView.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f42633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1709l f42634b;

    public C3558q(RecyclerView recyclerView, C1709l c1709l) {
        this.f42633a = recyclerView;
        this.f42634b = c1709l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void a(RecyclerView recyclerView, MotionEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final boolean c(RecyclerView rv, MotionEvent e10) {
        kotlin.jvm.internal.l.g(rv, "rv");
        kotlin.jvm.internal.l.g(e10, "e");
        int action = e10.getAction();
        C1709l c1709l = this.f42634b;
        RecyclerView recyclerView = this.f42633a;
        if (action == 1) {
            recyclerView.k0(this);
            c1709l.resumeWith(Unit.f62964a);
            return false;
        }
        if (action != 3 && action != 1) {
            return false;
        }
        recyclerView.k0(this);
        c1709l.q(new CancellationException("Touch Up or Cancel action received. The pressed gesture has finished. Cancel coroutine"));
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void e(boolean z10) {
    }
}
