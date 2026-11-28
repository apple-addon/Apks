package Gd;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements Jg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f5299a = new b();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Ig.d<Gd.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f5300a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f5301b = Ig.c.a("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f5302c = Ig.c.a("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f5303d = Ig.c.a("hardware");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f5304e = Ig.c.a("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Ig.c f5305f = Ig.c.a("product");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Ig.c f5306g = Ig.c.a("osBuild");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Ig.c f5307h = Ig.c.a("manufacturer");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Ig.c f5308i = Ig.c.a("fingerprint");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Ig.c f5309j = Ig.c.a("locale");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final Ig.c f5310k = Ig.c.a("country");
        public static final Ig.c l = Ig.c.a("mccMnc");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final Ig.c f5311m = Ig.c.a("applicationBuild");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            Gd.a aVar = (Gd.a) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f5301b, aVar.l());
            eVar2.d(f5302c, aVar.i());
            eVar2.d(f5303d, aVar.e());
            eVar2.d(f5304e, aVar.c());
            eVar2.d(f5305f, aVar.k());
            eVar2.d(f5306g, aVar.j());
            eVar2.d(f5307h, aVar.g());
            eVar2.d(f5308i, aVar.d());
            eVar2.d(f5309j, aVar.f());
            eVar2.d(f5310k, aVar.b());
            eVar2.d(l, aVar.h());
            eVar2.d(f5311m, aVar.a());
        }
    }

    /* JADX INFO: renamed from: Gd.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0058b implements Ig.d<n> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0058b f5312a = new C0058b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f5313b = Ig.c.a("logRequest");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            eVar.d(f5313b, ((n) obj).a());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Ig.d<o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f5314a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f5315b = Ig.c.a("clientType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f5316c = Ig.c.a("androidClientInfo");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            o oVar = (o) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f5315b, oVar.b());
            eVar2.d(f5316c, oVar.a());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements Ig.d<p> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f5317a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f5318b = Ig.c.a("privacyContext");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f5319c = Ig.c.a("productIdOrigin");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            p pVar = (p) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f5318b, pVar.a());
            eVar2.d(f5319c, pVar.b());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements Ig.d<q> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f5320a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f5321b = Ig.c.a("clearBlob");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f5322c = Ig.c.a("encryptedBlob");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            q qVar = (q) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f5321b, qVar.a());
            eVar2.d(f5322c, qVar.b());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements Ig.d<r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f5323a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f5324b = Ig.c.a("originAssociatedProductId");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            eVar.d(f5324b, ((r) obj).a());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements Ig.d<s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f5325a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f5326b = Ig.c.a("prequest");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            eVar.d(f5326b, ((s) obj).a());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements Ig.d<t> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f5327a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f5328b = Ig.c.a("eventTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f5329c = Ig.c.a("eventCode");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f5330d = Ig.c.a("complianceData");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f5331e = Ig.c.a("eventUptimeMs");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Ig.c f5332f = Ig.c.a("sourceExtension");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Ig.c f5333g = Ig.c.a("sourceExtensionJsonProto3");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Ig.c f5334h = Ig.c.a("timezoneOffsetSeconds");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Ig.c f5335i = Ig.c.a("networkConnectionInfo");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Ig.c f5336j = Ig.c.a("experimentIds");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            t tVar = (t) obj;
            Ig.e eVar2 = eVar;
            eVar2.b(f5328b, tVar.c());
            eVar2.d(f5329c, tVar.b());
            eVar2.d(f5330d, tVar.a());
            eVar2.b(f5331e, tVar.d());
            eVar2.d(f5332f, tVar.g());
            eVar2.d(f5333g, tVar.h());
            eVar2.b(f5334h, tVar.i());
            eVar2.d(f5335i, tVar.f());
            eVar2.d(f5336j, tVar.e());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements Ig.d<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f5337a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f5338b = Ig.c.a("requestTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f5339c = Ig.c.a("requestUptimeMs");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f5340d = Ig.c.a("clientInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f5341e = Ig.c.a("logSource");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Ig.c f5342f = Ig.c.a("logSourceName");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Ig.c f5343g = Ig.c.a("logEvent");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Ig.c f5344h = Ig.c.a("qosTier");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            u uVar = (u) obj;
            Ig.e eVar2 = eVar;
            eVar2.b(f5338b, uVar.f());
            eVar2.b(f5339c, uVar.g());
            eVar2.d(f5340d, uVar.a());
            eVar2.d(f5341e, uVar.c());
            eVar2.d(f5342f, uVar.d());
            eVar2.d(f5343g, uVar.b());
            eVar2.d(f5344h, uVar.e());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements Ig.d<w> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f5345a = new j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f5346b = Ig.c.a("networkType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f5347c = Ig.c.a("mobileSubtype");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            w wVar = (w) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f5346b, wVar.b());
            eVar2.d(f5347c, wVar.a());
        }
    }

    @Override // Jg.a
    public final void configure(Jg.b<?> bVar) {
        C0058b c0058b = C0058b.f5312a;
        bVar.a(n.class, c0058b);
        bVar.a(Gd.d.class, c0058b);
        i iVar = i.f5337a;
        bVar.a(u.class, iVar);
        bVar.a(k.class, iVar);
        c cVar = c.f5314a;
        bVar.a(o.class, cVar);
        bVar.a(Gd.e.class, cVar);
        a aVar = a.f5300a;
        bVar.a(Gd.a.class, aVar);
        bVar.a(Gd.c.class, aVar);
        h hVar = h.f5327a;
        bVar.a(t.class, hVar);
        bVar.a(Gd.j.class, hVar);
        d dVar = d.f5317a;
        bVar.a(p.class, dVar);
        bVar.a(Gd.f.class, dVar);
        g gVar = g.f5325a;
        bVar.a(s.class, gVar);
        bVar.a(Gd.i.class, gVar);
        f fVar = f.f5323a;
        bVar.a(r.class, fVar);
        bVar.a(Gd.h.class, fVar);
        j jVar = j.f5345a;
        bVar.a(w.class, jVar);
        bVar.a(m.class, jVar);
        e eVar = e.f5320a;
        bVar.a(q.class, eVar);
        bVar.a(Gd.g.class, eVar);
    }
}
