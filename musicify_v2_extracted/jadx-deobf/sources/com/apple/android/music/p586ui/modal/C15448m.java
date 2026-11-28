package com.apple.android.music.p586ui.modal;

import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p118F9.C1365k;
import p150H.InterfaceC1775U;
import p170I.C2100c1;
import p201J9.InterfaceC2854a;
import p212K.C3018i1;
import p212K.C3039p1;
import p253M0.C3584q;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p378S0.C5662l;
import p389Sb.C6157v;
import p408Ta.C6398a0;
import p438V0.AbstractC7014v;
import p438V0.C6966L;
import p438V0.C7017y;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p828q7.C21866j;
import p869s7.C23086D;
import p927w7.C24359g0;
import p927w7.C24366k;
import p927w7.C24375o0;
import p927w7.C24377p0;
import p984z0.C25528H1;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15448m implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditViewModel f52336a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3039p1 f52337b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25516D1<Float> f52338c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21866j f52339d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3584q<C24377p0> f52340e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0 f52341f;

    public C15448m(PlaylistEditViewModel playlistEditViewModel, C3039p1 c3039p1, InterfaceC25516D1 interfaceC25516D1, C21866j c21866j, C3584q c3584q, InterfaceC25623t0 interfaceC25623t0) {
        this.f52336a = playlistEditViewModel;
        this.f52337b = c3039p1;
        this.f52338c = interfaceC25516D1;
        this.f52339d = c21866j;
        this.f52340e = c3584q;
        this.f52341f = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC1775U AnimatedVisibility = interfaceC1775U;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(AnimatedVisibility, "$this$AnimatedVisibility");
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        C5584e.l lVar = C5584e.f18974c;
        C4276e.a aVar2 = InterfaceC4274c.a.f14532m;
        C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar2, interfaceC25604n2, 0);
        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n2);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n2.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n2.mo31801G();
        if (interfaceC25604n2.mo31817g()) {
            interfaceC25604n2.mo31802H(aVar3);
        } else {
            interfaceC25604n2.mo31828r();
        }
        InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
        C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n2);
        InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
        C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
        Integer numValueOf = Integer.valueOf(iHashCode);
        InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
        C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar);
        InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
        C25528H1.m31691b(interfaceC25604n2, c26255a);
        InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
        C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
        PlaylistEditViewModel playlistEditViewModel = this.f52336a;
        C24366k.m30554a(playlistEditViewModel.isFeatureInBeta(), interfaceC25604n2, 0);
        InterfaceC4280i interfaceC4280iM4850c = C3018i1.m4850c(aVar, this.f52337b, true, true);
        final float fFloatValue = this.f52338c.getValue().floatValue();
        C19981l.m26525g(interfaceC4280iM4850c, "<this>");
        InterfaceC4280i interfaceC4280iM8258c = C5662l.m8258c(C6966L.m9336a(interfaceC4280iM4850c, new C2100c1(3)), new InterfaceC21233l() { // from class: Ta.X
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                drawWithContent.mo10035Z1();
                float f10 = fFloatValue;
                if (f10 > 0.0f) {
                    InterfaceC7568e.m10037J1(drawWithContent, AbstractC7014v.a.m9465h(new Pair[]{new Pair(Float.valueOf(0.2f), new C7017y(C7017y.f23611h)), new Pair(Float.valueOf(1.0f), new C7017y(C7017y.f23605b))}, 0.0f, f10, 10), 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithContent.mo10050c() >> 32)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f10))), 0.0f, null, null, 6, 58);
                }
                return Unit.f64582a;
            }
        });
        C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar2, interfaceC25604n2, 0);
        int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8258c, interfaceC25604n2);
        if (interfaceC25604n2.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n2.mo31801G();
        if (interfaceC25604n2.mo31817g()) {
            interfaceC25604n2.mo31802H(aVar3);
        } else {
            interfaceC25604n2.mo31828r();
        }
        C25528H1.m31692c(c5647zM8244a2, cVar, interfaceC25604n2);
        C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
        C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
        C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
        interfaceC25604n2.mo31810P(-709297408);
        InterfaceC2854a playlistEditSession = playlistEditViewModel.getPlaylistEditSession();
        int iNumOfItems = playlistEditSession != null ? playlistEditSession.numOfItems() : 0;
        InterfaceC25623t0 interfaceC25623t0 = this.f52341f;
        if (iNumOfItems == 0) {
            C24359g0.m30550a(playlistEditViewModel.getIdeasList(), !C6398a0.m8657d((EnumC11156j) interfaceC25623t0.getValue()), 0, interfaceC25604n2, 0);
        }
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31810P(-709281225);
        InterfaceC2854a playlistEditSession2 = playlistEditViewModel.getPlaylistEditSession();
        if ((playlistEditSession2 != null ? playlistEditSession2.numOfItems() : 0) > 0) {
            C23086D.m29393a(playlistEditViewModel.getQuickActionData(((String) C0558f.m1089c(playlistEditViewModel.getTitleToShow(), interfaceC25604n2).getValue()).length() == 0), !C6398a0.m8657d((EnumC11156j) interfaceC25623t0.getValue()), interfaceC25604n2, 0);
        }
        interfaceC25604n2.mo31804J();
        C24375o0.m30555a(this.f52339d, this.f52340e, 0, !C6398a0.m8657d((EnumC11156j) interfaceC25623t0.getValue()), interfaceC25604n2, 0);
        C6157v.f20766a.m8448a(interfaceC25604n2, 6);
        interfaceC25604n2.mo31831u();
        interfaceC25604n2.mo31831u();
        return Unit.f64582a;
    }
}
