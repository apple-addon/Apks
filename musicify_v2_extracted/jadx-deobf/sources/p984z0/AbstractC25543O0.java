package p984z0;

import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: z0.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25543O0<T> extends AbstractC25511C<T> {
    public AbstractC25543O0() {
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public abstract C25545P0<T> mo31680b(T t9);

    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[PHI: r4
      0x0034: PHI (r4v2 java.lang.Object) = (r4v8 java.lang.Object), (r4v9 java.lang.Object) binds: [B:21:0x0041, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: c */
    public final InterfaceC25531I1<T> m31703c(C25545P0<T> c25545p0, InterfaceC25531I1<T> interfaceC25531I1) {
        Object obj;
        C25553U c25553u = null;
        if (interfaceC25531I1 instanceof C25553U) {
            if (c25545p0.f87818d) {
                c25553u = (C25553U) interfaceC25531I1;
                c25553u.f87832a.setValue(c25545p0.m31704a());
            }
        } else if (interfaceC25531I1 instanceof C25522F1) {
            if ((c25545p0.f87816b || c25545p0.f87819e != null) && !c25545p0.f87818d) {
                C25522F1 c25522f1 = (C25522F1) interfaceC25531I1;
                boolean zM26521c = C19981l.m26521c(c25545p0.m31704a(), c25522f1.f87775a);
                obj = c25522f1;
                if (zM26521c) {
                    c25553u = (InterfaceC25531I1<T>) obj;
                }
            }
        } else if (interfaceC25531I1 instanceof C25534K) {
            c25545p0.getClass();
            C25534K c25534k = (C25534K) interfaceC25531I1;
            InterfaceC21233l<InterfaceC25514D, T> interfaceC21233l = c25534k.f87801a;
            obj = c25534k;
            if (interfaceC21233l == null) {
                c25553u = (InterfaceC25531I1<T>) obj;
            }
        }
        if (c25553u != null) {
            return c25553u;
        }
        if (!c25545p0.f87818d) {
            return new C25522F1(c25545p0.m31704a());
        }
        InterfaceC25624t1 interfaceC25624t1 = c25545p0.f87817c;
        if (interfaceC25624t1 == null) {
            interfaceC25624t1 = C25525G1.f87792a;
        }
        return new C25553U(new C25512C0(c25545p0.f87819e, interfaceC25624t1));
    }
}
