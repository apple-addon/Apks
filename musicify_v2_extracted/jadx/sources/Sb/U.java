package Sb;

import Ba.C0973p;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.TextStyle;
import java.util.Locale;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class U {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O0.i f19836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ V.a f19837b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f19838c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ V0.e0 f19839d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f19840e;

        public a(O0.i iVar, V.a aVar, String str, V0.e0 e0Var, String str2) {
            this.f19836a = iVar;
            this.f19837b = aVar;
            this.f19838c = str;
            this.f19839d = e0Var;
            this.f19840e = str2;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                V.a aVar = this.f19837b;
                float f10 = aVar.f19863a;
                O0.i iVarW = C2062f1.w(C2062f1.a(this.f19836a, f10, f10), null, 3);
                p003a0.g gVarA = p003a0.h.a(aVar.f19866d);
                float f11 = E1.M.f(interfaceC6988n2, R.dimen.calendar_badge_stroke_width);
                p506z0.E1 e10 = Rb.n.f17009d;
                K.M mB = Bd.c.b(((p036bc.a) interfaceC6988n2.y(e10)).f35643b0, f11);
                p446w0.T.a(iVarW, gVarA, p446w0.O.a(((p036bc.a) interfaceC6988n2.y(e10)).f35659q, 0L, interfaceC6988n2, 0, 14), null, mB, H0.i.c(450121130, true, new T(aVar, this.f19838c, this.f19839d, this.f19840e), interfaceC6988n2), interfaceC6988n2, 196608, 8);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(O0.i iVar, final LocalDateTime localDateTime, final V.a aVar, boolean z10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        O0.i iVar2;
        int i12;
        LocalDateTime localDateTime2;
        boolean zM;
        O0.i iVar3;
        final O0.i iVar4;
        C6994q c6994qI = interfaceC6988n.i(1547786314);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            iVar2 = iVar;
        } else if ((i10 & 6) == 0) {
            iVar2 = iVar;
            i12 = (c6994qI.O(iVar2) ? 4 : 2) | i10;
        } else {
            iVar2 = iVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            localDateTime2 = localDateTime;
            i12 |= c6994qI.C(localDateTime2) ? 32 : 16;
        } else {
            localDateTime2 = localDateTime;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(aVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                zM = z10;
                int i14 = c6994qI.c(zM) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
                i12 |= i14;
            } else {
                zM = z10;
            }
            i12 |= i14;
        } else {
            zM = z10;
        }
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            iVar4 = iVar2;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                O0.i iVar5 = i13 != 0 ? O0.i.a.f14365a : iVar2;
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    iVar3 = iVar5;
                    zM = B3.h.m(c6994qI);
                } else {
                    iVar3 = iVar5;
                }
            } else {
                c6994qI.I();
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                }
                iVar3 = iVar2;
            }
            c6994qI.Z();
            zM = zM;
            p036bc.e.b(zM, H0.i.c(-1864433956, true, new a(iVar3, aVar, localDateTime2.getMonth().getDisplayName(TextStyle.SHORT_STANDALONE, Locale.getDefault()), new V0.e0(C2558y.b(C2558y.f23304b, 0.1f), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L), 4.0f), NumberFormat.getInstance(Locale.getDefault()).format(Integer.valueOf(localDateTime2.getDayOfMonth()))), c6994qI), c6994qI, ((i12 >> 9) & 14) | 48, 0);
            iVar4 = iVar3;
        }
        final boolean z11 = zM;
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.S
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    LocalDateTime localDateTime3 = localDateTime;
                    boolean z12 = z11;
                    U.a(iVar4, localDateTime3, aVar, z12, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(O0.i iVar, V.a aVar, LocalDateTime localDateTime, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(661966532);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.C(aVar) ? 32 : 16) | (c6994qI.C(localDateTime) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.e eVar = O0.c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            a(C2086q.f18836a.a(O0.i.a.f14365a, eVar), localDateTime, aVar, false, c6994qI, ((i11 >> 3) & 112) | ((i11 << 3) & 896), 8);
            c6994qI.Y(true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C0973p(iVar, aVar, localDateTime, i10, 1);
        }
    }
}
