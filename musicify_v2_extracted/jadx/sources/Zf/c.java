package Zf;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c {
    public static /* synthetic */ boolean a(Unsafe unsafe, b bVar, long j10, b.k kVar, b.k kVar2) {
        while (!unsafe.compareAndSwapObject(bVar, j10, kVar, kVar2)) {
            if (unsafe.getObject(bVar, j10) != kVar) {
                return false;
            }
        }
        return true;
    }
}
