package Zf;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e {
    public static /* synthetic */ boolean a(Unsafe unsafe, b bVar, long j10, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(bVar, j10, obj, obj2)) {
            if (unsafe.getObject(bVar, j10) != obj) {
                return false;
            }
        }
        return true;
    }
}
