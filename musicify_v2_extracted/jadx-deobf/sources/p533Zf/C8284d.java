package p533Zf;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: Zf.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C8284d {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m10845a(Unsafe unsafe, AbstractC8282b abstractC8282b, long j10, AbstractC8282b.d dVar, AbstractC8282b.d dVar2) {
        while (!unsafe.compareAndSwapObject(abstractC8282b, j10, dVar, dVar2)) {
            if (unsafe.getObject(abstractC8282b, j10) != dVar) {
                return false;
            }
        }
        return true;
    }
}
