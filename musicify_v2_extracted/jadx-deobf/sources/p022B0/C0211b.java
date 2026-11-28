package p022B0;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import ni.InterfaceC20884b;
import p108F.C1181H;
import p108F.C1184K;
import p108F.C1190Q;
import p803oi.InterfaceC21233l;
import p902ui.C23535f;
import p902ui.C23539j;
import p984z0.C25605n0;

/* JADX INFO: renamed from: B0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C0211b<K, V> {

    /* JADX INFO: renamed from: a */
    public final C1184K<Object, Object> f731a;

    public /* synthetic */ C0211b(C1184K c1184k) {
        this.f731a = c1184k;
    }

    /* JADX INFO: renamed from: a */
    public static final void m397a(C1184K<Object, Object> c1184k, K k10, V v9) {
        int iM2042i = c1184k.m2042i(k10);
        boolean z10 = iM2042i < 0;
        Object obj = z10 ? null : c1184k.f3559c[iM2042i];
        C19968J.m26508f(obj);
        if (obj != null) {
            if (obj instanceof C1181H) {
                C1181H c1181h = (C1181H) obj;
                c1181h.m2024g(v9);
                v9 = (V) c1181h;
            } else {
                Object[] objArr = C1190Q.f3539a;
                C1181H c1181h2 = new C1181H(2);
                c1181h2.m2024g(obj);
                c1181h2.m2024g(v9);
                v9 = (V) c1181h2;
            }
        }
        if (!z10) {
            c1184k.f3559c[iM2042i] = v9;
            return;
        }
        int i10 = ~iM2042i;
        c1184k.f3558b[i10] = k10;
        c1184k.f3559c[i10] = v9;
    }

    /* JADX INFO: renamed from: b */
    public static C1184K m398b() {
        return new C1184K((Object) null);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m399c(C1184K c1184k, C25605n0 c25605n0) {
        Object objM2072d = c1184k.m2072d(c25605n0);
        if (objM2072d == null) {
            return null;
        }
        if (!(objM2072d instanceof C1181H)) {
            c1184k.m2044k(c25605n0);
            return objM2072d;
        }
        C1181H c1181h = (C1181H) objM2072d;
        if (c1181h.m2063d()) {
            throw new NoSuchElementException("List is empty.");
        }
        int i10 = c1181h.f3537b - 1;
        E eM2061b = c1181h.m2061b(i10);
        c1181h.m2029l(i10);
        C19981l.m26523e(eM2061b, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
        if (c1181h.m2063d()) {
            c1184k.m2044k(c25605n0);
        }
        if (c1181h.f3537b == 1) {
            c1184k.m2046m(c25605n0, c1181h.m2060a());
        }
        return eM2061b;
    }

    /* JADX INFO: renamed from: d */
    public static final void m400d(C1184K c1184k, C25605n0 c25605n0, InterfaceC21233l interfaceC21233l) {
        Object objM2072d = c1184k.m2072d(c25605n0);
        if (objM2072d != null) {
            if (!(objM2072d instanceof C1181H)) {
                if (((Boolean) interfaceC21233l.invoke(objM2072d)).booleanValue()) {
                    c1184k.m2044k(c25605n0);
                    return;
                }
                return;
            }
            C1181H c1181h = (C1181H) objM2072d;
            int i10 = c1181h.f3537b;
            Object[] objArr = c1181h.f3536a;
            int i11 = 0;
            C23535f c23535fM29866n = C23539j.m29866n(0, i10);
            int i12 = c23535fM29866n.f78732a;
            int i13 = c23535fM29866n.f78733b;
            if (i12 <= i13) {
                while (true) {
                    objArr[i12 - i11] = objArr[i12];
                    if (((Boolean) interfaceC21233l.invoke(objArr[i12])).booleanValue()) {
                        i11++;
                    }
                    if (i12 == i13) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            C20236f0.m26740v(objArr, null, i10 - i11, i10);
            c1181h.f3537b -= i11;
            if (c1181h.m2063d()) {
                c1184k.m2044k(c25605n0);
            }
            if (c1181h.f3537b == 0) {
                c1184k.m2046m(c25605n0, c1181h.m2060a());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0068 A[LOOP:0: B:9:0x001f->B:22:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[EDGE_INSN: B:25:0x006b->B:23:0x006b BREAK  A[LOOP:0: B:9:0x001f->B:22:0x0068], SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public static final C1181H m401e(C1184K c1184k) {
        if (c1184k.m2073e()) {
            C1181H c1181h = C1190Q.f3540b;
            C19981l.m26523e(c1181h, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>");
            return c1181h;
        }
        C1181H c1181h2 = new C1181H((Object) null);
        Object[] objArr = c1184k.f3559c;
        long[] jArr = c1184k.f3557a;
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
                            if (obj instanceof C1181H) {
                                C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.collection.MultiValueMap>");
                                c1181h2.m2025h((C1181H) obj);
                            } else {
                                C19981l.m26523e(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                                c1181h2.m2024g(obj);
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
        return c1181h2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0211b) {
            return C19981l.m26521c(this.f731a, ((C0211b) obj).f731a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f731a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.f731a + ')';
    }
}
