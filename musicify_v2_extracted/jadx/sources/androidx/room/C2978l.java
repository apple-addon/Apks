package androidx.room;

import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: renamed from: androidx.room.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2978l extends C5267k implements p308oi.l<Set<? extends Integer>, Unit> {
    @Override // p308oi.l
    public final Unit invoke(Set<? extends Integer> set) {
        Set<? extends Integer> p8 = set;
        kotlin.jvm.internal.l.g(p8, "p0");
        C2976j c2976j = (C2976j) this.receiver;
        ReentrantLock reentrantLock = c2976j.f33755e;
        reentrantLock.lock();
        try {
            List<r> listM0 = p042bi.v.M0(c2976j.f33754d.values());
            reentrantLock.unlock();
            for (r rVar : listM0) {
                rVar.getClass();
                int[] iArr = rVar.f33801b;
                int length = iArr.length;
                Set<String> setE = p042bi.z.f36260a;
                if (length != 0) {
                    int i10 = 0;
                    if (length != 1) {
                        p064ci.i iVar = new p064ci.i();
                        int length2 = iArr.length;
                        int i11 = 0;
                        while (i10 < length2) {
                            int i12 = i11 + 1;
                            if (p8.contains(Integer.valueOf(iArr[i10]))) {
                                iVar.add(rVar.f33802c[i11]);
                            }
                            i10++;
                            i11 = i12;
                        }
                        setE = G.b.e(iVar);
                    } else if (p8.contains(Integer.valueOf(iArr[0]))) {
                        setE = rVar.f33803d;
                    }
                }
                if (!setE.isEmpty()) {
                    rVar.f33800a.a(setE);
                }
            }
            return Unit.f62964a;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
