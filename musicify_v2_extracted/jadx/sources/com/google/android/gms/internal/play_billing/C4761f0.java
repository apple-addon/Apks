package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4761f0 {
    public static /* synthetic */ boolean a(Unsafe unsafe, AbstractC4757e0 abstractC4757e0, long j10, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(abstractC4757e0, j10, obj, obj2)) {
            if (unsafe.getObject(abstractC4757e0, j10) != obj) {
                return false;
            }
        }
        return true;
    }
}
