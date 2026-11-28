package p927w7;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.C11161o;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.C15383L;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p195J3.C2533x;
import p212K.C2980U;
import p212K.C3058w;
import p253M0.C3584q;
import p282N8.C3931c;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5522D0;
import p377S.C5540J0;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5581d;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5625r1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p397T.C6218a;
import p438V0.C7017y;
import p507Y9.C7958i;
import p518Z0.AbstractC8041c;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23398c;
import p920w0.C23880C1;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w7.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24359g0 {
    /* JADX INFO: renamed from: a */
    public static final void m30550a(final C3584q dataList, final boolean z10, int i10, InterfaceC25604n interfaceC25604n, final int i11) {
        boolean z11;
        boolean z12;
        int i12;
        final int i13;
        float f10;
        C3932d c3932d;
        C4276e.a aVar;
        InterfaceC4280i.a aVar2;
        boolean z13;
        boolean z14;
        final boolean z15 = z10;
        C19981l.m26525g(dataList, "dataList");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(409716152);
        int i14 = i11 | (c25613qMo31819i.mo31797C(dataList) ? 4 : 2) | (c25613qMo31819i.mo31813c(z15) ? 32 : 16) | C13449BR.showDescription;
        if ((i14 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            i13 = i10;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8212w = C5589f1.m8212w(C5589f1.m8194e(aVar3, 1.0f), null, 3);
            float f11 = C15383L.f52095j;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(interfaceC4280iM8212w, 0.0f, f11, 1);
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar4 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar4, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar5 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar5);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-933994139);
            if (dataList.isEmpty()) {
                z11 = false;
                z12 = true;
                i12 = 3;
            } else {
                m30551b(c25613qMo31819i, 0);
                C3932d f27290a = ((InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i)).getF27290a();
                float f12 = 2;
                InterfaceC4280i interfaceC4280iM8150h2 = C5550O0.m8150h(C3058w.m4886b(C5589f1.m8212w(C5589f1.m8194e(aVar3, 1.0f), null, 3), C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l, 0.05f), C8365h.m10884a(C15383L.f52094i)), 0.0f, f11 / f12, 1);
                C4276e.a aVar6 = aVar4;
                C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar6, c25613qMo31819i, 0);
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h2, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar5);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a2, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
                c25613qMo31819i.mo31810P(-1337816077);
                Iterator it = dataList.iterator();
                int i15 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    final C24356f c24356f = (C24356f) next;
                    c25613qMo31819i.mo31810P(-1337814421);
                    if (i15 < 3) {
                        c24356f.getClass();
                        c25613qMo31819i.mo31810P(-841980192);
                        boolean zMo31809O = c25613qMo31819i.mo31809O(c24356f) | c25613qMo31819i.mo31797C(f27290a);
                        Object objMo31795A = c25613qMo31819i.mo31795A();
                        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                        if (zMo31809O || objMo31795A == c26305a) {
                            objMo31795A = new C7958i(c24356f, f27290a);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        C25555V.m31750c(null, (InterfaceC21233l) objMo31795A, c25613qMo31819i);
                        InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5589f1.m8194e(aVar3, 1.0f), 80);
                        c25613qMo31819i.mo31810P(-841959883);
                        boolean zMo31809O2 = ((i14 & 112) == 32) | c25613qMo31819i.mo31809O(c24356f);
                        Object objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (zMo31809O2 || objMo31795A2 == c26305a) {
                            objMo31795A2 = new InterfaceC21222a() { // from class: w7.d0
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    C11161o c11161o;
                                    if (z10 && (c11161o = c24356f.f82315c) != null) {
                                        c11161o.invoke();
                                    }
                                    return Unit.f64582a;
                                }
                            };
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8195f, false, null, null, (InterfaceC21222a) objMo31795A2, 15);
                        float f13 = C15383L.f52095j;
                        float f14 = f13 / f12;
                        InterfaceC4280i interfaceC4280iM8151i = C5550O0.m8151i(interfaceC4280iM4801c, f13, f14, 0, f14);
                        C5584e.k kVar = C5584e.f18972a;
                        C4276e.b bVar2 = InterfaceC4274c.a.f14529j;
                        C5574a1 c5574a1M8172a = C5569Y0.m8172a(kVar, bVar2, c25613qMo31819i, 0);
                        InterfaceC4280i.a aVar7 = aVar3;
                        int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8151i, c25613qMo31819i);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar8 = InterfaceC21000g.a.f68441b;
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar8);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        InterfaceC21000g.a.c cVar2 = InterfaceC21000g.a.f68445f;
                        C25528H1.m31692c(c5574a1M8172a, cVar2, c25613qMo31819i);
                        InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
                        C25528H1.m31692c(interfaceC25533J0M31912T3, eVar2, c25613qMo31819i);
                        Integer numValueOf2 = Integer.valueOf(iHashCode3);
                        InterfaceC21000g.a.b bVar3 = InterfaceC21000g.a.f68446g;
                        C25528H1.m31690a(c25613qMo31819i, numValueOf2, bVar3);
                        InterfaceC21000g.a.C26255a c26255a2 = InterfaceC21000g.a.f68447h;
                        C25528H1.m31691b(c25613qMo31819i, c26255a2);
                        InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
                        C25528H1.m31692c(interfaceC4280iM6435c3, dVar2, c25613qMo31819i);
                        int i17 = i15;
                        AbstractC8041c abstractC8041cM29691a = C23398c.m29691a(i15 == 0 ? R.drawable.playlist_editing_anthem_playlistideas_art_first : R.drawable.playlist_editing_anthem_playlistideas_art, c25613qMo31819i, 0);
                        C3932d c3932d2 = f27290a;
                        f10 = f12;
                        InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(C5589f1.m8212w(aVar7, null, 3), 1.0f, false);
                        C4276e.b bVar4 = InterfaceC4274c.a.f14530k;
                        InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280iM8136a.mo6436d1(new C5625r1());
                        C25519E1 c25519e1 = C5068n.f17225d;
                        aVar = aVar6;
                        c3932d = c3932d2;
                        C25613q c25613q = c25613qMo31819i;
                        aVar2 = aVar7;
                        C23984R1.m30321b(abstractC8041cM29691a, null, interfaceC4280iMo6436d1, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36202l, c25613q, 56, 0);
                        c25613qMo31819i = c25613q;
                        InterfaceC4280i interfaceC4280iMo6436d2 = C5589f1.m8194e(aVar2, 1.0f).mo6436d1(new C5625r1());
                        C5647z c5647zM8244a3 = C5641x.m8244a(C5584e.f18974c, aVar, c25613qMo31819i, 0);
                        int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iMo6436d2, c25613qMo31819i);
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar8);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a3, cVar2, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T4, eVar2, c25613qMo31819i);
                        C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar3, c25613qMo31819i, c26255a2);
                        C25528H1.m31692c(interfaceC4280iM6435c4, dVar2, c25613qMo31819i);
                        c25613qMo31819i.mo31810P(142871887);
                        if (i17 > 0) {
                            z13 = false;
                            C23880C1.m30274a(C5550O0.m8152j(C5522D0.m8129c(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), bVar2, 2), 0.0f, (-f13) / f10, 1), 12, 0.0f, 0.0f, 0.0f, 14), C0953M.m1665f(c25613qMo31819i, R.dimen.line_divider_stroke), 0L, c25613qMo31819i, 6, 4);
                        } else {
                            z13 = false;
                        }
                        c25613qMo31819i.m31917Y(false);
                        c25613qMo31819i.mo31810P(142891438);
                        if (c24356f.f82313a != null) {
                            if (1.0f <= 0.0d) {
                                C6218a.m8500a("invalid weight; must be greater than zero");
                            }
                            float f15 = 12;
                            z14 = false;
                            C23995S5.m30325b(c24356f.f82313a, C5550O0.m8152j(C5589f1.m8211v(C5589f1.m8194e(new C5642x0(1.0f, true), 1.0f), bVar4, 2), f15, 0.0f, f15, 0.0f, 10), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36202l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36263q.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 24576, 114680);
                            c25613qMo31819i = c25613qMo31819i;
                        } else {
                            z14 = false;
                        }
                        c25613qMo31819i.m31917Y(z14);
                        c25613qMo31819i.m31917Y(true);
                        c25613qMo31819i.m31917Y(true);
                        c25613qMo31819i.m31917Y(z14);
                    } else {
                        f10 = f12;
                        c3932d = f27290a;
                        aVar = aVar6;
                        aVar2 = aVar3;
                        c25613qMo31819i.m31917Y(false);
                    }
                    aVar3 = aVar2;
                    i15 = i16;
                    it = it;
                    f27290a = c3932d;
                    aVar6 = aVar;
                    f12 = f10;
                }
                z15 = z10;
                z11 = false;
                i12 = 3;
                c25613qMo31819i.m31917Y(false);
                z12 = true;
                c25613qMo31819i.m31917Y(true);
            }
            c25613qMo31819i.m31917Y(z11);
            c25613qMo31819i.m31917Y(z12);
            i13 = i12;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z15, i13, i11) { // from class: w7.e0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f82311b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ int f82312c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z16 = this.f82311b;
                    int i18 = this.f82312c;
                    C24359g0.m30550a(this.f82310a, z16, i18, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30551b(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-860517522);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            C3932d f27290a = ((InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i)).getF27290a();
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), 0.0f, 0.0f, 0.0f, 10, 7);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(1);
            if (f27290a != null) {
                C3931c c3931c = new C3931c();
                new ArrayList();
                c3931c.f13379a = "NewPlaylistIdeas";
                c3931c.f13380b = 0;
                c3931c.f13381c = "Shelf";
                c3931c.f13382d = null;
                c3931c.f13383e = 0;
                c3931c.f13384f = arrayList;
                c3931c.f13385g = null;
                c3931c.f13387i = null;
                c3931c.f13388j = null;
                c3931c.f13392n = null;
                c3931c.f13393o = null;
                c3931c.f13389k = arrayList2;
                c3931c.f13394p = null;
                c3931c.f13395q = null;
                c3931c.f13396r = false;
                c3931c.f13397s = false;
                c3931c.f13390l = null;
                c3931c.f13391m = null;
                c3931c.f13386h = null;
                c3931c.f13398t = null;
                f27290a.m6038k(c3931c, null);
            }
            InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(aVar, 0.0f, C15383L.f52091f, 0.0f, 0.0f, 13);
            String string = context.getString(R.string.playlist_ideas_title);
            C19981l.m26524f(string, "getString(...)");
            C23995S5.m30325b(string, interfaceC4280iM8152j2, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36164D, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u.m24823d(c25613qMo31819i), c25613qMo31819i, 48, 0, 131064);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5581d(i10);
        }
    }
}
