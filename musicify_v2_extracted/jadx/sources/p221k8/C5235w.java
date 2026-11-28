package p221k8;

import J3.C1366x;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2103z;
import S.O0;
import Sb.G1;
import Sb.U;
import Sb.V;
import V0.C2558y;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import java.time.LocalDateTime;
import kotlin.Unit;
import p036bc.g;
import p199j7.a;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: k8.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5235w {
    public static final void a(i.a aVar, final String str, final C2558y c2558y, final LocalDateTime localDateTime, final String str2, InterfaceC6988n interfaceC6988n, final int i10) {
        i.a aVar2;
        final i.a aVar3;
        C6994q c6994qI = interfaceC6988n.i(502249380);
        int i11 = i10 | 6 | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(c2558y) ? 256 : 128) | (c6994qI.C(localDateTime) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(str2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar;
        } else {
            i.a aVar4 = i.a.f14365a;
            i iVarB = ExtensionsKt.b(C2062f1.e(aVar4, 1.0f), "concert_details_header", c6994qI);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14351n, c6994qI, 48);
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
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(aVar4, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            i iVarN = C2062f1.n(aVar4, C5238x.f62550a);
            float f10 = C5238x.f62551b;
            G1.a(ExtensionsKt.b(O0.j(iVarN, 0.0f, 0.0f, f10, f10, 3), "concert_details_artwork", c6994qI), str, null, 1.0f, p003a0.h.f28635a, true, a.SPECIFIC_RECTANGLE.a(), c2558y, null, null, 0, null, c6994qI, (i11 & 112) | 199680 | ((i11 << 15) & 29360128), 0, 3844);
            U.a(ExtensionsKt.b(c2086q.a(aVar4, c.a.f14347i), "concert_details_calendar_badge", c6994qI), localDateTime, V.a(c6994qI), false, c6994qI, (i11 >> 6) & 112, 8);
            c6994qI.Y(true);
            c6994qI.P(-1087833490);
            if (str2 != null) {
                aVar2 = aVar4;
                S5.b(str2, ExtensionsKt.b(O0.j(aVar4, 0.0f, C5238x.f62552c, 0.0f, 0.0f, 13), "concert_details_artist_name", c6994qI), ((p036bc.a) c6994qI.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).f35699b.d(c6994qI), c6994qI, (i11 >> 12) & 14, 0, 130040);
                c6994qI = c6994qI;
            } else {
                aVar2 = aVar4;
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            aVar3 = aVar2;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, c2558y, localDateTime, str2, i10) { // from class: k8.v

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f62533b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C2558y f62534c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ LocalDateTime f62535d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f62536e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    LocalDateTime localDateTime2 = this.f62535d;
                    String str3 = this.f62536e;
                    C5235w.a(this.f62532a, this.f62533b, this.f62534c, localDateTime2, str3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
