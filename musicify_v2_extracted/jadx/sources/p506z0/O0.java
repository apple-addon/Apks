package p506z0;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class O0<T> extends C<T> {
    public O0() {
        throw null;
    }

    public abstract P0<T> b(T t9);

    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[PHI: r4
      0x0034: PHI (r4v2 java.lang.Object) = (r4v8 java.lang.Object), (r4v9 java.lang.Object) binds: [B:21:0x0041, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    public final I1<T> c(P0<T> p8, I1<T> i10) {
        Object obj;
        U u9 = null;
        if (i10 instanceof U) {
            if (p8.f85912d) {
                u9 = (U) i10;
                u9.f85926a.setValue(p8.a());
            }
        } else if (i10 instanceof F1) {
            if ((p8.f85910b || p8.f85913e != null) && !p8.f85912d) {
                F1 f10 = (F1) i10;
                boolean zC = l.c(p8.a(), f10.f85870a);
                obj = f10;
                if (zC) {
                    u9 = (I1<T>) obj;
                }
            }
        } else if (i10 instanceof K) {
            p8.getClass();
            K k10 = (K) i10;
            p308oi.l<D, T> lVar = k10.f85895a;
            obj = k10;
            if (lVar == null) {
                u9 = (I1<T>) obj;
            }
        }
        if (u9 != null) {
            return u9;
        }
        if (!p8.f85912d) {
            return new F1(p8.a());
        }
        t1 t1Var = p8.f85911c;
        if (t1Var == null) {
            t1Var = G1.f85886a;
        }
        return new U(new C0(p8.f85913e, t1Var));
    }
}
