package p501yg;

import Jg.a;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import java.io.IOException;

/* JADX INFO: renamed from: yg.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6921a implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C6921a f85288a = new C6921a();

    /* JADX INFO: renamed from: yg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0908a implements Ig.d<F.a.AbstractC0896a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0908a f85289a = new C0908a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85290b = Ig.c.a("arch");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85291c = Ig.c.a("libraryName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85292d = Ig.c.a("buildId");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.a.AbstractC0896a abstractC0896a = (F.a.AbstractC0896a) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f85290b, abstractC0896a.a());
            eVar2.d(f85291c, abstractC0896a.c());
            eVar2.d(f85292d, abstractC0896a.b());
        }
    }

    /* JADX INFO: renamed from: yg.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Ig.d<F.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f85293a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85294b = Ig.c.a("pid");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85295c = Ig.c.a("processName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85296d = Ig.c.a("reasonCode");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f85297e = Ig.c.a("importance");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Ig.c f85298f = Ig.c.a("pss");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Ig.c f85299g = Ig.c.a("rss");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Ig.c f85300h = Ig.c.a("timestamp");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Ig.c f85301i = Ig.c.a("traceFile");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Ig.c f85302j = Ig.c.a("buildIdMappingForArch");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.a aVar = (F.a) obj;
            Ig.e eVar2 = eVar;
            eVar2.c(f85294b, aVar.c());
            eVar2.d(f85295c, aVar.d());
            eVar2.c(f85296d, aVar.f());
            eVar2.c(f85297e, aVar.b());
            eVar2.b(f85298f, aVar.e());
            eVar2.b(f85299g, aVar.g());
            eVar2.b(f85300h, aVar.h());
            eVar2.d(f85301i, aVar.i());
            eVar2.d(f85302j, aVar.a());
        }
    }

    /* JADX INFO: renamed from: yg.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Ig.d<F.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f85303a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85304b = Ig.c.a("key");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85305c = Ig.c.a("value");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.c cVar = (F.c) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f85304b, cVar.a());
            eVar2.d(f85305c, cVar.b());
        }
    }

    /* JADX INFO: renamed from: yg.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements Ig.d<F> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f85306a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85307b = Ig.c.a("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85308c = Ig.c.a("gmpAppId");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85309d = Ig.c.a("platform");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f85310e = Ig.c.a("installationUuid");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Ig.c f85311f = Ig.c.a("firebaseInstallationId");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Ig.c f85312g = Ig.c.a("firebaseAuthenticationToken");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Ig.c f85313h = Ig.c.a("appQualitySessionId");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Ig.c f85314i = Ig.c.a("buildVersion");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Ig.c f85315j = Ig.c.a("displayVersion");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final Ig.c f85316k = Ig.c.a("session");
        public static final Ig.c l = Ig.c.a("ndkPayload");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final Ig.c f85317m = Ig.c.a("appExitInfo");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F f10 = (F) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f85307b, f10.k());
            eVar2.d(f85308c, f10.g());
            eVar2.c(f85309d, f10.j());
            eVar2.d(f85310e, f10.h());
            eVar2.d(f85311f, f10.f());
            eVar2.d(f85312g, f10.e());
            eVar2.d(f85313h, f10.b());
            eVar2.d(f85314i, f10.c());
            eVar2.d(f85315j, f10.d());
            eVar2.d(f85316k, f10.l());
            eVar2.d(l, f10.i());
            eVar2.d(f85317m, f10.a());
        }
    }

    /* JADX INFO: renamed from: yg.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements Ig.d<F.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f85318a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85319b = Ig.c.a("files");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85320c = Ig.c.a("orgId");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.d dVar = (F.d) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f85319b, dVar.a());
            eVar2.d(f85320c, dVar.b());
        }
    }

    /* JADX INFO: renamed from: yg.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements Ig.d<F.d.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f85321a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85322b = Ig.c.a("filename");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85323c = Ig.c.a("contents");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.d.a aVar = (F.d.a) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f85322b, aVar.b());
            eVar2.d(f85323c, aVar.a());
        }
    }

    /* JADX INFO: renamed from: yg.a$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements Ig.d<F.e.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f85324a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85325b = Ig.c.a(AMSStableIdentifier.COLUMN_IDENTIFIER);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85326c = Ig.c.a("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85327d = Ig.c.a("displayVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f85328e = Ig.c.a("organization");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Ig.c f85329f = Ig.c.a("installationUuid");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Ig.c f85330g = Ig.c.a("developmentPlatform");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Ig.c f85331h = Ig.c.a("developmentPlatformVersion");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e.a aVar = (F.e.a) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f85325b, aVar.d());
            eVar2.d(f85326c, aVar.g());
            eVar2.d(f85327d, aVar.c());
            eVar2.d(f85328e, aVar.f());
            eVar2.d(f85329f, aVar.e());
            eVar2.d(f85330g, aVar.a());
            eVar2.d(f85331h, aVar.b());
        }
    }

    /* JADX INFO: renamed from: yg.a$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements Ig.d<F.e.a.AbstractC0897a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f85332a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85333b = Ig.c.a("clsId");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            ((F.e.a.AbstractC0897a) obj).getClass();
            eVar.d(f85333b, null);
        }
    }

    /* JADX INFO: renamed from: yg.a$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements Ig.d<F.e.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f85334a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85335b = Ig.c.a("arch");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85336c = Ig.c.a("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85337d = Ig.c.a("cores");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f85338e = Ig.c.a("ram");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Ig.c f85339f = Ig.c.a("diskSpace");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Ig.c f85340g = Ig.c.a("simulator");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Ig.c f85341h = Ig.c.a("state");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Ig.c f85342i = Ig.c.a("manufacturer");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Ig.c f85343j = Ig.c.a("modelClass");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e.c cVar = (F.e.c) obj;
            Ig.e eVar2 = eVar;
            eVar2.c(f85335b, cVar.a());
            eVar2.d(f85336c, cVar.e());
            eVar2.c(f85337d, cVar.b());
            eVar2.b(f85338e, cVar.g());
            eVar2.b(f85339f, cVar.c());
            eVar2.e(f85340g, cVar.i());
            eVar2.c(f85341h, cVar.h());
            eVar2.d(f85342i, cVar.d());
            eVar2.d(f85343j, cVar.f());
        }
    }

    /* JADX INFO: renamed from: yg.a$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements Ig.d<F.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f85344a = new j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85345b = Ig.c.a("generator");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85346c = Ig.c.a(AMSStableIdentifier.COLUMN_IDENTIFIER);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85347d = Ig.c.a("appQualitySessionId");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f85348e = Ig.c.a("startedAt");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Ig.c f85349f = Ig.c.a("endedAt");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Ig.c f85350g = Ig.c.a("crashed");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Ig.c f85351h = Ig.c.a("app");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Ig.c f85352i = Ig.c.a("user");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Ig.c f85353j = Ig.c.a("os");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final Ig.c f85354k = Ig.c.a("device");
        public static final Ig.c l = Ig.c.a(RadioStation.Relationship.EVENTS);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final Ig.c f85355m = Ig.c.a("generatorType");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e eVar2 = (F.e) obj;
            Ig.e eVar3 = eVar;
            eVar3.d(f85345b, eVar2.f());
            eVar3.d(f85346c, eVar2.h().getBytes(F.f85287a));
            eVar3.d(f85347d, eVar2.b());
            eVar3.b(f85348e, eVar2.j());
            eVar3.d(f85349f, eVar2.d());
            eVar3.e(f85350g, eVar2.l());
            eVar3.d(f85351h, eVar2.a());
            eVar3.d(f85352i, eVar2.k());
            eVar3.d(f85353j, eVar2.i());
            eVar3.d(f85354k, eVar2.c());
            eVar3.d(l, eVar2.e());
            eVar3.c(f85355m, eVar2.g());
        }
    }

    /* JADX INFO: renamed from: yg.a$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements Ig.d<F.e.d.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f85356a = new k();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85357b = Ig.c.a("execution");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85358c = Ig.c.a("customAttributes");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85359d = Ig.c.a("internalKeys");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f85360e = Ig.c.a("background");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Ig.c f85361f = Ig.c.a("currentProcessDetails");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Ig.c f85362g = Ig.c.a("appProcessDetails");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Ig.c f85363h = Ig.c.a("uiOrientation");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e.d.a aVar = (F.e.d.a) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f85357b, aVar.e());
            eVar2.d(f85358c, aVar.d());
            eVar2.d(f85359d, aVar.f());
            eVar2.d(f85360e, aVar.b());
            eVar2.d(f85361f, aVar.c());
            eVar2.d(f85362g, aVar.a());
            eVar2.c(f85363h, aVar.g());
        }
    }

    /* JADX INFO: renamed from: yg.a$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l implements Ig.d<F.e.d.a.b.AbstractC0899a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f85364a = new l();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85365b = Ig.c.a("baseAddress");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85366c = Ig.c.a(PlayerConstants.KEY_PLAYBACK_ASSET_SIZE);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85367d = Ig.c.a("name");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f85368e = Ig.c.a("uuid");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e.d.a.b.AbstractC0899a abstractC0899a = (F.e.d.a.b.AbstractC0899a) obj;
            Ig.e eVar2 = eVar;
            eVar2.b(f85365b, abstractC0899a.a());
            eVar2.b(f85366c, abstractC0899a.c());
            eVar2.d(f85367d, abstractC0899a.b());
            String strD = abstractC0899a.d();
            eVar2.d(f85368e, strD != null ? strD.getBytes(F.f85287a) : null);
        }
    }

    /* JADX INFO: renamed from: yg.a$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements Ig.d<F.e.d.a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f85369a = new m();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85370b = Ig.c.a("threads");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85371c = Ig.c.a("exception");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85372d = Ig.c.a("appExitInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f85373e = Ig.c.a("signal");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Ig.c f85374f = Ig.c.a("binaries");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e.d.a.b bVar = (F.e.d.a.b) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f85370b, bVar.e());
            eVar2.d(f85371c, bVar.c());
            eVar2.d(f85372d, bVar.a());
            eVar2.d(f85373e, bVar.d());
            eVar2.d(f85374f, bVar.b());
        }
    }

    /* JADX INFO: renamed from: yg.a$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements Ig.d<F.e.d.a.b.AbstractC0900b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f85375a = new n();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85376b = Ig.c.a("type");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85377c = Ig.c.a("reason");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85378d = Ig.c.a("frames");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f85379e = Ig.c.a("causedBy");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Ig.c f85380f = Ig.c.a("overflowCount");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e.d.a.b.AbstractC0900b abstractC0900b = (F.e.d.a.b.AbstractC0900b) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f85376b, abstractC0900b.e());
            eVar2.d(f85377c, abstractC0900b.d());
            eVar2.d(f85378d, abstractC0900b.b());
            eVar2.d(f85379e, abstractC0900b.a());
            eVar2.c(f85380f, abstractC0900b.c());
        }
    }

    /* JADX INFO: renamed from: yg.a$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements Ig.d<F.e.d.a.b.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f85381a = new o();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85382b = Ig.c.a("name");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85383c = Ig.c.a("code");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85384d = Ig.c.a("address");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e.d.a.b.c cVar = (F.e.d.a.b.c) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f85382b, cVar.c());
            eVar2.d(f85383c, cVar.b());
            eVar2.b(f85384d, cVar.a());
        }
    }

    /* JADX INFO: renamed from: yg.a$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class p implements Ig.d<F.e.d.a.b.AbstractC0901d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p f85385a = new p();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85386b = Ig.c.a("name");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85387c = Ig.c.a("importance");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85388d = Ig.c.a("frames");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e.d.a.b.AbstractC0901d abstractC0901d = (F.e.d.a.b.AbstractC0901d) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f85386b, abstractC0901d.c());
            eVar2.c(f85387c, abstractC0901d.b());
            eVar2.d(f85388d, abstractC0901d.a());
        }
    }

    /* JADX INFO: renamed from: yg.a$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class q implements Ig.d<F.e.d.a.b.AbstractC0901d.AbstractC0902a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final q f85389a = new q();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85390b = Ig.c.a("pc");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85391c = Ig.c.a("symbol");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85392d = Ig.c.a("file");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f85393e = Ig.c.a("offset");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Ig.c f85394f = Ig.c.a("importance");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e.d.a.b.AbstractC0901d.AbstractC0902a abstractC0902a = (F.e.d.a.b.AbstractC0901d.AbstractC0902a) obj;
            Ig.e eVar2 = eVar;
            eVar2.b(f85390b, abstractC0902a.d());
            eVar2.d(f85391c, abstractC0902a.e());
            eVar2.d(f85392d, abstractC0902a.a());
            eVar2.b(f85393e, abstractC0902a.c());
            eVar2.c(f85394f, abstractC0902a.b());
        }
    }

    /* JADX INFO: renamed from: yg.a$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class r implements Ig.d<F.e.d.a.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f85395a = new r();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85396b = Ig.c.a("processName");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85397c = Ig.c.a("pid");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85398d = Ig.c.a("importance");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f85399e = Ig.c.a("defaultProcess");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e.d.a.c cVar = (F.e.d.a.c) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f85396b, cVar.c());
            eVar2.c(f85397c, cVar.b());
            eVar2.c(f85398d, cVar.a());
            eVar2.e(f85399e, cVar.d());
        }
    }

    /* JADX INFO: renamed from: yg.a$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class s implements Ig.d<F.e.d.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final s f85400a = new s();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85401b = Ig.c.a("batteryLevel");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85402c = Ig.c.a("batteryVelocity");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85403d = Ig.c.a("proximityOn");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f85404e = Ig.c.a("orientation");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Ig.c f85405f = Ig.c.a("ramUsed");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Ig.c f85406g = Ig.c.a("diskUsed");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e.d.c cVar = (F.e.d.c) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f85401b, cVar.a());
            eVar2.c(f85402c, cVar.b());
            eVar2.e(f85403d, cVar.f());
            eVar2.c(f85404e, cVar.d());
            eVar2.b(f85405f, cVar.e());
            eVar2.b(f85406g, cVar.c());
        }
    }

    /* JADX INFO: renamed from: yg.a$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class t implements Ig.d<F.e.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final t f85407a = new t();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85408b = Ig.c.a("timestamp");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85409c = Ig.c.a("type");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85410d = Ig.c.a("app");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f85411e = Ig.c.a("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Ig.c f85412f = Ig.c.a("log");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Ig.c f85413g = Ig.c.a("rollouts");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e.d dVar = (F.e.d) obj;
            Ig.e eVar2 = eVar;
            eVar2.b(f85408b, dVar.e());
            eVar2.d(f85409c, dVar.f());
            eVar2.d(f85410d, dVar.a());
            eVar2.d(f85411e, dVar.b());
            eVar2.d(f85412f, dVar.c());
            eVar2.d(f85413g, dVar.d());
        }
    }

    /* JADX INFO: renamed from: yg.a$u */
    /* JADX INFO: compiled from: MusicApp */
    public static final class u implements Ig.d<F.e.d.AbstractC0905d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final u f85414a = new u();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85415b = Ig.c.a(GetTracksResponseConstants.RESPONSE_KEY_CONTENT);

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            eVar.d(f85415b, ((F.e.d.AbstractC0905d) obj).a());
        }
    }

    /* JADX INFO: renamed from: yg.a$v */
    /* JADX INFO: compiled from: MusicApp */
    public static final class v implements Ig.d<F.e.d.AbstractC0906e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final v f85416a = new v();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85417b = Ig.c.a("rolloutVariant");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85418c = Ig.c.a("parameterKey");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85419d = Ig.c.a("parameterValue");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f85420e = Ig.c.a("templateVersion");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e.d.AbstractC0906e abstractC0906e = (F.e.d.AbstractC0906e) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f85417b, abstractC0906e.c());
            eVar2.d(f85418c, abstractC0906e.a());
            eVar2.d(f85419d, abstractC0906e.b());
            eVar2.b(f85420e, abstractC0906e.d());
        }
    }

    /* JADX INFO: renamed from: yg.a$w */
    /* JADX INFO: compiled from: MusicApp */
    public static final class w implements Ig.d<F.e.d.AbstractC0906e.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final w f85421a = new w();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85422b = Ig.c.a("rolloutId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85423c = Ig.c.a("variantId");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e.d.AbstractC0906e.b bVar = (F.e.d.AbstractC0906e.b) obj;
            Ig.e eVar2 = eVar;
            eVar2.d(f85422b, bVar.a());
            eVar2.d(f85423c, bVar.b());
        }
    }

    /* JADX INFO: renamed from: yg.a$x */
    /* JADX INFO: compiled from: MusicApp */
    public static final class x implements Ig.d<F.e.d.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final x f85424a = new x();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85425b = Ig.c.a("assignments");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            eVar.d(f85425b, ((F.e.d.f) obj).a());
        }
    }

    /* JADX INFO: renamed from: yg.a$y */
    /* JADX INFO: compiled from: MusicApp */
    public static final class y implements Ig.d<F.e.AbstractC0907e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y f85426a = new y();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85427b = Ig.c.a("platform");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ig.c f85428c = Ig.c.a("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Ig.c f85429d = Ig.c.a("buildVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Ig.c f85430e = Ig.c.a("jailbroken");

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            F.e.AbstractC0907e abstractC0907e = (F.e.AbstractC0907e) obj;
            Ig.e eVar2 = eVar;
            eVar2.c(f85427b, abstractC0907e.b());
            eVar2.d(f85428c, abstractC0907e.c());
            eVar2.d(f85429d, abstractC0907e.a());
            eVar2.e(f85430e, abstractC0907e.d());
        }
    }

    /* JADX INFO: renamed from: yg.a$z */
    /* JADX INFO: compiled from: MusicApp */
    public static final class z implements Ig.d<F.e.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final z f85431a = new z();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ig.c f85432b = Ig.c.a(AMSStableIdentifier.COLUMN_IDENTIFIER);

        @Override // Ig.a
        public final void encode(Object obj, Ig.e eVar) throws IOException {
            eVar.d(f85432b, ((F.e.f) obj).a());
        }
    }

    @Override // Jg.a
    public final void configure(Jg.b<?> bVar) {
        d dVar = d.f85306a;
        bVar.a(F.class, dVar);
        bVar.a(C6922b.class, dVar);
        j jVar = j.f85344a;
        bVar.a(F.e.class, jVar);
        bVar.a(p501yg.h.class, jVar);
        g gVar = g.f85324a;
        bVar.a(F.e.a.class, gVar);
        bVar.a(p501yg.i.class, gVar);
        h hVar = h.f85332a;
        bVar.a(F.e.a.AbstractC0897a.class, hVar);
        bVar.a(p501yg.j.class, hVar);
        z zVar = z.f85431a;
        bVar.a(F.e.f.class, zVar);
        bVar.a(A.class, zVar);
        y yVar = y.f85426a;
        bVar.a(F.e.AbstractC0907e.class, yVar);
        bVar.a(p501yg.z.class, yVar);
        i iVar = i.f85334a;
        bVar.a(F.e.c.class, iVar);
        bVar.a(p501yg.k.class, iVar);
        t tVar = t.f85407a;
        bVar.a(F.e.d.class, tVar);
        bVar.a(p501yg.l.class, tVar);
        k kVar = k.f85356a;
        bVar.a(F.e.d.a.class, kVar);
        bVar.a(p501yg.m.class, kVar);
        m mVar = m.f85369a;
        bVar.a(F.e.d.a.b.class, mVar);
        bVar.a(p501yg.n.class, mVar);
        p pVar = p.f85385a;
        bVar.a(F.e.d.a.b.AbstractC0901d.class, pVar);
        bVar.a(p501yg.r.class, pVar);
        q qVar = q.f85389a;
        bVar.a(F.e.d.a.b.AbstractC0901d.AbstractC0902a.class, qVar);
        bVar.a(p501yg.s.class, qVar);
        n nVar = n.f85375a;
        bVar.a(F.e.d.a.b.AbstractC0900b.class, nVar);
        bVar.a(p501yg.p.class, nVar);
        b bVar2 = b.f85293a;
        bVar.a(F.a.class, bVar2);
        bVar.a(C6923c.class, bVar2);
        C0908a c0908a = C0908a.f85289a;
        bVar.a(F.a.AbstractC0896a.class, c0908a);
        bVar.a(C6924d.class, c0908a);
        o oVar = o.f85381a;
        bVar.a(F.e.d.a.b.c.class, oVar);
        bVar.a(p501yg.q.class, oVar);
        l lVar = l.f85364a;
        bVar.a(F.e.d.a.b.AbstractC0899a.class, lVar);
        bVar.a(p501yg.o.class, lVar);
        c cVar = c.f85303a;
        bVar.a(F.c.class, cVar);
        bVar.a(C6925e.class, cVar);
        r rVar = r.f85395a;
        bVar.a(F.e.d.a.c.class, rVar);
        bVar.a(p501yg.t.class, rVar);
        s sVar = s.f85400a;
        bVar.a(F.e.d.c.class, sVar);
        bVar.a(p501yg.u.class, sVar);
        u uVar = u.f85414a;
        bVar.a(F.e.d.AbstractC0905d.class, uVar);
        bVar.a(p501yg.v.class, uVar);
        x xVar = x.f85424a;
        bVar.a(F.e.d.f.class, xVar);
        bVar.a(p501yg.y.class, xVar);
        v vVar = v.f85416a;
        bVar.a(F.e.d.AbstractC0906e.class, vVar);
        bVar.a(p501yg.w.class, vVar);
        w wVar = w.f85421a;
        bVar.a(F.e.d.AbstractC0906e.b.class, wVar);
        bVar.a(p501yg.x.class, wVar);
        e eVar = e.f85318a;
        bVar.a(F.d.class, eVar);
        bVar.a(C6926f.class, eVar);
        f fVar = f.f85321a;
        bVar.a(F.d.a.class, fVar);
        bVar.a(C6927g.class, fVar);
    }
}
