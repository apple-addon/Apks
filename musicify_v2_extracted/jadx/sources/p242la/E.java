package p242la;

import F3.m;
import F9.k;
import Gj.A;
import Gj.f;
import J3.C1334e;
import K.C1565w;
import Nj.K;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import O1.q;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import U0.d;
import V0.a0;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.b;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.profiles2.ArtistViewModel;
import com.apple.android.music.utils.J;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.chrono.ChronoZonedDateTime;
import java.util.Date;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p033b9.C3090d;
import p221k8.C5226t;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5525w f63515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5319a f63516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C5328d f63517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f63518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C5525w f63519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f63520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f63521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b.a f63522h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ ArtistViewModel f63523j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ m2 f63524k;
    public final /* synthetic */ String l;

    public E(C5525w c5525w, C5319a c5319a, C5328d c5328d, MediaEntity mediaEntity, C5525w c5525w2, b bVar, String str, b.a aVar, ArtistViewModel artistViewModel, m2 m2Var, String str2) {
        this.f63515a = c5525w;
        this.f63516b = c5319a;
        this.f63517c = c5328d;
        this.f63518d = mediaEntity;
        this.f63519e = c5525w2;
        this.f63520f = bVar;
        this.f63521g = str;
        this.f63522h = aVar;
        this.f63523j = artistViewModel;
        this.f63524k = m2Var;
        this.l = str2;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0109  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        String video;
        String string;
        int i10;
        String strS;
        LocalDateTime startLocalDateTime;
        ChronoZonedDateTime<LocalDate> chronoZonedDateTimeAtZone;
        Instant instant;
        MediaEntity venue;
        Attributes attributes;
        StructuredAddress structuredAddress;
        Relationship relationship;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            i.a aVar = i.a.f14365a;
            i iVarD = C2062f1.d(aVar, 1.0f);
            e eVar = c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(iVarD, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, interfaceC6988n2);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0Q, eVar2, interfaceC6988n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(interfaceC6988n2, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(interfaceC6988n2, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, interfaceC6988n2);
            i iVarC2 = C2062f1.c(C2062f1.e(aVar, 1.0f), 1.0f);
            C5525w c5525w = this.f63515a;
            i iVarB = C1565w.b(f.k(iVarC2, c5525w, 0.0f, 6), m.c(this.f63516b.f65117b), a0.f23213a);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, false);
            int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q2 = interfaceC6988n2.q();
            i iVarC3 = h.c(iVarB, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(interfaceC5434a0D2, cVar, interfaceC6988n2);
            H1.c(j0Q2, eVar2, interfaceC6988n2);
            k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC3, dVar, interfaceC6988n2);
            b bVar2 = this.f63520f;
            bVar2.getClass();
            MediaEntity item = this.f63518d;
            l.g(item, "item");
            boolean zQ = bVar2.q();
            boolean z10 = bVar2.f38575f;
            if (zQ) {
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
            String str = this.f63521g;
            boolean z11 = ((str == null || A.Q(str)) && (video == null || A.Q(video))) ? false : true;
            b.a aVar3 = this.f63522h;
            boolean z12 = aVar3 != null && (!z10 || aVar3.f38577b);
            boolean z13 = ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35819d;
            interfaceC6988n2.P(1327352689);
            if (!z11 || (z13 && !z12)) {
                Artwork artwork = aVar3 != null ? aVar3.f38576a : null;
                if (!z11 || artwork == null) {
                    interfaceC6988n2.P(-1801062063);
                    MediaEntity[] mediaEntityArrS = C5335f0.s(item, C5332e0.f63924a);
                    MediaEntity mediaEntity = mediaEntityArrS != null ? (MediaEntity) p042bi.n.S(mediaEntityArrS) : null;
                    C5226t.a(0, 1, null, mediaEntity != null ? mediaEntity.getArtworkBGColor() : null, mediaEntity != null ? mediaEntity.getImageUrl() : null, interfaceC6988n2);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(-1801352440);
                    C5226t.a(0, 1, null, artwork.getBgColor(), artwork.getUrl(), interfaceC6988n2);
                    interfaceC6988n2.J();
                }
            }
            interfaceC6988n2.J();
            Map<String, Relationship> views = item.getViews();
            MediaEntity[] entities = (views == null || (relationship = views.get(Relationship.CANVAS_RELATIONSHIP_KEY)) == null) ? null : relationship.getEntities();
            interfaceC6988n2.P(1327404215);
            boolean zO = interfaceC6988n2.O(entities);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                b.C0463b c0463bT = b.t(item);
                if (c0463bT == null) {
                    objA = null;
                } else {
                    Concert concert = c0463bT.f38580b;
                    String city = (concert == null || (venue = concert.getVenue()) == null || (attributes = venue.getAttributes()) == null || (structuredAddress = attributes.getStructuredAddress()) == null) ? null : structuredAddress.getCity();
                    Context context = bVar2.f38570a;
                    if (c0463bT.f38581c == null || (i10 = c0463bT.f38579a) == 0) {
                        string = context.getResources().getString(R.string.upcoming_concerts);
                    } else if (i10 != 1 || concert == null || city == null) {
                        string = context.getResources().getString(R.string.concerts_nearby);
                    } else {
                        ZoneId zoneId = concert.getZoneId();
                        if (zoneId == null || (startLocalDateTime = concert.getStartLocalDateTime()) == null || (chronoZonedDateTimeAtZone = startLocalDateTime.atZone(zoneId)) == null || (instant = chronoZonedDateTimeAtZone.toInstant()) == null) {
                            strS = null;
                        } else {
                            Date dateFrom = Date.from(instant);
                            l.f(dateFrom, "from(...)");
                            strS = J.s(context, dateFrom, J.a.MONTH_AND_DAY, zoneId);
                        }
                        if (strS != null) {
                            string = C1334e.a(strS, " • ", city);
                        } else {
                            String quantityString = context.getResources().getQuantityString(R.plurals.concerts, i10, Integer.valueOf(i10));
                            l.f(quantityString, "getQuantityString(...)");
                            string = quantityString + " • " + city;
                        }
                    }
                    objA = string;
                }
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            m2 m2Var = this.f63524k;
            C5525w c5525w2 = this.f63519e;
            ArtistViewModel artistViewModel = this.f63523j;
            String str2 = this.l;
            C5328d c5328d = this.f63517c;
            I.c(artistViewModel, bVar2, item, m2Var, z12, str2, video, (String) objA, c5525w2, c5328d, interfaceC6988n2, 0);
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
            interfaceC6988n3.u();
            interfaceC6988n3.P(-2137530814);
            if (!((Boolean) c5328d.f63904n.invoke()).booleanValue()) {
                interfaceC6988n3.P(-2137524888);
                Object objA2 = interfaceC6988n3.A();
                if (objA2 == c0912a) {
                    objA2 = C4.f.h(null);
                    interfaceC6988n3.t(objA2);
                }
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA2;
                interfaceC6988n3.J();
                String id2 = item.getId();
                Attributes attributes2 = item.getAttributes();
                interfaceC6988n3.P(-2137509889);
                boolean zO2 = interfaceC6988n3.O(id2) | interfaceC6988n3.O(attributes2);
                Object objA3 = interfaceC6988n3.A();
                if (zO2 || objA3 == c0912a) {
                    objA3 = (String) c5328d.f63905o.invoke();
                    interfaceC6988n3.t(objA3);
                }
                interfaceC6988n3.J();
                F.a(n.f17007b.b(c5525w), H0.i.c(-1054966996, true, new C(c5328d, (String) objA3, interfaceC7000t0), interfaceC6988n3), interfaceC6988n3, 56);
                interfaceC6988n3.P(-2137470989);
                Object objA4 = interfaceC6988n3.A();
                if (objA4 == c0912a) {
                    objA4 = (Boolean) c5328d.f63907q.invoke();
                    interfaceC6988n3.t(objA4);
                }
                boolean zBooleanValue = ((Boolean) objA4).booleanValue();
                interfaceC6988n3.J();
                interfaceC6988n3.P(-2137467678);
                Object objA5 = interfaceC6988n3.A();
                if (objA5 == c0912a) {
                    objA5 = C4.f.h(Boolean.FALSE);
                    interfaceC6988n3.t(objA5);
                }
                InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA5;
                interfaceC6988n3.J();
                d dVar2 = (d) interfaceC7000t0.getValue();
                if (zBooleanValue && !((Boolean) interfaceC7000t1.getValue()).booleanValue() && dVar2 != null) {
                    Unit unit = Unit.f62964a;
                    interfaceC6988n3.P(-2137448185);
                    boolean zO3 = interfaceC6988n3.O(c5328d);
                    Object objA6 = interfaceC6988n3.A();
                    if (zO3 || objA6 == c0912a) {
                        objA6 = new D(c5328d, null);
                        interfaceC6988n3.t(objA6);
                    }
                    interfaceC6988n3.J();
                    V.g(unit, (p) objA6, interfaceC6988n3);
                    interfaceC6988n3.P(-2137441545);
                    boolean zO4 = interfaceC6988n3.O(c5328d);
                    Object objA7 = interfaceC6988n3.A();
                    if (zO4 || objA7 == c0912a) {
                        objA7 = new C3090d(c5328d, 3, interfaceC7000t1);
                        interfaceC6988n3.t(objA7);
                    }
                    interfaceC6988n3.J();
                    p220k7.i.a(dVar2, (a) objA7, c5525w2, q.s(interfaceC6988n3, R.string.tooltip_classical_description_artist), null, interfaceC6988n3, 0, 16);
                    interfaceC6988n3 = interfaceC6988n3;
                }
            }
            interfaceC6988n3.J();
            interfaceC6988n3.u();
        }
        return Unit.f62964a;
    }
}
