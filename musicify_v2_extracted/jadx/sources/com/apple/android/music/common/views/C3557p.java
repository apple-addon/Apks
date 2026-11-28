package com.apple.android.music.common.views;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.views.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3557p implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f42627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3558q f42628b;

    public C3557p(RecyclerView recyclerView, C3558q c3558q) {
        this.f42627a = recyclerView;
        this.f42628b = c3558q;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        this.f42627a.k0(this.f42628b);
        return Unit.f62964a;
    }
}
