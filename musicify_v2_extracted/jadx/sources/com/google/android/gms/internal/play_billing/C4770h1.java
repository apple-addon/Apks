package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4770h1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4770h1 f54109d = new C4770h1(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V1 f54110a = new V1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f54111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f54112c;

    public C4770h1() {
    }

    public static int a(EnumC4810r2 enumC4810r2, int i10, Object obj) {
        int iA;
        int iV;
        int iV2 = W0.v(i10 << 3);
        if (enumC4810r2 == EnumC4810r2.zzj) {
            iV2 += iV2;
        }
        EnumC4810r2 enumC4810r3 = EnumC4810r2.zza;
        EnumC4814s2 enumC4814s2 = EnumC4814s2.zza;
        int iW = 4;
        switch (enumC4810r2.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iW = 8;
                return iW + iV2;
            case 1:
                ((Float) obj).getClass();
                return iW + iV2;
            case 2:
                iW = W0.w(((Long) obj).longValue());
                return iW + iV2;
            case 3:
                iW = W0.w(((Long) obj).longValue());
                return iW + iV2;
            case 4:
                iW = W0.w(((Integer) obj).intValue());
                return iW + iV2;
            case 5:
                ((Long) obj).getClass();
                iW = 8;
                return iW + iV2;
            case 6:
                ((Integer) obj).getClass();
                return iW + iV2;
            case 7:
                ((Boolean) obj).getClass();
                iW = 1;
                return iW + iV2;
            case 8:
                if (obj instanceof U0) {
                    iA = ((U0) obj).f();
                    iV = W0.v(iA);
                } else {
                    int i11 = C4799o2.f54154a;
                    iA = C4787l2.a((String) obj);
                    iV = W0.v(iA);
                }
                iW = iV + iA;
                return iW + iV2;
            case 9:
                iW = ((L1) obj).p();
                return iW + iV2;
            case 10:
                if (obj instanceof C4837y1) {
                    C4837y1 c4837y1 = (C4837y1) obj;
                    iA = c4837y1.f54180c != null ? c4837y1.f54180c.f() : c4837y1.f54181d.p();
                    iV = W0.v(iA);
                } else {
                    iA = ((L1) obj).p();
                    iV = W0.v(iA);
                }
                iW = iV + iA;
                return iW + iV2;
            case 11:
                if (obj instanceof U0) {
                    iA = ((U0) obj).f();
                    iV = W0.v(iA);
                } else {
                    iA = ((byte[]) obj).length;
                    iV = W0.v(iA);
                }
                iW = iV + iA;
                return iW + iV2;
            case 12:
                iW = W0.v(((Integer) obj).intValue());
                return iW + iV2;
            case 13:
                iW = obj instanceof InterfaceC4809r1 ? W0.w(((InterfaceC4809r1) obj).a()) : W0.w(((Integer) obj).intValue());
                return iW + iV2;
            case 14:
                ((Integer) obj).getClass();
                return iW + iV2;
            case 15:
                ((Long) obj).getClass();
                iW = 8;
                return iW + iV2;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iW = W0.v((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iW + iV2;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iW = W0.w((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iW + iV2;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static void d(W0 w10, EnumC4810r2 enumC4810r2, int i10, Object obj) throws IOException {
        if (enumC4810r2 == EnumC4810r2.zzj) {
            w10.q(i10, 3);
            ((L1) obj).a(w10);
            w10.q(i10, 4);
            return;
        }
        w10.q(i10, enumC4810r2.a());
        EnumC4814s2 enumC4814s2 = EnumC4814s2.zza;
        switch (enumC4810r2.ordinal()) {
            case 0:
                w10.k(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                w10.i(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                w10.u(((Long) obj).longValue());
                break;
            case 3:
                w10.u(((Long) obj).longValue());
                break;
            case 4:
                w10.m(((Integer) obj).intValue());
                break;
            case 5:
                w10.k(((Long) obj).longValue());
                break;
            case 6:
                w10.i(((Integer) obj).intValue());
                break;
            case 7:
                w10.c(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof U0)) {
                    w10.p((String) obj);
                } else {
                    w10.g((U0) obj);
                }
                break;
            case 9:
                ((L1) obj).a(w10);
                break;
            case 10:
                w10.n((L1) obj);
                break;
            case 11:
                if (!(obj instanceof U0)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    w10.s(length);
                    w10.d(bArr, 0, length);
                } else {
                    w10.g((U0) obj);
                }
                break;
            case 12:
                w10.s(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof InterfaceC4809r1)) {
                    w10.m(((Integer) obj).intValue());
                } else {
                    w10.m(((InterfaceC4809r1) obj).a());
                }
                break;
            case 14:
                w10.i(((Integer) obj).intValue());
                break;
            case 15:
                w10.k(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                w10.s((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                w10.u((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public static boolean f(Map.Entry entry) {
        ((InterfaceC4766g1) entry.getKey()).c();
        throw null;
    }

    public static final int g(Map.Entry entry) {
        InterfaceC4766g1 interfaceC4766g1 = (InterfaceC4766g1) entry.getKey();
        entry.getValue();
        interfaceC4766g1.c();
        throw null;
    }

    public final Iterator b() {
        V1 v9 = this.f54110a;
        if (v9.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f54112c ? new C4833x1(((Y1) v9.entrySet()).iterator()) : ((Y1) v9.entrySet()).iterator();
    }

    public final void c() {
        if (this.f54111b) {
            return;
        }
        V1 v9 = this.f54110a;
        int i10 = v9.f54066b;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = v9.d(i11).f54053b;
            if (obj instanceof AbstractC4802p1) {
                ((AbstractC4802p1) obj).s();
            }
        }
        Iterator it = v9.b().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof AbstractC4802p1) {
                ((AbstractC4802p1) value).s();
            }
        }
        v9.a();
        this.f54111b = true;
    }

    public final Object clone() throws CloneNotSupportedException {
        C4770h1 c4770h1 = new C4770h1();
        V1 v9 = this.f54110a;
        if (v9.f54066b > 0) {
            W1 w1D = v9.d(0);
            InterfaceC4766g1 interfaceC4766g1 = w1D.f54052a;
            Object obj = w1D.f54053b;
            interfaceC4766g1.d();
            throw null;
        }
        Iterator it = v9.b().iterator();
        if (!it.hasNext()) {
            c4770h1.f54112c = this.f54112c;
            return c4770h1;
        }
        Map.Entry entry = (Map.Entry) it.next();
        InterfaceC4766g1 interfaceC4766g2 = (InterfaceC4766g1) entry.getKey();
        entry.getValue();
        interfaceC4766g2.d();
        throw null;
    }

    public final boolean e() {
        V1 v9 = this.f54110a;
        if (v9.f54066b > 0) {
            f(v9.d(0));
            throw null;
        }
        Iterator it = v9.b().iterator();
        if (!it.hasNext()) {
            return true;
        }
        f((Map.Entry) it.next());
        throw null;
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof C4770h1) {
                V1 v9 = ((C4770h1) obj).f54110a;
                V1 v10 = this.f54110a;
                if (v10.size() == v9.size() && v10.keySet().equals(v9.keySet())) {
                    Iterator it = ((Y1) v10.entrySet()).iterator();
                    do {
                        X1 x10 = (X1) it;
                        if (x10.hasNext()) {
                            Map.Entry entry = (Map.Entry) x10.next();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = v9.get(key);
                            if (value == obj2) {
                                zEquals = true;
                            } else if (value == null || obj2 == null) {
                                zEquals = false;
                            } else if (value instanceof C4837y1) {
                                zEquals = value.equals(obj2);
                            } else {
                                zEquals = obj2 instanceof C4837y1 ? obj2.equals(value) : value.equals(obj2);
                            }
                        }
                    } while (zEquals);
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f54110a.hashCode();
    }

    public C4770h1(int i10) {
        c();
        c();
    }
}
