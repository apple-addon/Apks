package com.apple.android.music.common.views;

import Nj.C1709l;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.views.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3536e implements RecyclerView.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f42576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1709l f42577b;

    public C3536e(RecyclerView recyclerView, C1709l c1709l) {
        this.f42576a = recyclerView;
        this.f42577b = c1709l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void b(View view) {
        kotlin.jvm.internal.l.g(view, "view");
        ArrayList arrayList = this.f42576a.f33185i0;
        if (arrayList != null) {
            arrayList.remove(this);
        }
        C1709l c1709l = this.f42577b;
        if (c1709l.isActive()) {
            c1709l.resumeWith(Unit.f62964a);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void d(View view) {
        kotlin.jvm.internal.l.g(view, "view");
        ArrayList arrayList = this.f42576a.f33185i0;
        if (arrayList != null) {
            arrayList.remove(this);
        }
        C1709l c1709l = this.f42577b;
        if (c1709l.isActive()) {
            c1709l.resumeWith(Unit.f62964a);
        }
    }
}
