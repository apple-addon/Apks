package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.X3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17094X3<T> implements InterfaceC17156f4<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17066T3 f55099a;

    /* JADX INFO: renamed from: b */
    public final boolean f55100b;

    public C17094X3(InterfaceC17066T3 interfaceC17066T3) {
        this.f55100b = interfaceC17066T3 instanceof AbstractC17254t3.d;
        this.f55099a = interfaceC17066T3;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: a */
    public final AbstractC17254t3 mo21351a() {
        InterfaceC17066T3 interfaceC17066T3 = this.f55099a;
        return interfaceC17066T3 instanceof AbstractC17254t3 ? (AbstractC17254t3) ((AbstractC17254t3) interfaceC17066T3).mo20794l(4) : interfaceC17066T3.mo21325b().m21726j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: b */
    public final boolean mo21352b(T t9) {
        ((AbstractC17254t3.d) t9).zzc.m21611f();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: c */
    public final void mo21353c(T t9) {
        C17220o4 c17220o4 = ((AbstractC17254t3) t9).zzb;
        if (c17220o4.f55281e) {
            c17220o4.f55281e = false;
        }
        ((AbstractC17254t3.d) t9).zzc.m21610e();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: d */
    public final int mo21354d(AbstractC17254t3 abstractC17254t3) {
        int iHashCode = abstractC17254t3.zzb.hashCode();
        if (!this.f55100b) {
            return iHashCode;
        }
        return ((AbstractC17254t3.d) abstractC17254t3).zzc.f55265a.hashCode() + (iHashCode * 53);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: e */
    public final int mo21355e(AbstractC17045Q2 abstractC17045Q2) {
        C17220o4 c17220o4 = ((AbstractC17254t3) abstractC17045Q2).zzb;
        int iM21422j1 = c17220o4.f55280d;
        if (iM21422j1 == -1) {
            iM21422j1 = 0;
            for (int i10 = 0; i10 < c17220o4.f55277a; i10++) {
                int i11 = c17220o4.f55278b[i10] >>> 3;
                iM21422j1 += AbstractC17147e3.m21422j1(3, (AbstractC17093X2) c17220o4.f55279c[i10]) + AbstractC17147e3.m21426n1(2, i11) + (AbstractC17147e3.m21425m1(8) << 1);
            }
            c17220o4.f55280d = iM21422j1;
        }
        if (this.f55100b) {
            C17178i4 c17178i4 = ((AbstractC17254t3.d) abstractC17045Q2).zzc.f55265a;
            if (c17178i4.f55201b > 0) {
                C17205m3.m21606a(c17178i4.m21467b(0));
                throw null;
            }
            Iterator<T> it = c17178i4.m21470f().iterator();
            if (it.hasNext()) {
                C17205m3.m21606a((Map.Entry) it.next());
                throw null;
            }
        }
        return iM21422j1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: f */
    public final void mo21356f(T t9, InterfaceC16956D4 interfaceC16956D4) throws IOException {
        Iterator<Map.Entry<T, Object>> itM21609d = ((AbstractC17254t3.d) t9).zzc.m21609d();
        if (itM21609d.hasNext()) {
            ((InterfaceC17219o3) ((Map.Entry) itM21609d.next()).getKey()).mo21623c();
            throw null;
        }
        C17220o4 c17220o4 = ((AbstractC17254t3) t9).zzb;
        c17220o4.getClass();
        interfaceC16956D4.getClass();
        for (int i10 = 0; i10 < c17220o4.f55277a; i10++) {
            int i11 = c17220o4.f55278b[i10] >>> 3;
            Object obj = c17220o4.f55279c[i10];
            C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
            c17163g3.getClass();
            boolean z10 = obj instanceof AbstractC17093X2;
            AbstractC17147e3.a aVar = c17163g3.f55198a;
            if (z10) {
                aVar.m21432F1(1, 3);
                aVar.m21433G1(2, i11);
                aVar.m21439v1(3, (AbstractC17093X2) obj);
                aVar.m21432F1(1, 4);
            } else {
                InterfaceC17066T3 interfaceC17066T3 = (InterfaceC17066T3) obj;
                aVar.m21432F1(1, 3);
                aVar.m21433G1(2, i11);
                aVar.m21432F1(3, 2);
                aVar.m21431E1(interfaceC17066T3.mo21326c());
                interfaceC17066T3.mo21327f(aVar);
                aVar.m21432F1(1, 4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095 A[EDGE_INSN: B:51:0x0095->B:34:0x0095 BREAK  A[LOOP:1: B:19:0x0058->B:56:0x0058], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: g */
    public final void mo21357g(T t9, byte[] bArr, int i10, int i11, C17086W2 c17086w2) throws IOException {
        AbstractC17254t3 abstractC17254t3 = (AbstractC17254t3) t9;
        C17220o4 c17220o4 = abstractC17254t3.zzb;
        if (c17220o4 == C17220o4.f55276f) {
            c17220o4 = new C17220o4();
            abstractC17254t3.zzb = c17220o4;
        }
        C17220o4 c17220o5 = c17220o4;
        ((AbstractC17254t3.d) t9).m21729t();
        int iM21313a = i10;
        AbstractC17254t3.f fVar = null;
        while (iM21313a < i11) {
            AbstractC17254t3.f fVarM21498a = fVar;
            int iM21322j = C17065T2.m21322j(bArr, iM21313a, c17086w2);
            int i12 = c17086w2.f55073a;
            InterfaceC17066T3 interfaceC17066T3 = this.f55099a;
            C17170h3 c17170h3 = c17086w2.f55076d;
            if (i12 == 11) {
                int i13 = 0;
                AbstractC17093X2 abstractC17093X2 = null;
                while (iM21322j < i11) {
                    iM21322j = C17065T2.m21322j(bArr, iM21322j, c17086w2);
                    int i14 = c17086w2.f55073a;
                    int i15 = i14 >>> 3;
                    int i16 = i14 & 7;
                    if (i15 == 2) {
                        if (i16 != 0) {
                            if (i14 != 12) {
                                break;
                                break;
                            }
                            iM21322j = C17065T2.m21313a(i14, bArr, iM21322j, i11, c17086w2);
                        } else {
                            iM21322j = C17065T2.m21322j(bArr, iM21322j, c17086w2);
                            i13 = c17086w2.f55073a;
                            fVarM21498a = c17170h3.m21498a(interfaceC17066T3, i13);
                        }
                    } else {
                        if (i15 == 3) {
                            if (fVarM21498a != null) {
                                C17140d4 c17140d4 = C17140d4.f55156c;
                                throw new NoSuchMethodError();
                            }
                            if (i16 == 2) {
                                iM21322j = C17065T2.m21319g(bArr, iM21322j, c17086w2);
                                abstractC17093X2 = (AbstractC17093X2) c17086w2.f55075c;
                            }
                        }
                        if (i14 != 12) {
                            break;
                        } else {
                            iM21322j = C17065T2.m21313a(i14, bArr, iM21322j, i11, c17086w2);
                        }
                    }
                }
                if (abstractC17093X2 != null) {
                    c17220o5.m21627c((i13 << 3) | 2, abstractC17093X2);
                }
                iM21313a = iM21322j;
            } else if ((i12 & 7) == 2) {
                fVarM21498a = c17170h3.m21498a(interfaceC17066T3, i12 >>> 3);
                if (fVarM21498a != null) {
                    C17140d4 c17140d5 = C17140d4.f55156c;
                    throw new NoSuchMethodError();
                }
                iM21313a = C17065T2.m21315c(i12, bArr, iM21322j, i11, c17220o5, c17086w2);
            } else {
                iM21313a = C17065T2.m21313a(i12, bArr, iM21322j, i11, c17086w2);
            }
            fVar = fVarM21498a;
        }
        if (iM21313a != i11) {
            throw C16941B3.m20741c();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: h */
    public final boolean mo21358h(AbstractC17254t3 abstractC17254t3, AbstractC17254t3 abstractC17254t4) {
        if (!abstractC17254t3.zzb.equals(abstractC17254t4.zzb)) {
            return false;
        }
        if (this.f55100b) {
            return ((AbstractC17254t3.d) abstractC17254t3).zzc.equals(((AbstractC17254t3.d) abstractC17254t4).zzc);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: i */
    public final void mo21359i(T t9, T t10) {
        C17171h4.m21501c(t9, t10);
        if (this.f55100b) {
            C17171h4.m21500b(C17184j3.f55232a, t9, t10);
        }
    }
}
