package p493y7;

import D7.n;
import D7.t;
import D7.u;
import J3.C1366x;
import O0.c;
import O0.h;
import O0.i;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.O0;
import S.Y0;
import Sb.A5;
import Sb.B5;
import Sb.C2330z3;
import Sb.C2332z5;
import Sb.I5;
import Sb.M0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.utils.C4144d0;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.InterfaceC5434a0;
import p252m1.O;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: y7.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6911h {
    public static final void a(i.a aVar, final n nVar, final u uVar, final C2332z5 c2332z5, final boolean z10, final boolean z11, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z12;
        final i.a aVar2;
        C6994q c6994qI = interfaceC6988n.i(-1596565397);
        if (((i10 | 6 | (c6994qI.O(nVar) ? 32 : 16) | (c6994qI.O(uVar) ? 256 : 128) | (c6994qI.O(c2332z5) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.c(z10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.c(z11) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE)) & 74899) == 74898 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
        } else {
            i.a aVar3 = i.a.f14365a;
            if (uVar instanceof u.a) {
                z12 = ((u.a) uVar).f2749d;
            } else {
                if (!l.c(uVar, u.b.f2752a)) {
                    throw new p020ai.n();
                }
                z12 = false;
            }
            float fH = ExtensionsKt.h(G.f84918m, c6994qI);
            i iVarJ = O0.j(aVar3, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 0.0f, 0.0f, 0.0f, 14);
            l.g(iVarJ, "<this>");
            i iVarA = O.a(iVarJ, new C4144d0());
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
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
            i iVarS = C2062f1.s(aVar3, fH);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14342d, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVarS, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            if (z11) {
                c6994qI.P(-1786004887);
                M0.a(c2332z5.f20615e.a(z10), c6994qI, 0);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-1785901440);
                C2330z3.c(null, null, C2330z3.d(nVar.f2719i, z12), c2332z5.f20616f.a(z10), c2332z5.f20616f.a(z10), c6994qI, 0, 3);
                c6994qI.Y(false);
            }
            c6994qI.Y(true);
            c6994qI.Y(true);
            aVar2 = aVar3;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(nVar, uVar, c2332z5, z10, z11, i10) { // from class: y7.d

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ n f84959b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ u f84960c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ C2332z5 f84961d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f84962e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f84963f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    n nVar2 = this.f84959b;
                    boolean z13 = this.f84962e;
                    boolean z14 = this.f84963f;
                    C6911h.a(this.f84958a, nVar2, this.f84960c, this.f84961d, z13, z14, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final i iVar, final u state, final Q q2, final P p8, final D7.h item, C2332z5 c2332z5, final B5 layoutSpec, final A5 divider, final p308oi.l onEvent, InterfaceC6988n interfaceC6988n, final int i10) {
        EnumC6904a enumC6904a;
        C6994q c6994q;
        final C2332z5 colors = c2332z5;
        l.g(state, "state");
        l.g(item, "item");
        l.g(colors, "colors");
        l.g(layoutSpec, "layoutSpec");
        l.g(divider, "divider");
        l.g(onEvent, "onEvent");
        C6994q c6994qI = interfaceC6988n.i(571168651);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(state) ? 32 : 16) | (c6994qI.O(q2) ? 256 : 128) | (c6994qI.O(p8) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(item) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.O(colors) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.O(layoutSpec) ? 1048576 : 524288) | (c6994qI.O(divider) ? 8388608 : 4194304) | (c6994qI.C(onEvent) ? 67108864 : 33554432);
        if ((38347923 & i11) == 38347922 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            boolean z10 = !p8.f84938a;
            boolean z11 = item.f2694d instanceof t.a;
            n nVar = item.f2693c;
            if (z11) {
                enumC6904a = EnumC6904a.Playlist;
            } else {
                String str = nVar.f2714d;
                enumC6904a = (str == null || str.length() == 0) ? EnumC6904a.AlbumOneArtist : EnumC6904a.AlbumMultiArtist;
            }
            EnumC6904a enumC6904a2 = enumC6904a;
            B5.a aVarA = B5.b.a(c6994qI, 6);
            int i12 = i11 >> 3;
            F f10 = q2.f84941a;
            i iVarF = E.f(iVar, f10, p8, item, colors, onEvent, c6994qI, (i12 & 7168) | (i11 & 14) | (i12 & 896) | (57344 & i12) | ((i11 >> 9) & 458752));
            float fA = enumC6904a2.a();
            long jA = colors.a(q2.f84943c);
            float f11 = G.f84907a;
            float f12 = z11 ? G.f84910d : G.f84909c;
            if (ExtensionsKt.n(c6994qI)) {
                f12 += G.f84912f;
            }
            H0.h hVarC = H0.i.c(1394071516, true, new C6908e(enumC6904a2, item, nVar, state, colors, z10, q2.f84942b), c6994qI);
            H0.h hVarC2 = H0.i.c(-2030074181, true, new C6909f(nVar, colors, z10, aVarA), c6994qI);
            C6910g c6910g = new C6910g(item, state, f10, colors, z10, layoutSpec, onEvent);
            colors = colors;
            c6994q = c6994qI;
            I5.a(iVarF, fA, jA, colors.f20619i, f12, 0.0f, divider, hVarC, hVarC2, H0.i.c(-1159252582, true, c6910g, c6994qI), c6994q, (i12 & 3670016) | 918552576);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(state, q2, p8, item, colors, layoutSpec, divider, onEvent, i10) { // from class: y7.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ u f84950b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Q f84951c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ P f84952d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ D7.h f84953e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ C2332z5 f84954f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ B5 f84955g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ A5 f84956h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f84957j;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    Q q10 = this.f84951c;
                    P p10 = this.f84952d;
                    A5 a10 = this.f84956h;
                    p308oi.l lVar = this.f84957j;
                    C6911h.b(this.f84949a, this.f84950b, q10, p10, this.f84953e, this.f84954f, this.f84955g, a10, lVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
