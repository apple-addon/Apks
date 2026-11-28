package p200j8;

import F3.m;
import Gj.A;
import N8.d;
import Nj.G;
import O0.i;
import Q.k;
import Rb.I;
import Rb.n;
import S.O0;
import Sb.U;
import Sb.V;
import V0.C2558y;
import Vb.C2571e0;
import Vb.x0;
import Zb.g;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.F;
import com.apple.android.music.utils.J;
import com.google.android.gms.internal.measurement.C4609h0;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.chrono.ChronoZonedDateTime;
import java.util.Date;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p003a0.h;
import p020ai.r;
import p042bi.v;
import p150gi.e;
import p308oi.p;
import p308oi.q;
import p312p1.C5675o0;
import p456wa.H0;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: j8.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5099h implements g {

    /* JADX INFO: renamed from: j8.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<i, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LocalDateTime f60308a;

        public a(LocalDateTime localDateTime) {
            this.f60308a = localDateTime;
        }

        @Override // p308oi.q
        public final Unit invoke(i iVar, InterfaceC6988n interfaceC6988n, Integer num) {
            i modifier = iVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(modifier, "modifier");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.O(modifier) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                H0.a(modifier, interfaceC6988n2, iIntValue & 14);
                U.b(O0.f(modifier, C5092a.f60280b), new V.a(46, new p140g8.a(O1.q.k(10), R.font.semibold, 20, O1.q.k(14)), new p140g8.a(O1.q.k(28), R.font.medium, 20, O1.q.k(26)), 8, 4, 2), this.f60308a, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: j8.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements q<i, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LocalDateTime f60309a;

        public b(LocalDateTime localDateTime) {
            this.f60309a = localDateTime;
        }

        @Override // p308oi.q
        public final Unit invoke(i iVar, InterfaceC6988n interfaceC6988n, Integer num) {
            i modifier = iVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(modifier, "modifier");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.O(modifier) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                U.b(O0.f(modifier, C5092a.f60279a), new V.a(32, new p140g8.a(O1.q.k(7), R.font.semibold, 20, O1.q.k(7)), new p140g8.a(O1.q.k(18), R.font.medium, 20, O1.q.k(20)), 5, 3, 2), this.f60309a, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: j8.h$c */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.concerts.ConcertHubLockupFactory$Lockup$4$1", f = "ConcertHubLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Concert f60310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f60311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f60312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ d f60313d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Concert concert, int i10, String str, d dVar, Continuation continuation) {
            super(2, continuation);
            this.f60310a = concert;
            this.f60311b = i10;
            this.f60312c = str;
            this.f60313d = dVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f60310a, this.f60311b, this.f60312c, this.f60313d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            Concert concert = this.f60310a;
            I.c(concert.getId(), this.f60311b, "ShelfItem", concert.getContentType(), concert.getKind(), concert.getTitle(), this.f60312c, null, false, null, this.f60313d, null, null, 7040);
            return Unit.f62964a;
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
    @Override // Zb.g
    public final void a(i modifier, int i10, final List<? extends MediaEntity> entities, final W8.d gridType, boolean z10, String str, final q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC6988n interfaceC6988n, int i11) {
        boolean z12;
        boolean z13;
        boolean z14;
        int i12;
        boolean z15;
        boolean z16;
        boolean zC;
        Object objA;
        boolean zO;
        Object obj;
        final Integer num;
        final String str2;
        final String str3;
        Integer num2;
        String str4;
        i iVarD;
        C2558y c2558y;
        Artwork hero;
        String url;
        Pair pair;
        String imageUrl;
        String str5;
        long jA;
        InterfaceC6988n interfaceC6988n2;
        boolean z17;
        Attributes attributes;
        String title;
        d f26924a;
        String str6;
        boolean z18;
        boolean zC2;
        Object objA2;
        String str7;
        String artworkBGColor;
        final int i13 = i10;
        l.g(modifier, "modifier");
        l.g(entities, "entities");
        l.g(gridType, "gridType");
        l.g(onClicked, "onClicked");
        l.g(onLongClicked, "onLongClicked");
        interfaceC6988n.P(-754834954);
        MediaEntity mediaEntity = entities.get(i13);
        if (!(mediaEntity instanceof Concert)) {
            mediaEntity.getId();
            mediaEntity.getTitle();
            interfaceC6988n.J();
            return;
        }
        final p069d1.a aVar = (p069d1.a) interfaceC6988n.y(C5675o0.l);
        String type = mediaEntity.getType();
        Context context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
        Concert concert = (Concert) mediaEntity;
        LocalDateTime startLocalDateTime = concert.getStartLocalDateTime();
        if (startLocalDateTime == null) {
            interfaceC6988n.J();
            return;
        }
        ChronoZonedDateTime<LocalDate> chronoZonedDateTimeAtZone = startLocalDateTime.atZone(concert.getZoneId());
        Date dateFrom = Date.from(chronoZonedDateTimeAtZone != null ? chronoZonedDateTimeAtZone.toInstant() : null);
        MediaEntity venue = concert.getVenue();
        MediaEntity artist = concert.getArtist();
        C2558y c2558y2 = (artist == null || (artworkBGColor = artist.getArtworkBGColor()) == null) ? null : new C2558y(m.c(F.o(artworkBGColor)));
        String strF = C4609h0.f(concert);
        List listA0 = str != null ? A.a0(str, new String[]{"_separator_"}, 6) : null;
        String str8 = listA0 != null ? (String) v.d0(listA0) : null;
        Integer numValueOf = (listA0 == null || (str7 = (String) v.e0(1, listA0)) == null) ? null : Integer.valueOf(Integer.parseInt(str7));
        interfaceC6988n.P(1818347358);
        Object objA3 = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA3 == c0912a) {
            objA3 = H4.b.b(interfaceC6988n);
        }
        k kVar = (k) objA3;
        interfaceC6988n.J();
        interfaceC6988n.P(1818341236);
        boolean zC3 = interfaceC6988n.C(aVar);
        int i14 = (i11 & 29360128) ^ 12582912;
        if (i14 <= 8388608 || !interfaceC6988n.O(onLongClicked)) {
            z12 = zC3;
            if ((i11 & 12582912) != 8388608) {
                z13 = false;
            }
            z14 = z12 | z13;
            i12 = (i11 & 112) ^ 48;
            if (i12 > 32 || !interfaceC6988n.e(i13)) {
                z15 = z14;
                if ((i11 & 48) != 32) {
                    z16 = false;
                }
                zC = z15 | z16 | interfaceC6988n.C(entities);
                objA = interfaceC6988n.A();
                if (zC || objA == c0912a) {
                    objA = new p308oi.a() { // from class: j8.e
                        @Override // p308oi.a
                        public final Object invoke() {
                            aVar.a(0);
                            onLongClicked.invoke(Integer.valueOf(i13), entities);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n.t(objA);
                }
                p308oi.a aVar2 = (p308oi.a) objA;
                interfaceC6988n.J();
                interfaceC6988n.P(1818329608);
                zO = ((i12 <= 32 && interfaceC6988n.e(i13)) || (i11 & 48) == 32) | interfaceC6988n.O(type) | ((((3670016 & i11) ^ 1572864) <= 1048576 && interfaceC6988n.O(onClicked)) || (i11 & 1572864) == 1048576) | interfaceC6988n.C(entities) | interfaceC6988n.O(str8) | interfaceC6988n.O(numValueOf) | ((((i11 & 7168) ^ 3072) <= 2048 && interfaceC6988n.O(gridType)) || (i11 & 3072) == 2048);
                Object objA4 = interfaceC6988n.A();
                if (!zO || objA4 == c0912a) {
                    String str9 = str8;
                    num = numValueOf;
                    str2 = str9;
                    str3 = type;
                    obj = new p308oi.a() { // from class: j8.f
                        /* JADX WARN: Code duplicated, block: B:16:0x0030  */
                        @Override // p308oi.a
                        public final Object invoke() {
                            Integer num3;
                            ClickEvent.ClickTargetType clickTargetType;
                            if (str3 != null) {
                                Integer numValueOf2 = Integer.valueOf(i13);
                                String str10 = str2;
                                if ((!l.c(str10, "favorite-artists-concerts") && !l.c(str10, "popular-concerts")) || (num3 = num) == null || num3.intValue() != 0) {
                                    clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                                } else if (gridType == W8.d.Swiping) {
                                    clickTargetType = ClickEvent.ClickTargetType.posterItem;
                                } else {
                                    clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                                }
                                onClicked.invoke(numValueOf2, entities, clickTargetType);
                            }
                            return Unit.f62964a;
                        }
                    };
                    i13 = i13;
                    interfaceC6988n.t(obj);
                } else {
                    String str10 = str8;
                    num = numValueOf;
                    str2 = str10;
                    obj = objA4;
                    str3 = type;
                }
                interfaceC6988n.J();
                num2 = num;
                str4 = str3;
                iVarD = K.U.d(modifier, kVar, null, false, aVar2, (p308oi.a) obj, BR.topBody);
                if (!l.c(str2, "favorite-artists-concerts") || l.c(str2, "popular-concerts")) {
                    c2558y = c2558y2;
                    interfaceC6988n.P(534541103);
                    if (num2 == null && num2.intValue() == 0 && gridType == W8.d.Swiping) {
                        interfaceC6988n.P(534649820);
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
                            pair = new Pair(hero.getUrl(), p199j7.a.FLIP_BLUR_HERO);
                        } else {
                            if (artist != null) {
                                imageUrl = artist.getImageUrl();
                            } else {
                                imageUrl = null;
                            }
                            pair = new Pair(imageUrl, p199j7.a.FLIP_BLUR_NON_HERO);
                        }
                        str5 = (String) pair.component1();
                        p199j7.a aVar3 = (p199j7.a) pair.component2();
                        String title2 = venue != null ? venue.getTitle() : null;
                        l.d(dateFrom);
                        String strA = C5100i.a(context, dateFrom, concert.getZoneId(), startLocalDateTime, J.a.DAY_MONTH_DAY, true);
                        interfaceC6988n.P(1818384828);
                        if (str5 != null || c2558y == null) {
                            jA = p411u1.a.a(interfaceC6988n, R.color.artwork_background_color);
                        } else {
                            jA = c2558y.f23313a;
                        }
                        interfaceC6988n.J();
                        C2571e0.a(iVarD, strF, title2, strA, null, str5, new C2558y(jA), true, R.drawable.placeholder_artist_no_bg, false, true, aVar3, H0.i.c(1435436384, true, new a(startLocalDateTime), interfaceC6988n), interfaceC6988n, 113246208, BR.showMoreOptionsButton, 528);
                        interfaceC6988n2 = interfaceC6988n;
                        interfaceC6988n2.J();
                        z17 = true;
                    } else {
                        interfaceC6988n.P(536422431);
                        if (venue != null) {
                            title = venue.getTitle();
                        } else {
                            title = null;
                        }
                        l.d(dateFrom);
                        z17 = true;
                        x0.a(iVarD, null, null, strF, title, C5100i.a(context, dateFrom, concert.getZoneId(), startLocalDateTime, J.a.SHORT_DAY_MONTH_DAY, true), artist != null ? artist.getImageUrl() : null, null, c2558y, mediaEntity.getImageAspectRatio(), null, false, false, C4170q0.c(mediaEntity), H0.i.c(-371977346, true, new b(startLocalDateTime), interfaceC6988n), null, 0, null, 0, interfaceC6988n, 0, 24576, 498822);
                        interfaceC6988n2 = interfaceC6988n;
                        interfaceC6988n2.J();
                    }
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n.P(537396947);
                    String title3 = venue != null ? venue.getTitle() : null;
                    l.d(dateFrom);
                    String strA2 = C5100i.a(context, dateFrom, concert.getZoneId(), startLocalDateTime, J.a.DAY_MONTH_DAY, false);
                    String imageUrl2 = artist != null ? artist.getImageUrl() : null;
                    float imageAspectRatio = mediaEntity.getImageAspectRatio();
                    p003a0.g gVar = h.f28635a;
                    int iC = C4170q0.c(mediaEntity);
                    interfaceC6988n.P(1818472068);
                    boolean zC4 = ((i12 > 32 && interfaceC6988n.e(i13)) || (i11 & 48) == 32) | ((i14 > 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | interfaceC6988n.C(entities);
                    Object objA5 = interfaceC6988n.A();
                    if (zC4 || objA5 == c0912a) {
                        objA5 = new p308oi.a() { // from class: j8.g
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i13), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n.t(objA5);
                    }
                    interfaceC6988n.J();
                    p221k8.O0.a(iVarD, strF, title3, strA2, startLocalDateTime, imageUrl2, c2558y2, imageAspectRatio, gVar, z10, null, iC, (p308oi.a) objA5, interfaceC6988n, (i11 << 15) & 1879048192);
                    interfaceC6988n2 = interfaceC6988n;
                    interfaceC6988n2.J();
                    z17 = true;
                }
                if (str4 != null) {
                    f26924a = ((N8.q) interfaceC6988n2.y(n.f17014i)).getF26924a();
                    String id2 = mediaEntity.getId();
                    Integer numValueOf2 = Integer.valueOf(i13);
                    interfaceC6988n2.P(1818481370);
                    boolean zC5 = interfaceC6988n2.C(mediaEntity) | (((i12 > 32 || !interfaceC6988n2.e(i13)) && (i11 & 48) != 32) ? false : z17);
                    if (((i11 & 458752) ^ 196608) > 131072) {
                        str6 = str;
                        if (interfaceC6988n2.O(str6)) {
                            z18 = z17;
                        }
                        zC2 = zC5 | z18 | interfaceC6988n2.C(f26924a);
                        objA2 = interfaceC6988n2.A();
                        if (zC2 || objA2 == c0912a) {
                            c cVar = new c((Concert) mediaEntity, i13, str6, f26924a, null);
                            interfaceC6988n2.t(cVar);
                            objA2 = cVar;
                        }
                        interfaceC6988n2.J();
                        p506z0.V.f(id2, numValueOf2, (p) objA2, interfaceC6988n2);
                    } else {
                        str6 = str;
                    }
                    if ((i11 & 196608) == 131072) {
                        z18 = z17;
                    } else {
                        z18 = false;
                    }
                    zC2 = zC5 | z18 | interfaceC6988n2.C(f26924a);
                    objA2 = interfaceC6988n2.A();
                    if (zC2) {
                        c cVar2 = new c((Concert) mediaEntity, i13, str6, f26924a, null);
                        interfaceC6988n2.t(cVar2);
                        objA2 = cVar2;
                    } else {
                        c cVar3 = new c((Concert) mediaEntity, i13, str6, f26924a, null);
                        interfaceC6988n2.t(cVar3);
                        objA2 = cVar3;
                    }
                    interfaceC6988n2.J();
                    p506z0.V.f(id2, numValueOf2, (p) objA2, interfaceC6988n2);
                }
                interfaceC6988n2.J();
            }
            z15 = z14;
            z16 = true;
            zC = z15 | z16 | interfaceC6988n.C(entities);
            objA = interfaceC6988n.A();
            if (zC) {
                objA = new p308oi.a() { // from class: j8.e
                    @Override // p308oi.a
                    public final Object invoke() {
                        aVar.a(0);
                        onLongClicked.invoke(Integer.valueOf(i13), entities);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n.t(objA);
            } else {
                objA = new p308oi.a() { // from class: j8.e
                    @Override // p308oi.a
                    public final Object invoke() {
                        aVar.a(0);
                        onLongClicked.invoke(Integer.valueOf(i13), entities);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n.t(objA);
            }
            p308oi.a aVar4 = (p308oi.a) objA;
            interfaceC6988n.J();
            interfaceC6988n.P(1818329608);
            zO = ((i12 <= 32 && interfaceC6988n.e(i13)) || (i11 & 48) == 32) | interfaceC6988n.O(type) | ((((3670016 & i11) ^ 1572864) <= 1048576 && interfaceC6988n.O(onClicked)) || (i11 & 1572864) == 1048576) | interfaceC6988n.C(entities) | interfaceC6988n.O(str8) | interfaceC6988n.O(numValueOf) | ((((i11 & 7168) ^ 3072) <= 2048 && interfaceC6988n.O(gridType)) || (i11 & 3072) == 2048);
            Object objA6 = interfaceC6988n.A();
            if (zO) {
                String str11 = str8;
                num = numValueOf;
                str2 = str11;
                str3 = type;
                obj = new p308oi.a() { // from class: j8.f
                    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
                    @Override // p308oi.a
                    public final Object invoke() {
                        Integer num3;
                        ClickEvent.ClickTargetType clickTargetType;
                        if (str3 != null) {
                            Integer numValueOf3 = Integer.valueOf(i13);
                            String str12 = str2;
                            if ((!l.c(str12, "favorite-artists-concerts") && !l.c(str12, "popular-concerts")) || (num3 = num) == null || num3.intValue() != 0) {
                                clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                            } else if (gridType == W8.d.Swiping) {
                                clickTargetType = ClickEvent.ClickTargetType.posterItem;
                            } else {
                                clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                            }
                            onClicked.invoke(numValueOf3, entities, clickTargetType);
                        }
                        return Unit.f62964a;
                    }
                };
                i13 = i13;
                interfaceC6988n.t(obj);
            } else {
                String str12 = str8;
                num = numValueOf;
                str2 = str12;
                str3 = type;
                obj = new p308oi.a() { // from class: j8.f
                    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
                    @Override // p308oi.a
                    public final Object invoke() {
                        Integer num3;
                        ClickEvent.ClickTargetType clickTargetType;
                        if (str3 != null) {
                            Integer numValueOf3 = Integer.valueOf(i13);
                            String str13 = str2;
                            if ((!l.c(str13, "favorite-artists-concerts") && !l.c(str13, "popular-concerts")) || (num3 = num) == null || num3.intValue() != 0) {
                                clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                            } else if (gridType == W8.d.Swiping) {
                                clickTargetType = ClickEvent.ClickTargetType.posterItem;
                            } else {
                                clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                            }
                            onClicked.invoke(numValueOf3, entities, clickTargetType);
                        }
                        return Unit.f62964a;
                    }
                };
                i13 = i13;
                interfaceC6988n.t(obj);
            }
            interfaceC6988n.J();
            num2 = num;
            str4 = str3;
            iVarD = K.U.d(modifier, kVar, null, false, aVar4, (p308oi.a) obj, BR.topBody);
            if (l.c(str2, "favorite-artists-concerts")) {
                c2558y = c2558y2;
                interfaceC6988n.P(534541103);
                if (num2 == null) {
                    interfaceC6988n.P(536422431);
                    if (venue != null) {
                        title = venue.getTitle();
                    } else {
                        title = null;
                    }
                    l.d(dateFrom);
                    z17 = true;
                    x0.a(iVarD, null, null, strF, title, C5100i.a(context, dateFrom, concert.getZoneId(), startLocalDateTime, J.a.SHORT_DAY_MONTH_DAY, true), artist != null ? artist.getImageUrl() : null, null, c2558y, mediaEntity.getImageAspectRatio(), null, false, false, C4170q0.c(mediaEntity), H0.i.c(-371977346, true, new b(startLocalDateTime), interfaceC6988n), null, 0, null, 0, interfaceC6988n, 0, 24576, 498822);
                    interfaceC6988n2 = interfaceC6988n;
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n.P(534649820);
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
                        pair = new Pair(hero.getUrl(), p199j7.a.FLIP_BLUR_HERO);
                    } else {
                        if (artist != null) {
                            imageUrl = artist.getImageUrl();
                        } else {
                            imageUrl = null;
                        }
                        pair = new Pair(imageUrl, p199j7.a.FLIP_BLUR_NON_HERO);
                    }
                    str5 = (String) pair.component1();
                    p199j7.a aVar5 = (p199j7.a) pair.component2();
                    String title4 = venue != null ? venue.getTitle() : null;
                    l.d(dateFrom);
                    String strA3 = C5100i.a(context, dateFrom, concert.getZoneId(), startLocalDateTime, J.a.DAY_MONTH_DAY, true);
                    interfaceC6988n.P(1818384828);
                    if (str5 != null) {
                        jA = p411u1.a.a(interfaceC6988n, R.color.artwork_background_color);
                    } else {
                        jA = p411u1.a.a(interfaceC6988n, R.color.artwork_background_color);
                    }
                    interfaceC6988n.J();
                    C2571e0.a(iVarD, strF, title4, strA3, null, str5, new C2558y(jA), true, R.drawable.placeholder_artist_no_bg, false, true, aVar5, H0.i.c(1435436384, true, new a(startLocalDateTime), interfaceC6988n), interfaceC6988n, 113246208, BR.showMoreOptionsButton, 528);
                    interfaceC6988n2 = interfaceC6988n;
                    interfaceC6988n2.J();
                    z17 = true;
                }
                interfaceC6988n2.J();
            } else {
                c2558y = c2558y2;
                interfaceC6988n.P(534541103);
                if (num2 == null) {
                    interfaceC6988n.P(536422431);
                    if (venue != null) {
                        title = venue.getTitle();
                    } else {
                        title = null;
                    }
                    l.d(dateFrom);
                    z17 = true;
                    x0.a(iVarD, null, null, strF, title, C5100i.a(context, dateFrom, concert.getZoneId(), startLocalDateTime, J.a.SHORT_DAY_MONTH_DAY, true), artist != null ? artist.getImageUrl() : null, null, c2558y, mediaEntity.getImageAspectRatio(), null, false, false, C4170q0.c(mediaEntity), H0.i.c(-371977346, true, new b(startLocalDateTime), interfaceC6988n), null, 0, null, 0, interfaceC6988n, 0, 24576, 498822);
                    interfaceC6988n2 = interfaceC6988n;
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n.P(534649820);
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
                        pair = new Pair(hero.getUrl(), p199j7.a.FLIP_BLUR_HERO);
                    } else {
                        if (artist != null) {
                            imageUrl = artist.getImageUrl();
                        } else {
                            imageUrl = null;
                        }
                        pair = new Pair(imageUrl, p199j7.a.FLIP_BLUR_NON_HERO);
                    }
                    str5 = (String) pair.component1();
                    p199j7.a aVar6 = (p199j7.a) pair.component2();
                    String title5 = venue != null ? venue.getTitle() : null;
                    l.d(dateFrom);
                    String strA4 = C5100i.a(context, dateFrom, concert.getZoneId(), startLocalDateTime, J.a.DAY_MONTH_DAY, true);
                    interfaceC6988n.P(1818384828);
                    if (str5 != null) {
                        jA = p411u1.a.a(interfaceC6988n, R.color.artwork_background_color);
                    } else {
                        jA = p411u1.a.a(interfaceC6988n, R.color.artwork_background_color);
                    }
                    interfaceC6988n.J();
                    C2571e0.a(iVarD, strF, title5, strA4, null, str5, new C2558y(jA), true, R.drawable.placeholder_artist_no_bg, false, true, aVar6, H0.i.c(1435436384, true, new a(startLocalDateTime), interfaceC6988n), interfaceC6988n, 113246208, BR.showMoreOptionsButton, 528);
                    interfaceC6988n2 = interfaceC6988n;
                    interfaceC6988n2.J();
                    z17 = true;
                }
                interfaceC6988n2.J();
            }
            if (str4 != null) {
                f26924a = ((N8.q) interfaceC6988n2.y(n.f17014i)).getF26924a();
                String id3 = mediaEntity.getId();
                Integer numValueOf3 = Integer.valueOf(i13);
                interfaceC6988n2.P(1818481370);
                boolean zC6 = interfaceC6988n2.C(mediaEntity) | (((i12 > 32 || !interfaceC6988n2.e(i13)) && (i11 & 48) != 32) ? false : z17);
                if (((i11 & 458752) ^ 196608) > 131072) {
                    str6 = str;
                    if (interfaceC6988n2.O(str6)) {
                        z18 = z17;
                    }
                    zC2 = zC6 | z18 | interfaceC6988n2.C(f26924a);
                    objA2 = interfaceC6988n2.A();
                    if (zC2) {
                        c cVar4 = new c((Concert) mediaEntity, i13, str6, f26924a, null);
                        interfaceC6988n2.t(cVar4);
                        objA2 = cVar4;
                    } else {
                        c cVar5 = new c((Concert) mediaEntity, i13, str6, f26924a, null);
                        interfaceC6988n2.t(cVar5);
                        objA2 = cVar5;
                    }
                    interfaceC6988n2.J();
                    p506z0.V.f(id3, numValueOf3, (p) objA2, interfaceC6988n2);
                } else {
                    str6 = str;
                }
                if ((i11 & 196608) == 131072) {
                    z18 = z17;
                } else {
                    z18 = false;
                }
                zC2 = zC6 | z18 | interfaceC6988n2.C(f26924a);
                objA2 = interfaceC6988n2.A();
                if (zC2) {
                    c cVar6 = new c((Concert) mediaEntity, i13, str6, f26924a, null);
                    interfaceC6988n2.t(cVar6);
                    objA2 = cVar6;
                } else {
                    c cVar7 = new c((Concert) mediaEntity, i13, str6, f26924a, null);
                    interfaceC6988n2.t(cVar7);
                    objA2 = cVar7;
                }
                interfaceC6988n2.J();
                p506z0.V.f(id3, numValueOf3, (p) objA2, interfaceC6988n2);
            }
            interfaceC6988n2.J();
        }
        z12 = zC3;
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
        zC = z15 | z16 | interfaceC6988n.C(entities);
        objA = interfaceC6988n.A();
        if (zC) {
            objA = new p308oi.a() { // from class: j8.e
                @Override // p308oi.a
                public final Object invoke() {
                    aVar.a(0);
                    onLongClicked.invoke(Integer.valueOf(i13), entities);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA);
        } else {
            objA = new p308oi.a() { // from class: j8.e
                @Override // p308oi.a
                public final Object invoke() {
                    aVar.a(0);
                    onLongClicked.invoke(Integer.valueOf(i13), entities);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA);
        }
        p308oi.a aVar7 = (p308oi.a) objA;
        interfaceC6988n.J();
        interfaceC6988n.P(1818329608);
        zO = ((i12 <= 32 && interfaceC6988n.e(i13)) || (i11 & 48) == 32) | interfaceC6988n.O(type) | ((((3670016 & i11) ^ 1572864) <= 1048576 && interfaceC6988n.O(onClicked)) || (i11 & 1572864) == 1048576) | interfaceC6988n.C(entities) | interfaceC6988n.O(str8) | interfaceC6988n.O(numValueOf) | ((((i11 & 7168) ^ 3072) <= 2048 && interfaceC6988n.O(gridType)) || (i11 & 3072) == 2048);
        Object objA7 = interfaceC6988n.A();
        if (zO) {
            String str13 = str8;
            num = numValueOf;
            str2 = str13;
            str3 = type;
            obj = new p308oi.a() { // from class: j8.f
                /* JADX WARN: Code duplicated, block: B:16:0x0030  */
                @Override // p308oi.a
                public final Object invoke() {
                    Integer num3;
                    ClickEvent.ClickTargetType clickTargetType;
                    if (str3 != null) {
                        Integer numValueOf4 = Integer.valueOf(i13);
                        String str14 = str2;
                        if ((!l.c(str14, "favorite-artists-concerts") && !l.c(str14, "popular-concerts")) || (num3 = num) == null || num3.intValue() != 0) {
                            clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                        } else if (gridType == W8.d.Swiping) {
                            clickTargetType = ClickEvent.ClickTargetType.posterItem;
                        } else {
                            clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                        }
                        onClicked.invoke(numValueOf4, entities, clickTargetType);
                    }
                    return Unit.f62964a;
                }
            };
            i13 = i13;
            interfaceC6988n.t(obj);
        } else {
            String str14 = str8;
            num = numValueOf;
            str2 = str14;
            str3 = type;
            obj = new p308oi.a() { // from class: j8.f
                /* JADX WARN: Code duplicated, block: B:16:0x0030  */
                @Override // p308oi.a
                public final Object invoke() {
                    Integer num3;
                    ClickEvent.ClickTargetType clickTargetType;
                    if (str3 != null) {
                        Integer numValueOf4 = Integer.valueOf(i13);
                        String str15 = str2;
                        if ((!l.c(str15, "favorite-artists-concerts") && !l.c(str15, "popular-concerts")) || (num3 = num) == null || num3.intValue() != 0) {
                            clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                        } else if (gridType == W8.d.Swiping) {
                            clickTargetType = ClickEvent.ClickTargetType.posterItem;
                        } else {
                            clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                        }
                        onClicked.invoke(numValueOf4, entities, clickTargetType);
                    }
                    return Unit.f62964a;
                }
            };
            i13 = i13;
            interfaceC6988n.t(obj);
        }
        interfaceC6988n.J();
        num2 = num;
        str4 = str3;
        iVarD = K.U.d(modifier, kVar, null, false, aVar7, (p308oi.a) obj, BR.topBody);
        if (l.c(str2, "favorite-artists-concerts")) {
            c2558y = c2558y2;
            interfaceC6988n.P(534541103);
            if (num2 == null) {
                interfaceC6988n.P(536422431);
                if (venue != null) {
                    title = venue.getTitle();
                } else {
                    title = null;
                }
                l.d(dateFrom);
                z17 = true;
                x0.a(iVarD, null, null, strF, title, C5100i.a(context, dateFrom, concert.getZoneId(), startLocalDateTime, J.a.SHORT_DAY_MONTH_DAY, true), artist != null ? artist.getImageUrl() : null, null, c2558y, mediaEntity.getImageAspectRatio(), null, false, false, C4170q0.c(mediaEntity), H0.i.c(-371977346, true, new b(startLocalDateTime), interfaceC6988n), null, 0, null, 0, interfaceC6988n, 0, 24576, 498822);
                interfaceC6988n2 = interfaceC6988n;
                interfaceC6988n2.J();
            } else {
                interfaceC6988n.P(534649820);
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
                    pair = new Pair(hero.getUrl(), p199j7.a.FLIP_BLUR_HERO);
                } else {
                    if (artist != null) {
                        imageUrl = artist.getImageUrl();
                    } else {
                        imageUrl = null;
                    }
                    pair = new Pair(imageUrl, p199j7.a.FLIP_BLUR_NON_HERO);
                }
                str5 = (String) pair.component1();
                p199j7.a aVar8 = (p199j7.a) pair.component2();
                String title6 = venue != null ? venue.getTitle() : null;
                l.d(dateFrom);
                String strA5 = C5100i.a(context, dateFrom, concert.getZoneId(), startLocalDateTime, J.a.DAY_MONTH_DAY, true);
                interfaceC6988n.P(1818384828);
                if (str5 != null) {
                    jA = p411u1.a.a(interfaceC6988n, R.color.artwork_background_color);
                } else {
                    jA = p411u1.a.a(interfaceC6988n, R.color.artwork_background_color);
                }
                interfaceC6988n.J();
                C2571e0.a(iVarD, strF, title6, strA5, null, str5, new C2558y(jA), true, R.drawable.placeholder_artist_no_bg, false, true, aVar8, H0.i.c(1435436384, true, new a(startLocalDateTime), interfaceC6988n), interfaceC6988n, 113246208, BR.showMoreOptionsButton, 528);
                interfaceC6988n2 = interfaceC6988n;
                interfaceC6988n2.J();
                z17 = true;
            }
            interfaceC6988n2.J();
        } else {
            c2558y = c2558y2;
            interfaceC6988n.P(534541103);
            if (num2 == null) {
                interfaceC6988n.P(536422431);
                if (venue != null) {
                    title = venue.getTitle();
                } else {
                    title = null;
                }
                l.d(dateFrom);
                z17 = true;
                x0.a(iVarD, null, null, strF, title, C5100i.a(context, dateFrom, concert.getZoneId(), startLocalDateTime, J.a.SHORT_DAY_MONTH_DAY, true), artist != null ? artist.getImageUrl() : null, null, c2558y, mediaEntity.getImageAspectRatio(), null, false, false, C4170q0.c(mediaEntity), H0.i.c(-371977346, true, new b(startLocalDateTime), interfaceC6988n), null, 0, null, 0, interfaceC6988n, 0, 24576, 498822);
                interfaceC6988n2 = interfaceC6988n;
                interfaceC6988n2.J();
            } else {
                interfaceC6988n.P(534649820);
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
                    pair = new Pair(hero.getUrl(), p199j7.a.FLIP_BLUR_HERO);
                } else {
                    if (artist != null) {
                        imageUrl = artist.getImageUrl();
                    } else {
                        imageUrl = null;
                    }
                    pair = new Pair(imageUrl, p199j7.a.FLIP_BLUR_NON_HERO);
                }
                str5 = (String) pair.component1();
                p199j7.a aVar9 = (p199j7.a) pair.component2();
                String title7 = venue != null ? venue.getTitle() : null;
                l.d(dateFrom);
                String strA6 = C5100i.a(context, dateFrom, concert.getZoneId(), startLocalDateTime, J.a.DAY_MONTH_DAY, true);
                interfaceC6988n.P(1818384828);
                if (str5 != null) {
                    jA = p411u1.a.a(interfaceC6988n, R.color.artwork_background_color);
                } else {
                    jA = p411u1.a.a(interfaceC6988n, R.color.artwork_background_color);
                }
                interfaceC6988n.J();
                C2571e0.a(iVarD, strF, title7, strA6, null, str5, new C2558y(jA), true, R.drawable.placeholder_artist_no_bg, false, true, aVar9, H0.i.c(1435436384, true, new a(startLocalDateTime), interfaceC6988n), interfaceC6988n, 113246208, BR.showMoreOptionsButton, 528);
                interfaceC6988n2 = interfaceC6988n;
                interfaceC6988n2.J();
                z17 = true;
            }
            interfaceC6988n2.J();
        }
        if (str4 != null) {
            f26924a = ((N8.q) interfaceC6988n2.y(n.f17014i)).getF26924a();
            String id4 = mediaEntity.getId();
            Integer numValueOf4 = Integer.valueOf(i13);
            interfaceC6988n2.P(1818481370);
            boolean zC7 = interfaceC6988n2.C(mediaEntity) | (((i12 > 32 || !interfaceC6988n2.e(i13)) && (i11 & 48) != 32) ? false : z17);
            if (((i11 & 458752) ^ 196608) > 131072) {
                str6 = str;
                if (interfaceC6988n2.O(str6)) {
                    z18 = z17;
                }
                zC2 = zC7 | z18 | interfaceC6988n2.C(f26924a);
                objA2 = interfaceC6988n2.A();
                if (zC2) {
                    c cVar8 = new c((Concert) mediaEntity, i13, str6, f26924a, null);
                    interfaceC6988n2.t(cVar8);
                    objA2 = cVar8;
                } else {
                    c cVar9 = new c((Concert) mediaEntity, i13, str6, f26924a, null);
                    interfaceC6988n2.t(cVar9);
                    objA2 = cVar9;
                }
                interfaceC6988n2.J();
                p506z0.V.f(id4, numValueOf4, (p) objA2, interfaceC6988n2);
            } else {
                str6 = str;
            }
            if ((i11 & 196608) == 131072) {
                z18 = z17;
            } else {
                z18 = false;
            }
            zC2 = zC7 | z18 | interfaceC6988n2.C(f26924a);
            objA2 = interfaceC6988n2.A();
            if (zC2) {
                c cVar10 = new c((Concert) mediaEntity, i13, str6, f26924a, null);
                interfaceC6988n2.t(cVar10);
                objA2 = cVar10;
            } else {
                c cVar11 = new c((Concert) mediaEntity, i13, str6, f26924a, null);
                interfaceC6988n2.t(cVar11);
                objA2 = cVar11;
            }
            interfaceC6988n2.J();
            p506z0.V.f(id4, numValueOf4, (p) objA2, interfaceC6988n2);
        }
        interfaceC6988n2.J();
    }
}
