package p022B0;

import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;
import p108F.C1184K;
import p108F.C1185L;

/* JADX INFO: renamed from: B0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C0215f<Key, Scope> {
    /* JADX INFO: renamed from: a */
    public static final void m421a(C1184K<Object, Object> c1184k, Key key, Scope scope) {
        int iM2042i = c1184k.m2042i(key);
        boolean z10 = iM2042i < 0;
        Object obj = z10 ? null : c1184k.f3559c[iM2042i];
        if (obj != null) {
            if (obj instanceof C1185L) {
                ((C1185L) obj).m2047d(scope);
            } else if (obj != scope) {
                C1185L c1185l = new C1185L((Object) null);
                c1185l.m2047d(obj);
                c1185l.m2047d(scope);
                scope = (Scope) c1185l;
            }
            scope = (Scope) obj;
        }
        if (!z10) {
            c1184k.f3559c[iM2042i] = scope;
            return;
        }
        int i10 = ~iM2042i;
        c1184k.f3558b[i10] = key;
        c1184k.f3559c[i10] = scope;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m422b(C1184K<Object, Object> c1184k, Key key, Scope scope) {
        Object objM2072d = c1184k.m2072d(key);
        if (objM2072d == null) {
            return false;
        }
        if (!(objM2072d instanceof C1185L)) {
            if (!objM2072d.equals(scope)) {
                return false;
            }
            c1184k.m2044k(key);
            return true;
        }
        C1185L c1185l = (C1185L) objM2072d;
        boolean zM2055l = c1185l.m2055l(scope);
        if (zM2055l && c1185l.m2081b()) {
            c1184k.m2044k(key);
        }
        return zM2055l;
    }

    /* JADX INFO: renamed from: c */
    public static final void m423c(C1184K<Object, Object> c1184k, Scope scope) {
        boolean zM2081b;
        long[] jArr = c1184k.f3557a;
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
                        Object obj = c1184k.f3558b[i13];
                        Object obj2 = c1184k.f3559c[i13];
                        if (obj2 instanceof C1185L) {
                            C19981l.m26523e(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                            C1185L c1185l = (C1185L) obj2;
                            c1185l.m2055l(scope);
                            zM2081b = c1185l.m2081b();
                        } else {
                            zM2081b = obj2 == scope;
                        }
                        if (zM2081b) {
                            c1184k.m2045l(i13);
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
