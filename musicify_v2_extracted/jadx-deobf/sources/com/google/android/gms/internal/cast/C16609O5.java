package com.google.android.gms.internal.cast;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.O5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C16609O5 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m20448a(Unsafe unsafe, AbstractC16648T5 abstractC16648T5, long j10, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(abstractC16648T5, j10, obj, obj2)) {
            if (unsafe.getObject(abstractC16648T5, j10) != obj) {
                return false;
            }
        }
        return true;
    }
}
