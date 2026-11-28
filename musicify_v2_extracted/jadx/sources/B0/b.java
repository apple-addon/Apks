package B0;

import F.H;
import F.K;
import F.Q;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.l;
import p242la.C5335f0;
import p425ui.j;
import p506z0.C6989n0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class b<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K<Object, Object> f754a;

    public /* synthetic */ b(K k10) {
        this.f754a = k10;
    }

    public static final void a(K<Object, Object> k10, K k11, V v9) {
        int i10 = k10.i(k11);
        boolean z10 = i10 < 0;
        Object obj = z10 ? null : k10.f3549c[i10];
        J.f(obj);
        if (obj != null) {
            if (obj instanceof H) {
                H h3 = (H) obj;
                h3.g(v9);
                v9 = (V) h3;
            } else {
                Object[] objArr = Q.f3529a;
                H h10 = new H(2);
                h10.g(obj);
                h10.g(v9);
                v9 = (V) h10;
            }
        }
        if (!z10) {
            k10.f3549c[i10] = v9;
            return;
        }
        int i11 = ~i10;
        k10.f3548b[i11] = k11;
        k10.f3549c[i11] = v9;
    }

    public static K b() {
        return new K((Object) null);
    }

    public static final Object c(K k10, C6989n0 c6989n0) {
        Object objD = k10.d(c6989n0);
        if (objD == null) {
            return null;
        }
        if (!(objD instanceof H)) {
            k10.k(c6989n0);
            return objD;
        }
        H h3 = (H) objD;
        if (h3.d()) {
            throw new NoSuchElementException("List is empty.");
        }
        int i10 = h3.f3527b - 1;
        E eB = h3.b(i10);
        h3.l(i10);
        l.e(eB, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
        if (h3.d()) {
            k10.k(c6989n0);
        }
        if (h3.f3527b == 1) {
            k10.m(c6989n0, h3.a());
        }
        return eB;
    }

    public static final void d(K k10, C6989n0 c6989n0, p308oi.l lVar) {
        Object objD = k10.d(c6989n0);
        if (objD != null) {
            if (!(objD instanceof H)) {
                if (((Boolean) lVar.invoke(objD)).booleanValue()) {
                    k10.k(c6989n0);
                    return;
                }
                return;
            }
            H h3 = (H) objD;
            int i10 = h3.f3527b;
            Object[] objArr = h3.f3526a;
            int i11 = 0;
            p425ui.f fVarN = j.n(0, i10);
            int i12 = fVarN.f76976a;
            int i13 = fVarN.f76977b;
            if (i12 <= i13) {
                while (true) {
                    objArr[i12 - i11] = objArr[i12];
                    if (((Boolean) lVar.invoke(objArr[i12])).booleanValue()) {
                        i11++;
                    }
                    if (i12 == i13) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            C5335f0.v(objArr, null, i10 - i11, i10);
            h3.f3527b -= i11;
            if (h3.d()) {
                k10.k(c6989n0);
            }
            if (h3.f3527b == 0) {
                k10.m(c6989n0, h3.a());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0068 A[LOOP:0: B:9:0x001f->B:22:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[EDGE_INSN: B:25:0x006b->B:23:0x006b BREAK  A[LOOP:0: B:9:0x001f->B:22:0x0068], SYNTHETIC] */
    public static final H e(K k10) {
        if (k10.e()) {
            H h3 = Q.f3530b;
            l.e(h3, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>");
            return h3;
        }
        H h10 = new H((Object) null);
        Object[] objArr = k10.f3549c;
        long[] jArr = k10.f3547a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            Object obj = objArr[(i10 << 3) + i12];
                            if (obj instanceof H) {
                                l.e(obj, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.collection.MultiValueMap>");
                                h10.h((H) obj);
                            } else {
                                l.e(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                                h10.g(obj);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 != length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return h10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return l.c(this.f754a, ((b) obj).f754a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f754a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.f754a + ')';
    }
}
