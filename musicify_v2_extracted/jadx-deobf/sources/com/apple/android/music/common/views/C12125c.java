package com.apple.android.music.common.views;

import androidx.recyclerview.widget.RecyclerView;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.views.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12125c implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView.AbstractC9405f f43770a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f43771b;

    public /* synthetic */ C12125c(RecyclerView.AbstractC9405f abstractC9405f, long j10) {
        this.f43770a = abstractC9405f;
        this.f43771b = j10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue() + iIntValue;
        while (iIntValue < iIntValue2) {
            if (iIntValue >= 0) {
                RecyclerView.AbstractC9405f abstractC9405f = this.f43770a;
                if (iIntValue < abstractC9405f.mo8627d() && abstractC9405f.mo194e(iIntValue) == this.f43771b) {
                    return Integer.valueOf(iIntValue);
                }
            }
            iIntValue++;
        }
        iIntValue = -1;
        return Integer.valueOf(iIntValue);
    }
}
