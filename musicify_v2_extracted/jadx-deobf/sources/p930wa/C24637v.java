package p930wa;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.replayinapp.C14509c;
import com.apple.android.music.replayinapp.C14524q;
import com.apple.android.music.utils.C15493F;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20140A1;
import p010Aa.C0100f;
import p032Ba.C0335u;
import p104Eg.C1097b;
import p112F3.C1255m;
import p151H0.C1853i;
import p170I.C2094a1;
import p212K.C2980U;
import p293O.InterfaceC4259v1;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p295O1.InterfaceC4289c;
import p356R.C4907d;
import p368Rb.C5068n;
import p377S.C5540J0;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p389Sb.C5866G1;
import p389Sb.C6000Z3;
import p389Sb.C6006a2;
import p397T.C6218a;
import p429Ua.C6696V;
import p437V.C6948t;
import p438V0.C7017y;
import p466W8.C7428e;
import p466W8.EnumC7426c;
import p466W8.EnumC7427d;
import p477X.C7513A;
import p477X.C7527O;
import p477X.C7535X;
import p477X.C7541d;
import p539a0.C8364g;
import p539a0.C8365h;
import p567b9.C9901v;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p568bc.C9927l;
import p581cb.C10250k1;
import p709j7.EnumC19326a;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p920w0.C23962O;
import p920w0.C23995S5;
import p920w0.C23996T;
import p921w1.C24281v;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;
import p985z1.C25672c;
import p985z1.C25683n;

/* JADX INFO: renamed from: wa.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24637v {
    /* JADX INFO: renamed from: a */
    public static final void m30672a(int i10, InterfaceC4280i.a aVar, String str, InterfaceC25604n interfaceC25604n) {
        C25613q c25613q;
        InterfaceC4280i.a aVar2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1952036543);
        if (((i10 | 6 | (c25613qMo31819i.mo31809O(str) ? 32 : 16)) & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            float f10 = C24639w.f84033c;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar3, f10, f10, f10, 0.0f, 8);
            int i11 = C25672c.f88263e;
            c25613q = c25613qMo31819i;
            C23995S5.m30326c(C25683n.m32031a(C14524q.m18821c(str, c25613qMo31819i), null, 6), interfaceC4280iM8152j, C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0.7f), 0L, 0L, null, 0L, 0, false, 0, 0, null, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36255i.m24823d(c25613qMo31819i), c25613q, 0, 0, 262136);
            aVar2 = aVar3;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6006a2(i10, 4, aVar2, str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30673b(InterfaceC4280i interfaceC4280i, MusicSummaries musicSummaries, InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(331684098);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31797C(musicSummaries) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Attributes attributes = musicSummaries.getAttributes();
            String strM6518q = null;
            Integer year = attributes != null ? attributes.getYear() : null;
            if (C19981l.m26521c(musicSummaries.getType(), Type.SONG_PERIOD_SUMMARIES.getType())) {
                c25613qMo31819i.mo31810P(-1558676449);
                Attributes attributes2 = musicSummaries.getAttributes();
                Integer playCount = attributes2 != null ? attributes2.getPlayCount() : null;
                if (playCount != null) {
                    int iIntValue = playCount.intValue();
                    strM6518q = C4303q.m6518q(R.plurals.play_count, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, c25613qMo31819i);
                }
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-1558499470);
                Attributes attributes3 = musicSummaries.getAttributes();
                Integer listenTimeInMinutes = attributes3 != null ? attributes3.getListenTimeInMinutes() : null;
                if (listenTimeInMinutes != null) {
                    int iIntValue2 = listenTimeInMinutes.intValue();
                    strM6518q = C4303q.m6518q(R.plurals.duration_in_minutes, iIntValue2, new Object[]{Integer.valueOf(iIntValue2)}, c25613qMo31819i);
                }
                c25613qMo31819i.m31917Y(false);
            }
            String str = strM6518q;
            String title = musicSummaries.unwrapEntity().getTitle();
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280i, 0.0f, C24639w.f84034d, 0.0f, 0.0f, 13);
            boolean z10 = musicSummaries.unwrapEntity().getId() != null;
            c25613qMo31819i.mo31810P(503929213);
            boolean zMo31797C = ((i11 & 896) == 256) | c25613qMo31819i.mo31797C(musicSummaries);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0335u(interfaceC21233l, 4, musicSummaries);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8152j, z10, null, null, (InterfaceC21222a) objMo31795A, 14);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-154937750);
            C8364g c8364g = C19981l.m26521c(musicSummaries.unwrapEntity().getType(), Type.ARTISTS.getType()) ? C8365h.f29043a : ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36230f;
            c25613qMo31819i.m31917Y(false);
            long jM2189c = C1255m.m2189c(C15493F.m19335o(musicSummaries.unwrapEntity().getArtworkBGColor()));
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            float f10 = C24639w.f84033c;
            C5866G1.m8330a(C5589f1.m8200k(C5550O0.m8152j(aVar2, f10, 0.0f, 0.0f, 0.0f, 14), C24639w.f84035e), musicSummaries.unwrapEntity().getImageUrl(), null, 1.0f, c8364g, false, EnumC19326a.SPECIFIC_RECTANGLE.m25649a(), new C7017y(jM2189c), null, null, 0, null, c25613qMo31819i, 199686, 0, 3844);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.mo31810P(-154913553);
            if (year != null && title != null && str != null) {
                InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(aVar2, f10, 0.0f, 2);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                m30676e(interfaceC4280iM8150h.mo6436d1(new C5642x0(1.0f, true)), year.toString(), title, str, c25613qMo31819i, 0);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6696V(interfaceC4280i, musicSummaries, interfaceC21233l, i10, 2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30674c(final String str, final String str2, final MusicSummaries musicSummaries, final MusicSummaries musicSummaries2, final int i10, final List list, final List list2, final InterfaceC21233l interfaceC21233l, final InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i11) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1209036186);
        if (((i11 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31809O(str2) ? 32 : 16) | (c25613qMo31819i.mo31797C(musicSummaries) ? 256 : 128) | (c25613qMo31819i.mo31797C(musicSummaries2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31815e(i10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(list) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(list2) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 67108864 : 33554432)) & 38347923) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(InterfaceC4280i.a.f14547a, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36379k, false);
            c25613qMo31819i.mo31810P(1514245411);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C2094a1(8);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C23996T.m30327a(C24281v.m30493b(interfaceC4280iM8136a, false, (InterfaceC21233l) objMo31795A), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36233i, C23962O.m30311a(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36215y, 0L, c25613qMo31819i, 0, 14), null, null, C1853i.m3073c(574886632, true, new C24633t(i10, list, str, musicSummaries, interfaceC21233l, list2, musicSummaries2, str2, interfaceC21222a), c25613qMo31819i), c25613qMo31819i, 196608, 24);
            c25613qMo31819i = c25613qMo31819i;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, str2, musicSummaries, musicSummaries2, i10, list, list2, interfaceC21233l, interfaceC21222a, i11) { // from class: wa.q

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f83980a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f83981b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ MusicSummaries f83982c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ MusicSummaries f83983d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f83984e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ List f83985f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ List f83986g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21233l f83987h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21222a f83988j;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    List list3 = this.f83985f;
                    List list4 = this.f83986g;
                    InterfaceC21233l interfaceC21233l2 = this.f83987h;
                    InterfaceC21222a interfaceC21222a2 = this.f83988j;
                    C24637v.m30674c(this.f83980a, this.f83981b, this.f83982c, this.f83983d, this.f83984e, list3, list4, interfaceC21233l2, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m30675d(String str, List comparisonOrder, List entities, int i10, List list, List list2, InterfaceC21233l onEntityClicked, InterfaceC21233l onShareButtonClicked, InterfaceC25604n interfaceC25604n, int i11) {
        C24635u c24635u;
        C19981l.m26525g(comparisonOrder, "comparisonOrder");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(onEntityClicked, "onEntityClicked");
        C19981l.m26525g(onShareButtonClicked, "onShareButtonClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1331330112);
        int i12 = i11 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31797C(comparisonOrder) ? 32 : 16) | (c25613qMo31819i.mo31797C(entities) ? 256 : 128) | (c25613qMo31819i.mo31815e(i10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(list) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(list2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(onEntityClicked) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(onShareButtonClicked) ? 8388608 : 4194304);
        if ((4793491 & i12) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(936670240);
            boolean zMo31797C = c25613qMo31819i.mo31797C(comparisonOrder);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0100f(comparisonOrder, 17);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C7541d c7541dM9994b = C7535X.m9994b((InterfaceC21222a) objMo31795A, 0, c25613qMo31819i, 6);
            C7428e c7428e = C7428e.f25154a;
            EnumC7426c enumC7426c = EnumC7426c.f25140d;
            EnumC7427d enumC7427d = EnumC7427d.Swiping;
            c7428e.getClass();
            C24635u c24635u2 = new C24635u(C7428e.m9874b(enumC7426c, enumC7427d, false, c25613qMo31819i, 3126, 4));
            int iM9875c = C7428e.m9875c(enumC7426c, c25613qMo31819i, 54);
            if (iM9875c < 0) {
                C4907d.m7139a("pages should be greater than or equal to 0. You have used " + iM9875c + '.');
            }
            InterfaceC4259v1 interfaceC4259v1M1803c = C1097b.m1803c(c7541dM9994b, new C7527O(iM9875c), c25613qMo31819i, 0, 28);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-30504694);
            if (str != null) {
                c24635u = c24635u2;
                C6000Z3.m8386a(C5550O0.m8150h(aVar, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2), str, null, false, null, c25613qMo31819i, ((i12 << 3) & 112) | 24576, 44);
            } else {
                c24635u = c24635u2;
            }
            c25613qMo31819i.m31917Y(false);
            C25519E1 c25519e1 = C5068n.f17224c;
            C7513A.m9964a(c7541dM9994b, null, C5550O0.m8143a(((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, 2), c24635u, 0, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36373e, null, interfaceC4259v1M1803c, false, null, null, null, null, C1853i.m3073c(-1389997079, true, new C14509c(comparisonOrder, entities, i10, list, list2, onEntityClicked, onShareButtonClicked), c25613qMo31819i), c25613qMo31819i, 0, 16210);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C20140A1(str, comparisonOrder, entities, i10, list, list2, onEntityClicked, onShareButtonClicked, i11);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m30676e(InterfaceC4280i interfaceC4280i, String str, String str2, String str3, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1163462564);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(str2) ? 256 : 128) | (c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            float fMo6325y1 = ((InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h)).mo6325y1();
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36239C.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            C23995S5.m30325b(str, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c25665xM24823d, c25613qMo31819i, (i11 >> 3) & 14, 24960, 110586);
            float f10 = C24639w.f84031a;
            C23995S5.m30325b(str2, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 2, false, fMo6325y1 > 1.5f ? 1 : 2, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, (i11 >> 6) & 14, C13449BR.showDescription, 110586);
            C23995S5.m30325b(str3, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36269w.m24823d(c25613qMo31819i), c25613qMo31819i, (i11 >> 9) & 14, 24960, 110586);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9901v(interfaceC4280i, str, str2, str3, i10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m30677f(MusicSummaries musicSummaries, InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2089959178);
        int i11 = (c25613qMo31819i.mo31797C(musicSummaries) ? 32 : 16) | i10 | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Attributes attributes = musicSummaries.getAttributes();
            String strM6518q = null;
            Integer year = attributes != null ? attributes.getYear() : null;
            if (C19981l.m26521c(musicSummaries.getType(), Type.SONG_PERIOD_SUMMARIES.getType())) {
                c25613qMo31819i.mo31810P(1175752247);
                Attributes attributes2 = musicSummaries.getAttributes();
                Integer playCount = attributes2 != null ? attributes2.getPlayCount() : null;
                if (playCount != null) {
                    int iIntValue = playCount.intValue();
                    strM6518q = C4303q.m6518q(R.plurals.play_count, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, c25613qMo31819i);
                }
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1175929226);
                Attributes attributes3 = musicSummaries.getAttributes();
                Integer listenTimeInMinutes = attributes3 != null ? attributes3.getListenTimeInMinutes() : null;
                if (listenTimeInMinutes != null) {
                    int iIntValue2 = listenTimeInMinutes.intValue();
                    strM6518q = C4303q.m6518q(R.plurals.duration_in_minutes, iIntValue2, new Object[]{Integer.valueOf(iIntValue2)}, c25613qMo31819i);
                }
                c25613qMo31819i.m31917Y(false);
            }
            String str = strM6518q;
            String title = musicSummaries.unwrapEntity().getTitle();
            boolean z10 = musicSummaries.unwrapEntity().getId() != null;
            c25613qMo31819i.mo31810P(-793339003);
            boolean zMo31797C = ((i11 & 896) == 256) | c25613qMo31819i.mo31797C(musicSummaries);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C6948t(interfaceC21233l, 5, musicSummaries);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(aVar, z10, null, null, (InterfaceC21222a) objMo31795A, 14);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, c25613qMo31819i);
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
            c25613qMo31819i.mo31810P(-2137109961);
            if (year != null && title != null && str != null) {
                InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(aVar, C24639w.f84033c, 0.0f, 2);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                m30676e(interfaceC4280iM8150h.mo6436d1(new C5642x0(1.0f, true)), year.toString(), title, str, c25613qMo31819i, 0);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-2137097006);
            C8364g c8364g = C19981l.m26521c(musicSummaries.unwrapEntity().getType(), Type.ARTISTS.getType()) ? C8365h.f29043a : ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36230f;
            c25613qMo31819i.m31917Y(false);
            C5866G1.m8330a(C5589f1.m8203n(C5550O0.m8152j(aVar, 0.0f, 0.0f, C24639w.f84033c, 0.0f, 11), C24639w.f84035e), musicSummaries.unwrapEntity().getImageUrl(), null, 1.0f, c8364g, false, EnumC19326a.SPECIFIC_RECTANGLE.m25649a(), new C7017y(C1255m.m2189c(C15493F.m19335o(musicSummaries.unwrapEntity().getArtworkBGColor()))), null, null, 0, null, c25613qMo31819i, 199686, 0, 3844);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10250k1(i10, 3, musicSummaries, interfaceC21233l);
        }
    }
}
