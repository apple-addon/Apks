package p447w1;

import F.C1096d;
import F.C1116y;
import F.K;
import F.W;
import F9.j;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2826f;
import p328pi.a;
import p378s7.x;

/* JADX INFO: renamed from: w1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6562q implements L, Iterable<Map.Entry<? extends K<?>, ? extends Object>>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K<K<?>, Object> f80178a = W.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1116y f80179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f80180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f80181d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p447w1.L
    public final <T> void d(K<T> k10, T t9) {
        boolean z10 = t9 instanceof C6546a;
        K<K<?>, Object> k11 = this.f80178a;
        if (z10 && k11.b(k10)) {
            Object objD = k11.d(k10);
            l.e(objD, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
            C6546a c6546a = (C6546a) objD;
            C6546a c6546a2 = (C6546a) t9;
            String str = c6546a2.f80127a;
            if (str == null) {
                str = c6546a.f80127a;
            }
            InterfaceC2826f interfaceC2826f = c6546a2.f80128b;
            if (interfaceC2826f == null) {
                interfaceC2826f = c6546a.f80128b;
            }
            k11.m(k10, new C6546a(str, interfaceC2826f));
        } else {
            k11.m(k10, t9);
        }
        k10.getClass();
    }

    public final <T> boolean e(K<T> k10) {
        return this.f80178a.b(k10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6562q)) {
            return false;
        }
        C6562q c6562q = (C6562q) obj;
        return l.c(this.f80178a, c6562q.f80178a) && this.f80180c == c6562q.f80180c && this.f80181d == c6562q.f80181d;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005f A[LOOP:0: B:5:0x0028->B:15:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:18:0x0062 A[EDGE_INSN: B:18:0x0062->B:16:0x0062 BREAK  A[LOOP:0: B:5:0x0028->B:15:0x005f], SYNTHETIC] */
    public final C6562q f() {
        C6562q c6562q = new C6562q();
        c6562q.f80180c = this.f80180c;
        c6562q.f80181d = this.f80181d;
        K<K<?>, Object> k10 = c6562q.f80178a;
        k10.getClass();
        K<K<?>, Object> from = this.f80178a;
        l.g(from, "from");
        Object[] objArr = from.f3548b;
        Object[] objArr2 = from.f3549c;
        long[] jArr = from.f3547a;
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
                            k10.m((K<?>) objArr[i13], objArr2[i13]);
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
        return c6562q;
    }

    public final <T> T g(K<T> k10) {
        T t9 = (T) this.f80178a.d(k10);
        if (t9 != null) {
            return t9;
        }
        throw new IllegalStateException("Key not present: " + k10 + " - consider getOrElse or getOrNull");
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f80181d) + j.b(this.f80178a.hashCode() * 31, 31, this.f80180c);
    }

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<? extends K<?>, ? extends Object>> iterator() {
        C1116y c1116y = this.f80179b;
        if (c1116y == null) {
            K<K<?>, Object> k10 = this.f80178a;
            k10.getClass();
            C1116y c1116y2 = new C1116y(k10);
            this.f80179b = c1116y2;
            c1116y = c1116y2;
        }
        return ((C1096d) c1116y.entrySet()).iterator();
    }

    public final <T> T q(K<T> k10, p308oi.a<? extends T> aVar) {
        T t9 = (T) this.f80178a.d(k10);
        return t9 == null ? aVar.invoke() : t9;
    }

    public final void s(C6562q c6562q) {
        K<K<?>, Object> k10 = c6562q.f80178a;
        Object[] objArr = k10.f3548b;
        Object[] objArr2 = k10.f3549c;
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
                        Object obj = objArr[i13];
                        Object obj2 = objArr2[i13];
                        K<?> k11 = (K) obj;
                        K<K<?>, Object> k12 = this.f80178a;
                        Object objD = k12.d(k11);
                        l.e(k11, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                        Object objInvoke = k11.f80115b.invoke(objD, obj2);
                        if (objInvoke != null) {
                            k12.m(k11, objInvoke);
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
        if (this.f80180c) {
            sb2.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f80181d) {
            sb2.append(str);
            sb2.append("isClearingSemantics=true");
            str = ", ";
        }
        K<K<?>, Object> k10 = this.f80178a;
        Object[] objArr = k10.f3548b;
        Object[] objArr2 = k10.f3549c;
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
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            Object obj2 = objArr2[i13];
                            sb2.append(str);
                            sb2.append(((K) obj).f80114a);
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
        return x.f(this) + "{ " + ((Object) sb2) + " }";
    }
}
