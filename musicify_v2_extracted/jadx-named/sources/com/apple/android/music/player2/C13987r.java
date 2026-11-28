package com.apple.android.music.player2;

import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.p586ui.modal.C15375H;
import com.apple.android.music.p586ui.modal.C15379J;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p047C3.C0532k;
import p089E1.C0953M;
import p118F9.C1365k;
import p149Gj.C1722m;
import p150H.C1779W;
import p212K.C2980U;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p295O1.InterfaceC4289c;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p397T.C6218a;
import p418U.InterfaceC6518d;
import p438V0.C7017y;
import p559b1.C9743d;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p808p1.C21471o0;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p888u1.C23401f;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.player2.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13987r implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f48744a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21237p<InterfaceC13976l0, Integer, Unit> f48745b;

    public C13987r(ArrayList arrayList, InterfaceC21237p interfaceC21237p) {
        this.f48744a = arrayList;
        this.f48745b = interfaceC21237p;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0380  */
    /* JADX WARN: Code duplicated, block: B:119:0x0383  */
    /* JADX WARN: Code duplicated, block: B:122:0x0400  */
    /* JADX WARN: Code duplicated, block: B:124:0x040a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0420  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        String displayName;
        String str;
        C25519E1 c25519e1;
        long j10;
        String strM1026b;
        InterfaceC6518d items = interfaceC6518d;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        C19981l.m26525g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & C13449BR.footerAction) == 144 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            EnumC13983p enumC13983p = (EnumC13983p) this.f48744a.get(iIntValue);
            float fMo6325y1 = ((InterfaceC4289c) interfaceC25604n2.mo31835y(C21471o0.f69651h)).mo6325y1();
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8211v = C5589f1.m8211v(C5589f1.m8194e(aVar, 1.0f), null, 3);
            interfaceC25604n2.mo31810P(2034582723);
            InterfaceC21237p<InterfaceC13976l0, Integer, Unit> interfaceC21237p = this.f48745b;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21237p) | interfaceC25604n2.mo31809O(enumC13983p);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C1722m(interfaceC21237p, 4, enumC13983p);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8211v, false, null, null, (InterfaceC21222a) objMo31795A, 15);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, interfaceC25604n2, 54);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
            } else {
                interfaceC25604n2.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a, cVar, interfaceC25604n2);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(interfaceC25604n2, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
            String strM6520s = C4303q.m6520s(interfaceC25604n2, enumC13983p.getTitle());
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(aVar, C15375H.f52059g * fMo6325y1);
            C25519E1 c25519e2 = C5068n.f17224c;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM8195f, 0.0f, 0.0f, ((C9927l) interfaceC25604n2.mo31835y(c25519e2)).f36375g, 0.0f, 11);
            C9743d c9743dM29694b = C23401f.m29694b(R.drawable.ic_actionsheet_check, interfaceC25604n2, 54);
            interfaceC25604n2.mo31810P(914020108);
            interfaceC25604n2.mo31810P(1337565357);
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(interfaceC25604n2);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC23015a defaultViewModelCreationExtras = interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
            C19966H c19966h = C19965G.f64588a;
            boolean z10 = ((FullScreenVideoViewModel) C23265b.m29556a(c19966h.mo26494b(FullScreenVideoViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras, interfaceC25604n2)).getSelectedSubtitleTrack() != null;
            if (enumC13983p != EnumC13983p.ON) {
                z10 = enumC13983p == EnumC13983p.OFF && !z10;
            }
            interfaceC25604n2.mo31804J();
            long j11 = z10 ? ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z : C7017y.f23611h;
            interfaceC25604n2.mo31804J();
            C23984R1.m30322c(c9743dM29694b, strM6520s, interfaceC4280iM8152j, j11, interfaceC25604n2, 0, 0);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iM8212w = C5589f1.m8212w(C1779W.m3011a(new C5642x0(1.0f, true), null, 3), InterfaceC4274c.a.f14523d, 2);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.m8186g(2), InterfaceC4274c.a.f14532m, interfaceC25604n2, 6);
            int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8212w, interfaceC25604n2);
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
            C25519E1 c25519e3 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(c25519e3)).f36258l.m24823d(interfaceC25604n2);
            C25519E1 c25519e4 = C5068n.f17225d;
            C23995S5.m30325b(strM6520s, null, ((C9916a) interfaceC25604n2.mo31835y(c25519e4)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, C13449BR.showDescription, 126970);
            InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
            interfaceC25604n3.mo31810P(-1358601885);
            int i10 = C13985q.f48741a[enumC13983p.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    interfaceC25604n3.mo31810P(-755238682);
                    interfaceC25604n3.mo31804J();
                    str = null;
                } else {
                    interfaceC25604n3.mo31810P(-757143849);
                    InterfaceC9169g0 interfaceC9169g0M29555a2 = C23264a.m29555a(interfaceC25604n3);
                    if (interfaceC9169g0M29555a2 == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    C13953a c13953a = (C13953a) C21844b.m28510c(((FullScreenVideoViewModel) C23265b.m29556a(c19966h.mo26494b(FullScreenVideoViewModel.class), interfaceC9169g0M29555a2, interfaceC9169g0M29555a2 instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a2).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, interfaceC25604n3)).getSelectedSubtitleStyle(), interfaceC25604n3).getValue();
                    if (c13953a == null || c13953a.m17548a()) {
                        strM1026b = C0532k.m1026b(interfaceC25604n3, -756967490, R.string.video_player_subtitle_style_default, interfaceC25604n3);
                    } else {
                        int i11 = c13953a.f48644c;
                        int i12 = c13953a.f48642a;
                        boolean z11 = c13953a.f48645d;
                        boolean z12 = c13953a.f48643b;
                        if (z12 && z11 && i12 == -1 && i11 == -16777216) {
                            strM1026b = C0532k.m1026b(interfaceC25604n3, -756608169, R.string.video_player_subtitle_style_white_on_black, interfaceC25604n3);
                        } else if (z12 && z11 && i12 == -16777216 && i11 == -1) {
                            strM1026b = C0532k.m1026b(interfaceC25604n3, -756242121, R.string.video_player_subtitle_style_black_on_white, interfaceC25604n3);
                        } else if (z12 && z11 && i12 == -256 && i11 == -16777216) {
                            strM1026b = C0532k.m1026b(interfaceC25604n3, -755875050, R.string.video_player_subtitle_style_yellow_on_black, interfaceC25604n3);
                        } else {
                            strM1026b = (z12 && z11 && i12 == -256 && i11 == -16776961) ? C0532k.m1026b(interfaceC25604n3, -755508041, R.string.video_player_subtitle_style_yellow_on_blue, interfaceC25604n3) : C0532k.m1026b(interfaceC25604n3, -755376353, R.string.video_player_subtitle_style_custom, interfaceC25604n3);
                        }
                    }
                    displayName = strM1026b;
                    interfaceC25604n3.mo31804J();
                }
                interfaceC25604n3.mo31804J();
                interfaceC25604n3.mo31810P(-1622310040);
                if (str == null) {
                    c25519e1 = c25519e4;
                } else {
                    C25665X c25665xM24823d2 = ((C9922g) interfaceC25604n3.mo31835y(c25519e3)).f36269w.m24823d(interfaceC25604n3);
                    c25519e1 = c25519e4;
                    C23995S5.m30325b(str, null, ((C9916a) interfaceC25604n3.mo31835y(c25519e1)).f36162B, 0L, null, null, null, 0L, null, null, 0L, 2, false, 0, 0, null, c25665xM24823d2, interfaceC25604n3, 0, C13449BR.showDescription, 126970);
                    interfaceC25604n3 = interfaceC25604n3;
                    Unit unit = Unit.f64582a;
                }
                interfaceC25604n3.mo31804J();
                interfaceC25604n3.mo31831u();
                InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(C5589f1.m8195f(aVar, C23401f.m29694b(R.drawable.ic_chevron_bold_asset, interfaceC25604n3, 54).f35363c * fMo6325y1), 0.0f, 0.0f, ((C9927l) interfaceC25604n3.mo31835y(c25519e2)).f36375g, 0.0f, 11);
                C9743d c9743dM29694b2 = C23401f.m29694b(R.drawable.ic_chevron_bold_asset, interfaceC25604n3, 54);
                interfaceC25604n3.mo31810P(914076038);
                if (enumC13983p.m17555e()) {
                    j10 = ((C9916a) interfaceC25604n3.mo31835y(c25519e1)).f36216z;
                } else {
                    j10 = C7017y.f23611h;
                }
                long j12 = j10;
                interfaceC25604n3.mo31804J();
                C23984R1.m30322c(c9743dM29694b2, null, interfaceC4280iM8152j2, j12, interfaceC25604n3, 48, 0);
                interfaceC25604n3.mo31831u();
                if (enumC13983p.m17554a()) {
                    C0953M.m1662c(C5589f1.m8195f(aVar, C13989s.f48747b), interfaceC25604n3);
                    C15379J.m19251a(null, interfaceC25604n3, 0);
                }
            } else {
                interfaceC25604n3.mo31810P(-757367204);
                InterfaceC9169g0 interfaceC9169g0M29555a3 = C23264a.m29555a(interfaceC25604n3);
                if (interfaceC9169g0M29555a3 == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                MediaPlayerTrackInfo selectedSubtitleTrack = ((FullScreenVideoViewModel) C23265b.m29556a(c19966h.mo26494b(FullScreenVideoViewModel.class), interfaceC9169g0M29555a3, interfaceC9169g0M29555a3 instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a3).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, interfaceC25604n3)).getSelectedSubtitleTrack();
                displayName = selectedSubtitleTrack != null ? selectedSubtitleTrack.getDisplayName() : null;
                interfaceC25604n3.mo31804J();
            }
            str = displayName;
            interfaceC25604n3.mo31804J();
            interfaceC25604n3.mo31810P(-1622310040);
            if (str == null) {
                c25519e1 = c25519e4;
            } else {
                C25665X c25665xM24823d3 = ((C9922g) interfaceC25604n3.mo31835y(c25519e3)).f36269w.m24823d(interfaceC25604n3);
                c25519e1 = c25519e4;
                C23995S5.m30325b(str, null, ((C9916a) interfaceC25604n3.mo31835y(c25519e1)).f36162B, 0L, null, null, null, 0L, null, null, 0L, 2, false, 0, 0, null, c25665xM24823d3, interfaceC25604n3, 0, C13449BR.showDescription, 126970);
                interfaceC25604n3 = interfaceC25604n3;
                Unit unit2 = Unit.f64582a;
            }
            interfaceC25604n3.mo31804J();
            interfaceC25604n3.mo31831u();
            InterfaceC4280i interfaceC4280iM8152j3 = C5550O0.m8152j(C5589f1.m8195f(aVar, C23401f.m29694b(R.drawable.ic_chevron_bold_asset, interfaceC25604n3, 54).f35363c * fMo6325y1), 0.0f, 0.0f, ((C9927l) interfaceC25604n3.mo31835y(c25519e2)).f36375g, 0.0f, 11);
            C9743d c9743dM29694b3 = C23401f.m29694b(R.drawable.ic_chevron_bold_asset, interfaceC25604n3, 54);
            interfaceC25604n3.mo31810P(914076038);
            if (enumC13983p.m17555e()) {
                j10 = ((C9916a) interfaceC25604n3.mo31835y(c25519e1)).f36216z;
            } else {
                j10 = C7017y.f23611h;
            }
            long j13 = j10;
            interfaceC25604n3.mo31804J();
            C23984R1.m30322c(c9743dM29694b3, null, interfaceC4280iM8152j3, j13, interfaceC25604n3, 48, 0);
            interfaceC25604n3.mo31831u();
            if (enumC13983p.m17554a()) {
                C0953M.m1662c(C5589f1.m8195f(aVar, C13989s.f48747b), interfaceC25604n3);
                C15379J.m19251a(null, interfaceC25604n3, 0);
            }
        }
        return Unit.f64582a;
    }
}
