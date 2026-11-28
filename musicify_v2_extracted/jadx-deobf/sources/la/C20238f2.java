package la;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.collection2.fragment.C11199i;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.C12942O;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13604K0;
import com.apple.android.music.player2.C13999x;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15501J;
import com.apple.android.music.utils.C15582q0;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C17167h0;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p089E1.C0953M;
import p104Eg.C1097b;
import p112F3.C1255m;
import p151H0.C1852h;
import p151H0.C1853i;
import p169Hj.C2038d;
import p195J3.C2448C;
import p195J3.C2505j;
import p195J3.C2533x;
import p212K.C2980U;
import p228Kf.C3300f;
import p235L1.C3439i;
import p293O.InterfaceC4259v1;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4296j;
import p295O1.InterfaceC4289c;
import p303O9.C4420l;
import p335Q.InterfaceC4709k;
import p356R.C4907d;
import p368Rb.C5046A;
import p368Rb.C5054I;
import p368Rb.C5055a;
import p368Rb.C5068n;
import p377S.C5522D0;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p389Sb.C5866G1;
import p389Sb.C5957T2;
import p389Sb.C5961U;
import p389Sb.C5968V;
import p389Sb.C6000Z3;
import p389Sb.C6072i5;
import p397T.C6218a;
import p438V0.C7017y;
import p449Vb.C7149o;
import p457W.InterfaceC7310W;
import p466W8.C7428e;
import p466W8.EnumC7426c;
import p466W8.EnumC7427d;
import p477X.C7513A;
import p477X.C7527O;
import p477X.C7535X;
import p477X.C7541d;
import p477X.InterfaceC7551n;
import p520Z2.C8106c;
import p529Zb.InterfaceC8260g;
import p539a0.C8365h;
import p567b9.C9874a;
import p568bc.C9922g;
import p568bc.C9927l;
import p592d1.InterfaceC18030a;
import p682i0.C19030b;
import p757m1.AbstractC20556y0;
import p757m1.C20486O;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20514d0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p837qi.C22829a;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: la.f2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20238f2 {

    /* JADX INFO: renamed from: a */
    public static final EnumC7426c f65579a = EnumC7426c.f25134a;

    /* JADX INFO: renamed from: la.f2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C20262l2 f65580a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ float f65581b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C7541d f65582c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ b f65583d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ float f65584e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC4259v1 f65585f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Relationship f65586g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ int f65587h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f65588j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ List<MediaEntity> f65589k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C5046A f65590l;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C20258k2 f65591x;

        public a(C20262l2 c20262l2, float f10, C7541d c7541d, b bVar, float f11, InterfaceC4259v1 interfaceC4259v1, Relationship relationship, int i10, int i11, List list, C5046A c5046a, C20258k2 c20258k2) {
            this.f65580a = c20262l2;
            this.f65581b = f10;
            this.f65582c = c7541d;
            this.f65583d = bVar;
            this.f65584e = f11;
            this.f65585f = interfaceC4259v1;
            this.f65586g = relationship;
            this.f65587h = i10;
            this.f65588j = i11;
            this.f65589k = list;
            this.f65590l = c5046a;
            this.f65591x = c20258k2;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                interfaceC25604n2.mo31810P(1558508311);
                final C20262l2 c20262l2 = this.f65580a;
                boolean zMo31797C = interfaceC25604n2.mo31797C(c20262l2);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new InterfaceC21238q() { // from class: la.c2
                        @Override // p803oi.InterfaceC21238q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            InterfaceC20514d0 layout = (InterfaceC20514d0) obj;
                            InterfaceC20506Z measurable = (InterfaceC20506Z) obj2;
                            C4287a c4287a = (C4287a) obj3;
                            C19981l.m26525g(layout, "$this$layout");
                            C19981l.m26525g(measurable, "measurable");
                            AbstractC20556y0 abstractC20556y0Mo27057z = measurable.mo27057z(c4287a.f14574a);
                            int i10 = abstractC20556y0Mo27057z.f66671b;
                            C20262l2 c20262l3 = c20262l2;
                            if (i10 > c20262l3.f65699a) {
                                c20262l3.f65699a = i10;
                            }
                            return layout.mo9770G0(abstractC20556y0Mo27057z.f66670a, C4288b.m6464f(c20262l3.f65699a, c4287a.f14574a), C10086y.f36820a, new C9874a(abstractC20556y0Mo27057z, 6));
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM27037a = C20486O.m27037a(aVar, (InterfaceC21238q) objMo31795A);
                C4276e.b bVar = InterfaceC4274c.a.f14529j;
                C5559T0 c5559t0M8144b = C5550O0.m8144b(0.0f, 0.0f, this.f65581b, 0.0f, 11);
                interfaceC25604n2.mo31810P(1558535252);
                final Relationship relationship = this.f65586g;
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(relationship);
                final int i10 = this.f65587h;
                boolean zMo31815e = zMo31797C2 | interfaceC25604n2.mo31815e(i10);
                final int i11 = this.f65588j;
                boolean zMo31815e2 = zMo31815e | interfaceC25604n2.mo31815e(i11);
                final List<MediaEntity> list = this.f65589k;
                boolean zMo31797C3 = zMo31815e2 | interfaceC25604n2.mo31797C(list);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C3 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new InterfaceC21233l() { // from class: la.d2
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            MediaEntity mediaEntity;
                            int iIntValue = ((Integer) obj).intValue();
                            Relationship relationship2 = relationship;
                            String id2 = null;
                            if (relationship2 != null && iIntValue == 0) {
                                MediaEntity[] entities = relationship2.getEntities();
                                if (entities != null && (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) != null) {
                                    id2 = mediaEntity.getId();
                                }
                                return C0001b.m5e("featured-", id2);
                            }
                            int i12 = (iIntValue - i10) * i11;
                            MediaEntity mediaEntity2 = (MediaEntity) C10083v.m14449e0(i12, list);
                            return "top-songs-" + i12 + "-" + (mediaEntity2 != null ? mediaEntity2.getId() : null);
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                C1852h c1852hM3073c = C1853i.m3073c(-263836380, true, new C20234e2(this.f65586g, this.f65590l, this.f65591x, list, this.f65587h, this.f65588j), interfaceC25604n2);
                C7513A.m9964a(this.f65582c, interfaceC4280iM27037a, c5559t0M8144b, this.f65583d, 0, this.f65584e, bVar, this.f65585f, false, (InterfaceC21233l) objMo31795A2, null, null, null, c1852hM3073c, interfaceC25604n2, 1572864, 15120);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: la.f2$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC7551n {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f65592a;

        public b(float f10) {
            this.f65592a = f10;
        }

        @Override // p477X.InterfaceC7551n
        /* JADX INFO: renamed from: a */
        public final int mo8333a(InterfaceC7310W interfaceC7310W, int i10) {
            return (int) interfaceC7310W.mo6312A1(this.f65592a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m26745a(final Concert concert, final InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC4280i interfaceC4280i2;
        String artworkBGColor;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1595022219);
        int i11 = (c25613qMo31819i.mo31797C(concert) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
        } else {
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            LocalDateTime startLocalDateTime = concert.getStartLocalDateTime();
            if (startLocalDateTime == null) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C19030b(i10, 1, concert, interfaceC4280i);
                    return;
                }
                return;
            }
            ZoneId zoneId = concert.getZoneId();
            if (zoneId == null) {
                C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a1 != null) {
                    c25550s0M31919a1.f87827d = new InterfaceC21237p(interfaceC4280i, i10) { // from class: la.Y1

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ InterfaceC4280i f65467b;

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(1);
                            C20238f2.m26745a(this.f65466a, this.f65467b, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            MediaEntity venue = concert.getVenue();
            MediaEntity artist = concert.getArtist();
            C7017y c7017y = (artist == null || (artworkBGColor = artist.getArtworkBGColor()) == null) ? null : new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor)));
            Date dateFrom = Date.from(startLocalDateTime.atZone(zoneId).toInstant());
            String strM21478f = C17167h0.m21478f(concert);
            String title = venue != null ? venue.getTitle() : null;
            C19981l.m26522d(dateFrom);
            String strM19356t = C15501J.m19356t(context, dateFrom, zoneId);
            interfaceC4280i2 = interfaceC4280i;
            m26746b(interfaceC4280i2, strM21478f, title, strM19356t, startLocalDateTime, artist != null ? artist.getImageUrl() : null, c7017y, C15582q0.m19468c(concert), c25613qMo31819i, (i11 >> 3) & 14);
        }
        C25550S0 c25550s0M31919a2 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a2 != null) {
            c25550s0M31919a2.f87827d = new C4420l(i10, 1, concert, interfaceC4280i2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m26746b(final InterfaceC4280i interfaceC4280i, final String str, final String str2, final String str3, final LocalDateTime localDateTime, final String str4, final C7017y c7017y, final int i10, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        String str5;
        InterfaceC4280i.a aVar;
        boolean z10;
        C25665X c25665x;
        long j10;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-54808104);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(localDateTime) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            str5 = str4;
            i12 |= c25613qMo31819i.mo31809O(str5) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            str5 = str4;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c7017y) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? 8388608 : 4194304;
        }
        int i13 = i12;
        if ((i13 & 4793491) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36267u.m24823d(c25613qMo31819i);
            C25665X c25665xM24823d2 = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36269w.m24823d(c25613qMo31819i);
            long jM7355f = C5055a.m7355f(c25613qMo31819i);
            long jM7356g = C5055a.m7356g(0L, c25613qMo31819i, 1);
            C5968V.a aVarM8368a = C5968V.m8368a(c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280i, 1.0f);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            C0953M.m1662c(C5589f1.m8208s(aVar3, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b), c25613qMo31819i);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(aVar3, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            C5866G1.m8330a(C5589f1.m8203n(aVar3, C20164I1.f65213a), str5, null, 1.0f, C8365h.f29043a, false, null, c7017y, null, null, i10, null, c25613qMo31819i, ((i13 >> 12) & 112) | 3078 | ((i13 << 3) & 29360128), (i13 >> 21) & 14, 2916);
            InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(aVar3, InterfaceC4274c.a.f14528i);
            float f10 = C20164I1.f65214b;
            InterfaceC4280i interfaceC4280iM8128b = C5522D0.m8128b(interfaceC4280iMo8226a, f10, f10);
            int i14 = i13 >> 9;
            c25613qMo31819i = c25613qMo31819i;
            C5961U.m8366a(interfaceC4280iM8128b, localDateTime, aVarM8368a, true, c25613qMo31819i, (i14 & 112) | 3072, 0);
            c25613qMo31819i.m31917Y(true);
            C0953M.m1662c(C5589f1.m8208s(aVar3, C20164I1.f65215c), c25613qMo31819i);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C5642x0 c5642x0 = new C5642x0(1.0f, true);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(c5642x0, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-695801797);
            if (str != null) {
                aVar = aVar3;
                z10 = false;
                C23995S5.m30325b(str, null, jM7355f, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, c25665xM24823d, c25613qMo31819i, (i13 >> 3) & 14, 24960, 110586);
                c25613qMo31819i = c25613qMo31819i;
            } else {
                aVar = aVar3;
                z10 = false;
            }
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.mo31810P(-695792501);
            if (str2 != null) {
                C25613q c25613q = c25613qMo31819i;
                c25665x = c25665xM24823d2;
                j10 = jM7356g;
                C23995S5.m30325b(str2, null, j10, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c25665x, c25613q, (i13 >> 6) & 14, 24960, 110586);
                c25613qMo31819i = c25613q;
            } else {
                c25665x = c25665xM24823d2;
                j10 = jM7356g;
            }
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.mo31810P(-695782709);
            if (str3 != null) {
                C25613q c25613q2 = c25613qMo31819i;
                C23995S5.m30325b(str3, null, j10, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c25665x, c25613q2, i14 & 14, 24960, 110586);
                c25613qMo31819i = c25613q2;
            }
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.m31917Y(true);
            C0953M.m1662c(C5589f1.m8208s(aVar, C20164I1.f65216d), c25613qMo31819i);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.b2
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    LocalDateTime localDateTime2 = localDateTime;
                    C7017y c7017y2 = c7017y;
                    int i15 = i10;
                    C20238f2.m26746b(interfaceC4280i, str, str2, str3, localDateTime2, str4, c7017y2, i15, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m26747c(final MediaEntity mediaEntity, final InterfaceC4280i interfaceC4280i, final C5046A c5046a, final InterfaceC21233l interfaceC21233l, final InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final InterfaceC4280i interfaceC4280i2;
        final InterfaceC21222a interfaceC21222a2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1588635261);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
        } else {
            interfaceC4280i2 = interfaceC4280i;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(null) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c5046a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            interfaceC21222a2 = interfaceC21222a;
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            interfaceC21222a2 = interfaceC21222a;
        }
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            String title = mediaEntity.getTitle();
            if (title == null) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.P1
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            MediaEntity mediaEntity2 = mediaEntity;
                            InterfaceC21233l interfaceC21233l2 = interfaceC21233l;
                            InterfaceC21222a interfaceC21222a3 = interfaceC21222a2;
                            C20238f2.m26747c(mediaEntity2, interfaceC4280i2, c5046a, interfaceC21233l2, interfaceC21222a3, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            String strM26672d = C20143B1.m26672d(context, mediaEntity, null, c5046a, C5054I.m7345a(c25613qMo31819i));
            String strM26673e = C20143B1.m26673e(context, mediaEntity, c5046a);
            String artworkBGColor = mediaEntity.getArtworkBGColor();
            C7017y c7017y = artworkBGColor != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor))) : null;
            C6072i5 c6072i5M26675g = C20143B1.m26675g(mediaEntity, c25613qMo31819i, i11 & 14);
            String imageUrl = mediaEntity.getImageUrl();
            float imageAspectRatio = mediaEntity.getImageAspectRatio();
            boolean zIsFavorite = mediaEntity.isFavorite();
            boolean zIsExplicit = mediaEntity.isExplicit();
            C7017y c7017y2 = c7017y;
            int iM19468c = C15582q0.m19468c(mediaEntity);
            c25613qMo31819i.mo31810P(1836085206);
            int i12 = i11;
            boolean zMo31809O = ((57344 & i11) == 16384) | c25613qMo31819i.mo31809O(c6072i5M26675g) | c25613qMo31819i.mo31797C(mediaEntity);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C13999x(interfaceC21233l, c6072i5M26675g, mediaEntity, 1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C7149o.m9635a(title, interfaceC4280i, imageUrl, imageAspectRatio, zIsFavorite, zIsExplicit, iM19468c, c7017y2, strM26672d, strM26673e, c6072i5M26675g, (InterfaceC21222a) objMo31795A, interfaceC21222a, c25613qMo31819i, i12 & 112, (i12 >> 9) & 896);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: la.X1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    MediaEntity mediaEntity2 = mediaEntity;
                    InterfaceC21233l interfaceC21233l2 = interfaceC21233l;
                    InterfaceC21222a interfaceC21222a3 = interfaceC21222a;
                    C20238f2.m26747c(mediaEntity2, interfaceC4280i, c5046a, interfaceC21233l2, interfaceC21222a3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m26748d(final Relationship relationship, final C5046A c5046a, final InterfaceC21237p interfaceC21237p, final InterfaceC21237p interfaceC21237p2, final InterfaceC21233l interfaceC21233l, final InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC21237p interfaceC21237p3;
        InterfaceC21237p interfaceC21237p4;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2019061128);
        int i11 = i10 | (c25613qMo31819i.mo31797C(relationship) ? 4 : 2) | (c25613qMo31819i.mo31809O(c5046a) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21237p) ? 256 : 128) | (c25613qMo31819i.mo31797C(interfaceC21237p2) ? 2048 : 1024) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21237p3 = interfaceC21237p;
            interfaceC21237p4 = interfaceC21237p2;
        } else {
            MediaEntity[] entities = relationship.getEntities();
            if (entities == null) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p(c5046a, interfaceC21237p, interfaceC21237p2, interfaceC21233l, interfaceC21222a, i10) { // from class: la.U1

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ C5046A f65398b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ InterfaceC21237p f65399c;

                        /* JADX INFO: renamed from: d */
                        public final /* synthetic */ InterfaceC21237p f65400d;

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ InterfaceC21233l f65401e;

                        /* JADX INFO: renamed from: f */
                        public final /* synthetic */ InterfaceC21222a f65402f;

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(1);
                            InterfaceC21233l interfaceC21233l2 = this.f65401e;
                            InterfaceC21222a interfaceC21222a2 = this.f65402f;
                            C20238f2.m26748d(this.f65397a, this.f65398b, this.f65399c, this.f65400d, interfaceC21233l2, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            MediaEntity mediaEntity = (MediaEntity) C10075n.m14359S(entities);
            if (mediaEntity == null) {
                C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a1 != null) {
                    c25550s0M31919a1.f87827d = new InterfaceC21237p(c5046a, interfaceC21237p, interfaceC21237p2, interfaceC21233l, interfaceC21222a, i10) { // from class: la.V1

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ C5046A f65415b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ InterfaceC21237p f65416c;

                        /* JADX INFO: renamed from: d */
                        public final /* synthetic */ InterfaceC21237p f65417d;

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ InterfaceC21233l f65418e;

                        /* JADX INFO: renamed from: f */
                        public final /* synthetic */ InterfaceC21222a f65419f;

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(1);
                            InterfaceC21233l interfaceC21233l2 = this.f65418e;
                            InterfaceC21222a interfaceC21222a2 = this.f65419f;
                            C20238f2.m26748d(this.f65414a, this.f65415b, this.f65416c, this.f65417d, interfaceC21233l2, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            interfaceC21237p3 = interfaceC21237p;
            interfaceC21237p4 = interfaceC21237p2;
            c25613qMo31819i.mo31810P(-1966587689);
            boolean zMo31809O = c25613qMo31819i.mo31809O(entities);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = C10075n.m14379m0(entities);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            List list = (List) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            InterfaceC18030a interfaceC18030a = (InterfaceC18030a) c25613qMo31819i.mo31835y(C21471o0.f69655l);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(-1966574858);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = C2505j.m3997c(c25613qMo31819i);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1966580201);
            boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC18030a) | ((i11 & 7168) == 2048) | c25613qMo31819i.mo31797C(list);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new C13604K0(interfaceC18030a, interfaceC21237p4, list, 1);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1966582101);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(list) | ((i11 & 896) == 256);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C3439i(interfaceC21237p3, 6, list);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4802d = C2980U.m4802d(aVar, interfaceC4709k, null, false, interfaceC21222a2, (InterfaceC21222a) objMo31795A4, C13449BR.topBody);
            if (mediaEntity instanceof Concert) {
                c25613qMo31819i.mo31810P(-834168774);
                m26745a((Concert) mediaEntity, interfaceC4280iM4802d, c25613qMo31819i, 0);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-834099334);
                m26747c(mediaEntity, interfaceC4280iM4802d, c5046a, interfaceC21233l, interfaceC21222a, c25613qMo31819i, ((i11 << 6) & 7168) | C13449BR.showDescription | (57344 & i11) | (i11 & 458752));
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a2 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a2 != null) {
            final InterfaceC21237p interfaceC21237p5 = interfaceC21237p3;
            final InterfaceC21237p interfaceC21237p6 = interfaceC21237p4;
            c25550s0M31919a2.f87827d = new InterfaceC21237p(c5046a, interfaceC21237p5, interfaceC21237p6, interfaceC21233l, interfaceC21222a, i10) { // from class: la.W1

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C5046A f65427b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21237p f65428c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21237p f65429d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21233l f65430e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21222a f65431f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21233l interfaceC21233l2 = this.f65430e;
                    InterfaceC21222a interfaceC21222a3 = this.f65431f;
                    C20238f2.m26748d(this.f65426a, this.f65427b, this.f65428c, this.f65429d, interfaceC21233l2, interfaceC21222a3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    /* JADX INFO: renamed from: e */
    public static final void m26749e(C20258k2 c20258k2, InterfaceC25604n interfaceC25604n, int i10) {
        Relationship relationship;
        Map<String, Relationship> relationships;
        String stringForDisplay;
        Attributes attributes;
        Display display;
        Attributes attributes2;
        boolean z10;
        InterfaceC4280i.a aVar;
        C25613q c25613q;
        Attributes attributes3;
        Title title;
        Attributes attributes4;
        Title title2;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        C20258k2 callbacks = c20258k2;
        C19981l.m26525g(callbacks, "callbacks");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1399593107);
        if ((((c25613qMo31819i.mo31797C(callbacks) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            MediaEntity mediaEntity = callbacks.f65675a;
            if (mediaEntity == null || (relationships2 = mediaEntity.getRelationships()) == null || (relationship2 = relationships2.get("contents")) == null) {
                relationship = null;
            } else {
                MediaEntity[] entities = relationship2.getEntities();
                if ((entities != null ? (MediaEntity) C10075n.m14359S(entities) : null) == null) {
                    relationship2 = null;
                }
                if (relationship2 == null) {
                    relationship = null;
                } else {
                    MediaEntity[] entities2 = relationship2.getEntities();
                    if (C2038d.m3384c(entities2 != null ? (MediaEntity) C10075n.m14359S(entities2) : null)) {
                        relationship = relationship2;
                    } else {
                        relationship = null;
                    }
                }
            }
            c25613qMo31819i.mo31810P(-1857510722);
            MediaEntity mediaEntity2 = callbacks.f65676b;
            boolean zMo31809O = c25613qMo31819i.mo31809O(mediaEntity2);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = C20162I.m26692k((mediaEntity2 == null || (relationships = mediaEntity2.getRelationships()) == null) ? null : relationships.get("contents"));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            List list = (List) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            C25519E1 c25519e1 = C5068n.f17224c;
            float f10 = ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b;
            if (mediaEntity == null || (attributes4 = mediaEntity.getAttributes()) == null || (title2 = attributes4.getTitle()) == null || (stringForDisplay = title2.getStringForDisplay()) == null) {
                stringForDisplay = "";
            }
            String str = stringForDisplay;
            c25613qMo31819i.mo31810P(-1857493490);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(mediaEntity);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                String kind = (mediaEntity == null || (attributes2 = mediaEntity.getAttributes()) == null) ? null : attributes2.getKind();
                Map<String, List<String>> variants = (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null || (display = attributes.getDisplay()) == null) ? null : display.getVariants();
                if (variants == null) {
                    variants = C10086y.f36820a;
                }
                objMo31795A2 = new C5046A(kind, variants);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            C5046A c5046a = (C5046A) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            C7428e c7428e = C7428e.f25154a;
            EnumC7427d enumC7427d = EnumC7427d.Swiping;
            c7428e.getClass();
            EnumC7426c enumC7426c = f65579a;
            float fM9874b = C7428e.m9874b(enumC7426c, enumC7427d, false, c25613qMo31819i, 3126, 4);
            C25613q c25613q2 = c25613qMo31819i;
            c25613q2.mo31810P(-1857478208);
            boolean zIsEmpty = list.isEmpty();
            C4276e.a aVar2 = InterfaceC4274c.a.f14532m;
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            if (zIsEmpty) {
                if (relationship != null) {
                    InterfaceC4280i interfaceC4280iM8208s = C5589f1.m8208s(aVar3, fM9874b);
                    C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar2, c25613q2, 0);
                    int iHashCode = Long.hashCode(c25613q2.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T = c25613q2.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8208s, c25613q2);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
                    c25613q2.mo31801G();
                    if (c25613q2.f88052S) {
                        c25613q2.mo31802H(aVar4);
                    } else {
                        c25613q2.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613q2);
                    C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613q2);
                    C25528H1.m31690a(c25613q2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613q2, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613q2);
                    C6000Z3.m8386a(C5550O0.m8152j(aVar3, f10, 0.0f, 0.0f, 0.0f, 14), str, null, false, null, c25613q2, 221184, 12);
                    m26748d(relationship, c5046a, callbacks.f65677c, callbacks.f65678d, callbacks.f65679e, callbacks.f65680f, c25613q2, 0);
                    c25613q2 = c25613q2;
                    c25613q2.m31917Y(true);
                }
                c25613q2.m31917Y(false);
                C25550S0 c25550s0M31919a0 = c25613q2.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C11199i(i10, 1, callbacks);
                    return;
                }
                return;
            }
            c25613q2.m31917Y(false);
            float f11 = ((C9927l) c25613q2.mo31835y(c25519e1)).f36373e;
            int i11 = ((C9927l) c25613q2.mo31835y(c25519e1)).f36365D.f36423a;
            final int i12 = relationship != null ? 1 : 0;
            float size = list.size() / i11;
            Relationship relationship3 = relationship;
            final int iCeil = (int) Math.ceil(size);
            c25613q2.mo31810P(-1857438615);
            boolean zMo31815e = c25613q2.mo31815e(i12) | c25613q2.mo31815e(iCeil);
            Object objMo31795A3 = c25613q2.mo31795A();
            if (zMo31815e || objMo31795A3 == c26305a) {
                objMo31795A3 = new InterfaceC21222a() { // from class: la.Q1
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return Integer.valueOf(i12 + iCeil);
                    }
                };
                c25613q2.mo31830t(objMo31795A3);
            }
            c25613q2.m31917Y(false);
            final C7541d c7541dM9994b = C7535X.m9994b((InterfaceC21222a) objMo31795A3, 0, c25613q2, 6);
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613q2.mo31835y(C21471o0.f69651h);
            final int iMo6324x0 = interfaceC4289c.mo6324x0(f10);
            final float fMo6324x0 = interfaceC4289c.mo6324x0(f11) + ((int) interfaceC4289c.mo6312A1(fM9874b));
            c25613q2.mo31810P(-1857420207);
            boolean zMo31809O3 = c25613q2.mo31809O(c7541dM9994b) | c25613q2.mo31814d(fMo6324x0);
            float f12 = f10;
            Object objMo31795A4 = c25613q2.mo31795A();
            if (zMo31809O3 || objMo31795A4 == c26305a) {
                objMo31795A4 = new InterfaceC21233l() { // from class: la.R1
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        int iIntValue = ((Integer) obj).intValue();
                        C7541d c7541d = c7541dM9994b;
                        if (iIntValue < 0 || iIntValue > c7541d.mo9986o()) {
                            c7541d.getClass();
                            C4907d.m7139a("page " + iIntValue + " is not within the range 0 to " + c7541d.mo9986o());
                        }
                        return Float.valueOf(((iIntValue - c7541d.m9983l()) - c7541d.m9984m()) * fMo6324x0);
                    }
                };
                c25613q2.mo31830t(objMo31795A4);
            }
            final InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A4;
            c25613q2.m31917Y(false);
            c25613q2.mo31810P(-1857417061);
            boolean zMo31814d = c25613q2.mo31814d(fM9874b);
            Object objMo31795A5 = c25613q2.mo31795A();
            if (zMo31814d || objMo31795A5 == c26305a) {
                objMo31795A5 = new b(fM9874b);
                c25613q2.mo31830t(objMo31795A5);
            }
            b bVar = (b) objMo31795A5;
            c25613q2.m31917Y(false);
            int iM9875c = C7428e.m9875c(enumC7426c, c25613q2, 54);
            if (iM9875c < 0) {
                C4907d.m7139a("pages should be greater than or equal to 0. You have used " + iM9875c + '.');
            }
            InterfaceC4259v1 interfaceC4259v1M1803c = C1097b.m1803c(c7541dM9994b, new C7527O(iM9875c), c25613q2, 0, 28);
            c25613q2.mo31810P(-1857385177);
            boolean zMo31814d2 = c25613q2.mo31814d(fM9874b) | c25613q2.mo31815e(i11) | c25613q2.mo31815e(i12);
            Object objMo31795A6 = c25613q2.mo31795A();
            if (zMo31814d2 || objMo31795A6 == c26305a) {
                objMo31795A6 = new C20262l2();
                c25613q2.mo31830t(objMo31795A6);
            }
            C20262l2 c20262l2 = (C20262l2) objMo31795A6;
            Object objM3855d = C2448C.m3855d(-1857377308, c25613q2, false);
            if (objM3855d == c26305a) {
                objM3855d = new C5046A((String) null, 3);
                c25613q2.mo31830t(objM3855d);
            }
            C5046A c5046a2 = (C5046A) objM3855d;
            c25613q2.m31917Y(false);
            C5647z c5647zM8244a2 = C5641x.m8244a(C5584e.f18974c, aVar2, c25613q2, 0);
            int iHashCode2 = Long.hashCode(c25613q2.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613q2.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(aVar3, c25613q2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar5 = InterfaceC21000g.a.f68441b;
            c25613q2.mo31801G();
            if (c25613q2.f88052S) {
                c25613q2.mo31802H(aVar5);
            } else {
                c25613q2.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613q2);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613q2);
            Integer numValueOf = Integer.valueOf(iHashCode2);
            InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613q2, numValueOf, bVar2);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613q2, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613q2);
            InterfaceC4280i interfaceC4280iM5180g = C3300f.m5180g(C5589f1.m8194e(aVar3, 1.0f));
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode3 = Long.hashCode(c25613q2.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q2.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM5180g, c25613q2);
            c25613q2.mo31801G();
            if (c25613q2.f88052S) {
                c25613q2.mo31802H(aVar5);
            } else {
                c25613q2.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613q2);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613q2);
            C2533x.m4044f(iHashCode3, c25613q2, bVar2, c25613q2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613q2);
            c25613q2.mo31810P(1558451864);
            if (relationship3 != null) {
                InterfaceC4280i interfaceC4280iM8209t = C5589f1.m8209t(aVar3, 0.0f, fM9874b - f12, 1);
                c25613q2.mo31810P(1558463454);
                boolean zMo31815e2 = c25613q2.mo31815e(iMo6324x0) | c25613q2.mo31809O(interfaceC21233l);
                Object objMo31795A7 = c25613q2.mo31795A();
                if (zMo31815e2 || objMo31795A7 == c26305a) {
                    objMo31795A7 = new InterfaceC21233l() { // from class: la.S1
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC4289c offset = (InterfaceC4289c) obj;
                            C19981l.m26525g(offset, "$this$offset");
                            return new C4296j((((long) 0) & 4294967295L) | (((long) (C22829a.m29134b(((Number) interfaceC21233l.invoke(0)).floatValue()) + iMo6324x0)) << 32));
                        }
                    };
                    c25613q2.mo31830t(objMo31795A7);
                }
                z10 = false;
                c25613q2.m31917Y(false);
                aVar = aVar3;
                C6000Z3.m8386a(C5522D0.m8127a(interfaceC4280iM8209t, (InterfaceC21233l) objMo31795A7), str, null, false, null, c25613q2, 221184, 12);
            } else {
                z10 = false;
                aVar = aVar3;
            }
            c25613q2.m31917Y(z10);
            String stringForDisplay2 = (r16 == 0 || (attributes3 = mediaEntity2.getAttributes()) == null || (title = attributes3.getTitle()) == null) ? null : title.getStringForDisplay();
            c25613q2.mo31810P(1558474603);
            if (stringForDisplay2 != null) {
                boolean z11 = list.size() >= 6;
                InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, 0.0f, 0.0f, f12, 0.0f, 11);
                f12 = f12;
                c25613q2.mo31810P(1558488539);
                boolean zMo31809O4 = c25613q2.mo31809O(interfaceC21233l) | c25613q2.mo31815e(i12) | c25613q2.mo31815e(iMo6324x0);
                Object objMo31795A8 = c25613q2.mo31795A();
                if (zMo31809O4 || objMo31795A8 == c26305a) {
                    objMo31795A8 = new InterfaceC21233l() { // from class: la.T1
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC4289c offset = (InterfaceC4289c) obj;
                            C19981l.m26525g(offset, "$this$offset");
                            float fFloatValue = ((Number) interfaceC21233l.invoke(Integer.valueOf(i12))).floatValue();
                            if (fFloatValue < 0.0f) {
                                fFloatValue = 0.0f;
                            }
                            return new C4296j((((long) (C22829a.m29134b(fFloatValue) + iMo6324x0)) << 32) | (((long) 0) & 4294967295L));
                        }
                    };
                    c25613q2.mo31830t(objMo31795A8);
                }
                c25613q2.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8127a = C5522D0.m8127a(interfaceC4280iM8152j, (InterfaceC21233l) objMo31795A8);
                callbacks = c20258k2;
                C20165J c20165j = callbacks.f65683i;
                C6000Z3.m8386a(interfaceC4280iM8127a, stringForDisplay2, null, z11 && c20165j != null, z11 ? c20165j : null, c25613q2, 0, 12);
            } else {
                callbacks = c20258k2;
            }
            c25613q = c25613q2;
            c25613q.m31917Y(false);
            c25613q.m31917Y(true);
            C25520F.m31681a(C5068n.f17236o.mo31680b(c5046a2), C1853i.m3073c(-1791611613, true, new a(c20262l2, f12, c7541dM9994b, bVar, f11, interfaceC4259v1M1803c, relationship3, i12, i11, list, c5046a, callbacks), c25613q), c25613q, 56);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a1 = c25613q.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new C12942O(i10, 1, callbacks);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m26750f(final List list, final int i10, final int i11, final String str, final C8106c c8106c, final C20168K c20168k, InterfaceC25604n interfaceC25604n, final int i12) {
        boolean z10;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1099918492);
        int i13 = i12 | (c25613qMo31819i.mo31797C(list) ? 4 : 2) | (c25613qMo31819i.mo31815e(i10) ? 32 : 16) | (c25613qMo31819i.mo31815e(i11) ? 256 : 128) | (c25613qMo31819i.mo31809O(str) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        boolean zMo31797C = c25613qMo31819i.mo31797C(c8106c);
        int i14 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        int i15 = i13 | (zMo31797C ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(c20168k) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i15) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            int i16 = (i10 + i11) - 1;
            int iM14389s = C10076o.m14389s(list);
            int i17 = i16 > iM14389s ? iM14389s : i16;
            if (i10 > i17) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C5957T2(list, i10, i11, str, c8106c, c20168k, i12);
                    return;
                }
                return;
            }
            int i18 = i10;
            final C8106c c8106c2 = c8106c;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            boolean z11 = false;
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
            c25613qMo31819i.mo31810P(-58844672);
            if (i18 <= i17) {
                InterfaceC4280i.a aVar3 = aVar;
                int i19 = i18;
                while (true) {
                    InterfaceC8260g interfaceC8260g = (InterfaceC8260g) c25613qMo31819i.mo31835y(C5068n.f17229h);
                    EnumC7427d enumC7427d = EnumC7427d.Swiping;
                    boolean z12 = i19 > i18 ? true : z11;
                    c25613qMo31819i.mo31810P(-58833384);
                    boolean z13 = (57344 & i15) == i14 ? true : z11;
                    Object objMo31795A = c25613qMo31819i.mo31795A();
                    if (z13 || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new InterfaceC21238q() { // from class: la.Z1
                            @Override // p803oi.InterfaceC21238q
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Integer num = (Integer) obj;
                                num.getClass();
                                List list2 = (List) obj2;
                                C19981l.m26525g(list2, "list");
                                C19981l.m26525g((ClickEvent.ClickTargetType) obj3, "<unused var>");
                                c8106c2.invoke(num, list2);
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(z11);
                    int i20 = i15 << 6;
                    InterfaceC4280i.a aVar4 = aVar3;
                    z10 = z11;
                    interfaceC8260g.mo6746a(aVar4, i19, list, enumC7427d, z12, str, (InterfaceC21238q) objMo31795A, c20168k, false, c25613qMo31819i, (i20 & 896) | 100666374 | (i20 & 458752) | (i20 & 29360128));
                    if (i19 == i17) {
                        break;
                    }
                    i19++;
                    i18 = i10;
                    aVar3 = aVar4;
                    z11 = z10;
                    i14 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    c8106c2 = c8106c;
                }
            } else {
                z10 = false;
            }
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p(list, i10, i11, str, c8106c, c20168k, i12) { // from class: la.a2

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ List f65486a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f65487b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ int f65488c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f65489d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C8106c f65490e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C20168K f65491f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    List list2 = this.f65486a;
                    C8106c c8106c3 = this.f65490e;
                    C20168K c20168k2 = this.f65491f;
                    C20238f2.m26750f(list2, this.f65487b, this.f65488c, this.f65489d, c8106c3, c20168k2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
