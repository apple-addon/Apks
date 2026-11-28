package p710j8;

import ai.C8541r;
import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15501J;
import com.apple.android.music.utils.C15582q0;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.chrono.ChronoZonedDateTime;
import java.util.Date;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p149Gj.C1708A;
import p151H0.C1853i;
import p155H4.C1894b;
import p212K.C2980U;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p335Q.InterfaceC4709k;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p377S.C5550O0;
import p389Sb.C5961U;
import p389Sb.C5968V;
import p438V0.C7017y;
import p449Vb.C7130e0;
import p449Vb.C7168x0;
import p466W8.EnumC7427d;
import p529Zb.InterfaceC8260g;
import p539a0.C8364g;
import p539a0.C8365h;
import p592d1.InterfaceC18030a;
import p656g8.C18688a;
import p709j7.EnumC19326a;
import p731k8.C19735O0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p888u1.C23396a;
import p930wa.C24568H0;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: j8.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19345h implements InterfaceC8260g {

    /* JADX INFO: renamed from: j8.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ LocalDateTime f61879a;

        public a(LocalDateTime localDateTime) {
            this.f61879a = localDateTime;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC4280i modifier = interfaceC4280i;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(modifier, "modifier");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31809O(modifier) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C24568H0.m30652a(modifier, interfaceC25604n2, iIntValue & 14);
                C5961U.m8367b(C5550O0.m8148f(modifier, C19338a.f61851b), new C5968V.a(46, new C18688a(C4303q.m6512k(10), R.font.semibold, 20, C4303q.m6512k(14)), new C18688a(C4303q.m6512k(28), R.font.medium, 20, C4303q.m6512k(26)), 8, 4, 2), this.f61879a, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: j8.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ LocalDateTime f61880a;

        public b(LocalDateTime localDateTime) {
            this.f61880a = localDateTime;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC4280i modifier = interfaceC4280i;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(modifier, "modifier");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31809O(modifier) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C5961U.m8367b(C5550O0.m8148f(modifier, C19338a.f61850a), new C5968V.a(32, new C18688a(C4303q.m6512k(7), R.font.semibold, 20, C4303q.m6512k(7)), new C18688a(C4303q.m6512k(18), R.font.medium, 20, C4303q.m6512k(20)), 5, 3, 2), this.f61880a, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: j8.h$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubLockupFactory$Lockup$4$1", m24904f = "ConcertHubLockupFactory.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Concert f61881a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f61882b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f61883c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3932d f61884d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Concert concert, int i10, String str, C3932d c3932d, Continuation continuation) {
            super(2, continuation);
            this.f61881a = concert;
            this.f61882b = i10;
            this.f61883c = str;
            this.f61884d = c3932d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f61881a, this.f61882b, this.f61883c, this.f61884d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Concert concert = this.f61881a;
            C5054I.m7347c(concert.getId(), this.f61882b, "ShelfItem", concert.getContentType(), concert.getKind(), concert.getTitle(), this.f61883c, null, false, null, this.f61884d, null, null, 7040);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:125:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:131:0x02db  */
    /* JADX WARN: Code duplicated, block: B:134:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:142:0x0303  */
    /* JADX WARN: Code duplicated, block: B:143:0x0308  */
    /* JADX WARN: Code duplicated, block: B:147:0x031d  */
    /* JADX WARN: Code duplicated, block: B:150:0x033c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x0341  */
    /* JADX WARN: Code duplicated, block: B:156:0x0387  */
    /* JADX WARN: Code duplicated, block: B:157:0x038c  */
    /* JADX WARN: Code duplicated, block: B:160:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:164:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:166:0x0408  */
    /* JADX WARN: Code duplicated, block: B:168:0x040e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0422  */
    /* JADX WARN: Code duplicated, block: B:177:0x042b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0431 A[PHI: r6
      0x0431: PHI (r6v11 java.lang.String) = (r6v9 java.lang.String), (r6v12 java.lang.String) binds: [B:179:0x042f, B:175:0x0428] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:181:0x0433  */
    /* JADX WARN: Code duplicated, block: B:184:0x0441 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:185:0x0443  */
    /* JADX WARN: Code duplicated, block: B:52:0x0135  */
    /* JADX WARN: Code duplicated, block: B:54:0x013b A[PHI: r18
      0x013b: PHI (r18v11 boolean) = (r18v0 boolean), (r18v13 boolean) binds: [B:53:0x0139, B:51:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x013d  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x014f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0173  */
    /* JADX WARN: Code duplicated, block: B:64:0x0179  */
    /* JADX WARN: Code duplicated, block: B:70:0x0187  */
    /* JADX WARN: Code duplicated, block: B:72:0x018d  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:92:0x020b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0213  */
    @Override // p529Zb.InterfaceC8260g
    /* JADX INFO: renamed from: a */
    public final void mo6746a(InterfaceC4280i modifier, int i10, final List<? extends MediaEntity> entities, final EnumC7427d gridType, boolean z10, String str, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC25604n interfaceC25604n, int i11) {
        boolean z12;
        boolean z13;
        boolean z14;
        int i12;
        boolean z15;
        boolean z16;
        boolean zMo31797C;
        Object objMo31795A;
        boolean zMo31809O;
        Object obj;
        final Integer num;
        final String str2;
        final String str3;
        Integer num2;
        String str4;
        InterfaceC4280i interfaceC4280iM4802d;
        C7017y c7017y;
        Artwork hero;
        String url;
        Pair pair;
        String imageUrl;
        String str5;
        long jM29690a;
        InterfaceC25604n interfaceC25604n2;
        boolean z17;
        Attributes attributes;
        String title;
        C3932d f27290a;
        String str6;
        boolean z18;
        boolean zMo31797C2;
        Object objMo31795A2;
        String str7;
        String artworkBGColor;
        final int i13 = i10;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(gridType, "gridType");
        C19981l.m26525g(onClicked, "onClicked");
        C19981l.m26525g(onLongClicked, "onLongClicked");
        interfaceC25604n.mo31810P(-754834954);
        MediaEntity mediaEntity = entities.get(i13);
        if (!(mediaEntity instanceof Concert)) {
            mediaEntity.getId();
            mediaEntity.getTitle();
            interfaceC25604n.mo31804J();
            return;
        }
        final InterfaceC18030a interfaceC18030a = (InterfaceC18030a) interfaceC25604n.mo31835y(C21471o0.f69655l);
        String type = mediaEntity.getType();
        Context context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
        Concert concert = (Concert) mediaEntity;
        LocalDateTime startLocalDateTime = concert.getStartLocalDateTime();
        if (startLocalDateTime == null) {
            interfaceC25604n.mo31804J();
            return;
        }
        ChronoZonedDateTime<LocalDate> chronoZonedDateTimeAtZone = startLocalDateTime.atZone(concert.getZoneId());
        Date dateFrom = Date.from(chronoZonedDateTimeAtZone != null ? chronoZonedDateTimeAtZone.toInstant() : null);
        MediaEntity venue = concert.getVenue();
        MediaEntity artist = concert.getArtist();
        C7017y c7017y2 = (artist == null || (artworkBGColor = artist.getArtworkBGColor()) == null) ? null : new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor)));
        String strM21478f = C17167h0.m21478f(concert);
        List listM2870a0 = str != null ? C1708A.m2870a0(str, new String[]{"_separator_"}, 6) : null;
        String str8 = listM2870a0 != null ? (String) C10083v.m14448d0(listM2870a0) : null;
        Integer numValueOf = (listM2870a0 == null || (str7 = (String) C10083v.m14449e0(1, listM2870a0)) == null) ? null : Integer.valueOf(Integer.parseInt(str7));
        interfaceC25604n.mo31810P(1818347358);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A3 == c26305a) {
            objMo31795A3 = C1894b.m3197b(interfaceC25604n);
        }
        InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A3;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1818341236);
        boolean zMo31797C3 = interfaceC25604n.mo31797C(interfaceC18030a);
        int i14 = (i11 & 29360128) ^ 12582912;
        if (i14 <= 8388608 || !interfaceC25604n.mo31809O(onLongClicked)) {
            z12 = zMo31797C3;
            if ((i11 & 12582912) != 8388608) {
                z13 = false;
            }
            z14 = z12 | z13;
            i12 = (i11 & 112) ^ 48;
            if (i12 > 32 || !interfaceC25604n.mo31815e(i13)) {
                z15 = z14;
                if ((i11 & 48) != 32) {
                    z16 = false;
                }
                zMo31797C = z15 | z16 | interfaceC25604n.mo31797C(entities);
                objMo31795A = interfaceC25604n.mo31795A();
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new InterfaceC21222a() { // from class: j8.e
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            interfaceC18030a.mo24018a(0);
                            onLongClicked.invoke(Integer.valueOf(i13), entities);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                interfaceC25604n.mo31804J();
                interfaceC25604n.mo31810P(1818329608);
                zMo31809O = ((i12 <= 32 && interfaceC25604n.mo31815e(i13)) || (i11 & 48) == 32) | interfaceC25604n.mo31809O(type) | ((((3670016 & i11) ^ 1572864) <= 1048576 && interfaceC25604n.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | interfaceC25604n.mo31797C(entities) | interfaceC25604n.mo31809O(str8) | interfaceC25604n.mo31809O(numValueOf) | ((((i11 & 7168) ^ 3072) <= 2048 && interfaceC25604n.mo31809O(gridType)) || (i11 & 3072) == 2048);
                Object objMo31795A4 = interfaceC25604n.mo31795A();
                if (!zMo31809O || objMo31795A4 == c26305a) {
                    String str9 = str8;
                    num = numValueOf;
                    str2 = str9;
                    str3 = type;
                    obj = new InterfaceC21222a() { // from class: j8.f
                        /* JADX WARN: Code duplicated, block: B:16:0x0030  */
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            Integer num3;
                            ClickEvent.ClickTargetType clickTargetType;
                            if (str3 != null) {
                                Integer numValueOf2 = Integer.valueOf(i13);
                                String str10 = str2;
                                if ((!C19981l.m26521c(str10, "favorite-artists-concerts") && !C19981l.m26521c(str10, "popular-concerts")) || (num3 = num) == null || num3.intValue() != 0) {
                                    clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                                } else if (gridType == EnumC7427d.Swiping) {
                                    clickTargetType = ClickEvent.ClickTargetType.posterItem;
                                } else {
                                    clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                                }
                                onClicked.invoke(numValueOf2, entities, clickTargetType);
                            }
                            return Unit.f64582a;
                        }
                    };
                    i13 = i13;
                    interfaceC25604n.mo31830t(obj);
                } else {
                    String str10 = str8;
                    num = numValueOf;
                    str2 = str10;
                    obj = objMo31795A4;
                    str3 = type;
                }
                interfaceC25604n.mo31804J();
                num2 = num;
                str4 = str3;
                interfaceC4280iM4802d = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) obj, C13449BR.topBody);
                if (!C19981l.m26521c(str2, "favorite-artists-concerts") || C19981l.m26521c(str2, "popular-concerts")) {
                    c7017y = c7017y2;
                    interfaceC25604n.mo31810P(534541103);
                    if (num2 == null && num2.intValue() == 0 && gridType == EnumC7427d.Swiping) {
                        interfaceC25604n.mo31810P(534649820);
                        if (artist != null || (attributes = artist.getAttributes()) == null) {
                            hero = null;
                        } else {
                            hero = attributes.getHero();
                        }
                        if (hero != null) {
                            url = hero.getUrl();
                        } else {
                            url = null;
                        }
                        if (url != null) {
                            pair = new Pair(hero.getUrl(), EnumC19326a.FLIP_BLUR_HERO);
                        } else {
                            if (artist != null) {
                                imageUrl = artist.getImageUrl();
                            } else {
                                imageUrl = null;
                            }
                            pair = new Pair(imageUrl, EnumC19326a.FLIP_BLUR_NON_HERO);
                        }
                        str5 = (String) pair.component1();
                        EnumC19326a enumC19326a = (EnumC19326a) pair.component2();
                        String title2 = venue != null ? venue.getTitle() : null;
                        C19981l.m26522d(dateFrom);
                        String strM25660a = C19346i.m25660a(context, dateFrom, concert.getZoneId(), startLocalDateTime, C15501J.a.DAY_MONTH_DAY, true);
                        interfaceC25604n.mo31810P(1818384828);
                        if (str5 != null || c7017y == null) {
                            jM29690a = C23396a.m29690a(interfaceC25604n, R.color.artwork_background_color);
                        } else {
                            jM29690a = c7017y.f23614a;
                        }
                        interfaceC25604n.mo31804J();
                        C7130e0.m9631a(interfaceC4280iM4802d, strM21478f, title2, strM25660a, null, str5, new C7017y(jM29690a), true, R.drawable.placeholder_artist_no_bg, false, true, enumC19326a, C1853i.m3073c(1435436384, true, new a(startLocalDateTime), interfaceC25604n), interfaceC25604n, 113246208, C13449BR.showMoreOptionsButton, 528);
                        interfaceC25604n2 = interfaceC25604n;
                        interfaceC25604n2.mo31804J();
                        z17 = true;
                    } else {
                        interfaceC25604n.mo31810P(536422431);
                        if (venue != null) {
                            title = venue.getTitle();
                        } else {
                            title = null;
                        }
                        C19981l.m26522d(dateFrom);
                        z17 = true;
                        C7168x0.m9642a(interfaceC4280iM4802d, null, null, strM21478f, title, C19346i.m25660a(context, dateFrom, concert.getZoneId(), startLocalDateTime, C15501J.a.SHORT_DAY_MONTH_DAY, true), artist != null ? artist.getImageUrl() : null, null, c7017y, mediaEntity.getImageAspectRatio(), null, false, false, C15582q0.m19468c(mediaEntity), C1853i.m3073c(-371977346, true, new b(startLocalDateTime), interfaceC25604n), null, 0, null, 0, interfaceC25604n, 0, 24576, 498822);
                        interfaceC25604n2 = interfaceC25604n;
                        interfaceC25604n2.mo31804J();
                    }
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n.mo31810P(537396947);
                    String title3 = venue != null ? venue.getTitle() : null;
                    C19981l.m26522d(dateFrom);
                    String strM25660a2 = C19346i.m25660a(context, dateFrom, concert.getZoneId(), startLocalDateTime, C15501J.a.DAY_MONTH_DAY, false);
                    String imageUrl2 = artist != null ? artist.getImageUrl() : null;
                    float imageAspectRatio = mediaEntity.getImageAspectRatio();
                    C8364g c8364g = C8365h.f29043a;
                    int iM19468c = C15582q0.m19468c(mediaEntity);
                    interfaceC25604n.mo31810P(1818472068);
                    boolean zMo31797C4 = ((i12 > 32 && interfaceC25604n.mo31815e(i13)) || (i11 & 48) == 32) | ((i14 > 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | interfaceC25604n.mo31797C(entities);
                    Object objMo31795A5 = interfaceC25604n.mo31795A();
                    if (zMo31797C4 || objMo31795A5 == c26305a) {
                        objMo31795A5 = new InterfaceC21222a() { // from class: j8.g
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i13), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A5);
                    }
                    interfaceC25604n.mo31804J();
                    C19735O0.m26286a(interfaceC4280iM4802d, strM21478f, title3, strM25660a2, startLocalDateTime, imageUrl2, c7017y2, imageAspectRatio, c8364g, z10, null, iM19468c, (InterfaceC21222a) objMo31795A5, interfaceC25604n, (i11 << 15) & 1879048192);
                    interfaceC25604n2 = interfaceC25604n;
                    interfaceC25604n2.mo31804J();
                    z17 = true;
                }
                if (str4 != null) {
                    f27290a = ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a();
                    String id2 = mediaEntity.getId();
                    Integer numValueOf2 = Integer.valueOf(i13);
                    interfaceC25604n2.mo31810P(1818481370);
                    boolean zMo31797C5 = interfaceC25604n2.mo31797C(mediaEntity) | (((i12 > 32 || !interfaceC25604n2.mo31815e(i13)) && (i11 & 48) != 32) ? false : z17);
                    if (((i11 & 458752) ^ 196608) > 131072) {
                        str6 = str;
                        if (interfaceC25604n2.mo31809O(str6)) {
                            z18 = z17;
                        }
                        zMo31797C2 = zMo31797C5 | z18 | interfaceC25604n2.mo31797C(f27290a);
                        objMo31795A2 = interfaceC25604n2.mo31795A();
                        if (zMo31797C2 || objMo31795A2 == c26305a) {
                            c cVar = new c((Concert) mediaEntity, i13, str6, f27290a, null);
                            interfaceC25604n2.mo31830t(cVar);
                            objMo31795A2 = cVar;
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31753f(id2, numValueOf2, (InterfaceC21237p) objMo31795A2, interfaceC25604n2);
                    } else {
                        str6 = str;
                    }
                    if ((i11 & 196608) == 131072) {
                        z18 = z17;
                    } else {
                        z18 = false;
                    }
                    zMo31797C2 = zMo31797C5 | z18 | interfaceC25604n2.mo31797C(f27290a);
                    objMo31795A2 = interfaceC25604n2.mo31795A();
                    if (zMo31797C2) {
                        c cVar2 = new c((Concert) mediaEntity, i13, str6, f27290a, null);
                        interfaceC25604n2.mo31830t(cVar2);
                        objMo31795A2 = cVar2;
                    } else {
                        c cVar3 = new c((Concert) mediaEntity, i13, str6, f27290a, null);
                        interfaceC25604n2.mo31830t(cVar3);
                        objMo31795A2 = cVar3;
                    }
                    interfaceC25604n2.mo31804J();
                    C25555V.m31753f(id2, numValueOf2, (InterfaceC21237p) objMo31795A2, interfaceC25604n2);
                }
                interfaceC25604n2.mo31804J();
            }
            z15 = z14;
            z16 = true;
            zMo31797C = z15 | z16 | interfaceC25604n.mo31797C(entities);
            objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31797C) {
                objMo31795A = new InterfaceC21222a() { // from class: j8.e
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC18030a.mo24018a(0);
                        onLongClicked.invoke(Integer.valueOf(i13), entities);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            } else {
                objMo31795A = new InterfaceC21222a() { // from class: j8.e
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC18030a.mo24018a(0);
                        onLongClicked.invoke(Integer.valueOf(i13), entities);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A;
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31810P(1818329608);
            zMo31809O = ((i12 <= 32 && interfaceC25604n.mo31815e(i13)) || (i11 & 48) == 32) | interfaceC25604n.mo31809O(type) | ((((3670016 & i11) ^ 1572864) <= 1048576 && interfaceC25604n.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | interfaceC25604n.mo31797C(entities) | interfaceC25604n.mo31809O(str8) | interfaceC25604n.mo31809O(numValueOf) | ((((i11 & 7168) ^ 3072) <= 2048 && interfaceC25604n.mo31809O(gridType)) || (i11 & 3072) == 2048);
            Object objMo31795A6 = interfaceC25604n.mo31795A();
            if (zMo31809O) {
                String str11 = str8;
                num = numValueOf;
                str2 = str11;
                str3 = type;
                obj = new InterfaceC21222a() { // from class: j8.f
                    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        Integer num3;
                        ClickEvent.ClickTargetType clickTargetType;
                        if (str3 != null) {
                            Integer numValueOf3 = Integer.valueOf(i13);
                            String str12 = str2;
                            if ((!C19981l.m26521c(str12, "favorite-artists-concerts") && !C19981l.m26521c(str12, "popular-concerts")) || (num3 = num) == null || num3.intValue() != 0) {
                                clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                            } else if (gridType == EnumC7427d.Swiping) {
                                clickTargetType = ClickEvent.ClickTargetType.posterItem;
                            } else {
                                clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                            }
                            onClicked.invoke(numValueOf3, entities, clickTargetType);
                        }
                        return Unit.f64582a;
                    }
                };
                i13 = i13;
                interfaceC25604n.mo31830t(obj);
            } else {
                String str12 = str8;
                num = numValueOf;
                str2 = str12;
                str3 = type;
                obj = new InterfaceC21222a() { // from class: j8.f
                    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        Integer num3;
                        ClickEvent.ClickTargetType clickTargetType;
                        if (str3 != null) {
                            Integer numValueOf3 = Integer.valueOf(i13);
                            String str13 = str2;
                            if ((!C19981l.m26521c(str13, "favorite-artists-concerts") && !C19981l.m26521c(str13, "popular-concerts")) || (num3 = num) == null || num3.intValue() != 0) {
                                clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                            } else if (gridType == EnumC7427d.Swiping) {
                                clickTargetType = ClickEvent.ClickTargetType.posterItem;
                            } else {
                                clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                            }
                            onClicked.invoke(numValueOf3, entities, clickTargetType);
                        }
                        return Unit.f64582a;
                    }
                };
                i13 = i13;
                interfaceC25604n.mo31830t(obj);
            }
            interfaceC25604n.mo31804J();
            num2 = num;
            str4 = str3;
            interfaceC4280iM4802d = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a2, (InterfaceC21222a) obj, C13449BR.topBody);
            if (C19981l.m26521c(str2, "favorite-artists-concerts")) {
                c7017y = c7017y2;
                interfaceC25604n.mo31810P(534541103);
                if (num2 == null) {
                    interfaceC25604n.mo31810P(536422431);
                    if (venue != null) {
                        title = venue.getTitle();
                    } else {
                        title = null;
                    }
                    C19981l.m26522d(dateFrom);
                    z17 = true;
                    C7168x0.m9642a(interfaceC4280iM4802d, null, null, strM21478f, title, C19346i.m25660a(context, dateFrom, concert.getZoneId(), startLocalDateTime, C15501J.a.SHORT_DAY_MONTH_DAY, true), artist != null ? artist.getImageUrl() : null, null, c7017y, mediaEntity.getImageAspectRatio(), null, false, false, C15582q0.m19468c(mediaEntity), C1853i.m3073c(-371977346, true, new b(startLocalDateTime), interfaceC25604n), null, 0, null, 0, interfaceC25604n, 0, 24576, 498822);
                    interfaceC25604n2 = interfaceC25604n;
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n.mo31810P(534649820);
                    if (artist != null) {
                        hero = null;
                    } else {
                        hero = null;
                    }
                    if (hero != null) {
                        url = hero.getUrl();
                    } else {
                        url = null;
                    }
                    if (url != null) {
                        pair = new Pair(hero.getUrl(), EnumC19326a.FLIP_BLUR_HERO);
                    } else {
                        if (artist != null) {
                            imageUrl = artist.getImageUrl();
                        } else {
                            imageUrl = null;
                        }
                        pair = new Pair(imageUrl, EnumC19326a.FLIP_BLUR_NON_HERO);
                    }
                    str5 = (String) pair.component1();
                    EnumC19326a enumC19326a2 = (EnumC19326a) pair.component2();
                    String title4 = venue != null ? venue.getTitle() : null;
                    C19981l.m26522d(dateFrom);
                    String strM25660a3 = C19346i.m25660a(context, dateFrom, concert.getZoneId(), startLocalDateTime, C15501J.a.DAY_MONTH_DAY, true);
                    interfaceC25604n.mo31810P(1818384828);
                    if (str5 != null) {
                        jM29690a = C23396a.m29690a(interfaceC25604n, R.color.artwork_background_color);
                    } else {
                        jM29690a = C23396a.m29690a(interfaceC25604n, R.color.artwork_background_color);
                    }
                    interfaceC25604n.mo31804J();
                    C7130e0.m9631a(interfaceC4280iM4802d, strM21478f, title4, strM25660a3, null, str5, new C7017y(jM29690a), true, R.drawable.placeholder_artist_no_bg, false, true, enumC19326a2, C1853i.m3073c(1435436384, true, new a(startLocalDateTime), interfaceC25604n), interfaceC25604n, 113246208, C13449BR.showMoreOptionsButton, 528);
                    interfaceC25604n2 = interfaceC25604n;
                    interfaceC25604n2.mo31804J();
                    z17 = true;
                }
                interfaceC25604n2.mo31804J();
            } else {
                c7017y = c7017y2;
                interfaceC25604n.mo31810P(534541103);
                if (num2 == null) {
                    interfaceC25604n.mo31810P(536422431);
                    if (venue != null) {
                        title = venue.getTitle();
                    } else {
                        title = null;
                    }
                    C19981l.m26522d(dateFrom);
                    z17 = true;
                    C7168x0.m9642a(interfaceC4280iM4802d, null, null, strM21478f, title, C19346i.m25660a(context, dateFrom, concert.getZoneId(), startLocalDateTime, C15501J.a.SHORT_DAY_MONTH_DAY, true), artist != null ? artist.getImageUrl() : null, null, c7017y, mediaEntity.getImageAspectRatio(), null, false, false, C15582q0.m19468c(mediaEntity), C1853i.m3073c(-371977346, true, new b(startLocalDateTime), interfaceC25604n), null, 0, null, 0, interfaceC25604n, 0, 24576, 498822);
                    interfaceC25604n2 = interfaceC25604n;
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n.mo31810P(534649820);
                    if (artist != null) {
                        hero = null;
                    } else {
                        hero = null;
                    }
                    if (hero != null) {
                        url = hero.getUrl();
                    } else {
                        url = null;
                    }
                    if (url != null) {
                        pair = new Pair(hero.getUrl(), EnumC19326a.FLIP_BLUR_HERO);
                    } else {
                        if (artist != null) {
                            imageUrl = artist.getImageUrl();
                        } else {
                            imageUrl = null;
                        }
                        pair = new Pair(imageUrl, EnumC19326a.FLIP_BLUR_NON_HERO);
                    }
                    str5 = (String) pair.component1();
                    EnumC19326a enumC19326a3 = (EnumC19326a) pair.component2();
                    String title5 = venue != null ? venue.getTitle() : null;
                    C19981l.m26522d(dateFrom);
                    String strM25660a4 = C19346i.m25660a(context, dateFrom, concert.getZoneId(), startLocalDateTime, C15501J.a.DAY_MONTH_DAY, true);
                    interfaceC25604n.mo31810P(1818384828);
                    if (str5 != null) {
                        jM29690a = C23396a.m29690a(interfaceC25604n, R.color.artwork_background_color);
                    } else {
                        jM29690a = C23396a.m29690a(interfaceC25604n, R.color.artwork_background_color);
                    }
                    interfaceC25604n.mo31804J();
                    C7130e0.m9631a(interfaceC4280iM4802d, strM21478f, title5, strM25660a4, null, str5, new C7017y(jM29690a), true, R.drawable.placeholder_artist_no_bg, false, true, enumC19326a3, C1853i.m3073c(1435436384, true, new a(startLocalDateTime), interfaceC25604n), interfaceC25604n, 113246208, C13449BR.showMoreOptionsButton, 528);
                    interfaceC25604n2 = interfaceC25604n;
                    interfaceC25604n2.mo31804J();
                    z17 = true;
                }
                interfaceC25604n2.mo31804J();
            }
            if (str4 != null) {
                f27290a = ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a();
                String id3 = mediaEntity.getId();
                Integer numValueOf3 = Integer.valueOf(i13);
                interfaceC25604n2.mo31810P(1818481370);
                boolean zMo31797C6 = interfaceC25604n2.mo31797C(mediaEntity) | (((i12 > 32 || !interfaceC25604n2.mo31815e(i13)) && (i11 & 48) != 32) ? false : z17);
                if (((i11 & 458752) ^ 196608) > 131072) {
                    str6 = str;
                    if (interfaceC25604n2.mo31809O(str6)) {
                        z18 = z17;
                    }
                    zMo31797C2 = zMo31797C6 | z18 | interfaceC25604n2.mo31797C(f27290a);
                    objMo31795A2 = interfaceC25604n2.mo31795A();
                    if (zMo31797C2) {
                        c cVar4 = new c((Concert) mediaEntity, i13, str6, f27290a, null);
                        interfaceC25604n2.mo31830t(cVar4);
                        objMo31795A2 = cVar4;
                    } else {
                        c cVar5 = new c((Concert) mediaEntity, i13, str6, f27290a, null);
                        interfaceC25604n2.mo31830t(cVar5);
                        objMo31795A2 = cVar5;
                    }
                    interfaceC25604n2.mo31804J();
                    C25555V.m31753f(id3, numValueOf3, (InterfaceC21237p) objMo31795A2, interfaceC25604n2);
                } else {
                    str6 = str;
                }
                if ((i11 & 196608) == 131072) {
                    z18 = z17;
                } else {
                    z18 = false;
                }
                zMo31797C2 = zMo31797C6 | z18 | interfaceC25604n2.mo31797C(f27290a);
                objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C2) {
                    c cVar6 = new c((Concert) mediaEntity, i13, str6, f27290a, null);
                    interfaceC25604n2.mo31830t(cVar6);
                    objMo31795A2 = cVar6;
                } else {
                    c cVar7 = new c((Concert) mediaEntity, i13, str6, f27290a, null);
                    interfaceC25604n2.mo31830t(cVar7);
                    objMo31795A2 = cVar7;
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31753f(id3, numValueOf3, (InterfaceC21237p) objMo31795A2, interfaceC25604n2);
            }
            interfaceC25604n2.mo31804J();
        }
        z12 = zMo31797C3;
        z13 = true;
        z14 = z12 | z13;
        i12 = (i11 & 112) ^ 48;
        if (i12 > 32) {
            z15 = z14;
            if ((i11 & 48) != 32) {
                z16 = true;
            } else {
                z16 = false;
            }
        } else {
            z15 = z14;
            if ((i11 & 48) != 32) {
                z16 = true;
            } else {
                z16 = false;
            }
        }
        zMo31797C = z15 | z16 | interfaceC25604n.mo31797C(entities);
        objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31797C) {
            objMo31795A = new InterfaceC21222a() { // from class: j8.e
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC18030a.mo24018a(0);
                    onLongClicked.invoke(Integer.valueOf(i13), entities);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        } else {
            objMo31795A = new InterfaceC21222a() { // from class: j8.e
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC18030a.mo24018a(0);
                    onLongClicked.invoke(Integer.valueOf(i13), entities);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1818329608);
        zMo31809O = ((i12 <= 32 && interfaceC25604n.mo31815e(i13)) || (i11 & 48) == 32) | interfaceC25604n.mo31809O(type) | ((((3670016 & i11) ^ 1572864) <= 1048576 && interfaceC25604n.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | interfaceC25604n.mo31797C(entities) | interfaceC25604n.mo31809O(str8) | interfaceC25604n.mo31809O(numValueOf) | ((((i11 & 7168) ^ 3072) <= 2048 && interfaceC25604n.mo31809O(gridType)) || (i11 & 3072) == 2048);
        Object objMo31795A7 = interfaceC25604n.mo31795A();
        if (zMo31809O) {
            String str13 = str8;
            num = numValueOf;
            str2 = str13;
            str3 = type;
            obj = new InterfaceC21222a() { // from class: j8.f
                /* JADX WARN: Code duplicated, block: B:16:0x0030  */
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    Integer num3;
                    ClickEvent.ClickTargetType clickTargetType;
                    if (str3 != null) {
                        Integer numValueOf4 = Integer.valueOf(i13);
                        String str14 = str2;
                        if ((!C19981l.m26521c(str14, "favorite-artists-concerts") && !C19981l.m26521c(str14, "popular-concerts")) || (num3 = num) == null || num3.intValue() != 0) {
                            clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                        } else if (gridType == EnumC7427d.Swiping) {
                            clickTargetType = ClickEvent.ClickTargetType.posterItem;
                        } else {
                            clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                        }
                        onClicked.invoke(numValueOf4, entities, clickTargetType);
                    }
                    return Unit.f64582a;
                }
            };
            i13 = i13;
            interfaceC25604n.mo31830t(obj);
        } else {
            String str14 = str8;
            num = numValueOf;
            str2 = str14;
            str3 = type;
            obj = new InterfaceC21222a() { // from class: j8.f
                /* JADX WARN: Code duplicated, block: B:16:0x0030  */
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    Integer num3;
                    ClickEvent.ClickTargetType clickTargetType;
                    if (str3 != null) {
                        Integer numValueOf4 = Integer.valueOf(i13);
                        String str15 = str2;
                        if ((!C19981l.m26521c(str15, "favorite-artists-concerts") && !C19981l.m26521c(str15, "popular-concerts")) || (num3 = num) == null || num3.intValue() != 0) {
                            clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                        } else if (gridType == EnumC7427d.Swiping) {
                            clickTargetType = ClickEvent.ClickTargetType.posterItem;
                        } else {
                            clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                        }
                        onClicked.invoke(numValueOf4, entities, clickTargetType);
                    }
                    return Unit.f64582a;
                }
            };
            i13 = i13;
            interfaceC25604n.mo31830t(obj);
        }
        interfaceC25604n.mo31804J();
        num2 = num;
        str4 = str3;
        interfaceC4280iM4802d = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a3, (InterfaceC21222a) obj, C13449BR.topBody);
        if (C19981l.m26521c(str2, "favorite-artists-concerts")) {
            c7017y = c7017y2;
            interfaceC25604n.mo31810P(534541103);
            if (num2 == null) {
                interfaceC25604n.mo31810P(536422431);
                if (venue != null) {
                    title = venue.getTitle();
                } else {
                    title = null;
                }
                C19981l.m26522d(dateFrom);
                z17 = true;
                C7168x0.m9642a(interfaceC4280iM4802d, null, null, strM21478f, title, C19346i.m25660a(context, dateFrom, concert.getZoneId(), startLocalDateTime, C15501J.a.SHORT_DAY_MONTH_DAY, true), artist != null ? artist.getImageUrl() : null, null, c7017y, mediaEntity.getImageAspectRatio(), null, false, false, C15582q0.m19468c(mediaEntity), C1853i.m3073c(-371977346, true, new b(startLocalDateTime), interfaceC25604n), null, 0, null, 0, interfaceC25604n, 0, 24576, 498822);
                interfaceC25604n2 = interfaceC25604n;
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n.mo31810P(534649820);
                if (artist != null) {
                    hero = null;
                } else {
                    hero = null;
                }
                if (hero != null) {
                    url = hero.getUrl();
                } else {
                    url = null;
                }
                if (url != null) {
                    pair = new Pair(hero.getUrl(), EnumC19326a.FLIP_BLUR_HERO);
                } else {
                    if (artist != null) {
                        imageUrl = artist.getImageUrl();
                    } else {
                        imageUrl = null;
                    }
                    pair = new Pair(imageUrl, EnumC19326a.FLIP_BLUR_NON_HERO);
                }
                str5 = (String) pair.component1();
                EnumC19326a enumC19326a4 = (EnumC19326a) pair.component2();
                String title6 = venue != null ? venue.getTitle() : null;
                C19981l.m26522d(dateFrom);
                String strM25660a5 = C19346i.m25660a(context, dateFrom, concert.getZoneId(), startLocalDateTime, C15501J.a.DAY_MONTH_DAY, true);
                interfaceC25604n.mo31810P(1818384828);
                if (str5 != null) {
                    jM29690a = C23396a.m29690a(interfaceC25604n, R.color.artwork_background_color);
                } else {
                    jM29690a = C23396a.m29690a(interfaceC25604n, R.color.artwork_background_color);
                }
                interfaceC25604n.mo31804J();
                C7130e0.m9631a(interfaceC4280iM4802d, strM21478f, title6, strM25660a5, null, str5, new C7017y(jM29690a), true, R.drawable.placeholder_artist_no_bg, false, true, enumC19326a4, C1853i.m3073c(1435436384, true, new a(startLocalDateTime), interfaceC25604n), interfaceC25604n, 113246208, C13449BR.showMoreOptionsButton, 528);
                interfaceC25604n2 = interfaceC25604n;
                interfaceC25604n2.mo31804J();
                z17 = true;
            }
            interfaceC25604n2.mo31804J();
        } else {
            c7017y = c7017y2;
            interfaceC25604n.mo31810P(534541103);
            if (num2 == null) {
                interfaceC25604n.mo31810P(536422431);
                if (venue != null) {
                    title = venue.getTitle();
                } else {
                    title = null;
                }
                C19981l.m26522d(dateFrom);
                z17 = true;
                C7168x0.m9642a(interfaceC4280iM4802d, null, null, strM21478f, title, C19346i.m25660a(context, dateFrom, concert.getZoneId(), startLocalDateTime, C15501J.a.SHORT_DAY_MONTH_DAY, true), artist != null ? artist.getImageUrl() : null, null, c7017y, mediaEntity.getImageAspectRatio(), null, false, false, C15582q0.m19468c(mediaEntity), C1853i.m3073c(-371977346, true, new b(startLocalDateTime), interfaceC25604n), null, 0, null, 0, interfaceC25604n, 0, 24576, 498822);
                interfaceC25604n2 = interfaceC25604n;
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n.mo31810P(534649820);
                if (artist != null) {
                    hero = null;
                } else {
                    hero = null;
                }
                if (hero != null) {
                    url = hero.getUrl();
                } else {
                    url = null;
                }
                if (url != null) {
                    pair = new Pair(hero.getUrl(), EnumC19326a.FLIP_BLUR_HERO);
                } else {
                    if (artist != null) {
                        imageUrl = artist.getImageUrl();
                    } else {
                        imageUrl = null;
                    }
                    pair = new Pair(imageUrl, EnumC19326a.FLIP_BLUR_NON_HERO);
                }
                str5 = (String) pair.component1();
                EnumC19326a enumC19326a5 = (EnumC19326a) pair.component2();
                String title7 = venue != null ? venue.getTitle() : null;
                C19981l.m26522d(dateFrom);
                String strM25660a6 = C19346i.m25660a(context, dateFrom, concert.getZoneId(), startLocalDateTime, C15501J.a.DAY_MONTH_DAY, true);
                interfaceC25604n.mo31810P(1818384828);
                if (str5 != null) {
                    jM29690a = C23396a.m29690a(interfaceC25604n, R.color.artwork_background_color);
                } else {
                    jM29690a = C23396a.m29690a(interfaceC25604n, R.color.artwork_background_color);
                }
                interfaceC25604n.mo31804J();
                C7130e0.m9631a(interfaceC4280iM4802d, strM21478f, title7, strM25660a6, null, str5, new C7017y(jM29690a), true, R.drawable.placeholder_artist_no_bg, false, true, enumC19326a5, C1853i.m3073c(1435436384, true, new a(startLocalDateTime), interfaceC25604n), interfaceC25604n, 113246208, C13449BR.showMoreOptionsButton, 528);
                interfaceC25604n2 = interfaceC25604n;
                interfaceC25604n2.mo31804J();
                z17 = true;
            }
            interfaceC25604n2.mo31804J();
        }
        if (str4 != null) {
            f27290a = ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a();
            String id4 = mediaEntity.getId();
            Integer numValueOf4 = Integer.valueOf(i13);
            interfaceC25604n2.mo31810P(1818481370);
            boolean zMo31797C7 = interfaceC25604n2.mo31797C(mediaEntity) | (((i12 > 32 || !interfaceC25604n2.mo31815e(i13)) && (i11 & 48) != 32) ? false : z17);
            if (((i11 & 458752) ^ 196608) > 131072) {
                str6 = str;
                if (interfaceC25604n2.mo31809O(str6)) {
                    z18 = z17;
                }
                zMo31797C2 = zMo31797C7 | z18 | interfaceC25604n2.mo31797C(f27290a);
                objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C2) {
                    c cVar8 = new c((Concert) mediaEntity, i13, str6, f27290a, null);
                    interfaceC25604n2.mo31830t(cVar8);
                    objMo31795A2 = cVar8;
                } else {
                    c cVar9 = new c((Concert) mediaEntity, i13, str6, f27290a, null);
                    interfaceC25604n2.mo31830t(cVar9);
                    objMo31795A2 = cVar9;
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31753f(id4, numValueOf4, (InterfaceC21237p) objMo31795A2, interfaceC25604n2);
            } else {
                str6 = str;
            }
            if ((i11 & 196608) == 131072) {
                z18 = z17;
            } else {
                z18 = false;
            }
            zMo31797C2 = zMo31797C7 | z18 | interfaceC25604n2.mo31797C(f27290a);
            objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C2) {
                c cVar10 = new c((Concert) mediaEntity, i13, str6, f27290a, null);
                interfaceC25604n2.mo31830t(cVar10);
                objMo31795A2 = cVar10;
            } else {
                c cVar11 = new c((Concert) mediaEntity, i13, str6, f27290a, null);
                interfaceC25604n2.mo31830t(cVar11);
                objMo31795A2 = cVar11;
            }
            interfaceC25604n2.mo31804J();
            C25555V.m31753f(id4, numValueOf4, (InterfaceC21237p) objMo31795A2, interfaceC25604n2);
        }
        interfaceC25604n2.mo31804J();
    }
}
