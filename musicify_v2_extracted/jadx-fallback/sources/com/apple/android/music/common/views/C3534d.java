package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3534d implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f42573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.C3536e f42574b;

    public C3534d(androidx.recyclerview.widget.RecyclerView r1, com.apple.android.music.common.views.C3536e r2) {
            r0 = this;
            r0.<init>()
            r0.f42573a = r1
            r0.f42574b = r2
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            com.apple.android.music.common.views.e r1 = r0.f42574b
            androidx.recyclerview.widget.RecyclerView r0 = r0.f42573a
            java.util.ArrayList r0 = r0.f33185i0
            if (r0 != 0) goto Lb
            goto Le
        Lb:
            r0.remove(r1)
        Le:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
