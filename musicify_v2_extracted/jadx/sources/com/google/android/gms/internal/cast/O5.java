package com.google.android.gms.internal.cast;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class O5 {
    public static /* synthetic */ boolean a(Unsafe unsafe, T5 t9, long j10, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(t9, j10, obj, obj2)) {
            if (unsafe.getObject(t9, j10) != obj) {
                return false;
            }
        }
        return true;
    }
}
