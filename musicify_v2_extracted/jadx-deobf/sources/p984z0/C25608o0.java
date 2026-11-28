package p984z0;

import bi.C10080s;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p022B0.C0210a;
import p032Ba.C0314f0;
import p108F.AbstractC1189P;
import p108F.C1181H;
import p108F.C1184K;
import p108F.C1195W;

/* JADX INFO: renamed from: z0.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25608o0 {

    /* JADX INFO: renamed from: a */
    public final C25600l1 f87997a;

    public C25608o0(C25600l1 c25600l1) {
        this.f87997a = c25600l1;
    }

    /* JADX INFO: renamed from: a */
    public static final void m31843a(C25609o1 c25609o1, int i10) {
        while (c25609o1.f88019v >= 0 && c25609o1.f88018u <= i10) {
            c25609o1.m31861O();
            c25609o1.m31879j();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final C1184K m31844b(InterfaceC25571c interfaceC25571c, AbstractC1189P abstractC1189P) {
        C25600l1 c25600l1;
        int i10;
        int i11 = 1;
        int i12 = 1;
        int i13 = 1;
        int i14 = 1;
        int i15 = 1;
        int i16 = 1;
        int i17 = 1;
        int i18 = 1;
        boolean z10 = true;
        Object[] objArr = abstractC1189P.f3536a;
        int i19 = abstractC1189P.f3537b;
        Object[] objArr2 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        boolean z11 = false;
        int i24 = 0;
        while (true) {
            c25600l1 = this.f87997a;
            if (i24 >= i19) {
                break;
            }
            if (!c25600l1.m31791q(((C25611p0) objArr[i24]).f88028e)) {
                C1181H c1181h = new C1181H((Object) null);
                Object[] objArr3 = abstractC1189P.f3536a;
                int i25 = abstractC1189P.f3537b;
                for (int i26 = i20; i26 < i25; i26 += i13) {
                    Object obj = objArr3[i26];
                    if (c25600l1.m31791q(((C25611p0) obj).f88028e)) {
                        c1181h.m2024g(obj);
                    }
                }
                abstractC1189P = c1181h;
                break;
            }
            i24 += i12;
        }
        C0314f0 c0314f0 = new C0314f0(this, 8);
        if (abstractC1189P.f3537b > i11) {
            Comparable comparable = (Comparable) c0314f0.invoke(abstractC1189P.m2061b(i22));
            int i27 = abstractC1189P.f3537b;
            int i28 = i17;
            while (i28 < i27) {
                Comparable comparable2 = (Comparable) c0314f0.invoke(abstractC1189P.m2061b(i28));
                if (comparable.compareTo(comparable2) > 0) {
                    C1181H c1181h2 = new C1181H(abstractC1189P.f3537b);
                    Object[] objArr4 = abstractC1189P.f3536a;
                    int i29 = abstractC1189P.f3537b;
                    for (int i30 = i21; i30 < i29; i30 += i15) {
                        c1181h2.m2024g(objArr4[i30]);
                    }
                    C1181H.b bVar = c1181h2.f3492c;
                    if (bVar == null) {
                        bVar = new C1181H.b(c1181h2);
                        c1181h2.f3492c = bVar;
                    }
                    if (bVar.f3495a.f3537b > i16) {
                        C10080s.m14412P(bVar, new C0210a(c0314f0, objArr2 == true ? 1 : 0));
                    }
                    abstractC1189P = c1181h2;
                    break;
                }
                i28 += i14;
                comparable = comparable2;
            }
        }
        if (abstractC1189P.m2063d()) {
            C1184K c1184k = C1195W.f3563b;
            C19981l.m26523e(c1184k, "null cannot be cast to non-null type androidx.collection.ScatterMap<K of androidx.collection.ScatterMapKt.emptyScatterMap, V of androidx.collection.ScatterMapKt.emptyScatterMap>");
            return c1184k;
        }
        C1184K c1184kM2076b = C1195W.m2076b();
        C25609o1 c25609o1M31790g = c25600l1.m31790g();
        try {
            Object[] objArr5 = abstractC1189P.f3536a;
            int i31 = abstractC1189P.f3537b;
            for (int i32 = i23; i32 < i31; i32 += i18) {
                C25611p0 c25611p0 = (C25611p0) objArr5[i32];
                int iM31873c = c25609o1M31790g.m31873c(c25611p0.f88028e);
                int iM31853G = c25609o1M31790g.m31853G(iM31873c, c25609o1M31790g.f87999b);
                m31843a(c25609o1M31790g, iM31853G);
                m31843a(c25609o1M31790g, iM31853G);
                while (true) {
                    i10 = c25609o1M31790g.f88017t;
                    if (i10 == iM31853G || i10 == c25609o1M31790g.f88018u) {
                        break;
                        break;
                    }
                    if (iM31853G < c25609o1M31790g.m31890u(i10) + i10) {
                        c25609o1M31790g.m31864R();
                    } else {
                        c25609o1M31790g.m31860N();
                    }
                }
                if (i10 != iM31853G) {
                    C25628v.m31960a("Unexpected slot table structure");
                }
                c25609o1M31790g.m31864R();
                c25609o1M31790g.m31871a(iM31873c - c25609o1M31790g.f88017t);
                c1184kM2076b.m2046m(c25611p0, C25628v.m31962c(c25611p0.f88026c, c25611p0, c25609o1M31790g, interfaceC25571c));
            }
            m31843a(c25609o1M31790g, Log.LOG_LEVEL_OFF);
            Unit unit = Unit.f64582a;
            return c1184kM2076b;
        } finally {
            c25609o1M31790g.m31875e(z11);
        }
    }
}
