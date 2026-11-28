package p533Zf;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: Zf.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C8283c {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m10844a(Unsafe unsafe, AbstractC8282b abstractC8282b, long j10, AbstractC8282b.k kVar, AbstractC8282b.k kVar2) {
        while (!unsafe.compareAndSwapObject(abstractC8282b, j10, kVar, kVar2)) {
            if (unsafe.getObject(abstractC8282b, j10) != kVar) {
                return false;
            }
        }
        return true;
    }
}
