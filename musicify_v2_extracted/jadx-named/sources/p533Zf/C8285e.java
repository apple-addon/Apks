package p533Zf;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: Zf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C8285e {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m10846a(Unsafe unsafe, AbstractC8282b abstractC8282b, long j10, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(abstractC8282b, j10, obj, obj2)) {
            if (unsafe.getObject(abstractC8282b, j10) != obj) {
                return false;
            }
        }
        return true;
    }
}
