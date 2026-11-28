package p921w1;

import ai.InterfaceC8529f;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p108F.C1184K;
import p108F.C1195W;
import p108F.C1205d;
import p108F.C1230y;
import p118F9.C1364j;
import p803oi.InterfaceC21222a;
import p819pi.InterfaceC21665a;
import p869s7.C23116x;

/* JADX INFO: renamed from: w1.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24276q implements InterfaceC24253L, Iterable<Map.Entry<? extends C24252K<?>, ? extends Object>>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C1184K<C24252K<?>, Object> f82005a = C1195W.m2076b();

    /* JADX INFO: renamed from: b */
    public C1230y f82006b;

    /* JADX INFO: renamed from: c */
    public boolean f82007c;

    /* JADX INFO: renamed from: d */
    public boolean f82008d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p921w1.InterfaceC24253L
    /* JADX INFO: renamed from: d */
    public final <T> void mo11527d(C24252K<T> c24252k, T t9) {
        boolean z10 = t9 instanceof C24260a;
        C1184K<C24252K<?>, Object> c1184k = this.f82005a;
        if (z10 && c1184k.m2070b(c24252k)) {
            Object objM2072d = c1184k.m2072d(c24252k);
            C19981l.m26523e(objM2072d, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
            C24260a c24260a = (C24260a) objM2072d;
            C24260a c24260a2 = (C24260a) t9;
            String str = c24260a2.f81952a;
            if (str == null) {
                str = c24260a.f81952a;
            }
            InterfaceC8529f interfaceC8529f = c24260a2.f81953b;
            if (interfaceC8529f == null) {
                interfaceC8529f = c24260a.f81953b;
            }
            c1184k.m2046m(c24252k, new C24260a(str, interfaceC8529f));
        } else {
            c1184k.m2046m(c24252k, t9);
        }
        c24252k.getClass();
    }

    /* JADX INFO: renamed from: e */
    public final <T> boolean m30486e(C24252K<T> c24252k) {
        return this.f82005a.m2070b(c24252k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24276q)) {
            return false;
        }
        C24276q c24276q = (C24276q) obj;
        return C19981l.m26521c(this.f82005a, c24276q.f82005a) && this.f82007c == c24276q.f82007c && this.f82008d == c24276q.f82008d;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005f A[LOOP:0: B:5:0x0028->B:15:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:18:0x0062 A[EDGE_INSN: B:18:0x0062->B:16:0x0062 BREAK  A[LOOP:0: B:5:0x0028->B:15:0x005f], SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public final C24276q m30487f() {
        C24276q c24276q = new C24276q();
        c24276q.f82007c = this.f82007c;
        c24276q.f82008d = this.f82008d;
        C1184K<C24252K<?>, Object> c1184k = c24276q.f82005a;
        c1184k.getClass();
        C1184K<C24252K<?>, Object> from = this.f82005a;
        C19981l.m26525g(from, "from");
        Object[] objArr = from.f3558b;
        Object[] objArr2 = from.f3559c;
        long[] jArr = from.f3557a;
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
                            int i13 = (i10 << 3) + i12;
                            c1184k.m2046m((C24252K<?>) objArr[i13], objArr2[i13]);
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
        return c24276q;
    }

    /* JADX INFO: renamed from: g */
    public final <T> T m30488g(C24252K<T> c24252k) {
        T t9 = (T) this.f82005a.m2072d(c24252k);
        if (t9 != null) {
            return t9;
        }
        throw new IllegalStateException("Key not present: " + c24252k + " - consider getOrElse or getOrNull");
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f82008d) + C1364j.m2296b(this.f82005a.hashCode() * 31, 31, this.f82007c);
    }

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<? extends C24252K<?>, ? extends Object>> iterator() {
        C1230y c1230y = this.f82006b;
        if (c1230y == null) {
            C1184K<C24252K<?>, Object> c1184k = this.f82005a;
            c1184k.getClass();
            C1230y c1230y2 = new C1230y(c1184k);
            this.f82006b = c1230y2;
            c1230y = c1230y2;
        }
        return ((C1205d) c1230y.entrySet()).iterator();
    }

    /* JADX INFO: renamed from: q */
    public final <T> T m30489q(C24252K<T> c24252k, InterfaceC21222a<? extends T> interfaceC21222a) {
        T t9 = (T) this.f82005a.m2072d(c24252k);
        return t9 == null ? interfaceC21222a.invoke() : t9;
    }

    /* JADX INFO: renamed from: s */
    public final void m30490s(C24276q c24276q) {
        C1184K<C24252K<?>, Object> c1184k = c24276q.f82005a;
        Object[] objArr = c1184k.f3558b;
        Object[] objArr2 = c1184k.f3559c;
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
                        Object obj = objArr[i13];
                        Object obj2 = objArr2[i13];
                        C24252K<?> c24252k = (C24252K) obj;
                        C1184K<C24252K<?>, Object> c1184k2 = this.f82005a;
                        Object objM2072d = c1184k2.m2072d(c24252k);
                        C19981l.m26523e(c24252k, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                        Object objInvoke = c24252k.f81940b.invoke(objM2072d, obj2);
                        if (objInvoke != null) {
                            c1184k2.m2046m(c24252k, objInvoke);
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

    /* JADX WARN: Code duplicated, block: B:21:0x0078 A[DONT_INVERT, PHI: r2
      0x0078: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String) binds: [B:13:0x003f, B:20:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x007a A[LOOP:0: B:12:0x0031->B:22:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x007d A[EDGE_INSN: B:26:0x007d->B:23:0x007d BREAK  A[LOOP:0: B:12:0x0031->B:22:0x007a], SYNTHETIC] */
    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (this.f82007c) {
            sb2.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f82008d) {
            sb2.append(str);
            sb2.append("isClearingSemantics=true");
            str = ", ";
        }
        C1184K<C24252K<?>, Object> c1184k = this.f82005a;
        Object[] objArr = c1184k.f3558b;
        Object[] objArr2 = c1184k.f3559c;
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
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            Object obj2 = objArr2[i13];
                            sb2.append(str);
                            sb2.append(((C24252K) obj).f81939a);
                            sb2.append(" : ");
                            sb2.append(obj2);
                            str = ", ";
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
        return C23116x.m29408f(this) + "{ " + ((Object) sb2) + " }";
    }
}
