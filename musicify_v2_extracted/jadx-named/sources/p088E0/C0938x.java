package p088E0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p067D1.C0752g;
import p088E0.C0938x;
import p150H.C1787a;
import p151H0.C1852h;
import p253M0.AbstractC3574g;
import p368Rb.C5068n;
import p371Re.InterfaceC5193Q;
import p457W.C7317b0;
import p457W.C7323e0;
import p568bc.C9916a;
import p568bc.C9922g;
import p757m1.C20554x0;
import p757m1.InterfaceC20552w0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;
import p984z0.C25520F;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: E0.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C0938x implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3050a;

    public /* synthetic */ C0938x(int i10) {
        this.f3050a = i10;
    }

    /* JADX INFO: renamed from: g */
    public static final void m1633g(final Object obj, final int i10, final C7323e0 c7323e0, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(872548579);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(obj) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c7323e0) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if (c25613qMo31819i.mo31829s(1 & i12, (i12 & 1171) != 1170)) {
            boolean zMo31809O = c25613qMo31819i.mo31809O(obj) | c25613qMo31819i.mo31809O(c7323e0);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C7317b0(obj, c7323e0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C7317b0 c7317b0 = (C7317b0) objMo31795A;
            c7317b0.f24790c = i10;
            C25512C0 c25512c0 = c7317b0.f24794g;
            C25551T c25551t = C20554x0.f66664a;
            InterfaceC20552w0 interfaceC20552w0 = (InterfaceC20552w0) c25613qMo31819i.mo31835y(c25551t);
            AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
            InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
            AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
            try {
                if (interfaceC20552w0 != ((InterfaceC20552w0) c25512c0.getValue())) {
                    c25512c0.setValue(interfaceC20552w0);
                    if (c7317b0.f24791d > 0) {
                        InterfaceC20552w0.a aVar = c7317b0.f24792e;
                        if (aVar != null) {
                            aVar.release();
                        }
                        c7317b0.f24792e = interfaceC20552w0 != null ? interfaceC20552w0.mo9778a() : null;
                    }
                }
                Unit unit = Unit.f64582a;
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                boolean zMo31809O2 = c25613qMo31819i.mo31809O(c7317b0);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31809O2 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C0752g(c7317b0, 4);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                C25555V.m31750c(c7317b0, (InterfaceC21233l) objMo31795A2, c25613qMo31819i);
                C25520F.m31681a(c25551t.mo31680b(c7317b0), c1852h, c25613qMo31819i, ((i12 >> 6) & 112) | 8);
            } catch (Throwable th2) {
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                throw th2;
            }
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: W.c0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    C1852h c1852h2 = c1852h;
                    C0938x.m1633g(obj, i10, c7323e0, c1852h2, (InterfaceC25604n) obj2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: h */
    public static final Object[] m1634h(Object[] objArr, int i10, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        C20236f0.m26730l(0, i10, 6, objArr, objArr2);
        C20236f0.m26725g(i10 + 2, i10, objArr.length, objArr, objArr2);
        objArr2[i10] = obj;
        objArr2[i10 + 1] = obj2;
        return objArr2;
    }

    /* JADX INFO: renamed from: i */
    public static final Object[] m1635i(int i10, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        C20236f0.m26730l(0, i10, 6, objArr, objArr2);
        C20236f0.m26725g(i10, i10 + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    /* JADX INFO: renamed from: j */
    public static final Object[] m1636j(int i10, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        C20236f0.m26730l(0, i10, 6, objArr, objArr2);
        C20236f0.m26725g(i10, i10 + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m1637k(int i10, byte[] a10, int i11, byte[] b10, int i12) {
        C19981l.m26525g(a10, "a");
        C19981l.m26525g(b10, "b");
        for (int i13 = 0; i13 < i12; i13++) {
            if (a10[i13 + i10] != b10[i13 + i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static final void m1638l(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            StringBuilder sbM3021g = C1787a.m3021g(j10, "size=", " offset=");
            sbM3021g.append(j11);
            sbM3021g.append(" byteCount=");
            sbM3021g.append(j12);
            throw new ArrayIndexOutOfBoundsException(sbM3021g.toString());
        }
    }

    /* JADX INFO: renamed from: m */
    public static C9916a m1639m(InterfaceC25604n interfaceC25604n) {
        return (C9916a) interfaceC25604n.mo31835y(C5068n.f17225d);
    }

    /* JADX INFO: renamed from: n */
    public static C9922g m1640n(InterfaceC25604n interfaceC25604n) {
        return (C9922g) interfaceC25604n.mo31835y(C5068n.f17226e);
    }

    /* JADX INFO: renamed from: o */
    public static final int m1641o(int i10, int i11) {
        return (i10 >> i11) & 31;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX INFO: renamed from: p */
    public static Integer m1642p(String str) {
        byte b10;
        if (str == null) {
            return null;
        }
        switch (str) {
            case "REPEAT_ALL_AND_SHUFFLE":
                b10 = 3;
                break;
            case "REPEAT_SINGLE":
                b10 = 2;
                break;
            case "REPEAT_ALL":
                b10 = 1;
                break;
            case "REPEAT_OFF":
                b10 = 0;
                break;
            default:
                b10 = -1;
                break;
        }
        if (b10 == 0) {
            return 0;
        }
        if (b10 == 1) {
            return 1;
        }
        if (b10 != 2) {
            return b10 != 3 ? null : 3;
        }
        return 2;
    }

    /* JADX INFO: renamed from: q */
    public static String m1643q(Integer num) {
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return "REPEAT_OFF";
        }
        if (iIntValue == 1) {
            return "REPEAT_ALL";
        }
        if (iIntValue == 2) {
            return "REPEAT_SINGLE";
        }
        if (iIntValue != 3) {
            return null;
        }
        return "REPEAT_ALL_AND_SHUFFLE";
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f3050a) {
            case 2:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20922e0());
            default:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20918c0());
        }
    }
}
