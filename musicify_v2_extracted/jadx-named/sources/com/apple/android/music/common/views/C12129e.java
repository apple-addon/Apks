package com.apple.android.music.common.views;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12129e implements RecyclerView.InterfaceC9415p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f43782a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4111l f43783b;

    public C12129e(RecyclerView recyclerView, C4111l c4111l) {
        this.f43782a = recyclerView;
        this.f43783b = c4111l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9415p
    /* JADX INFO: renamed from: b */
    public final void mo506b(View view) {
        C19981l.m26525g(view, "view");
        ArrayList arrayList = this.f43782a.f33687i0;
        if (arrayList != null) {
            arrayList.remove(this);
        }
        C4111l c4111l = this.f43783b;
        if (c4111l.isActive()) {
            c4111l.resumeWith(Unit.f64582a);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9415p
    /* JADX INFO: renamed from: d */
    public final void mo507d(View view) {
        C19981l.m26525g(view, "view");
        ArrayList arrayList = this.f43782a.f33687i0;
        if (arrayList != null) {
            arrayList.remove(this);
        }
        C4111l c4111l = this.f43783b;
        if (c4111l.isActive()) {
            c4111l.resumeWith(Unit.f64582a);
        }
    }
}
