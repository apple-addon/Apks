package p242la;

import E1.M;
import O0.c;
import O0.h;
import O0.i;
import Rb.C1872a;
import Rb.n;
import S.C2057e;
import S.C2099x;
import S.C2103z;
import S.O0;
import Sb.G1;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p036bc.f;
import p036bc.g;
import p199j7.a;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O1 {
    public static final void a(final i iVar, final String str, final String str2, final String str3, final C2558y c2558y, float f10, final a aVar, int i10, final boolean z10, final boolean z11, final int i11, InterfaceC6988n interfaceC6988n, final int i12, final int i13) {
        float f11;
        int i14;
        int i15;
        C6994q c6994q;
        int i16;
        final float f12;
        final int i17;
        C6994q c6994qI = interfaceC6988n.i(-1412757269);
        int i18 = i12 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(str2) ? 256 : 128) | (c6994qI.O(str3) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | 24576 | (c6994qI.O(c2558y) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE);
        int i19 = i13 & 64;
        if (i19 != 0) {
            i14 = i18 | 1572864;
            f11 = f10;
        } else {
            f11 = f10;
            i14 = i18 | (c6994qI.d(f11) ? 1048576 : 524288);
        }
        int i20 = i13 & 256;
        if (i20 != 0) {
            i15 = i14 | 100663296;
        } else {
            i15 = i14 | (c6994qI.e(i10) ? 67108864 : 33554432);
        }
        int i21 = i15 | (c6994qI.c(z10) ? 536870912 : 268435456);
        int i22 = (c6994qI.c(z11) ? 4 : 2) | (c6994qI.e(i11) ? 32 : 16);
        if ((i21 & 306783379) == 306783378 && (i22 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            i17 = i10;
            c6994q = c6994qI;
            f12 = f11;
        } else {
            float f13 = i19 != 0 ? 1.7777778f : f11;
            int i23 = i20 != 0 ? 1 : i10;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            int i24 = i21 >> 6;
            float f14 = f13;
            G1.a(null, str3, null, f14, ((f) c6994qI.y(n.f17011f)).f35682g, false, aVar.a(), c2558y, null, null, i11, null, c6994qI, (i24 & 1008) | ((i21 >> 9) & 7168) | ((i21 << 6) & 29360128), (i22 >> 3) & 14, 2849);
            c6994q = c6994qI;
            c6994q.P(902303225);
            if (str != null) {
                i iVarJ = O0.j(i.a.f14365a, 0.0f, M.f(c6994q, R.dimen.standard_swoosh_title_margin_top), 0.0f, 0.0f, 13);
                long jF = C1872a.f(c6994q);
                X xD = ((g) c6994q.y(n.f17010e)).f35694G.d(c6994q);
                long jD = C1872a.d(c6994q);
                int i25 = i23;
                Xb.f.a(iVarJ, str, xD, i25, 0, jF, C1872a.e(c6994q), jD, z11, z10, null, c6994q, (i21 & 112) | ((i21 >> 15) & 7168) | ((i22 << 24) & 234881024) | (i21 & 1879048192), 1040);
                i16 = i25;
                c6994q = c6994q;
            } else {
                i16 = i23;
            }
            c6994q.Y(false);
            c6994q.P(902321861);
            if (str2 != null) {
                C6994q c6994q2 = c6994q;
                S5.b(str2, null, C1872a.g(0L, c6994q, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((g) c6994q.y(n.f17010e)).w.d(c6994q), c6994q2, i24 & 14, 24960, 110586);
                c6994q = c6994q2;
            }
            c6994q.Y(false);
            c6994q.Y(true);
            f12 = f14;
            i17 = i16;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, str2, str3, c2558y, f12, aVar, i17, z10, z11, i11, i12, i13) { // from class: la.N1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f63676b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f63677c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f63678d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ C2558y f63679e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ float f63680f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ a f63681g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ int f63682h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ boolean f63683j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ boolean f63684k;
                public final /* synthetic */ int l;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                public final /* synthetic */ int f63685x;

                {
                    this.f63685x = i13;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(12582913);
                    int i26 = this.l;
                    int i27 = this.f63685x;
                    O1.a(this.f63675a, this.f63676b, this.f63677c, this.f63678d, this.f63679e, this.f63680f, this.f63681g, this.f63682h, this.f63683j, this.f63684k, i26, (InterfaceC6988n) obj, iM, i27);
                    return Unit.f62964a;
                }
            };
        }
    }
}
