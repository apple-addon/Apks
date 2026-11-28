package com.apple.android.music.library3;

import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p168Hi.C2007c0;
import p183Ic.InterfaceC2361f;
import p225Kc.C3266g;
import p265Mc.InterfaceC3694a;
import p293O.EnumC4150D0;
import p371Re.InterfaceC5193Q;
import p419U0.C6543c;
import p419U0.C6544d;
import p477X.InterfaceC7514B;
import p649g1.C18623c;
import p740l0.C20082l1;
import p757m1.InterfaceC20458A;
import p902ui.C23539j;
import p903uj.AbstractC23566a0;
import p903uj.AbstractC23578g0;
import p903uj.AbstractC23607z;
import p903uj.C23564Z;
import p903uj.C23576f0;
import p903uj.C23580h0;
import p903uj.C23586k0;
import p903uj.EnumC23596p0;
import p985z1.C25659Q;
import p985z1.C25688s;

/* JADX INFO: renamed from: com.apple.android.music.library3.N0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12941N0 implements InterfaceC3694a, InterfaceC5193Q {
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m16656d(int i10) {
        String str = i10 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 4 ? 3 : 2];
        switch (i10) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i10 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i10 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final long m16657e(long j10, C6544d c6544d) {
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i10);
        float fIntBitsToFloat2 = c6544d.f22021a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i10);
            fIntBitsToFloat2 = c6544d.f22023c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i10);
            }
        }
        int i11 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i11);
        float fIntBitsToFloat5 = c6544d.f22022b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i11);
            fIntBitsToFloat5 = c6544d.f22024d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i11);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    /* JADX INFO: renamed from: f */
    public static final long m16658f(C20082l1 c20082l1, long j10) {
        C6543c c6543c;
        InterfaceC20458A interfaceC20458AM26619e = c20082l1.m26619e();
        if (interfaceC20458AM26619e != null) {
            InterfaceC20458A interfaceC20458AM26616b = c20082l1.m26616b();
            if (interfaceC20458AM26616b != null) {
                c6543c = new C6543c((interfaceC20458AM26619e.mo26998b() && interfaceC20458AM26616b.mo26998b()) ? interfaceC20458AM26619e.mo27002q(interfaceC20458AM26616b, j10) : j10);
            } else {
                c6543c = null;
            }
            if (c6543c != null) {
                return c6543c.f22019a;
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: g */
    public static final int m16659g(InterfaceC7514B interfaceC7514B) {
        return (int) (interfaceC7514B.mo9965a() == EnumC4150D0.Vertical ? interfaceC7514B.mo9967c() & 4294967295L : interfaceC7514B.mo9967c() >> 32);
    }

    /* JADX INFO: renamed from: h */
    public static final long m16660h(C25659Q c25659q, int i10, boolean z10, boolean z11) {
        C25688s c25688s = c25659q.f88232b;
        int iM32039d = c25688s.m32039d(i10);
        if (iM32039d >= c25688s.f88320f) {
            return 9205357640488583168L;
        }
        float fM31974e = c25659q.m31974e(i10, c25659q.m31970a(((!z10 || z11) && (z10 || !z11)) ? Math.max(i10 + (-1), 0) : i10) == c25659q.m31978i(i10));
        long j10 = c25659q.f88233c;
        return (((long) Float.floatToRawIntBits(C23539j.m29859g(c25688s.m32037b(iM32039d), 0.0f, (int) (j10 & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(C23539j.m29859g(fM31974e, 0.0f, (int) (j10 >> 32)))) << 32);
    }

    /* JADX INFO: renamed from: i */
    public static C23586k0 m16661i(List list, AbstractC23578g0 abstractC23578g0, InterfaceC1150k interfaceC1150k, ArrayList arrayList) {
        if (abstractC23578g0 == null) {
            m16656d(1);
            throw null;
        }
        if (interfaceC1150k == null) {
            m16656d(2);
            throw null;
        }
        if (arrayList == null) {
            m16656d(3);
            throw null;
        }
        C23586k0 c23586k0M16662j = m16662j(list, abstractC23578g0, interfaceC1150k, arrayList, null);
        if (c23586k0M16662j != null) {
            return c23586k0M16662j;
        }
        throw new AssertionError("Substitution failed");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00bd  */
    /* JADX INFO: renamed from: j */
    public static C23586k0 m16662j(List list, AbstractC23578g0 abstractC23578g0, InterfaceC1150k interfaceC1150k, ArrayList arrayList, boolean[] zArr) {
        C23586k0 c23586k0;
        if (abstractC23578g0 == null) {
            m16656d(6);
            throw null;
        }
        if (interfaceC1150k == null) {
            m16656d(7);
            throw null;
        }
        if (arrayList == null) {
            m16656d(8);
            throw null;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            InterfaceC1143g0 interfaceC1143g0 = (InterfaceC1143g0) it.next();
            C2007c0 c2007c0M3325P0 = C2007c0.m3325P0(interfaceC1150k, interfaceC1143g0.getAnnotations(), interfaceC1143g0.mo1866x(), interfaceC1143g0.mo1861B(), interfaceC1143g0.getName(), i10, interfaceC1143g0.mo1863M());
            map.put(interfaceC1143g0.mo1227i(), new C23576f0(c2007c0M3325P0.mo1865m()));
            map2.put(interfaceC1143g0, c2007c0M3325P0);
            arrayList.add(c2007c0M3325P0);
            i10++;
        }
        AbstractC23566a0.a aVar = AbstractC23566a0.f78791b;
        C23564Z c23564z = new C23564Z(map);
        C23586k0 c23586k0M29937f = C23586k0.m29937f(abstractC23578g0, c23564z);
        C23586k0 c23586k0M29937f2 = C23586k0.m29937f(new C23580h0(abstractC23578g0), c23564z);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            InterfaceC1143g0 interfaceC1143g1 = (InterfaceC1143g0) it2.next();
            C2007c0 c2007c0 = (C2007c0) map2.get(interfaceC1143g1);
            for (AbstractC23607z abstractC23607z : interfaceC1143g1.getUpperBounds()) {
                InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
                if (interfaceC1144hMo1235d instanceof InterfaceC1143g0) {
                    InterfaceC1143g0 typeParameter = (InterfaceC1143g0) interfaceC1144hMo1235d;
                    C19981l.m26525g(typeParameter, "typeParameter");
                    if (C0748c.m1376q(typeParameter, null, 6)) {
                        c23586k0 = c23586k0M29937f;
                    } else {
                        c23586k0 = c23586k0M29937f2;
                    }
                } else {
                    c23586k0 = c23586k0M29937f2;
                }
                AbstractC23607z abstractC23607zM29941j = c23586k0.m29941j(abstractC23607z, EnumC23596p0.OUT_VARIANCE);
                if (abstractC23607zM29941j == null) {
                    return null;
                }
                if (abstractC23607zM29941j != abstractC23607z && zArr != null) {
                    zArr[0] = true;
                }
                if (c2007c0.f6544x) {
                    throw new IllegalStateException("Type parameter descriptor is already initialized: " + c2007c0.m3329R0());
                }
                if (!C18623c.m24757l(abstractC23607zM29941j)) {
                    c2007c0.f6543l.add(abstractC23607zM29941j);
                }
            }
            if (c2007c0.f6544x) {
                throw new IllegalStateException("Type parameter descriptor is already initialized: " + c2007c0.m3329R0());
            }
            c2007c0.f6544x = true;
        }
        return c23586k0M29937f;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20889C());
    }

    @Override // p265Mc.InterfaceC3694a
    /* JADX INFO: renamed from: b */
    public File mo5717b(InterfaceC2361f interfaceC2361f) {
        return null;
    }

    @Override // p265Mc.InterfaceC3694a
    /* JADX INFO: renamed from: c */
    public void mo5718c(InterfaceC2361f interfaceC2361f, C3266g c3266g) {
    }
}
