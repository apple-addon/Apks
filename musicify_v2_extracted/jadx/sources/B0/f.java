package B0;

import F.K;
import F.L;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class f<Key, Scope> {
    public static final void a(K<Object, Object> k10, Key key, Scope scope) {
        int i10 = k10.i(key);
        boolean z10 = i10 < 0;
        Object obj = z10 ? null : k10.f3549c[i10];
        if (obj != null) {
            if (obj instanceof L) {
                ((L) obj).d(scope);
            } else if (obj != scope) {
                L l = new L((Object) null);
                l.d(obj);
                l.d(scope);
                scope = (Scope) l;
            }
            scope = (Scope) obj;
        }
        if (!z10) {
            k10.f3549c[i10] = scope;
            return;
        }
        int i11 = ~i10;
        k10.f3548b[i11] = key;
        k10.f3549c[i11] = scope;
    }

    public static final boolean b(K<Object, Object> k10, Key key, Scope scope) {
        Object objD = k10.d(key);
        if (objD == null) {
            return false;
        }
        if (!(objD instanceof L)) {
            if (!objD.equals(scope)) {
                return false;
            }
            k10.k(key);
            return true;
        }
        L l = (L) objD;
        boolean zL = l.l(scope);
        if (zL && l.b()) {
            k10.k(key);
        }
        return zL;
    }

    public static final void c(K<Object, Object> k10, Scope scope) {
        boolean zB;
        long[] jArr = k10.f3547a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = k10.f3548b[i13];
                        Object obj2 = k10.f3549c[i13];
                        if (obj2 instanceof L) {
                            l.e(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                            L l = (L) obj2;
                            l.l(scope);
                            zB = l.b();
                        } else {
                            zB = obj2 == scope;
                        }
                        if (zB) {
                            k10.l(i13);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }
}
