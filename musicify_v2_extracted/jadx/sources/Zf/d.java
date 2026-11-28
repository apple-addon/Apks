package Zf;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d {
    public static /* synthetic */ boolean a(Unsafe unsafe, b bVar, long j10, b.d dVar, b.d dVar2) {
        while (!unsafe.compareAndSwapObject(bVar, j10, dVar, dVar2)) {
            if (unsafe.getObject(bVar, j10) != dVar) {
                return false;
            }
        }
        return true;
    }
}
