package p221k8;

import F9.k;
import J3.C1366x;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.O0;
import S.Y0;
import Sb.G1;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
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

/* JADX INFO: renamed from: k8.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5173b {
    public static final void a(i iVar, final String str, final C2558y c2558y, final String str2, final String str3, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z10;
        final i iVar2;
        C6994q c6994qI = interfaceC6988n.i(369074769);
        int i11 = i10 | 6 | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(c2558y) ? 256 : 128) | (c6994qI.O(str2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(str3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            i.a aVar = i.a.f14365a;
            i iVarB = ExtensionsKt.b(aVar, "artist_concert_room_header", c6994qI);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            G1.a(C2062f1.n(aVar, C5176c.f62324a), str, null, 1.0f, p003a0.h.f28635a, false, a.SPECIFIC_RECTANGLE.a(), c2558y, null, null, R.drawable.songcredits_monogram_person, null, c6994qI, (i11 & 112) | 3078 | ((i11 << 15) & 29360128), 6, 2852);
            i iVarJ = O0.j(aVar, C5176c.f62325b, 0.0f, 0.0f, 0.0f, 14);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVarJ, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            c6994qI.P(-1656423273);
            if (str2 != null) {
                S5.b(str2, null, ((p036bc.a) c6994qI.y(n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((g) c6994qI.y(n.f17010e)).f35719x.d(c6994qI), c6994qI, (i11 >> 9) & 14, 24576, 114682);
                c6994qI = c6994qI;
                z10 = false;
            } else {
                z10 = false;
            }
            c6994qI.Y(z10);
            c6994qI.P(-1656413044);
            if (str3 != null) {
                C6994q c6994q = c6994qI;
                S5.b(str3, null, ((p036bc.a) c6994qI.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((g) c6994qI.y(n.f17010e)).f35699b.d(c6994qI), c6994q, (i11 >> 12) & 14, 24576, 114682);
                c6994qI = c6994q;
            }
            k.g(c6994qI, false, true, true);
            iVar2 = aVar;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, c2558y, str2, str3, i10) { // from class: k8.a

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f62294b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C2558y f62295c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f62296d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f62297e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    String str4 = this.f62296d;
                    String str5 = this.f62297e;
                    C5173b.a(this.f62293a, this.f62294b, this.f62295c, str4, str5, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
