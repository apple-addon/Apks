package com.apple.android.music.common.views;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.apple.android.music.common.views.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3532c implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.f f42564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f42565b;

    public /* synthetic */ C3532c(RecyclerView.f fVar, long j10) {
        this.f42564a = fVar;
        this.f42565b = j10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue() + iIntValue;
        while (iIntValue < iIntValue2) {
            if (iIntValue >= 0) {
                RecyclerView.f fVar = this.f42564a;
                if (iIntValue < fVar.d() && fVar.e(iIntValue) == this.f42565b) {
                    return Integer.valueOf(iIntValue);
                }
            }
            iIntValue++;
        }
        iIntValue = -1;
        return Integer.valueOf(iIntValue);
    }
}
