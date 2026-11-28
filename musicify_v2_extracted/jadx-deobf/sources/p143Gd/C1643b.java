package p143Gd;

import java.io.IOException;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;
import p208Jg.InterfaceC2919a;
import p208Jg.InterfaceC2920b;

/* JADX INFO: renamed from: Gd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1643b implements InterfaceC2919a {

    /* JADX INFO: renamed from: a */
    public static final C1643b f5338a = new C1643b();

    /* JADX INFO: renamed from: Gd.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC2399d<AbstractC1642a> {

        /* JADX INFO: renamed from: a */
        public static final a f5339a = new a();

        /* JADX INFO: renamed from: b */
        public static final C2398c f5340b = C2398c.m3771a("sdkVersion");

        /* JADX INFO: renamed from: c */
        public static final C2398c f5341c = C2398c.m3771a("model");

        /* JADX INFO: renamed from: d */
        public static final C2398c f5342d = C2398c.m3771a("hardware");

        /* JADX INFO: renamed from: e */
        public static final C2398c f5343e = C2398c.m3771a("device");

        /* JADX INFO: renamed from: f */
        public static final C2398c f5344f = C2398c.m3771a("product");

        /* JADX INFO: renamed from: g */
        public static final C2398c f5345g = C2398c.m3771a("osBuild");

        /* JADX INFO: renamed from: h */
        public static final C2398c f5346h = C2398c.m3771a("manufacturer");

        /* JADX INFO: renamed from: i */
        public static final C2398c f5347i = C2398c.m3771a("fingerprint");

        /* JADX INFO: renamed from: j */
        public static final C2398c f5348j = C2398c.m3771a("locale");

        /* JADX INFO: renamed from: k */
        public static final C2398c f5349k = C2398c.m3771a("country");

        /* JADX INFO: renamed from: l */
        public static final C2398c f5350l = C2398c.m3771a("mccMnc");

        /* JADX INFO: renamed from: m */
        public static final C2398c f5351m = C2398c.m3771a("applicationBuild");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC1642a abstractC1642a = (AbstractC1642a) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f5340b, abstractC1642a.mo2764l());
            interfaceC2400e2.mo3775d(f5341c, abstractC1642a.mo2761i());
            interfaceC2400e2.mo3775d(f5342d, abstractC1642a.mo2757e());
            interfaceC2400e2.mo3775d(f5343e, abstractC1642a.mo2755c());
            interfaceC2400e2.mo3775d(f5344f, abstractC1642a.mo2763k());
            interfaceC2400e2.mo3775d(f5345g, abstractC1642a.mo2762j());
            interfaceC2400e2.mo3775d(f5346h, abstractC1642a.mo2759g());
            interfaceC2400e2.mo3775d(f5347i, abstractC1642a.mo2756d());
            interfaceC2400e2.mo3775d(f5348j, abstractC1642a.mo2758f());
            interfaceC2400e2.mo3775d(f5349k, abstractC1642a.mo2754b());
            interfaceC2400e2.mo3775d(f5350l, abstractC1642a.mo2760h());
            interfaceC2400e2.mo3775d(f5351m, abstractC1642a.mo2753a());
        }
    }

    /* JADX INFO: renamed from: Gd.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC2399d<AbstractC1655n> {

        /* JADX INFO: renamed from: a */
        public static final b f5352a = new b();

        /* JADX INFO: renamed from: b */
        public static final C2398c f5353b = C2398c.m3771a("logRequest");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            interfaceC2400e.mo3775d(f5353b, ((AbstractC1655n) obj).mo2765a());
        }
    }

    /* JADX INFO: renamed from: Gd.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC2399d<AbstractC1656o> {

        /* JADX INFO: renamed from: a */
        public static final c f5354a = new c();

        /* JADX INFO: renamed from: b */
        public static final C2398c f5355b = C2398c.m3771a("clientType");

        /* JADX INFO: renamed from: c */
        public static final C2398c f5356c = C2398c.m3771a("androidClientInfo");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC1656o abstractC1656o = (AbstractC1656o) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f5355b, abstractC1656o.mo2767b());
            interfaceC2400e2.mo3775d(f5356c, abstractC1656o.mo2766a());
        }
    }

    /* JADX INFO: renamed from: Gd.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC2399d<AbstractC1657p> {

        /* JADX INFO: renamed from: a */
        public static final d f5357a = new d();

        /* JADX INFO: renamed from: b */
        public static final C2398c f5358b = C2398c.m3771a("privacyContext");

        /* JADX INFO: renamed from: c */
        public static final C2398c f5359c = C2398c.m3771a("productIdOrigin");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC1657p abstractC1657p = (AbstractC1657p) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f5358b, abstractC1657p.mo2768a());
            interfaceC2400e2.mo3775d(f5359c, abstractC1657p.mo2769b());
        }
    }

    /* JADX INFO: renamed from: Gd.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC2399d<AbstractC1658q> {

        /* JADX INFO: renamed from: a */
        public static final e f5360a = new e();

        /* JADX INFO: renamed from: b */
        public static final C2398c f5361b = C2398c.m3771a("clearBlob");

        /* JADX INFO: renamed from: c */
        public static final C2398c f5362c = C2398c.m3771a("encryptedBlob");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC1658q abstractC1658q = (AbstractC1658q) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f5361b, abstractC1658q.mo2770a());
            interfaceC2400e2.mo3775d(f5362c, abstractC1658q.mo2771b());
        }
    }

    /* JADX INFO: renamed from: Gd.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC2399d<AbstractC1659r> {

        /* JADX INFO: renamed from: a */
        public static final f f5363a = new f();

        /* JADX INFO: renamed from: b */
        public static final C2398c f5364b = C2398c.m3771a("originAssociatedProductId");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            interfaceC2400e.mo3775d(f5364b, ((AbstractC1659r) obj).mo2772a());
        }
    }

    /* JADX INFO: renamed from: Gd.b$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements InterfaceC2399d<AbstractC1660s> {

        /* JADX INFO: renamed from: a */
        public static final g f5365a = new g();

        /* JADX INFO: renamed from: b */
        public static final C2398c f5366b = C2398c.m3771a("prequest");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            interfaceC2400e.mo3775d(f5366b, ((AbstractC1660s) obj).mo2773a());
        }
    }

    /* JADX INFO: renamed from: Gd.b$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements InterfaceC2399d<AbstractC1661t> {

        /* JADX INFO: renamed from: a */
        public static final h f5367a = new h();

        /* JADX INFO: renamed from: b */
        public static final C2398c f5368b = C2398c.m3771a("eventTimeMs");

        /* JADX INFO: renamed from: c */
        public static final C2398c f5369c = C2398c.m3771a("eventCode");

        /* JADX INFO: renamed from: d */
        public static final C2398c f5370d = C2398c.m3771a("complianceData");

        /* JADX INFO: renamed from: e */
        public static final C2398c f5371e = C2398c.m3771a("eventUptimeMs");

        /* JADX INFO: renamed from: f */
        public static final C2398c f5372f = C2398c.m3771a("sourceExtension");

        /* JADX INFO: renamed from: g */
        public static final C2398c f5373g = C2398c.m3771a("sourceExtensionJsonProto3");

        /* JADX INFO: renamed from: h */
        public static final C2398c f5374h = C2398c.m3771a("timezoneOffsetSeconds");

        /* JADX INFO: renamed from: i */
        public static final C2398c f5375i = C2398c.m3771a("networkConnectionInfo");

        /* JADX INFO: renamed from: j */
        public static final C2398c f5376j = C2398c.m3771a("experimentIds");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC1661t abstractC1661t = (AbstractC1661t) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3773b(f5368b, abstractC1661t.mo2776c());
            interfaceC2400e2.mo3775d(f5369c, abstractC1661t.mo2775b());
            interfaceC2400e2.mo3775d(f5370d, abstractC1661t.mo2774a());
            interfaceC2400e2.mo3773b(f5371e, abstractC1661t.mo2777d());
            interfaceC2400e2.mo3775d(f5372f, abstractC1661t.mo2780g());
            interfaceC2400e2.mo3775d(f5373g, abstractC1661t.mo2781h());
            interfaceC2400e2.mo3773b(f5374h, abstractC1661t.mo2782i());
            interfaceC2400e2.mo3775d(f5375i, abstractC1661t.mo2779f());
            interfaceC2400e2.mo3775d(f5376j, abstractC1661t.mo2778e());
        }
    }

    /* JADX INFO: renamed from: Gd.b$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements InterfaceC2399d<AbstractC1662u> {

        /* JADX INFO: renamed from: a */
        public static final i f5377a = new i();

        /* JADX INFO: renamed from: b */
        public static final C2398c f5378b = C2398c.m3771a("requestTimeMs");

        /* JADX INFO: renamed from: c */
        public static final C2398c f5379c = C2398c.m3771a("requestUptimeMs");

        /* JADX INFO: renamed from: d */
        public static final C2398c f5380d = C2398c.m3771a("clientInfo");

        /* JADX INFO: renamed from: e */
        public static final C2398c f5381e = C2398c.m3771a("logSource");

        /* JADX INFO: renamed from: f */
        public static final C2398c f5382f = C2398c.m3771a("logSourceName");

        /* JADX INFO: renamed from: g */
        public static final C2398c f5383g = C2398c.m3771a("logEvent");

        /* JADX INFO: renamed from: h */
        public static final C2398c f5384h = C2398c.m3771a("qosTier");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC1662u abstractC1662u = (AbstractC1662u) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3773b(f5378b, abstractC1662u.mo2788f());
            interfaceC2400e2.mo3773b(f5379c, abstractC1662u.mo2789g());
            interfaceC2400e2.mo3775d(f5380d, abstractC1662u.mo2783a());
            interfaceC2400e2.mo3775d(f5381e, abstractC1662u.mo2785c());
            interfaceC2400e2.mo3775d(f5382f, abstractC1662u.mo2786d());
            interfaceC2400e2.mo3775d(f5383g, abstractC1662u.mo2784b());
            interfaceC2400e2.mo3775d(f5384h, abstractC1662u.mo2787e());
        }
    }

    /* JADX INFO: renamed from: Gd.b$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements InterfaceC2399d<AbstractC1664w> {

        /* JADX INFO: renamed from: a */
        public static final j f5385a = new j();

        /* JADX INFO: renamed from: b */
        public static final C2398c f5386b = C2398c.m3771a("networkType");

        /* JADX INFO: renamed from: c */
        public static final C2398c f5387c = C2398c.m3771a("mobileSubtype");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC1664w abstractC1664w = (AbstractC1664w) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f5386b, abstractC1664w.mo2792b());
            interfaceC2400e2.mo3775d(f5387c, abstractC1664w.mo2791a());
        }
    }

    @Override // p208Jg.InterfaceC2919a
    public final void configure(InterfaceC2920b<?> interfaceC2920b) {
        b bVar = b.f5352a;
        interfaceC2920b.mo4746a(AbstractC1655n.class, bVar);
        interfaceC2920b.mo4746a(C1645d.class, bVar);
        i iVar = i.f5377a;
        interfaceC2920b.mo4746a(AbstractC1662u.class, iVar);
        interfaceC2920b.mo4746a(C1652k.class, iVar);
        c cVar = c.f5354a;
        interfaceC2920b.mo4746a(AbstractC1656o.class, cVar);
        interfaceC2920b.mo4746a(C1646e.class, cVar);
        a aVar = a.f5339a;
        interfaceC2920b.mo4746a(AbstractC1642a.class, aVar);
        interfaceC2920b.mo4746a(C1644c.class, aVar);
        h hVar = h.f5367a;
        interfaceC2920b.mo4746a(AbstractC1661t.class, hVar);
        interfaceC2920b.mo4746a(C1651j.class, hVar);
        d dVar = d.f5357a;
        interfaceC2920b.mo4746a(AbstractC1657p.class, dVar);
        interfaceC2920b.mo4746a(C1647f.class, dVar);
        g gVar = g.f5365a;
        interfaceC2920b.mo4746a(AbstractC1660s.class, gVar);
        interfaceC2920b.mo4746a(C1650i.class, gVar);
        f fVar = f.f5363a;
        interfaceC2920b.mo4746a(AbstractC1659r.class, fVar);
        interfaceC2920b.mo4746a(C1649h.class, fVar);
        j jVar = j.f5385a;
        interfaceC2920b.mo4746a(AbstractC1664w.class, jVar);
        interfaceC2920b.mo4746a(C1654m.class, jVar);
        e eVar = e.f5360a;
        interfaceC2920b.mo4746a(AbstractC1658q.class, eVar);
        interfaceC2920b.mo4746a(C1648g.class, eVar);
    }
}
