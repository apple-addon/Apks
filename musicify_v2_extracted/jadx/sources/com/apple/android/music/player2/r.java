package com.apple.android.music.player2;

import C3.C0993k;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.Y0;
import U.InterfaceC2404d;
import V0.C2558y;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import java.util.ArrayList;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p446w0.R1;
import p446w0.S5;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f47457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<l0, Integer, Unit> f47458b;

    public r(ArrayList arrayList, p308oi.p pVar) {
        this.f47457a = arrayList;
        this.f47458b = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0380  */
    /* JADX WARN: Code duplicated, block: B:119:0x0383  */
    /* JADX WARN: Code duplicated, block: B:122:0x0400  */
    /* JADX WARN: Code duplicated, block: B:124:0x040a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0420  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        String displayName;
        String str;
        E1 e10;
        long j10;
        String strB;
        InterfaceC2404d items = interfaceC2404d;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        kotlin.jvm.internal.l.g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & BR.footerAction) == 144 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            EnumC3999p enumC3999p = (EnumC3999p) this.f47457a.get(iIntValue);
            float fY1 = ((O1.c) interfaceC6988n2.y(C5675o0.f67966h)).y1();
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarV = C2062f1.v(C2062f1.e(aVar, 1.0f), null, 3);
            interfaceC6988n2.P(2034582723);
            p308oi.p<l0, Integer, Unit> pVar = this.f47458b;
            boolean zO = interfaceC6988n2.O(pVar) | interfaceC6988n2.O(enumC3999p);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new Gj.m(pVar, 4, enumC3999p);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            O0.i iVarC = K.U.c(iVarV, false, null, null, (p308oi.a) objA, 15);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, interfaceC6988n2, 54);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC2 = O0.h.c(iVarC, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar, interfaceC6988n2);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0Q, eVar, interfaceC6988n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(interfaceC6988n2, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(interfaceC6988n2, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC2, dVar, interfaceC6988n2);
            String strS = O1.q.s(interfaceC6988n2, enumC3999p.getTitle());
            O0.i iVarF = C2062f1.f(aVar, com.apple.android.music.ui.modal.H.f50686g * fY1);
            E1 e11 = Rb.n.f17008c;
            O0.i iVarJ = O0.j(iVarF, 0.0f, 0.0f, ((p036bc.l) interfaceC6988n2.y(e11)).f35822g, 0.0f, 11);
            p025b1.d dVarB = p411u1.f.b(R.drawable.ic_actionsheet_check, interfaceC6988n2, 54);
            interfaceC6988n2.P(914020108);
            interfaceC6988n2.P(1337565357);
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(interfaceC6988n2);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            p374s3.a defaultViewModelCreationExtras = g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
            kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
            boolean z10 = ((FullScreenVideoViewModel) p393t3.b.a(h3.b(FullScreenVideoViewModel.class), g0VarA, defaultViewModelCreationExtras, interfaceC6988n2)).getSelectedSubtitleTrack() != null;
            if (enumC3999p != EnumC3999p.ON) {
                z10 = enumC3999p == EnumC3999p.OFF && !z10;
            }
            interfaceC6988n2.J();
            long j11 = z10 ? ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z : C2558y.f23310h;
            interfaceC6988n2.J();
            R1.c(dVarB, strS, iVarJ, j11, interfaceC6988n2, 0, 0);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            O0.i iVarW = C2062f1.w(H.W.a(new C2100x0(1.0f, true), null, 3), O0.c.a.f14342d, 2);
            C2103z c2103zA = C2099x.a(C2057e.g(2), O0.c.a.f14350m, interfaceC6988n2, 6);
            int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q2 = interfaceC6988n2.q();
            O0.i iVarC3 = O0.h.c(iVarW, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA, cVar, interfaceC6988n2);
            H1.c(j0Q2, eVar, interfaceC6988n2);
            F9.k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC3, dVar, interfaceC6988n2);
            E1 e12 = Rb.n.f17010e;
            p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(e12)).l.d(interfaceC6988n2);
            E1 e13 = Rb.n.f17009d;
            S5.b(strS, null, ((p036bc.a) interfaceC6988n2.y(e13)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 0, 0, null, xD, interfaceC6988n2, 0, BR.showDescription, 126970);
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
            interfaceC6988n3.P(-1358601885);
            int i10 = C4000q.f47454a[enumC3999p.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    interfaceC6988n3.P(-755238682);
                    interfaceC6988n3.J();
                    str = null;
                } else {
                    interfaceC6988n3.P(-757143849);
                    androidx.lifecycle.g0 g0VarA2 = p393t3.a.a(interfaceC6988n3);
                    if (g0VarA2 == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    C3980a c3980a = (C3980a) p333q3.b.c(((FullScreenVideoViewModel) p393t3.b.a(h3.b(FullScreenVideoViewModel.class), g0VarA2, g0VarA2 instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA2).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, interfaceC6988n3)).getSelectedSubtitleStyle(), interfaceC6988n3).getValue();
                    if (c3980a == null || c3980a.a()) {
                        strB = C0993k.b(interfaceC6988n3, -756967490, R.string.video_player_subtitle_style_default, interfaceC6988n3);
                    } else {
                        int i11 = c3980a.f47360c;
                        int i12 = c3980a.f47358a;
                        boolean z11 = c3980a.f47361d;
                        boolean z12 = c3980a.f47359b;
                        if (z12 && z11 && i12 == -1 && i11 == -16777216) {
                            strB = C0993k.b(interfaceC6988n3, -756608169, R.string.video_player_subtitle_style_white_on_black, interfaceC6988n3);
                        } else if (z12 && z11 && i12 == -16777216 && i11 == -1) {
                            strB = C0993k.b(interfaceC6988n3, -756242121, R.string.video_player_subtitle_style_black_on_white, interfaceC6988n3);
                        } else if (z12 && z11 && i12 == -256 && i11 == -16777216) {
                            strB = C0993k.b(interfaceC6988n3, -755875050, R.string.video_player_subtitle_style_yellow_on_black, interfaceC6988n3);
                        } else {
                            strB = (z12 && z11 && i12 == -256 && i11 == -16776961) ? C0993k.b(interfaceC6988n3, -755508041, R.string.video_player_subtitle_style_yellow_on_blue, interfaceC6988n3) : C0993k.b(interfaceC6988n3, -755376353, R.string.video_player_subtitle_style_custom, interfaceC6988n3);
                        }
                    }
                    displayName = strB;
                    interfaceC6988n3.J();
                }
                interfaceC6988n3.J();
                interfaceC6988n3.P(-1622310040);
                if (str == null) {
                    e10 = e13;
                } else {
                    p507z1.X xD2 = ((p036bc.g) interfaceC6988n3.y(e12)).w.d(interfaceC6988n3);
                    e10 = e13;
                    S5.b(str, null, ((p036bc.a) interfaceC6988n3.y(e10)).f35615B, 0L, null, null, null, 0L, null, null, 0L, 2, false, 0, 0, null, xD2, interfaceC6988n3, 0, BR.showDescription, 126970);
                    interfaceC6988n3 = interfaceC6988n3;
                    Unit unit = Unit.f62964a;
                }
                interfaceC6988n3.J();
                interfaceC6988n3.u();
                O0.i iVarJ2 = O0.j(C2062f1.f(aVar, p411u1.f.b(R.drawable.ic_chevron_bold_asset, interfaceC6988n3, 54).f34823c * fY1), 0.0f, 0.0f, ((p036bc.l) interfaceC6988n3.y(e11)).f35822g, 0.0f, 11);
                p025b1.d dVarB2 = p411u1.f.b(R.drawable.ic_chevron_bold_asset, interfaceC6988n3, 54);
                interfaceC6988n3.P(914076038);
                if (enumC3999p.e()) {
                    j10 = ((p036bc.a) interfaceC6988n3.y(e10)).f35667z;
                } else {
                    j10 = C2558y.f23310h;
                }
                long j12 = j10;
                interfaceC6988n3.J();
                R1.c(dVarB2, null, iVarJ2, j12, interfaceC6988n3, 48, 0);
                interfaceC6988n3.u();
                if (enumC3999p.a()) {
                    E1.M.c(C2062f1.f(aVar, C4001s.f47460b), interfaceC6988n3);
                    com.apple.android.music.ui.modal.J.a(null, interfaceC6988n3, 0);
                }
            } else {
                interfaceC6988n3.P(-757367204);
                androidx.lifecycle.g0 g0VarA3 = p393t3.a.a(interfaceC6988n3);
                if (g0VarA3 == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                MediaPlayerTrackInfo selectedSubtitleTrack = ((FullScreenVideoViewModel) p393t3.b.a(h3.b(FullScreenVideoViewModel.class), g0VarA3, g0VarA3 instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA3).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, interfaceC6988n3)).getSelectedSubtitleTrack();
                displayName = selectedSubtitleTrack != null ? selectedSubtitleTrack.getDisplayName() : null;
                interfaceC6988n3.J();
            }
            str = displayName;
            interfaceC6988n3.J();
            interfaceC6988n3.P(-1622310040);
            if (str == null) {
                e10 = e13;
            } else {
                p507z1.X xD3 = ((p036bc.g) interfaceC6988n3.y(e12)).w.d(interfaceC6988n3);
                e10 = e13;
                S5.b(str, null, ((p036bc.a) interfaceC6988n3.y(e10)).f35615B, 0L, null, null, null, 0L, null, null, 0L, 2, false, 0, 0, null, xD3, interfaceC6988n3, 0, BR.showDescription, 126970);
                interfaceC6988n3 = interfaceC6988n3;
                Unit unit2 = Unit.f62964a;
            }
            interfaceC6988n3.J();
            interfaceC6988n3.u();
            O0.i iVarJ3 = O0.j(C2062f1.f(aVar, p411u1.f.b(R.drawable.ic_chevron_bold_asset, interfaceC6988n3, 54).f34823c * fY1), 0.0f, 0.0f, ((p036bc.l) interfaceC6988n3.y(e11)).f35822g, 0.0f, 11);
            p025b1.d dVarB3 = p411u1.f.b(R.drawable.ic_chevron_bold_asset, interfaceC6988n3, 54);
            interfaceC6988n3.P(914076038);
            if (enumC3999p.e()) {
                j10 = ((p036bc.a) interfaceC6988n3.y(e10)).f35667z;
            } else {
                j10 = C2558y.f23310h;
            }
            long j13 = j10;
            interfaceC6988n3.J();
            R1.c(dVarB3, null, iVarJ3, j13, interfaceC6988n3, 48, 0);
            interfaceC6988n3.u();
            if (enumC3999p.a()) {
                E1.M.c(C2062f1.f(aVar, C4001s.f47460b), interfaceC6988n3);
                com.apple.android.music.ui.modal.J.a(null, interfaceC6988n3, 0);
            }
        }
        return Unit.f62964a;
    }
}
