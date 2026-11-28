package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17439h1 {

    /* JADX INFO: renamed from: d */
    public static final C17439h1 f55554d = new C17439h1(0);

    /* JADX INFO: renamed from: a */
    public final C17384V1 f55555a = new C17384V1();

    /* JADX INFO: renamed from: b */
    public boolean f55556b;

    /* JADX INFO: renamed from: c */
    public boolean f55557c;

    public C17439h1() {
    }

    /* JADX INFO: renamed from: a */
    public static int m22067a(EnumC17490r2 enumC17490r2, int i10, Object obj) {
        int iM22114a;
        int iM21965v;
        int iM21965v2 = C17387W0.m21965v(i10 << 3);
        if (enumC17490r2 == EnumC17490r2.zzj) {
            iM21965v2 += iM21965v2;
        }
        EnumC17490r2 enumC17490r3 = EnumC17490r2.zza;
        EnumC17495s2 enumC17495s2 = EnumC17495s2.zza;
        int iM21966w = 4;
        switch (enumC17490r2.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iM21966w = 8;
                return iM21966w + iM21965v2;
            case 1:
                ((Float) obj).getClass();
                return iM21966w + iM21965v2;
            case 2:
                iM21966w = C17387W0.m21966w(((Long) obj).longValue());
                return iM21966w + iM21965v2;
            case 3:
                iM21966w = C17387W0.m21966w(((Long) obj).longValue());
                return iM21966w + iM21965v2;
            case 4:
                iM21966w = C17387W0.m21966w(((Integer) obj).intValue());
                return iM21966w + iM21965v2;
            case 5:
                ((Long) obj).getClass();
                iM21966w = 8;
                return iM21966w + iM21965v2;
            case 6:
                ((Integer) obj).getClass();
                return iM21966w + iM21965v2;
            case 7:
                ((Boolean) obj).getClass();
                iM21966w = 1;
                return iM21966w + iM21965v2;
            case 8:
                if (obj instanceof AbstractC17379U0) {
                    iM22114a = ((AbstractC17379U0) obj).mo21926f();
                    iM21965v = C17387W0.m21965v(iM22114a);
                } else {
                    int i11 = C17475o2.f55599a;
                    iM22114a = C17460l2.m22114a((String) obj);
                    iM21965v = C17387W0.m21965v(iM22114a);
                }
                iM21966w = iM21965v + iM22114a;
                return iM21966w + iM21965v2;
            case 9:
                iM21966w = ((InterfaceC17345L1) obj).mo21849p();
                return iM21966w + iM21965v2;
            case 10:
                if (obj instanceof C17518y1) {
                    C17518y1 c17518y1 = (C17518y1) obj;
                    iM22114a = c17518y1.f55625c != null ? c17518y1.f55625c.mo21926f() : c17518y1.f55626d.mo21849p();
                    iM21965v = C17387W0.m21965v(iM22114a);
                } else {
                    iM22114a = ((InterfaceC17345L1) obj).mo21849p();
                    iM21965v = C17387W0.m21965v(iM22114a);
                }
                iM21966w = iM21965v + iM22114a;
                return iM21966w + iM21965v2;
            case 11:
                if (obj instanceof AbstractC17379U0) {
                    iM22114a = ((AbstractC17379U0) obj).mo21926f();
                    iM21965v = C17387W0.m21965v(iM22114a);
                } else {
                    iM22114a = ((byte[]) obj).length;
                    iM21965v = C17387W0.m21965v(iM22114a);
                }
                iM21966w = iM21965v + iM22114a;
                return iM21966w + iM21965v2;
            case 12:
                iM21966w = C17387W0.m21965v(((Integer) obj).intValue());
                return iM21966w + iM21965v2;
            case 13:
                iM21966w = obj instanceof InterfaceC17489r1 ? C17387W0.m21966w(((InterfaceC17489r1) obj).mo21775a()) : C17387W0.m21966w(((Integer) obj).intValue());
                return iM21966w + iM21965v2;
            case 14:
                ((Integer) obj).getClass();
                return iM21966w + iM21965v2;
            case 15:
                ((Long) obj).getClass();
                iM21966w = 8;
                return iM21966w + iM21965v2;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iM21966w = C17387W0.m21965v((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iM21966w + iM21965v2;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iM21966w = C17387W0.m21966w((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iM21966w + iM21965v2;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m22068d(C17387W0 c17387w0, EnumC17490r2 enumC17490r2, int i10, Object obj) throws IOException {
        if (enumC17490r2 == EnumC17490r2.zzj) {
            c17387w0.m21983q(i10, 3);
            ((InterfaceC17345L1) obj).mo21847a(c17387w0);
            c17387w0.m21983q(i10, 4);
            return;
        }
        c17387w0.m21983q(i10, enumC17490r2.m22150a());
        EnumC17495s2 enumC17495s2 = EnumC17495s2.zza;
        switch (enumC17490r2.ordinal()) {
            case 0:
                c17387w0.m21977k(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c17387w0.m21975i(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c17387w0.m21987u(((Long) obj).longValue());
                break;
            case 3:
                c17387w0.m21987u(((Long) obj).longValue());
                break;
            case 4:
                c17387w0.m21979m(((Integer) obj).intValue());
                break;
            case 5:
                c17387w0.m21977k(((Long) obj).longValue());
                break;
            case 6:
                c17387w0.m21975i(((Integer) obj).intValue());
                break;
            case 7:
                c17387w0.m21969c(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof AbstractC17379U0)) {
                    c17387w0.m21982p((String) obj);
                } else {
                    c17387w0.m21973g((AbstractC17379U0) obj);
                }
                break;
            case 9:
                ((InterfaceC17345L1) obj).mo21847a(c17387w0);
                break;
            case 10:
                c17387w0.m21980n((InterfaceC17345L1) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC17379U0)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c17387w0.m21985s(length);
                    c17387w0.m21970d(bArr, 0, length);
                } else {
                    c17387w0.m21973g((AbstractC17379U0) obj);
                }
                break;
            case 12:
                c17387w0.m21985s(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof InterfaceC17489r1)) {
                    c17387w0.m21979m(((Integer) obj).intValue());
                } else {
                    c17387w0.m21979m(((InterfaceC17489r1) obj).mo21775a());
                }
                break;
            case 14:
                c17387w0.m21975i(((Integer) obj).intValue());
                break;
            case 15:
                c17387w0.m21977k(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                c17387w0.m21985s((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                c17387w0.m21987u((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m22069f(Map.Entry entry) {
        ((InterfaceC17434g1) entry.getKey()).mo22061c();
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public static final int m22070g(Map.Entry entry) {
        InterfaceC17434g1 interfaceC17434g1 = (InterfaceC17434g1) entry.getKey();
        entry.getValue();
        interfaceC17434g1.mo22061c();
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final Iterator m22071b() {
        C17384V1 c17384v1 = this.f55555a;
        if (c17384v1.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f55557c ? new C17514x1(((C17396Y1) c17384v1.entrySet()).iterator()) : ((C17396Y1) c17384v1.entrySet()).iterator();
    }

    /* JADX INFO: renamed from: c */
    public final void m22072c() {
        if (this.f55556b) {
            return;
        }
        C17384V1 c17384v1 = this.f55555a;
        int i10 = c17384v1.f55511b;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = c17384v1.m22021d(i11).f55498b;
            if (obj instanceof AbstractC17479p1) {
                ((AbstractC17479p1) obj).m22138s();
            }
        }
        Iterator it = c17384v1.m22019b().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof AbstractC17479p1) {
                ((AbstractC17479p1) value).m22138s();
            }
        }
        c17384v1.mo21962a();
        this.f55556b = true;
    }

    public final Object clone() throws CloneNotSupportedException {
        C17439h1 c17439h1 = new C17439h1();
        C17384V1 c17384v1 = this.f55555a;
        if (c17384v1.f55511b > 0) {
            C17388W1 c17388w1M22021d = c17384v1.m22021d(0);
            InterfaceC17434g1 interfaceC17434g1 = c17388w1M22021d.f55497a;
            Object obj = c17388w1M22021d.f55498b;
            interfaceC17434g1.mo22062d();
            throw null;
        }
        Iterator it = c17384v1.m22019b().iterator();
        if (!it.hasNext()) {
            c17439h1.f55557c = this.f55557c;
            return c17439h1;
        }
        Map.Entry entry = (Map.Entry) it.next();
        InterfaceC17434g1 interfaceC17434g2 = (InterfaceC17434g1) entry.getKey();
        entry.getValue();
        interfaceC17434g2.mo22062d();
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m22073e() {
        C17384V1 c17384v1 = this.f55555a;
        if (c17384v1.f55511b > 0) {
            m22069f(c17384v1.m22021d(0));
            throw null;
        }
        Iterator it = c17384v1.m22019b().iterator();
        if (!it.hasNext()) {
            return true;
        }
        m22069f((Map.Entry) it.next());
        throw null;
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof C17439h1) {
                C17384V1 c17384v1 = ((C17439h1) obj).f55555a;
                C17384V1 c17384v2 = this.f55555a;
                if (c17384v2.size() == c17384v1.size() && c17384v2.keySet().equals(c17384v1.keySet())) {
                    Iterator it = ((C17396Y1) c17384v2.entrySet()).iterator();
                    do {
                        C17392X1 c17392x1 = (C17392X1) it;
                        if (c17392x1.hasNext()) {
                            Map.Entry entry = (Map.Entry) c17392x1.next();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = c17384v1.get(key);
                            if (value == obj2) {
                                zEquals = true;
                            } else if (value == null || obj2 == null) {
                                zEquals = false;
                            } else if (value instanceof C17518y1) {
                                zEquals = value.equals(obj2);
                            } else {
                                zEquals = obj2 instanceof C17518y1 ? obj2.equals(value) : value.equals(obj2);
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
        return this.f55555a.hashCode();
    }

    public C17439h1(int i10) {
        m22072c();
        m22072c();
    }
}
