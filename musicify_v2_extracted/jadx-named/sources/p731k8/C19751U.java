package p731k8;

import android.os.Bundle;
import bi.C10075n;
import bi.C10076o;
import com.apple.android.music.concerts.InterfaceC12265l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Ticket;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p010Aa.C0108n;
import p010Aa.C0109o;
import p032Ba.C0280C;
import p149Gj.C1715f;
import p151H0.C1852h;
import p151H0.C1853i;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5559T0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p389Sb.C5944R3;
import p389Sb.C6157v;
import p418U.C6509L;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p568bc.C9927l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21240s;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19751U implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ List<C0280C.d> f63803H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ InterfaceC21222a<Unit> f63804L;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC12265l f63805a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6509L f63806b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f63807c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC3945q f63808d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f63809e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21233l<MediaEntity, Unit> f63810f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21240s<String, LocalDateTime, LocalDateTime, ZoneId, String, Unit> f63811g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21233l<MediaEntity, Unit> f63812h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC21233l<MediaEntity, Unit> f63813j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3932d f63814k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC21237p<String, String, Unit> f63815l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f63816x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f63817y;

    /* JADX WARN: Multi-variable type inference failed */
    public C19751U(InterfaceC12265l interfaceC12265l, C6509L c6509l, InterfaceC25623t0<Boolean> interfaceC25623t0, InterfaceC3945q interfaceC3945q, InterfaceC21233l<? super String, Unit> interfaceC21233l, InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l2, InterfaceC21240s<? super String, ? super LocalDateTime, ? super LocalDateTime, ? super ZoneId, ? super String, Unit> interfaceC21240s, InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l3, InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l4, C3932d c3932d, InterfaceC21237p<? super String, ? super String, Unit> interfaceC21237p, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> interfaceC21238q, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> interfaceC21238q2, List<C0280C.d> list, InterfaceC21222a<Unit> interfaceC21222a) {
        this.f63805a = interfaceC12265l;
        this.f63806b = c6509l;
        this.f63807c = interfaceC25623t0;
        this.f63808d = interfaceC3945q;
        this.f63809e = interfaceC21233l;
        this.f63810f = interfaceC21233l2;
        this.f63811g = interfaceC21240s;
        this.f63812h = interfaceC21233l3;
        this.f63813j = interfaceC21233l4;
        this.f63814k = c3932d;
        this.f63815l = interfaceC21237p;
        this.f63816x = interfaceC21238q;
        this.f63817y = interfaceC21238q2;
        this.f63803H = list;
        this.f63804L = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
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
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            C5620q c5620q = C5620q.f19077a;
            C20704w c20704wM2927m = C1715f.m2927m(interfaceC25604n2);
            InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(aVar, c20704wM2927m, 0.0f, 6);
            final InterfaceC12265l interfaceC12265l = this.f63805a;
            InterfaceC12265l.c cVar = (InterfaceC12265l.c) interfaceC12265l;
            C19839t.m26326a(0, 0, interfaceC4280iM2925k, cVar.f44091e.getArtworkBGColor(), cVar.f44091e.getImageUrl(), interfaceC25604n2);
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(C1715f.m2925k(c5620q.m8229b(), c20704wM2927m, 0.0f, 6), "concert_details_lazy_column", interfaceC25604n2);
            C6157v.f20766a.getClass();
            C5559T0 c5559t0M8445e = C6157v.m8445e(false, 0.0f, interfaceC25604n2, C13449BR.showDescription, 3);
            C25519E1 c25519e1 = C5068n.f17224c;
            C5559T0 c5559t0M19299e = ExtensionsKt.m19299e(c5559t0M8445e, ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36370b, 0.0f, ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36370b, 0.0f, interfaceC25604n2, 10);
            interfaceC25604n2.mo31810P(-366074760);
            boolean zMo31797C = interfaceC25604n2.mo31797C(interfaceC12265l);
            final InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f63807c;
            boolean zMo31809O = zMo31797C | interfaceC25604n2.mo31809O(interfaceC25623t0);
            final InterfaceC3945q interfaceC3945q = this.f63808d;
            boolean zMo31797C2 = zMo31809O | interfaceC25604n2.mo31797C(interfaceC3945q);
            final InterfaceC21233l<String, Unit> interfaceC21233l = this.f63809e;
            boolean zMo31809O2 = zMo31797C2 | interfaceC25604n2.mo31809O(interfaceC21233l);
            final InterfaceC21233l<MediaEntity, Unit> interfaceC21233l2 = this.f63810f;
            boolean zMo31809O3 = zMo31809O2 | interfaceC25604n2.mo31809O(interfaceC21233l2);
            final InterfaceC21240s<String, LocalDateTime, LocalDateTime, ZoneId, String, Unit> interfaceC21240s = this.f63811g;
            boolean zMo31809O4 = zMo31809O3 | interfaceC25604n2.mo31809O(interfaceC21240s);
            final InterfaceC21233l<MediaEntity, Unit> interfaceC21233l3 = this.f63812h;
            boolean zMo31809O5 = zMo31809O4 | interfaceC25604n2.mo31809O(interfaceC21233l3);
            final InterfaceC21233l<MediaEntity, Unit> interfaceC21233l4 = this.f63813j;
            boolean zMo31809O6 = zMo31809O5 | interfaceC25604n2.mo31809O(interfaceC21233l4);
            final C3932d c3932d = this.f63814k;
            boolean zMo31797C3 = zMo31809O6 | interfaceC25604n2.mo31797C(c3932d);
            final InterfaceC21237p<String, String, Unit> interfaceC21237p = this.f63815l;
            boolean zMo31809O7 = zMo31797C3 | interfaceC25604n2.mo31809O(interfaceC21237p);
            final InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> interfaceC21238q = this.f63816x;
            boolean zMo31809O8 = zMo31809O7 | interfaceC25604n2.mo31809O(interfaceC21238q);
            final InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> interfaceC21238q2 = this.f63817y;
            boolean zMo31809O9 = zMo31809O8 | interfaceC25604n2.mo31809O(interfaceC21238q2);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O9 || objMo31795A == InterfaceC25604n.a.f87992a) {
                InterfaceC21233l interfaceC21233l5 = new InterfaceC21233l() { // from class: k8.E
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC21222a interfaceC21222a;
                        InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                        C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                        InterfaceC12265l interfaceC12265l2 = interfaceC12265l;
                        InterfaceC12265l.c cVar2 = (InterfaceC12265l.c) interfaceC12265l2;
                        MediaEntity mediaEntity = cVar2.f44094h;
                        char c10 = 3;
                        InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-1456466410, new C19710G(interfaceC12265l2), true), 3);
                        InterfaceC3945q interfaceC3945q2 = interfaceC3945q;
                        List<Ticket> list = cVar2.f44095i;
                        MediaEntity mediaEntity2 = cVar2.f44093g;
                        InterfaceC25623t0 interfaceC25623t1 = interfaceC25623t0;
                        InterfaceC21233l interfaceC21233l6 = interfaceC21233l;
                        InterfaceC21233l interfaceC21233l7 = interfaceC21233l2;
                        InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(513196863, new C19722K(list, mediaEntity2, interfaceC25623t1, interfaceC3945q2, interfaceC21233l6, interfaceC21233l7, mediaEntity, interfaceC12265l2), true), 3);
                        InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-1140740642, new C19728M(interfaceC12265l2, interfaceC21240s, interfaceC3945q2, interfaceC21233l3, interfaceC21233l6), true), 3);
                        C3932d c3932d2 = c3932d;
                        if (mediaEntity != null) {
                            InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-1971005541, new C19737P(mediaEntity, interfaceC21233l4, interfaceC21233l7, c3932d2), true), 3);
                        }
                        int i10 = 0;
                        for (Object obj2 : cVar2.f44099m) {
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                C10076o.m14396z();
                                throw null;
                            }
                            Pair pair = (Pair) obj2;
                            final String str = (String) pair.component1();
                            Relationship relationship = (Relationship) pair.component2();
                            MediaEntity[] entities = relationship.getEntities();
                            List listM14379m0 = entities != null ? C10075n.m14379m0(entities) : null;
                            final String href = relationship.getHref();
                            List list2 = listM14379m0;
                            if (list2 != null && !list2.isEmpty()) {
                                String title = relationship.getTitle();
                                if (href == null || href.length() == 0) {
                                    interfaceC21222a = null;
                                } else {
                                    final InterfaceC21237p interfaceC21237p2 = interfaceC21237p;
                                    interfaceC21222a = new InterfaceC21222a() { // from class: k8.F
                                        @Override // p803oi.InterfaceC21222a
                                        public final Object invoke() {
                                            interfaceC21237p2.invoke(str, href);
                                            return Unit.f64582a;
                                        }
                                    };
                                }
                                C5944R3.m8358a(LazyColumn, null, null, title, listM14379m0, str, null, 0, 0.0f, interfaceC21222a, new C0108n(interfaceC21238q, 3), new C0109o(interfaceC21238q2, 4), C13449BR.userName);
                            }
                            InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(1250771480, new C19745S(c3932d2, listM14379m0, str, i10, relationship), true), 3);
                            c10 = 3;
                            c3932d2 = c3932d2;
                            i10 = i11;
                        }
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(interfaceC21233l5);
                objMo31795A = interfaceC21233l5;
            }
            interfaceC25604n2.mo31804J();
            C6517c.m8768a(interfaceC4280iM19296b, this.f63806b, c5559t0M19299e, null, null, null, false, null, (InterfaceC21233l) objMo31795A, interfaceC25604n2, 0, 504);
            C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C1853i.m3073c(697343499, true, new C19748T(this.f63803H, this.f63804L), interfaceC25604n2), interfaceC25604n2, 56);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
