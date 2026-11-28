package com.google.android.gms.internal.cast;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class Q5 {
    public static /* synthetic */ boolean a(Unsafe unsafe, T5 t9, long j10, S5 s10, S5 s11) {
        while (!unsafe.compareAndSwapObject(t9, j10, s10, s11)) {
            if (unsafe.getObject(t9, j10) != s10) {
                return false;
            }
        }
        return true;
    }
}
