package com.google.android.gms.internal.measurement;

import ai.C8541r;
import android.os.Parcel;
import android.os.RemoteException;
import be.C9969Q;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.google.android.gms.internal.cast.C16717c0;
import com.google.android.gms.internal.cast.C16863s2;
import fi.EnumC18475a;
import fk.C18517F;
import fk.C18518G;
import ge.C18730K;
import ge.C18732b;
import ge.C18740j;
import gi.AbstractC18775c;
import java.util.Arrays;
import ke.C19922c;
import kotlin.Unit;
import p234L0.C3408a;
import p294O0.InterfaceC4280i;
import p355Qj.C4831E0;
import p355Qj.C4892u;
import p371Re.InterfaceC5193Q;
import p452Ve.C7202l;
import p569bk.InterfaceC10091c;
import p663h1.C18866f;
import p750le.InterfaceC20374n;
import p779nb.C20781c;
import p786o1.C20956E;
import p803oi.InterfaceC21238q;
import p887u0.C23390i;
import p887u0.C23391j;
import p887u0.C23392k;
import p887u0.C23394m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17183j2 implements InterfaceC5193Q, InterfaceC10411b0, InterfaceC20374n {

    /* JADX INFO: renamed from: b */
    public static C17190k2 f55228b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ C17183j2 f55229c = new C17183j2(6);

    /* JADX INFO: renamed from: d */
    public static C20781c f55230d;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f55231a;

    public /* synthetic */ C17183j2(int i10) {
        this.f55231a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final C18517F m21551b(InterfaceC10091c interfaceC10091c, String str) {
        return new C18517F(str, new C18518G(interfaceC10091c));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m21552c(C4831E0 c4831e0, InterfaceC21238q interfaceC21238q, Throwable th2, AbstractC18775c abstractC18775c) {
        C4892u c4892u;
        if (abstractC18775c instanceof C4892u) {
            c4892u = (C4892u) abstractC18775c;
            int i10 = c4892u.f16417c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4892u.f16417c = i10 - Integer.MIN_VALUE;
            } else {
                c4892u = new C4892u(abstractC18775c);
            }
        } else {
            c4892u = new C4892u(abstractC18775c);
        }
        Object obj = c4892u.f16416b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4892u.f16417c;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                c4892u.f16415a = th2;
                c4892u.f16417c = 1;
                if (interfaceC21238q.invoke(c4831e0, th2, c4892u) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th2 = c4892u.f16415a;
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        } catch (Throwable th3) {
            if (th2 != null && th2 != th3) {
                C3408a.m5302g(th3, th2);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m21553d(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        long jM21555f = m21555f(0, bArr) & 67108863;
        int i10 = 3;
        long jM21555f2 = (m21555f(3, bArr) >> 2) & 67108611;
        long jM21555f3 = (m21555f(6, bArr) >> 4) & 67092735;
        long jM21555f4 = (m21555f(9, bArr) >> 6) & 66076671;
        long jM21555f5 = (m21555f(12, bArr) >> 8) & 1048575;
        long j10 = jM21555f2 * 5;
        long j11 = jM21555f3 * 5;
        long j12 = jM21555f4 * 5;
        long j13 = jM21555f5 * 5;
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
            long jM21555f6 = j18 + (m21555f(0, bArr3) & 67108863);
            long jM21555f7 = j14 + ((m21555f(i10, bArr3) >> 2) & 67108863);
            long jM21555f8 = j15 + ((m21555f(6, bArr3) >> 4) & 67108863);
            long jM21555f9 = j16 + ((m21555f(9, bArr3) >> 6) & 67108863);
            long j19 = jM21555f2;
            long jM21555f10 = j17 + (((m21555f(12, bArr3) >> 8) & 67108863) | ((long) (bArr3[16] << 24)));
            long j20 = (jM21555f10 * j10) + (jM21555f9 * j11) + (jM21555f8 * j12) + (jM21555f7 * j13) + (jM21555f6 * jM21555f);
            long j21 = (jM21555f10 * j11) + (jM21555f9 * j12) + (jM21555f8 * j13) + (jM21555f7 * jM21555f) + (jM21555f6 * j19);
            long j22 = (jM21555f10 * j12) + (jM21555f9 * j13) + (jM21555f8 * jM21555f) + (jM21555f7 * j19) + (jM21555f6 * jM21555f3);
            long j23 = (jM21555f10 * j13) + (jM21555f9 * jM21555f) + (jM21555f8 * j19) + (jM21555f7 * jM21555f3) + (jM21555f6 * jM21555f4);
            long j24 = jM21555f9 * j19;
            long j25 = jM21555f10 * jM21555f;
            long j26 = j21 + (j20 >> 26);
            long j27 = j22 + (j26 >> 26);
            long j28 = j23 + (j27 >> 26);
            long j29 = j25 + j24 + (jM21555f8 * jM21555f3) + (jM21555f7 * jM21555f4) + (jM21555f6 * jM21555f5) + (j28 >> 26);
            long j30 = j29 >> 26;
            j17 = j29 & 67108863;
            long j31 = (j30 * 5) + (j20 & 67108863);
            i11 += 16;
            j15 = j27 & 67108863;
            j16 = j28 & 67108863;
            j18 = j31 & 67108863;
            j14 = (j26 & 67108863) + (j31 >> 26);
            jM21555f2 = j19;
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
        long jM21555f11 = m21555f(16, bArr) + j59;
        long j63 = jM21555f11 & 4294967295L;
        long jM21555f12 = m21555f(20, bArr) + j60 + (jM21555f11 >> 32);
        long jM21555f13 = m21555f(24, bArr) + j61 + (jM21555f12 >> 32);
        long jM21555f14 = (m21555f(28, bArr) + j62 + (jM21555f13 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        m21557h(j63, bArr4, 0);
        m21557h(jM21555f12 & 4294967295L, bArr4, 4);
        m21557h(jM21555f13 & 4294967295L, bArr4, 8);
        m21557h(jM21555f14, bArr4, 12);
        return bArr4;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m21554e(C20956E c20956e) {
        if (c20956e.f68164j == null) {
            return false;
        }
        C20956E c20956eM27563H = c20956e.m27563H();
        return (c20956eM27563H != null ? c20956eM27563H.f68164j : null) == null || c20956e.f68165j0.f68200b;
    }

    /* JADX INFO: renamed from: f */
    public static long m21555f(int i10, byte[] bArr) {
        return ((long) (((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16))) & 4294967295L;
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC4280i m21556g(C23394m c23394m, boolean z10) {
        return C18866f.m25102a(InterfaceC4280i.a.f14547a, new C23392k(new C23390i(1, c23394m, C23394m.class, "onPull", "onPull$material(F)F", 0), new C23391j(2, c23394m, C23394m.class, "onRelease", "onRelease$material(F)F", 4), z10), null);
    }

    /* JADX INFO: renamed from: h */
    public static void m21557h(long j10, byte[] bArr, int i10) {
        int i11 = 0;
        while (i11 < 4) {
            bArr[i10 + i11] = (byte) (255 & j10);
            i11++;
            j10 >>= 8;
        }
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f55231a) {
            case 3:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20913a());
            default:
                return Boolean.valueOf(((InterfaceC16999J5) C17006K5.f54986b.get()).mo20882a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) throws RemoteException {
        C18732b c18732b = C9969Q.f36485H;
        C18740j c18740j = (C18740j) ((C18730K) obj).m27411z();
        C19922c c19922cM20649a = C16863s2.m20649a();
        Parcel parcelM20487s = c18740j.m20487s();
        C16717c0.m20495b(parcelM20487s, c19922cM20649a);
        c18740j.m20485M3(parcelM20487s, 1);
        ((C7202l) obj2).m9686b(null);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public /* bridge */ /* synthetic */ void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
    }
}
