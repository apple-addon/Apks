package la;

import android.content.Context;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.profiles2.ArtistViewModel;
import com.apple.android.music.utils.C15501J;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.chrono.ChronoZonedDateTime;
import java.util.Date;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p048C4.C0558f;
import p112F3.C1255m;
import p118F9.C1365k;
import p149Gj.C1708A;
import p149Gj.C1715f;
import p151H0.C1853i;
import p195J3.C2495e;
import p212K.C3058w;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5589f1;
import p377S.C5605l;
import p419U0.C6544d;
import p438V0.C6981a0;
import p567b9.C9880d;
import p568bc.C9927l;
import p730k7.C19691i;
import p731k8.C19839t;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25555V;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: la.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20150E implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20704w f65141a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20215a f65142b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20227d f65143c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MediaEntity f65144d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C20704w f65145e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C10746b f65146f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f65147g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C10746b.a f65148h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ArtistViewModel f65149j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C20266m2 f65150k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f65151l;

    public C20150E(C20704w c20704w, C20215a c20215a, C20227d c20227d, MediaEntity mediaEntity, C20704w c20704w2, C10746b c10746b, String str, C10746b.a aVar, ArtistViewModel artistViewModel, C20266m2 c20266m2, String str2) {
        this.f65141a = c20704w;
        this.f65142b = c20215a;
        this.f65143c = c20227d;
        this.f65144d = mediaEntity;
        this.f65145e = c20704w2;
        this.f65146f = c10746b;
        this.f65147g = str;
        this.f65148h = aVar;
        this.f65149j = artistViewModel;
        this.f65150k = c20266m2;
        this.f65151l = str2;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0109  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        String video;
        String string;
        int i10;
        String strM19355s;
        LocalDateTime startLocalDateTime;
        ChronoZonedDateTime<LocalDate> chronoZonedDateTimeAtZone;
        Instant instant;
        MediaEntity venue;
        Attributes attributes;
        StructuredAddress structuredAddress;
        Relationship relationship;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, interfaceC25604n2);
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
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, interfaceC25604n2);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(interfaceC25604n2, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
            InterfaceC4280i interfaceC4280iM8192c = C5589f1.m8192c(C5589f1.m8194e(aVar, 1.0f), 1.0f);
            C20704w c20704w = this.f65141a;
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C1715f.m2925k(interfaceC4280iM8192c, c20704w, 0.0f, 6), C1255m.m2189c(this.f65142b.f66768b), C6981a0.f23513a);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
            int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM4886b, interfaceC25604n2);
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
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
            C10746b c10746b = this.f65146f;
            c10746b.getClass();
            MediaEntity item = this.f65144d;
            C19981l.m26525g(item, "item");
            boolean zM15428q = c10746b.m15428q();
            boolean z10 = c10746b.f39744f;
            if (zM15428q) {
                EditorialVideo editorialVideo = item.getEditorialVideo(z10 ? EditorialVideo.Flavor.MOTION_ARTIST_WIDE_16X9 : EditorialVideo.Flavor.MOTION_ARTIST_SQUARE_1X1);
                if ((editorialVideo != null ? editorialVideo.getPreviewFrame() : null) == null) {
                    video = null;
                } else {
                    EditorialVideo editorialVideo2 = item.getEditorialVideo(z10 ? EditorialVideo.Flavor.MOTION_ARTIST_WIDE_16X9 : EditorialVideo.Flavor.MOTION_ARTIST_SQUARE_1X1);
                    if (editorialVideo2 != null) {
                        video = editorialVideo2.getVideo();
                    } else {
                        video = null;
                    }
                }
            } else {
                video = null;
            }
            String str = this.f65147g;
            boolean z11 = ((str == null || C1708A.m2860Q(str)) && (video == null || C1708A.m2860Q(video))) ? false : true;
            C10746b.a aVar3 = this.f65148h;
            boolean z12 = aVar3 != null && (!z10 || aVar3.f39746b);
            boolean z13 = ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36372d;
            interfaceC25604n2.mo31810P(1327352689);
            if (!z11 || (z13 && !z12)) {
                Artwork artwork = aVar3 != null ? aVar3.f39745a : null;
                if (!z11 || artwork == null) {
                    interfaceC25604n2.mo31810P(-1801062063);
                    MediaEntity[] mediaEntityArrM26737s = C20236f0.m26737s(item, C20232e0.f65559a);
                    MediaEntity mediaEntity = mediaEntityArrM26737s != null ? (MediaEntity) C10075n.m14359S(mediaEntityArrM26737s) : null;
                    C19839t.m26326a(0, 1, null, mediaEntity != null ? mediaEntity.getArtworkBGColor() : null, mediaEntity != null ? mediaEntity.getImageUrl() : null, interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(-1801352440);
                    C19839t.m26326a(0, 1, null, artwork.getBgColor(), artwork.getUrl(), interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                }
            }
            interfaceC25604n2.mo31804J();
            Map<String, Relationship> views = item.getViews();
            MediaEntity[] entities = (views == null || (relationship = views.get(Relationship.CANVAS_RELATIONSHIP_KEY)) == null) ? null : relationship.getEntities();
            interfaceC25604n2.mo31810P(1327404215);
            boolean zMo31809O = interfaceC25604n2.mo31809O(entities);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                C10746b.b bVarM15416t = C10746b.m15416t(item);
                if (bVarM15416t == null) {
                    objMo31795A = null;
                } else {
                    Concert concert = bVarM15416t.f39749b;
                    String city = (concert == null || (venue = concert.getVenue()) == null || (attributes = venue.getAttributes()) == null || (structuredAddress = attributes.getStructuredAddress()) == null) ? null : structuredAddress.getCity();
                    Context context = c10746b.f39739a;
                    if (bVarM15416t.f39750c == null || (i10 = bVarM15416t.f39748a) == 0) {
                        string = context.getResources().getString(R.string.upcoming_concerts);
                    } else if (i10 != 1 || concert == null || city == null) {
                        string = context.getResources().getString(R.string.concerts_nearby);
                    } else {
                        ZoneId zoneId = concert.getZoneId();
                        if (zoneId == null || (startLocalDateTime = concert.getStartLocalDateTime()) == null || (chronoZonedDateTimeAtZone = startLocalDateTime.atZone(zoneId)) == null || (instant = chronoZonedDateTimeAtZone.toInstant()) == null) {
                            strM19355s = null;
                        } else {
                            Date dateFrom = Date.from(instant);
                            C19981l.m26524f(dateFrom, "from(...)");
                            strM19355s = C15501J.m19355s(context, dateFrom, C15501J.a.MONTH_AND_DAY, zoneId);
                        }
                        if (strM19355s != null) {
                            string = C2495e.m3980a(strM19355s, " • ", city);
                        } else {
                            String quantityString = context.getResources().getQuantityString(R.plurals.concerts, i10, Integer.valueOf(i10));
                            C19981l.m26524f(quantityString, "getQuantityString(...)");
                            string = quantityString + " • " + city;
                        }
                    }
                    objMo31795A = string;
                }
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C20266m2 c20266m2 = this.f65150k;
            C20704w c20704w2 = this.f65145e;
            ArtistViewModel artistViewModel = this.f65149j;
            String str2 = this.f65151l;
            C20227d c20227d = this.f65143c;
            C20162I.m26684c(artistViewModel, c10746b, item, c20266m2, z12, str2, video, (String) objMo31795A, c20704w2, c20227d, interfaceC25604n2, 0);
            InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
            interfaceC25604n3.mo31831u();
            interfaceC25604n3.mo31810P(-2137530814);
            if (!((Boolean) c20227d.f65539n.invoke()).booleanValue()) {
                interfaceC25604n3.mo31810P(-2137524888);
                Object objMo31795A2 = interfaceC25604n3.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = C0558f.m1093h(null);
                    interfaceC25604n3.mo31830t(objMo31795A2);
                }
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
                interfaceC25604n3.mo31804J();
                String id2 = item.getId();
                Attributes attributes2 = item.getAttributes();
                interfaceC25604n3.mo31810P(-2137509889);
                boolean zMo31809O2 = interfaceC25604n3.mo31809O(id2) | interfaceC25604n3.mo31809O(attributes2);
                Object objMo31795A3 = interfaceC25604n3.mo31795A();
                if (zMo31809O2 || objMo31795A3 == c26305a) {
                    objMo31795A3 = (String) c20227d.f65540o.invoke();
                    interfaceC25604n3.mo31830t(objMo31795A3);
                }
                interfaceC25604n3.mo31804J();
                C25520F.m31681a(C5068n.f17223b.mo31680b(c20704w), C1853i.m3073c(-1054966996, true, new C20144C(c20227d, (String) objMo31795A3, interfaceC25623t0), interfaceC25604n3), interfaceC25604n3, 56);
                interfaceC25604n3.mo31810P(-2137470989);
                Object objMo31795A4 = interfaceC25604n3.mo31795A();
                if (objMo31795A4 == c26305a) {
                    objMo31795A4 = (Boolean) c20227d.f65542q.invoke();
                    interfaceC25604n3.mo31830t(objMo31795A4);
                }
                boolean zBooleanValue = ((Boolean) objMo31795A4).booleanValue();
                interfaceC25604n3.mo31804J();
                interfaceC25604n3.mo31810P(-2137467678);
                Object objMo31795A5 = interfaceC25604n3.mo31795A();
                if (objMo31795A5 == c26305a) {
                    objMo31795A5 = C0558f.m1093h(Boolean.FALSE);
                    interfaceC25604n3.mo31830t(objMo31795A5);
                }
                InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A5;
                interfaceC25604n3.mo31804J();
                C6544d c6544d = (C6544d) interfaceC25623t0.getValue();
                if (zBooleanValue && !((Boolean) interfaceC25623t1.getValue()).booleanValue() && c6544d != null) {
                    Unit unit = Unit.f64582a;
                    interfaceC25604n3.mo31810P(-2137448185);
                    boolean zMo31809O3 = interfaceC25604n3.mo31809O(c20227d);
                    Object objMo31795A6 = interfaceC25604n3.mo31795A();
                    if (zMo31809O3 || objMo31795A6 == c26305a) {
                        objMo31795A6 = new C20147D(c20227d, null);
                        interfaceC25604n3.mo31830t(objMo31795A6);
                    }
                    interfaceC25604n3.mo31804J();
                    C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A6, interfaceC25604n3);
                    interfaceC25604n3.mo31810P(-2137441545);
                    boolean zMo31809O4 = interfaceC25604n3.mo31809O(c20227d);
                    Object objMo31795A7 = interfaceC25604n3.mo31795A();
                    if (zMo31809O4 || objMo31795A7 == c26305a) {
                        objMo31795A7 = new C9880d(c20227d, 3, interfaceC25623t1);
                        interfaceC25604n3.mo31830t(objMo31795A7);
                    }
                    interfaceC25604n3.mo31804J();
                    C19691i.m26274a(c6544d, (InterfaceC21222a) objMo31795A7, c20704w2, C4303q.m6520s(interfaceC25604n3, R.string.tooltip_classical_description_artist), null, interfaceC25604n3, 0, 16);
                    interfaceC25604n3 = interfaceC25604n3;
                }
            }
            interfaceC25604n3.mo31804J();
            interfaceC25604n3.mo31831u();
        }
        return Unit.f64582a;
    }
}
