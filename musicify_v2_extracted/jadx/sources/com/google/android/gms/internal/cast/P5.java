package com.google.android.gms.internal.cast;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class P5 {
    public static /* synthetic */ boolean a(Unsafe unsafe, T5 t9, long j10, I5 i10, I5 i11) {
        while (!unsafe.compareAndSwapObject(t9, j10, i10, i11)) {
            if (unsafe.getObject(t9, j10) != i10) {
                return false;
            }
        }
        return true;
    }
}
