package p221k8;

import O0.c;
import O0.h;
import O0.i;
import O1.q;
import Rb.C1872a;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.O0;
import S.Y0;
import Sb.V;
import U5.M;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import java.time.LocalDateTime;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p003a0.g;
import p036bc.f;
import p042bi.v;
import p199j7.a;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.N;
import p446w0.T;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V1 {
    public static final void a(final i iVar, final String str, final String str2, final String str3, final String str4, final LocalDateTime localDateTime, final String str5, final C2558y c2558y, final float f10, final g artworkShape, a aVar, final int i10, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        String str6;
        LocalDateTime localDateTime2;
        String str7;
        C2558y c2558y2;
        float f11;
        C6994q c6994q;
        final a aVar2;
        l.g(artworkShape, "artworkShape");
        C6994q c6994qI = interfaceC6988n.i(1843617781);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.O(str3) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            str6 = str4;
            i12 |= c6994qI.O(str6) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        } else {
            str6 = str4;
        }
        if ((196608 & i11) == 0) {
            localDateTime2 = localDateTime;
            i12 |= c6994qI.C(localDateTime2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            localDateTime2 = localDateTime;
        }
        if ((1572864 & i11) == 0) {
            str7 = str5;
            i12 |= c6994qI.O(str7) ? 1048576 : 524288;
        } else {
            str7 = str5;
        }
        if ((12582912 & i11) == 0) {
            c2558y2 = c2558y;
            i12 |= c6994qI.O(c2558y2) ? 8388608 : 4194304;
        } else {
            c2558y2 = c2558y;
        }
        if ((100663296 & i11) == 0) {
            f11 = f10;
            i12 |= c6994qI.d(f11) ? 67108864 : 33554432;
        } else {
            f11 = f10;
        }
        if ((i11 & C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c6994qI.O(artworkShape) ? 536870912 : 268435456;
        }
        int i13 = (c6994qI.e(i10) ? ' ' : (char) 16) | 6;
        if ((i12 & 306783379) == 306783378 && (i13 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
            c6994q = c6994qI;
        } else {
            a aVar3 = a.SPECIFIC_RECTANGLE;
            g gVar = ((f) c6994qI.y(n.f17011f)).f35685j;
            E1 e10 = n.f17010e;
            X xD = ((p036bc.g) c6994qI.y(e10)).f35717u.d(c6994qI);
            X xD2 = ((p036bc.g) c6994qI.y(e10)).w.d(c6994qI);
            X xD3 = ((p036bc.g) c6994qI.y(e10)).f35696I.d(c6994qI);
            long jF = C1872a.f(c6994qI);
            long jG = C1872a.g(0L, c6994qI, 1);
            c6994qI.P(-2005299658);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new V.a(40, new p140g8.a(q.k(9), R.font.semibold, 20, q.k(10)), new p140g8.a(q.k(25), R.font.medium, 20, q.k(25)), 6, 3, 2);
                c6994qI.t(objA);
            }
            V.a aVar4 = (V.a) objA;
            c6994qI.Y(false);
            String strJ0 = v.j0(p042bi.n.P(new String[]{str, str2, str3, str4}), ", ", null, null, null, 62);
            i iVarG = O0.g(C2062f1.e(iVar, 1.0f), ((p036bc.l) c6994qI.y(n.f17008c)).f35817b, W1.f62260e);
            c6994qI.P(-2005286314);
            boolean zO = c6994qI.O(strJ0);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                objA2 = new M(strJ0, 1);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            i iVarB = ExtensionsKt.b(p447w1.v.b(iVarG, false, (p308oi.l) objA2), "concert_hub_spotlight_lockup", c6994qI);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14348j, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar5 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-19234752);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                long j10 = W1.f62259d;
                long j11 = C2558y.f23311i;
                objA3 = new N(j10, j11, j10, j11);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            T.a(K.E.a(W1.f62257b, W1.f62258c, C2062f1.h(C2062f1.e(i.a.f14365a, 1.0f), W1.f62256a, 0.0f, 2), gVar), gVar, (N) objA3, null, null, H0.i.c(1900177099, true, new U1(aVar3, str7, f11, artworkShape, c2558y2, i10, localDateTime2, aVar4, str, jG, xD3, str2, jF, xD, str3, xD2, str6), c6994qI), c6994qI, 196992, 24);
            c6994q = c6994qI;
            c6994q.Y(true);
            aVar2 = aVar3;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.T1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    LocalDateTime localDateTime3 = localDateTime;
                    a aVar6 = aVar2;
                    int i14 = i10;
                    V1.a(iVar, str, str2, str3, str4, localDateTime3, str5, c2558y, f10, artworkShape, aVar6, i14, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
