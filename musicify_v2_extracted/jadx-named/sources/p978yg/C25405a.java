package p978yg;

import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import java.io.IOException;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;
import p208Jg.InterfaceC2919a;
import p208Jg.InterfaceC2920b;

/* JADX INFO: renamed from: yg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25405a implements InterfaceC2919a {

    /* JADX INFO: renamed from: a */
    public static final C25405a f87183a = new C25405a();

    /* JADX INFO: renamed from: yg.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC2399d<AbstractC25403F.a.AbstractC26292a> {

        /* JADX INFO: renamed from: a */
        public static final a f87184a = new a();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87185b = C2398c.m3771a("arch");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87186c = C2398c.m3771a("libraryName");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87187d = C2398c.m3771a("buildId");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.a.AbstractC26292a abstractC26292a = (AbstractC25403F.a.AbstractC26292a) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87185b, abstractC26292a.mo31460a());
            interfaceC2400e2.mo3775d(f87186c, abstractC26292a.mo31462c());
            interfaceC2400e2.mo3775d(f87187d, abstractC26292a.mo31461b());
        }
    }

    /* JADX INFO: renamed from: yg.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC2399d<AbstractC25403F.a> {

        /* JADX INFO: renamed from: a */
        public static final b f87188a = new b();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87189b = C2398c.m3771a("pid");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87190c = C2398c.m3771a("processName");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87191d = C2398c.m3771a("reasonCode");

        /* JADX INFO: renamed from: e */
        public static final C2398c f87192e = C2398c.m3771a("importance");

        /* JADX INFO: renamed from: f */
        public static final C2398c f87193f = C2398c.m3771a("pss");

        /* JADX INFO: renamed from: g */
        public static final C2398c f87194g = C2398c.m3771a("rss");

        /* JADX INFO: renamed from: h */
        public static final C2398c f87195h = C2398c.m3771a("timestamp");

        /* JADX INFO: renamed from: i */
        public static final C2398c f87196i = C2398c.m3771a("traceFile");

        /* JADX INFO: renamed from: j */
        public static final C2398c f87197j = C2398c.m3771a("buildIdMappingForArch");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.a aVar = (AbstractC25403F.a) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3774c(f87189b, aVar.mo31453c());
            interfaceC2400e2.mo3775d(f87190c, aVar.mo31454d());
            interfaceC2400e2.mo3774c(f87191d, aVar.mo31456f());
            interfaceC2400e2.mo3774c(f87192e, aVar.mo31452b());
            interfaceC2400e2.mo3773b(f87193f, aVar.mo31455e());
            interfaceC2400e2.mo3773b(f87194g, aVar.mo31457g());
            interfaceC2400e2.mo3773b(f87195h, aVar.mo31458h());
            interfaceC2400e2.mo3775d(f87196i, aVar.mo31459i());
            interfaceC2400e2.mo3775d(f87197j, aVar.mo31451a());
        }
    }

    /* JADX INFO: renamed from: yg.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC2399d<AbstractC25403F.c> {

        /* JADX INFO: renamed from: a */
        public static final c f87198a = new c();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87199b = C2398c.m3771a("key");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87200c = C2398c.m3771a("value");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.c cVar = (AbstractC25403F.c) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87199b, cVar.mo31463a());
            interfaceC2400e2.mo3775d(f87200c, cVar.mo31464b());
        }
    }

    /* JADX INFO: renamed from: yg.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC2399d<AbstractC25403F> {

        /* JADX INFO: renamed from: a */
        public static final d f87201a = new d();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87202b = C2398c.m3771a("sdkVersion");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87203c = C2398c.m3771a("gmpAppId");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87204d = C2398c.m3771a("platform");

        /* JADX INFO: renamed from: e */
        public static final C2398c f87205e = C2398c.m3771a("installationUuid");

        /* JADX INFO: renamed from: f */
        public static final C2398c f87206f = C2398c.m3771a("firebaseInstallationId");

        /* JADX INFO: renamed from: g */
        public static final C2398c f87207g = C2398c.m3771a("firebaseAuthenticationToken");

        /* JADX INFO: renamed from: h */
        public static final C2398c f87208h = C2398c.m3771a("appQualitySessionId");

        /* JADX INFO: renamed from: i */
        public static final C2398c f87209i = C2398c.m3771a("buildVersion");

        /* JADX INFO: renamed from: j */
        public static final C2398c f87210j = C2398c.m3771a("displayVersion");

        /* JADX INFO: renamed from: k */
        public static final C2398c f87211k = C2398c.m3771a("session");

        /* JADX INFO: renamed from: l */
        public static final C2398c f87212l = C2398c.m3771a("ndkPayload");

        /* JADX INFO: renamed from: m */
        public static final C2398c f87213m = C2398c.m3771a("appExitInfo");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F abstractC25403F = (AbstractC25403F) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87202b, abstractC25403F.mo31446k());
            interfaceC2400e2.mo3775d(f87203c, abstractC25403F.mo31442g());
            interfaceC2400e2.mo3774c(f87204d, abstractC25403F.mo31445j());
            interfaceC2400e2.mo3775d(f87205e, abstractC25403F.mo31443h());
            interfaceC2400e2.mo3775d(f87206f, abstractC25403F.mo31441f());
            interfaceC2400e2.mo3775d(f87207g, abstractC25403F.mo31440e());
            interfaceC2400e2.mo3775d(f87208h, abstractC25403F.mo31437b());
            interfaceC2400e2.mo3775d(f87209i, abstractC25403F.mo31438c());
            interfaceC2400e2.mo3775d(f87210j, abstractC25403F.mo31439d());
            interfaceC2400e2.mo3775d(f87211k, abstractC25403F.mo31447l());
            interfaceC2400e2.mo3775d(f87212l, abstractC25403F.mo31444i());
            interfaceC2400e2.mo3775d(f87213m, abstractC25403F.mo31436a());
        }
    }

    /* JADX INFO: renamed from: yg.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC2399d<AbstractC25403F.d> {

        /* JADX INFO: renamed from: a */
        public static final e f87214a = new e();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87215b = C2398c.m3771a("files");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87216c = C2398c.m3771a("orgId");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.d dVar = (AbstractC25403F.d) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87215b, dVar.mo31465a());
            interfaceC2400e2.mo3775d(f87216c, dVar.mo31466b());
        }
    }

    /* JADX INFO: renamed from: yg.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC2399d<AbstractC25403F.d.a> {

        /* JADX INFO: renamed from: a */
        public static final f f87217a = new f();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87218b = C2398c.m3771a("filename");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87219c = C2398c.m3771a("contents");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.d.a aVar = (AbstractC25403F.d.a) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87218b, aVar.mo31468b());
            interfaceC2400e2.mo3775d(f87219c, aVar.mo31467a());
        }
    }

    /* JADX INFO: renamed from: yg.a$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements InterfaceC2399d<AbstractC25403F.e.a> {

        /* JADX INFO: renamed from: a */
        public static final g f87220a = new g();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87221b = C2398c.m3771a(AMSStableIdentifier.COLUMN_IDENTIFIER);

        /* JADX INFO: renamed from: c */
        public static final C2398c f87222c = C2398c.m3771a("version");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87223d = C2398c.m3771a("displayVersion");

        /* JADX INFO: renamed from: e */
        public static final C2398c f87224e = C2398c.m3771a("organization");

        /* JADX INFO: renamed from: f */
        public static final C2398c f87225f = C2398c.m3771a("installationUuid");

        /* JADX INFO: renamed from: g */
        public static final C2398c f87226g = C2398c.m3771a("developmentPlatform");

        /* JADX INFO: renamed from: h */
        public static final C2398c f87227h = C2398c.m3771a("developmentPlatformVersion");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e.a aVar = (AbstractC25403F.e.a) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87221b, aVar.mo31485d());
            interfaceC2400e2.mo3775d(f87222c, aVar.mo31488g());
            interfaceC2400e2.mo3775d(f87223d, aVar.mo31484c());
            interfaceC2400e2.mo3775d(f87224e, aVar.mo31487f());
            interfaceC2400e2.mo3775d(f87225f, aVar.mo31486e());
            interfaceC2400e2.mo3775d(f87226g, aVar.mo31482a());
            interfaceC2400e2.mo3775d(f87227h, aVar.mo31483b());
        }
    }

    /* JADX INFO: renamed from: yg.a$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements InterfaceC2399d<AbstractC25403F.e.a.AbstractC26293a> {

        /* JADX INFO: renamed from: a */
        public static final h f87228a = new h();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87229b = C2398c.m3771a("clsId");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            ((AbstractC25403F.e.a.AbstractC26293a) obj).getClass();
            interfaceC2400e.mo3775d(f87229b, null);
        }
    }

    /* JADX INFO: renamed from: yg.a$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements InterfaceC2399d<AbstractC25403F.e.c> {

        /* JADX INFO: renamed from: a */
        public static final i f87230a = new i();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87231b = C2398c.m3771a("arch");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87232c = C2398c.m3771a("model");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87233d = C2398c.m3771a("cores");

        /* JADX INFO: renamed from: e */
        public static final C2398c f87234e = C2398c.m3771a("ram");

        /* JADX INFO: renamed from: f */
        public static final C2398c f87235f = C2398c.m3771a("diskSpace");

        /* JADX INFO: renamed from: g */
        public static final C2398c f87236g = C2398c.m3771a("simulator");

        /* JADX INFO: renamed from: h */
        public static final C2398c f87237h = C2398c.m3771a("state");

        /* JADX INFO: renamed from: i */
        public static final C2398c f87238i = C2398c.m3771a("manufacturer");

        /* JADX INFO: renamed from: j */
        public static final C2398c f87239j = C2398c.m3771a("modelClass");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e.c cVar = (AbstractC25403F.e.c) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3774c(f87231b, cVar.mo31489a());
            interfaceC2400e2.mo3775d(f87232c, cVar.mo31493e());
            interfaceC2400e2.mo3774c(f87233d, cVar.mo31490b());
            interfaceC2400e2.mo3773b(f87234e, cVar.mo31495g());
            interfaceC2400e2.mo3773b(f87235f, cVar.mo31491c());
            interfaceC2400e2.mo3776e(f87236g, cVar.mo31497i());
            interfaceC2400e2.mo3774c(f87237h, cVar.mo31496h());
            interfaceC2400e2.mo3775d(f87238i, cVar.mo31492d());
            interfaceC2400e2.mo3775d(f87239j, cVar.mo31494f());
        }
    }

    /* JADX INFO: renamed from: yg.a$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements InterfaceC2399d<AbstractC25403F.e> {

        /* JADX INFO: renamed from: a */
        public static final j f87240a = new j();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87241b = C2398c.m3771a("generator");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87242c = C2398c.m3771a(AMSStableIdentifier.COLUMN_IDENTIFIER);

        /* JADX INFO: renamed from: d */
        public static final C2398c f87243d = C2398c.m3771a("appQualitySessionId");

        /* JADX INFO: renamed from: e */
        public static final C2398c f87244e = C2398c.m3771a("startedAt");

        /* JADX INFO: renamed from: f */
        public static final C2398c f87245f = C2398c.m3771a("endedAt");

        /* JADX INFO: renamed from: g */
        public static final C2398c f87246g = C2398c.m3771a("crashed");

        /* JADX INFO: renamed from: h */
        public static final C2398c f87247h = C2398c.m3771a("app");

        /* JADX INFO: renamed from: i */
        public static final C2398c f87248i = C2398c.m3771a("user");

        /* JADX INFO: renamed from: j */
        public static final C2398c f87249j = C2398c.m3771a("os");

        /* JADX INFO: renamed from: k */
        public static final C2398c f87250k = C2398c.m3771a("device");

        /* JADX INFO: renamed from: l */
        public static final C2398c f87251l = C2398c.m3771a(RadioStation.Relationship.EVENTS);

        /* JADX INFO: renamed from: m */
        public static final C2398c f87252m = C2398c.m3771a("generatorType");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e eVar = (AbstractC25403F.e) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87241b, eVar.mo31474f());
            interfaceC2400e2.mo3775d(f87242c, eVar.mo31476h().getBytes(AbstractC25403F.f87182a));
            interfaceC2400e2.mo3775d(f87243d, eVar.mo31470b());
            interfaceC2400e2.mo3773b(f87244e, eVar.mo31478j());
            interfaceC2400e2.mo3775d(f87245f, eVar.mo31472d());
            interfaceC2400e2.mo3776e(f87246g, eVar.mo31480l());
            interfaceC2400e2.mo3775d(f87247h, eVar.mo31469a());
            interfaceC2400e2.mo3775d(f87248i, eVar.mo31479k());
            interfaceC2400e2.mo3775d(f87249j, eVar.mo31477i());
            interfaceC2400e2.mo3775d(f87250k, eVar.mo31471c());
            interfaceC2400e2.mo3775d(f87251l, eVar.mo31473e());
            interfaceC2400e2.mo3774c(f87252m, eVar.mo31475g());
        }
    }

    /* JADX INFO: renamed from: yg.a$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements InterfaceC2399d<AbstractC25403F.e.d.a> {

        /* JADX INFO: renamed from: a */
        public static final k f87253a = new k();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87254b = C2398c.m3771a("execution");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87255c = C2398c.m3771a("customAttributes");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87256d = C2398c.m3771a("internalKeys");

        /* JADX INFO: renamed from: e */
        public static final C2398c f87257e = C2398c.m3771a("background");

        /* JADX INFO: renamed from: f */
        public static final C2398c f87258f = C2398c.m3771a("currentProcessDetails");

        /* JADX INFO: renamed from: g */
        public static final C2398c f87259g = C2398c.m3771a("appProcessDetails");

        /* JADX INFO: renamed from: h */
        public static final C2398c f87260h = C2398c.m3771a("uiOrientation");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e.d.a aVar = (AbstractC25403F.e.d.a) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87254b, aVar.mo31508e());
            interfaceC2400e2.mo3775d(f87255c, aVar.mo31507d());
            interfaceC2400e2.mo3775d(f87256d, aVar.mo31509f());
            interfaceC2400e2.mo3775d(f87257e, aVar.mo31505b());
            interfaceC2400e2.mo3775d(f87258f, aVar.mo31506c());
            interfaceC2400e2.mo3775d(f87259g, aVar.mo31504a());
            interfaceC2400e2.mo3774c(f87260h, aVar.mo31510g());
        }
    }

    /* JADX INFO: renamed from: yg.a$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l implements InterfaceC2399d<AbstractC25403F.e.d.a.b.AbstractC26295a> {

        /* JADX INFO: renamed from: a */
        public static final l f87261a = new l();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87262b = C2398c.m3771a("baseAddress");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87263c = C2398c.m3771a(PlayerConstants.KEY_PLAYBACK_ASSET_SIZE);

        /* JADX INFO: renamed from: d */
        public static final C2398c f87264d = C2398c.m3771a("name");

        /* JADX INFO: renamed from: e */
        public static final C2398c f87265e = C2398c.m3771a("uuid");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e.d.a.b.AbstractC26295a abstractC26295a = (AbstractC25403F.e.d.a.b.AbstractC26295a) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3773b(f87262b, abstractC26295a.mo31517a());
            interfaceC2400e2.mo3773b(f87263c, abstractC26295a.mo31519c());
            interfaceC2400e2.mo3775d(f87264d, abstractC26295a.mo31518b());
            String strMo31520d = abstractC26295a.mo31520d();
            interfaceC2400e2.mo3775d(f87265e, strMo31520d != null ? strMo31520d.getBytes(AbstractC25403F.f87182a) : null);
        }
    }

    /* JADX INFO: renamed from: yg.a$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements InterfaceC2399d<AbstractC25403F.e.d.a.b> {

        /* JADX INFO: renamed from: a */
        public static final m f87266a = new m();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87267b = C2398c.m3771a("threads");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87268c = C2398c.m3771a("exception");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87269d = C2398c.m3771a("appExitInfo");

        /* JADX INFO: renamed from: e */
        public static final C2398c f87270e = C2398c.m3771a("signal");

        /* JADX INFO: renamed from: f */
        public static final C2398c f87271f = C2398c.m3771a("binaries");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e.d.a.b bVar = (AbstractC25403F.e.d.a.b) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87267b, bVar.mo31516e());
            interfaceC2400e2.mo3775d(f87268c, bVar.mo31514c());
            interfaceC2400e2.mo3775d(f87269d, bVar.mo31512a());
            interfaceC2400e2.mo3775d(f87270e, bVar.mo31515d());
            interfaceC2400e2.mo3775d(f87271f, bVar.mo31513b());
        }
    }

    /* JADX INFO: renamed from: yg.a$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements InterfaceC2399d<AbstractC25403F.e.d.a.b.AbstractC26296b> {

        /* JADX INFO: renamed from: a */
        public static final n f87272a = new n();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87273b = C2398c.m3771a("type");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87274c = C2398c.m3771a("reason");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87275d = C2398c.m3771a("frames");

        /* JADX INFO: renamed from: e */
        public static final C2398c f87276e = C2398c.m3771a("causedBy");

        /* JADX INFO: renamed from: f */
        public static final C2398c f87277f = C2398c.m3771a("overflowCount");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e.d.a.b.AbstractC26296b abstractC26296b = (AbstractC25403F.e.d.a.b.AbstractC26296b) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87273b, abstractC26296b.mo31525e());
            interfaceC2400e2.mo3775d(f87274c, abstractC26296b.mo31524d());
            interfaceC2400e2.mo3775d(f87275d, abstractC26296b.mo31522b());
            interfaceC2400e2.mo3775d(f87276e, abstractC26296b.mo31521a());
            interfaceC2400e2.mo3774c(f87277f, abstractC26296b.mo31523c());
        }
    }

    /* JADX INFO: renamed from: yg.a$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements InterfaceC2399d<AbstractC25403F.e.d.a.b.c> {

        /* JADX INFO: renamed from: a */
        public static final o f87278a = new o();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87279b = C2398c.m3771a("name");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87280c = C2398c.m3771a("code");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87281d = C2398c.m3771a("address");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e.d.a.b.c cVar = (AbstractC25403F.e.d.a.b.c) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87279b, cVar.mo31528c());
            interfaceC2400e2.mo3775d(f87280c, cVar.mo31527b());
            interfaceC2400e2.mo3773b(f87281d, cVar.mo31526a());
        }
    }

    /* JADX INFO: renamed from: yg.a$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class p implements InterfaceC2399d<AbstractC25403F.e.d.a.b.AbstractC26297d> {

        /* JADX INFO: renamed from: a */
        public static final p f87282a = new p();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87283b = C2398c.m3771a("name");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87284c = C2398c.m3771a("importance");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87285d = C2398c.m3771a("frames");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e.d.a.b.AbstractC26297d abstractC26297d = (AbstractC25403F.e.d.a.b.AbstractC26297d) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87283b, abstractC26297d.mo31531c());
            interfaceC2400e2.mo3774c(f87284c, abstractC26297d.mo31530b());
            interfaceC2400e2.mo3775d(f87285d, abstractC26297d.mo31529a());
        }
    }

    /* JADX INFO: renamed from: yg.a$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class q implements InterfaceC2399d<AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a> {

        /* JADX INFO: renamed from: a */
        public static final q f87286a = new q();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87287b = C2398c.m3771a("pc");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87288c = C2398c.m3771a("symbol");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87289d = C2398c.m3771a("file");

        /* JADX INFO: renamed from: e */
        public static final C2398c f87290e = C2398c.m3771a("offset");

        /* JADX INFO: renamed from: f */
        public static final C2398c f87291f = C2398c.m3771a("importance");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a abstractC26298a = (AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3773b(f87287b, abstractC26298a.mo31535d());
            interfaceC2400e2.mo3775d(f87288c, abstractC26298a.mo31536e());
            interfaceC2400e2.mo3775d(f87289d, abstractC26298a.mo31532a());
            interfaceC2400e2.mo3773b(f87290e, abstractC26298a.mo31534c());
            interfaceC2400e2.mo3774c(f87291f, abstractC26298a.mo31533b());
        }
    }

    /* JADX INFO: renamed from: yg.a$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class r implements InterfaceC2399d<AbstractC25403F.e.d.a.c> {

        /* JADX INFO: renamed from: a */
        public static final r f87292a = new r();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87293b = C2398c.m3771a("processName");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87294c = C2398c.m3771a("pid");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87295d = C2398c.m3771a("importance");

        /* JADX INFO: renamed from: e */
        public static final C2398c f87296e = C2398c.m3771a("defaultProcess");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e.d.a.c cVar = (AbstractC25403F.e.d.a.c) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87293b, cVar.mo31539c());
            interfaceC2400e2.mo3774c(f87294c, cVar.mo31538b());
            interfaceC2400e2.mo3774c(f87295d, cVar.mo31537a());
            interfaceC2400e2.mo3776e(f87296e, cVar.mo31540d());
        }
    }

    /* JADX INFO: renamed from: yg.a$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class s implements InterfaceC2399d<AbstractC25403F.e.d.c> {

        /* JADX INFO: renamed from: a */
        public static final s f87297a = new s();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87298b = C2398c.m3771a("batteryLevel");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87299c = C2398c.m3771a("batteryVelocity");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87300d = C2398c.m3771a("proximityOn");

        /* JADX INFO: renamed from: e */
        public static final C2398c f87301e = C2398c.m3771a("orientation");

        /* JADX INFO: renamed from: f */
        public static final C2398c f87302f = C2398c.m3771a("ramUsed");

        /* JADX INFO: renamed from: g */
        public static final C2398c f87303g = C2398c.m3771a("diskUsed");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e.d.c cVar = (AbstractC25403F.e.d.c) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87298b, cVar.mo31541a());
            interfaceC2400e2.mo3774c(f87299c, cVar.mo31542b());
            interfaceC2400e2.mo3776e(f87300d, cVar.mo31546f());
            interfaceC2400e2.mo3774c(f87301e, cVar.mo31544d());
            interfaceC2400e2.mo3773b(f87302f, cVar.mo31545e());
            interfaceC2400e2.mo3773b(f87303g, cVar.mo31543c());
        }
    }

    /* JADX INFO: renamed from: yg.a$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class t implements InterfaceC2399d<AbstractC25403F.e.d> {

        /* JADX INFO: renamed from: a */
        public static final t f87304a = new t();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87305b = C2398c.m3771a("timestamp");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87306c = C2398c.m3771a("type");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87307d = C2398c.m3771a("app");

        /* JADX INFO: renamed from: e */
        public static final C2398c f87308e = C2398c.m3771a("device");

        /* JADX INFO: renamed from: f */
        public static final C2398c f87309f = C2398c.m3771a("log");

        /* JADX INFO: renamed from: g */
        public static final C2398c f87310g = C2398c.m3771a("rollouts");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e.d dVar = (AbstractC25403F.e.d) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3773b(f87305b, dVar.mo31502e());
            interfaceC2400e2.mo3775d(f87306c, dVar.mo31503f());
            interfaceC2400e2.mo3775d(f87307d, dVar.mo31498a());
            interfaceC2400e2.mo3775d(f87308e, dVar.mo31499b());
            interfaceC2400e2.mo3775d(f87309f, dVar.mo31500c());
            interfaceC2400e2.mo3775d(f87310g, dVar.mo31501d());
        }
    }

    /* JADX INFO: renamed from: yg.a$u */
    /* JADX INFO: compiled from: MusicApp */
    public static final class u implements InterfaceC2399d<AbstractC25403F.e.d.AbstractC26301d> {

        /* JADX INFO: renamed from: a */
        public static final u f87311a = new u();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87312b = C2398c.m3771a(GetTracksResponseConstants.RESPONSE_KEY_CONTENT);

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            interfaceC2400e.mo3775d(f87312b, ((AbstractC25403F.e.d.AbstractC26301d) obj).mo31547a());
        }
    }

    /* JADX INFO: renamed from: yg.a$v */
    /* JADX INFO: compiled from: MusicApp */
    public static final class v implements InterfaceC2399d<AbstractC25403F.e.d.AbstractC26302e> {

        /* JADX INFO: renamed from: a */
        public static final v f87313a = new v();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87314b = C2398c.m3771a("rolloutVariant");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87315c = C2398c.m3771a("parameterKey");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87316d = C2398c.m3771a("parameterValue");

        /* JADX INFO: renamed from: e */
        public static final C2398c f87317e = C2398c.m3771a("templateVersion");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e.d.AbstractC26302e abstractC26302e = (AbstractC25403F.e.d.AbstractC26302e) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87314b, abstractC26302e.mo31550c());
            interfaceC2400e2.mo3775d(f87315c, abstractC26302e.mo31548a());
            interfaceC2400e2.mo3775d(f87316d, abstractC26302e.mo31549b());
            interfaceC2400e2.mo3773b(f87317e, abstractC26302e.mo31551d());
        }
    }

    /* JADX INFO: renamed from: yg.a$w */
    /* JADX INFO: compiled from: MusicApp */
    public static final class w implements InterfaceC2399d<AbstractC25403F.e.d.AbstractC26302e.b> {

        /* JADX INFO: renamed from: a */
        public static final w f87318a = new w();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87319b = C2398c.m3771a("rolloutId");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87320c = C2398c.m3771a("variantId");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e.d.AbstractC26302e.b bVar = (AbstractC25403F.e.d.AbstractC26302e.b) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3775d(f87319b, bVar.mo31552a());
            interfaceC2400e2.mo3775d(f87320c, bVar.mo31553b());
        }
    }

    /* JADX INFO: renamed from: yg.a$x */
    /* JADX INFO: compiled from: MusicApp */
    public static final class x implements InterfaceC2399d<AbstractC25403F.e.d.f> {

        /* JADX INFO: renamed from: a */
        public static final x f87321a = new x();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87322b = C2398c.m3771a("assignments");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            interfaceC2400e.mo3775d(f87322b, ((AbstractC25403F.e.d.f) obj).mo31554a());
        }
    }

    /* JADX INFO: renamed from: yg.a$y */
    /* JADX INFO: compiled from: MusicApp */
    public static final class y implements InterfaceC2399d<AbstractC25403F.e.AbstractC26303e> {

        /* JADX INFO: renamed from: a */
        public static final y f87323a = new y();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87324b = C2398c.m3771a("platform");

        /* JADX INFO: renamed from: c */
        public static final C2398c f87325c = C2398c.m3771a("version");

        /* JADX INFO: renamed from: d */
        public static final C2398c f87326d = C2398c.m3771a("buildVersion");

        /* JADX INFO: renamed from: e */
        public static final C2398c f87327e = C2398c.m3771a("jailbroken");

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            AbstractC25403F.e.AbstractC26303e abstractC26303e = (AbstractC25403F.e.AbstractC26303e) obj;
            InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
            interfaceC2400e2.mo3774c(f87324b, abstractC26303e.mo31556b());
            interfaceC2400e2.mo3775d(f87325c, abstractC26303e.mo31557c());
            interfaceC2400e2.mo3775d(f87326d, abstractC26303e.mo31555a());
            interfaceC2400e2.mo3776e(f87327e, abstractC26303e.mo31558d());
        }
    }

    /* JADX INFO: renamed from: yg.a$z */
    /* JADX INFO: compiled from: MusicApp */
    public static final class z implements InterfaceC2399d<AbstractC25403F.e.f> {

        /* JADX INFO: renamed from: a */
        public static final z f87328a = new z();

        /* JADX INFO: renamed from: b */
        public static final C2398c f87329b = C2398c.m3771a(AMSStableIdentifier.COLUMN_IDENTIFIER);

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
            interfaceC2400e.mo3775d(f87329b, ((AbstractC25403F.e.f) obj).mo31414a());
        }
    }

    @Override // p208Jg.InterfaceC2919a
    public final void configure(InterfaceC2920b<?> interfaceC2920b) {
        d dVar = d.f87201a;
        interfaceC2920b.mo4746a(AbstractC25403F.class, dVar);
        interfaceC2920b.mo4746a(C25406b.class, dVar);
        j jVar = j.f87240a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.class, jVar);
        interfaceC2920b.mo4746a(C25412h.class, jVar);
        g gVar = g.f87220a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.a.class, gVar);
        interfaceC2920b.mo4746a(C25413i.class, gVar);
        h hVar = h.f87228a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.a.AbstractC26293a.class, hVar);
        interfaceC2920b.mo4746a(C25414j.class, hVar);
        z zVar = z.f87328a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.f.class, zVar);
        interfaceC2920b.mo4746a(C25398A.class, zVar);
        y yVar = y.f87323a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.AbstractC26303e.class, yVar);
        interfaceC2920b.mo4746a(C25430z.class, yVar);
        i iVar = i.f87230a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.c.class, iVar);
        interfaceC2920b.mo4746a(C25415k.class, iVar);
        t tVar = t.f87304a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.d.class, tVar);
        interfaceC2920b.mo4746a(C25416l.class, tVar);
        k kVar = k.f87253a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.d.a.class, kVar);
        interfaceC2920b.mo4746a(C25417m.class, kVar);
        m mVar = m.f87266a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.d.a.b.class, mVar);
        interfaceC2920b.mo4746a(C25418n.class, mVar);
        p pVar = p.f87282a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.d.a.b.AbstractC26297d.class, pVar);
        interfaceC2920b.mo4746a(C25422r.class, pVar);
        q qVar = q.f87286a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a.class, qVar);
        interfaceC2920b.mo4746a(C25423s.class, qVar);
        n nVar = n.f87272a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.d.a.b.AbstractC26296b.class, nVar);
        interfaceC2920b.mo4746a(C25420p.class, nVar);
        b bVar = b.f87188a;
        interfaceC2920b.mo4746a(AbstractC25403F.a.class, bVar);
        interfaceC2920b.mo4746a(C25407c.class, bVar);
        a aVar = a.f87184a;
        interfaceC2920b.mo4746a(AbstractC25403F.a.AbstractC26292a.class, aVar);
        interfaceC2920b.mo4746a(C25408d.class, aVar);
        o oVar = o.f87278a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.d.a.b.c.class, oVar);
        interfaceC2920b.mo4746a(C25421q.class, oVar);
        l lVar = l.f87261a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.d.a.b.AbstractC26295a.class, lVar);
        interfaceC2920b.mo4746a(C25419o.class, lVar);
        c cVar = c.f87198a;
        interfaceC2920b.mo4746a(AbstractC25403F.c.class, cVar);
        interfaceC2920b.mo4746a(C25409e.class, cVar);
        r rVar = r.f87292a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.d.a.c.class, rVar);
        interfaceC2920b.mo4746a(C25424t.class, rVar);
        s sVar = s.f87297a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.d.c.class, sVar);
        interfaceC2920b.mo4746a(C25425u.class, sVar);
        u uVar = u.f87311a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.d.AbstractC26301d.class, uVar);
        interfaceC2920b.mo4746a(C25426v.class, uVar);
        x xVar = x.f87321a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.d.f.class, xVar);
        interfaceC2920b.mo4746a(C25429y.class, xVar);
        v vVar = v.f87313a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.d.AbstractC26302e.class, vVar);
        interfaceC2920b.mo4746a(C25427w.class, vVar);
        w wVar = w.f87318a;
        interfaceC2920b.mo4746a(AbstractC25403F.e.d.AbstractC26302e.b.class, wVar);
        interfaceC2920b.mo4746a(C25428x.class, wVar);
        e eVar = e.f87214a;
        interfaceC2920b.mo4746a(AbstractC25403F.d.class, eVar);
        interfaceC2920b.mo4746a(C25410f.class, eVar);
        f fVar = f.f87217a;
        interfaceC2920b.mo4746a(AbstractC25403F.d.a.class, fVar);
        interfaceC2920b.mo4746a(C25411g.class, fVar);
    }
}
