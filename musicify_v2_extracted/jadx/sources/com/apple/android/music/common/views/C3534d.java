package com.apple.android.music.common.views;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.views.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3534d implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f42573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3536e f42574b;

    public C3534d(RecyclerView recyclerView, C3536e c3536e) {
        this.f42573a = recyclerView;
        this.f42574b = c3536e;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        C3536e c3536e = this.f42574b;
        ArrayList arrayList = this.f42573a.f33185i0;
        if (arrayList != null) {
            arrayList.remove(c3536e);
        }
        return Unit.f62964a;
    }
}
