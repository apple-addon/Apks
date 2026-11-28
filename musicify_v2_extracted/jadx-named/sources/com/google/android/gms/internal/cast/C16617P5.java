package com.google.android.gms.internal.cast;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.P5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C16617P5 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m20450a(Unsafe unsafe, AbstractC16648T5 abstractC16648T5, long j10, C16561I5 c16561i5, C16561I5 c16561i6) {
        while (!unsafe.compareAndSwapObject(abstractC16648T5, j10, c16561i5, c16561i6)) {
            if (unsafe.getObject(abstractC16648T5, j10) != c16561i5) {
                return false;
            }
        }
        return true;
    }
}
