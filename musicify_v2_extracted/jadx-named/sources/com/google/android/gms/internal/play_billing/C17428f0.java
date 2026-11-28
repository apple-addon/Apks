package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C17428f0 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m22050a(Unsafe unsafe, AbstractC17423e0 abstractC17423e0, long j10, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(abstractC17423e0, j10, obj, obj2)) {
            if (unsafe.getObject(abstractC17423e0, j10) != obj) {
                return false;
            }
        }
        return true;
    }
}
