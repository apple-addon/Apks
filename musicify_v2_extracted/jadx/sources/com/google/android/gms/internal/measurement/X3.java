package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X3<T> implements InterfaceC4599f4<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T3 f53655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f53656b;

    public X3(T3 t9) {
        this.f53656b = t9 instanceof AbstractC4695t3.d;
        this.f53655a = t9;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final AbstractC4695t3 a() {
        T3 t9 = this.f53655a;
        return t9 instanceof AbstractC4695t3 ? (AbstractC4695t3) ((AbstractC4695t3) t9).l(4) : t9.b().j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final boolean b(T t9) {
        ((AbstractC4695t3.d) t9).zzc.f();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void c(T t9) {
        C4662o4 c4662o4 = ((AbstractC4695t3) t9).zzb;
        if (c4662o4.f53837e) {
            c4662o4.f53837e = false;
        }
        ((AbstractC4695t3.d) t9).zzc.e();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final int d(AbstractC4695t3 abstractC4695t3) {
        int iHashCode = abstractC4695t3.zzb.hashCode();
        if (!this.f53656b) {
            return iHashCode;
        }
        return ((AbstractC4695t3.d) abstractC4695t3).zzc.f53821a.hashCode() + (iHashCode * 53);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final int e(Q2 q2) {
        C4662o4 c4662o4 = ((AbstractC4695t3) q2).zzb;
        int iJ1 = c4662o4.f53836d;
        if (iJ1 == -1) {
            iJ1 = 0;
            for (int i10 = 0; i10 < c4662o4.f53833a; i10++) {
                int i11 = c4662o4.f53834b[i10] >>> 3;
                iJ1 += AbstractC4591e3.j1(3, (X2) c4662o4.f53835c[i10]) + AbstractC4591e3.n1(2, i11) + (AbstractC4591e3.m1(8) << 1);
            }
            c4662o4.f53836d = iJ1;
        }
        if (this.f53656b) {
            C4620i4 c4620i4 = ((AbstractC4695t3.d) q2).zzc.f53821a;
            if (c4620i4.f53757b > 0) {
                C4647m3.a(c4620i4.b(0));
                throw null;
            }
            Iterator<T> it = c4620i4.f().iterator();
            if (it.hasNext()) {
                C4647m3.a((Map.Entry) it.next());
                throw null;
            }
        }
        return iJ1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void f(T t9, D4 d10) throws IOException {
        Iterator<Map.Entry<T, Object>> itD = ((AbstractC4695t3.d) t9).zzc.d();
        if (itD.hasNext()) {
            ((InterfaceC4661o3) ((Map.Entry) itD.next()).getKey()).c();
            throw null;
        }
        C4662o4 c4662o4 = ((AbstractC4695t3) t9).zzb;
        c4662o4.getClass();
        d10.getClass();
        for (int i10 = 0; i10 < c4662o4.f53833a; i10++) {
            int i11 = c4662o4.f53834b[i10] >>> 3;
            Object obj = c4662o4.f53835c[i10];
            C4605g3 c4605g3 = (C4605g3) d10;
            c4605g3.getClass();
            boolean z10 = obj instanceof X2;
            AbstractC4591e3.a aVar = c4605g3.f53754a;
            if (z10) {
                aVar.F1(1, 3);
                aVar.G1(2, i11);
                aVar.v1(3, (X2) obj);
                aVar.F1(1, 4);
            } else {
                T3 t10 = (T3) obj;
                aVar.F1(1, 3);
                aVar.G1(2, i11);
                aVar.F1(3, 2);
                aVar.E1(t10.c());
                t10.f(aVar);
                aVar.F1(1, 4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095 A[EDGE_INSN: B:51:0x0095->B:34:0x0095 BREAK  A[LOOP:1: B:19:0x0058->B:56:0x0058], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void g(T t9, byte[] bArr, int i10, int i11, W2 w10) throws IOException {
        AbstractC4695t3 abstractC4695t3 = (AbstractC4695t3) t9;
        C4662o4 c4662o4 = abstractC4695t3.zzb;
        if (c4662o4 == C4662o4.f53832f) {
            c4662o4 = new C4662o4();
            abstractC4695t3.zzb = c4662o4;
        }
        C4662o4 c4662o5 = c4662o4;
        ((AbstractC4695t3.d) t9).t();
        int iA = i10;
        AbstractC4695t3.f fVar = null;
        while (iA < i11) {
            AbstractC4695t3.f fVarA = fVar;
            int iJ = T2.j(bArr, iA, w10);
            int i12 = w10.f53630a;
            T3 t10 = this.f53655a;
            C4612h3 c4612h3 = w10.f53633d;
            if (i12 == 11) {
                int i13 = 0;
                X2 x10 = null;
                while (iJ < i11) {
                    iJ = T2.j(bArr, iJ, w10);
                    int i14 = w10.f53630a;
                    int i15 = i14 >>> 3;
                    int i16 = i14 & 7;
                    if (i15 == 2) {
                        if (i16 != 0) {
                            if (i14 != 12) {
                                break;
                                break;
                            }
                            iJ = T2.a(i14, bArr, iJ, i11, w10);
                        } else {
                            iJ = T2.j(bArr, iJ, w10);
                            i13 = w10.f53630a;
                            fVarA = c4612h3.a(t10, i13);
                        }
                    } else {
                        if (i15 == 3) {
                            if (fVarA != null) {
                                C4585d4 c4585d4 = C4585d4.f53712c;
                                throw new NoSuchMethodError();
                            }
                            if (i16 == 2) {
                                iJ = T2.g(bArr, iJ, w10);
                                x10 = (X2) w10.f53632c;
                            }
                        }
                        if (i14 != 12) {
                            break;
                        } else {
                            iJ = T2.a(i14, bArr, iJ, i11, w10);
                        }
                    }
                }
                if (x10 != null) {
                    c4662o5.c((i13 << 3) | 2, x10);
                }
                iA = iJ;
            } else if ((i12 & 7) == 2) {
                fVarA = c4612h3.a(t10, i12 >>> 3);
                if (fVarA != null) {
                    C4585d4 c4585d5 = C4585d4.f53712c;
                    throw new NoSuchMethodError();
                }
                iA = T2.c(i12, bArr, iJ, i11, c4662o5, w10);
            } else {
                iA = T2.a(i12, bArr, iJ, i11, w10);
            }
            fVar = fVarA;
        }
        if (iA != i11) {
            throw B3.c();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final boolean h(AbstractC4695t3 abstractC4695t3, AbstractC4695t3 abstractC4695t4) {
        if (!abstractC4695t3.zzb.equals(abstractC4695t4.zzb)) {
            return false;
        }
        if (this.f53656b) {
            return ((AbstractC4695t3.d) abstractC4695t3).zzc.equals(((AbstractC4695t3.d) abstractC4695t4).zzc);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void i(T t9, T t10) {
        C4613h4.c(t9, t10);
        if (this.f53656b) {
            C4613h4.b(C4626j3.f53788a, t9, t10);
        }
    }
}
