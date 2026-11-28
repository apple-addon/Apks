package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0288K;
import p048C4.C0558f;
import p170I.C2100c1;
import p212K.C2980U;
import p212K.C3058w;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p377S.InterfaceC5512A;
import p438V0.C6981a0;
import p438V0.C7017y;
import p477X.C7541d;
import p776n7.C20765a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p921w1.C24281v;
import p927w7.C24351c0;
import p927w7.C24363i0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11009o0 implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditCoverFragment f40409a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f40410b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4052G f40411c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C7541d f40412d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C20765a.a f40413e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f40414f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f40415g;

    public C11009o0(PlaylistEditCoverFragment playlistEditCoverFragment, int i10, InterfaceC4052G interfaceC4052G, C7541d c7541d, C20765a.a aVar, boolean z10, InterfaceC21233l interfaceC21233l) {
        this.f40409a = playlistEditCoverFragment;
        this.f40410b = i10;
        this.f40411c = interfaceC4052G;
        this.f40412d = c7541d;
        this.f40413e = aVar;
        this.f40414f = z10;
        this.f40415g = interfaceC21233l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A Card = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            interfaceC25604n2.mo31810P(-1511178320);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C2100c1(4);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM30492a = C24281v.m30492a(aVar, (InterfaceC21233l) objMo31795A);
            PlaylistEditCoverFragment playlistEditCoverFragment = this.f40409a;
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8208s(C5589f1.m8195f(interfaceC4280iM30492a, playlistEditCoverFragment.f40015c), playlistEditCoverFragment.f40015c), C7017y.f23611h, C6981a0.f23513a);
            interfaceC25604n2.mo31810P(-1511173481);
            final int i10 = this.f40410b;
            boolean zMo31815e = interfaceC25604n2.mo31815e(i10);
            final InterfaceC4052G interfaceC4052G = this.f40411c;
            boolean zMo31797C = zMo31815e | interfaceC25604n2.mo31797C(interfaceC4052G);
            final C7541d c7541d = this.f40412d;
            boolean zMo31809O = zMo31797C | interfaceC25604n2.mo31809O(c7541d);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21222a() { // from class: com.apple.android.music.collection.mediaapi.fragment.l0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                        C4101g.m6221c(interfaceC4052G, null, null, new C11006n0(c7541d, i10, null), 3);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM4886b, false, null, null, (InterfaceC21222a) objMo31795A2, 15);
            C20765a.a aVar2 = this.f40413e;
            if (aVar2.f67428i != null) {
                interfaceC25604n2.mo31810P(398541254);
                boolean zIsPlaylistCollaborator = playlistEditCoverFragment.m15511x1().isPlaylistCollaborator();
                interfaceC25604n2.mo31810P(-1511155991);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(playlistEditCoverFragment);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C0288K(playlistEditCoverFragment, 2);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                interfaceC25604n2.mo31804J();
                C24363i0.m30553a(interfaceC4280iM4801c, aVar2, zIsPlaylistCollaborator, (InterfaceC21222a) objMo31795A3, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(398880766);
                String str = (String) C0558f.m1089c(playlistEditCoverFragment.m15511x1().getTitleToShow(), interfaceC25604n2).getValue();
                interfaceC25604n2.mo31810P(-1511142994);
                InterfaceC21233l<String, Unit> interfaceC21233l = this.f40415g;
                boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC21233l);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C11003m0(interfaceC21233l, 0);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                interfaceC25604n2.mo31804J();
                C24351c0.m30547a(interfaceC4280iM4801c, aVar2, str, this.f40414f, (InterfaceC21233l) objMo31795A4, null, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            }
        }
        return Unit.f64582a;
    }
}
