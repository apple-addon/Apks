package E0;

import H.C1151a;
import Re.Q;
import W.C2632b0;
import W.C2638e0;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import kotlin.Unit;
import p242la.C5335f0;
import p252m1.C5479x0;
import p252m1.InterfaceC5477w0;
import p506z0.C0;
import p506z0.C6994q;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p506z0.T;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class x implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3047a;

    public /* synthetic */ x(int i10) {
        this.f3047a = i10;
    }

    public static final void g(final Object obj, final int i10, final C2638e0 c2638e0, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(872548579);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.C(obj) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.e(i10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(c2638e0) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.C(hVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if (c6994qI.s(1 & i12, (i12 & 1171) != 1170)) {
            boolean zO = c6994qI.O(obj) | c6994qI.O(c2638e0);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new C2632b0(obj, c2638e0);
                c6994qI.t(objA);
            }
            C2632b0 c2632b0 = (C2632b0) objA;
            c2632b0.f24470c = i10;
            C0 c10 = c2632b0.f24474g;
            T t9 = C5479x0.f65013a;
            InterfaceC5477w0 interfaceC5477w0 = (InterfaceC5477w0) c6994qI.y(t9);
            M0.g gVarA = M0.g.a.a();
            p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
            M0.g gVarB = M0.g.a.b(gVarA);
            try {
                if (interfaceC5477w0 != ((InterfaceC5477w0) c10.getValue())) {
                    c10.setValue(interfaceC5477w0);
                    if (c2632b0.f24471d > 0) {
                        InterfaceC5477w0.a aVar = c2632b0.f24472e;
                        if (aVar != null) {
                            aVar.release();
                        }
                        c2632b0.f24472e = interfaceC5477w0 != null ? interfaceC5477w0.a() : null;
                    }
                }
                Unit unit = Unit.f62964a;
                M0.g.a.d(gVarA, gVarB, lVarE);
                boolean zO2 = c6994qI.O(c2632b0);
                Object objA2 = c6994qI.A();
                if (zO2 || objA2 == c0912a) {
                    objA2 = new D1.g(c2632b0, 4);
                    c6994qI.t(objA2);
                }
                V.c(c2632b0, (p308oi.l) objA2, c6994qI);
                F.a(t9.b(c2632b0), hVar, c6994qI, ((i12 >> 6) & 112) | 8);
            } catch (Throwable th2) {
                M0.g.a.d(gVarA, gVarB, lVarE);
                throw th2;
            }
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: W.c0
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    H0.h hVar2 = hVar;
                    E0.x.g(obj, i10, c2638e0, hVar2, (InterfaceC6988n) obj2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final Object[] h(Object[] objArr, int i10, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        C5335f0.l(0, i10, 6, objArr, objArr2);
        C5335f0.g(i10 + 2, i10, objArr.length, objArr, objArr2);
        objArr2[i10] = obj;
        objArr2[i10 + 1] = obj2;
        return objArr2;
    }

    public static final Object[] i(int i10, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        C5335f0.l(0, i10, 6, objArr, objArr2);
        C5335f0.g(i10, i10 + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final Object[] j(int i10, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        C5335f0.l(0, i10, 6, objArr, objArr2);
        C5335f0.g(i10, i10 + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final boolean k(int i10, byte[] a10, int i11, byte[] b10, int i12) {
        kotlin.jvm.internal.l.g(a10, "a");
        kotlin.jvm.internal.l.g(b10, "b");
        for (int i13 = 0; i13 < i12; i13++) {
            if (a10[i13 + i10] != b10[i13 + i11]) {
                return false;
            }
        }
        return true;
    }

    public static final void l(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            StringBuilder sbG = C1151a.g(j10, "size=", " offset=");
            sbG.append(j11);
            sbG.append(" byteCount=");
            sbG.append(j12);
            throw new ArrayIndexOutOfBoundsException(sbG.toString());
        }
    }

    public static p036bc.a m(InterfaceC6988n interfaceC6988n) {
        return (p036bc.a) interfaceC6988n.y(Rb.n.f17009d);
    }

    public static p036bc.g n(InterfaceC6988n interfaceC6988n) {
        return (p036bc.g) interfaceC6988n.y(Rb.n.f17010e);
    }

    public static final int o(int i10, int i11) {
        return (i10 >> i11) & 31;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    public static Integer p(String str) {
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

    public static String q(Integer num) {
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

    @Override // Re.Q
    public Object a() {
        switch (this.f3047a) {
            case 2:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).e0());
            default:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).c0());
        }
    }
}
