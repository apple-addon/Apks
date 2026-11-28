package com.google.android.gms.internal.measurement;

import Qj.C1845u;
import android.os.Parcel;
import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC3245w;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.C4498s2;
import java.util.Arrays;
import kotlin.Unit;
import p146ge.C4993b;
import p146ge.C5001j;
import p245le.InterfaceC5409n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4625j2 implements Re.Q, com.airbnb.epoxy.b0, InterfaceC5409n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C4632k2 f53784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ C4625j2 f53785c = new C4625j2(6);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p280nb.c f53786d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53787a;

    public /* synthetic */ C4625j2(int i10) {
        this.f53787a = i10;
    }

    public static final fk.F b(p044bk.c cVar, String str) {
        return new fk.F(str, new fk.G(cVar));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(Qj.E0 e10, p308oi.q qVar, Throwable th2, p150gi.c cVar) {
        C1845u c1845u;
        if (cVar instanceof C1845u) {
            c1845u = (C1845u) cVar;
            int i10 = c1845u.f16217c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1845u.f16217c = i10 - Integer.MIN_VALUE;
            } else {
                c1845u = new C1845u(cVar);
            }
        } else {
            c1845u = new C1845u(cVar);
        }
        Object obj = c1845u.f16216b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c1845u.f16217c;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj);
                c1845u.f16215a = th2;
                c1845u.f16217c = 1;
                if (qVar.invoke(e10, th2, c1845u) == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th2 = c1845u.f16215a;
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        } catch (Throwable th3) {
            if (th2 != null && th2 != th3) {
                L0.a.g(th3, th2);
            }
            throw th3;
        }
    }

    public static byte[] d(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        long jF = f(0, bArr) & 67108863;
        int i10 = 3;
        long jF2 = (f(3, bArr) >> 2) & 67108611;
        long jF3 = (f(6, bArr) >> 4) & 67092735;
        long jF4 = (f(9, bArr) >> 6) & 66076671;
        long jF5 = (f(12, bArr) >> 8) & 1048575;
        long j10 = jF2 * 5;
        long j11 = jF3 * 5;
        long j12 = jF4 * 5;
        long j13 = jF5 * 5;
        byte[] bArr3 = new byte[17];
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        int i11 = 0;
        while (i11 < bArr2.length) {
            int iMin = Math.min(16, bArr2.length - i11);
            System.arraycopy(bArr2, i11, bArr3, 0, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, 17, (byte) 0);
            }
            long jF6 = j18 + (f(0, bArr3) & 67108863);
            long jF7 = j14 + ((f(i10, bArr3) >> 2) & 67108863);
            long jF8 = j15 + ((f(6, bArr3) >> 4) & 67108863);
            long jF9 = j16 + ((f(9, bArr3) >> 6) & 67108863);
            long j19 = jF2;
            long jF10 = j17 + (((f(12, bArr3) >> 8) & 67108863) | ((long) (bArr3[16] << 24)));
            long j20 = (jF10 * j10) + (jF9 * j11) + (jF8 * j12) + (jF7 * j13) + (jF6 * jF);
            long j21 = (jF10 * j11) + (jF9 * j12) + (jF8 * j13) + (jF7 * jF) + (jF6 * j19);
            long j22 = (jF10 * j12) + (jF9 * j13) + (jF8 * jF) + (jF7 * j19) + (jF6 * jF3);
            long j23 = (jF10 * j13) + (jF9 * jF) + (jF8 * j19) + (jF7 * jF3) + (jF6 * jF4);
            long j24 = jF9 * j19;
            long j25 = jF10 * jF;
            long j26 = j21 + (j20 >> 26);
            long j27 = j22 + (j26 >> 26);
            long j28 = j23 + (j27 >> 26);
            long j29 = j25 + j24 + (jF8 * jF3) + (jF7 * jF4) + (jF6 * jF5) + (j28 >> 26);
            long j30 = j29 >> 26;
            j17 = j29 & 67108863;
            long j31 = (j30 * 5) + (j20 & 67108863);
            i11 += 16;
            j15 = j27 & 67108863;
            j16 = j28 & 67108863;
            j18 = j31 & 67108863;
            j14 = (j26 & 67108863) + (j31 >> 26);
            jF2 = j19;
            i10 = 3;
        }
        long j32 = j15 + (j14 >> 26);
        long j33 = j32 & 67108863;
        long j34 = j16 + (j32 >> 26);
        long j35 = j34 & 67108863;
        long j36 = j17 + (j34 >> 26);
        long j37 = j36 & 67108863;
        long j38 = ((j36 >> 26) * 5) + j18;
        long j39 = j38 >> 26;
        long j40 = j38 & 67108863;
        long j41 = (j14 & 67108863) + j39;
        long j42 = j40 + 5;
        long j43 = j42 & 67108863;
        long j44 = j41 + (j42 >> 26);
        long j45 = j33 + (j44 >> 26);
        long j46 = j35 + (j45 >> 26);
        long j47 = j46 & 67108863;
        long j48 = (j37 + (j46 >> 26)) - 67108864;
        long j49 = j48 >> 63;
        long j50 = j40 & j49;
        long j51 = j41 & j49;
        long j52 = j33 & j49;
        long j53 = j35 & j49;
        long j54 = j37 & j49;
        long j55 = ~j49;
        long j56 = j51 | (j44 & 67108863 & j55);
        long j57 = j52 | (j45 & 67108863 & j55);
        long j58 = j53 | (j47 & j55);
        long j59 = (j50 | (j43 & j55) | (j56 << 26)) & 4294967295L;
        long j60 = ((j56 >> 6) | (j57 << 20)) & 4294967295L;
        long j61 = ((j57 >> 12) | (j58 << 14)) & 4294967295L;
        long j62 = ((j58 >> 18) | ((j54 | (j48 & j55)) << 8)) & 4294967295L;
        long jF11 = f(16, bArr) + j59;
        long j63 = jF11 & 4294967295L;
        long jF12 = f(20, bArr) + j60 + (jF11 >> 32);
        long jF13 = f(24, bArr) + j61 + (jF12 >> 32);
        long jF14 = (f(28, bArr) + j62 + (jF13 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        h(j63, bArr4, 0);
        h(jF12 & 4294967295L, bArr4, 4);
        h(jF13 & 4294967295L, bArr4, 8);
        h(jF14, bArr4, 12);
        return bArr4;
    }

    public static final boolean e(p291o1.E e10) {
        if (e10.f66495j == null) {
            return false;
        }
        p291o1.E eH = e10.H();
        return (eH != null ? eH.f66495j : null) == null || e10.f66496j0.f66530b;
    }

    public static long f(int i10, byte[] bArr) {
        return ((long) (((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16))) & 4294967295L;
    }

    public static final O0.i g(p410u0.m mVar, boolean z10) {
        return p154h1.f.a(O0.i.a.f14365a, new p410u0.k(new p410u0.i(1, mVar, p410u0.m.class, "onPull", "onPull$material(F)F", 0), new p410u0.j(2, mVar, p410u0.m.class, "onRelease", "onRelease$material(F)F", 4), z10), null);
    }

    public static void h(long j10, byte[] bArr, int i10) {
        int i11 = 0;
        while (i11 < 4) {
            bArr[i10 + i11] = (byte) (255 & j10);
            i11++;
            j10 >>= 8;
        }
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f53787a) {
            case 3:
                return Long.valueOf(((L4) I4.f53457b.get()).a());
            default:
                return Boolean.valueOf(((J5) K5.f53543b.get()).a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p245le.InterfaceC5409n
    public void accept(Object obj, Object obj2) throws RemoteException {
        C4993b c4993b = p038be.Q.f35930H;
        C5001j c5001j = (C5001j) ((p146ge.K) obj).z();
        p227ke.c cVarA = C4498s2.a();
        Parcel parcelS = c5001j.s();
        C4369c0.b(parcelS, cVarA);
        c5001j.M3(parcelS, 1);
        ((Ve.l) obj2).b(null);
    }

    @Override // com.airbnb.epoxy.b0
    public /* bridge */ /* synthetic */ void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
    }
}
