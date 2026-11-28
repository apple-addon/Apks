package androidx.room;

import bi.C10083v;
import bi.C10087z;
import ci.C10366i;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p129G.C1477b;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: androidx.room.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9493l extends C19980k implements InterfaceC21233l<Set<? extends Integer>, Unit> {
    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Set<? extends Integer> set) {
        Set<? extends Integer> p8 = set;
        C19981l.m26525g(p8, "p0");
        C9491j c9491j = (C9491j) this.receiver;
        ReentrantLock reentrantLock = c9491j.f34270e;
        reentrantLock.lock();
        try {
            List<C9499r> listM14426M0 = C10083v.m14426M0(c9491j.f34269d.values());
            reentrantLock.unlock();
            for (C9499r c9499r : listM14426M0) {
                c9499r.getClass();
                int[] iArr = c9499r.f34316b;
                int length = iArr.length;
                Set<String> setM2531e = C10087z.f36821a;
                if (length != 0) {
                    int i10 = 0;
                    if (length != 1) {
                        C10366i c10366i = new C10366i();
                        int length2 = iArr.length;
                        int i11 = 0;
                        while (i10 < length2) {
                            int i12 = i11 + 1;
                            if (p8.contains(Integer.valueOf(iArr[i10]))) {
                                c10366i.add(c9499r.f34317c[i11]);
                            }
                            i10++;
                            i11 = i12;
                        }
                        setM2531e = C1477b.m2531e(c10366i);
                    } else if (p8.contains(Integer.valueOf(iArr[0]))) {
                        setM2531e = c9499r.f34318d;
                    }
                }
                if (!setM2531e.isEmpty()) {
                    c9499r.f34315a.mo13827a(setM2531e);
                }
            }
            return Unit.f64582a;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
