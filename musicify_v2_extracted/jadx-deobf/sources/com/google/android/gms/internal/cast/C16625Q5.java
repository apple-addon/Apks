package com.google.android.gms.internal.cast;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.Q5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C16625Q5 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m20453a(Unsafe unsafe, AbstractC16648T5 abstractC16648T5, long j10, C16640S5 c16640s5, C16640S5 c16640s6) {
        while (!unsafe.compareAndSwapObject(abstractC16648T5, j10, c16640s5, c16640s6)) {
            if (unsafe.getObject(abstractC16648T5, j10) != c16640s5) {
                return false;
            }
        }
        return true;
    }
}
