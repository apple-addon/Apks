package p712ja;

import ai.C8541r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p355Qj.C4855b0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19367B {

    /* JADX INFO: renamed from: A */
    public static final AbstractC4310e.a<Boolean> f61944A;

    /* JADX INFO: renamed from: B */
    public static volatile Boolean f61945B;

    /* JADX INFO: renamed from: a */
    public static final C19367B f61946a = new C19367B();

    /* JADX INFO: renamed from: b */
    public static final AbstractC4310e.a<Boolean> f61947b = C4313h.m6542a("key_chromecast_all_types");

    /* JADX INFO: renamed from: c */
    public static final AbstractC4310e.a<Boolean> f61948c = C4313h.m6542a("key_chromecast_qa_enabled");

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<String> f61949d = C4313h.m6545d("key_chromecast_app_id");

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<Boolean> f61950e = C4313h.m6542a("key_cpu_logging_when_backgrounded");

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<String> f61951f = C4313h.m6545d("key_debug_apns_environment");

    /* JADX INFO: renamed from: g */
    public static final String f61952g = "PRODUCTION";

    /* JADX INFO: renamed from: h */
    public static final AbstractC4310e.a<Boolean> f61953h = C4313h.m6542a("key_debug_enable_apns_channel_subscriptions");

    /* JADX INFO: renamed from: i */
    public static final AbstractC4310e.a<Boolean> f61954i = C4313h.m6542a("key_anthem_fallback_enabled");

    /* JADX INFO: renamed from: j */
    public static final AbstractC4310e.a<Boolean> f61955j = C4313h.m6542a("key_save_page_render_metrics_disk");

    /* JADX INFO: renamed from: k */
    public static final AbstractC4310e.a<Boolean> f61956k = C4313h.m6542a("key_has_debug_preferences");

    /* JADX INFO: renamed from: l */
    public static final AbstractC4310e.a<Boolean> f61957l = C4313h.m6542a("key_show_user_debug_preference");

    /* JADX INFO: renamed from: m */
    public static final AbstractC4310e.a<String> f61958m = C4313h.m6545d("key_debug_jingle_ip");

    /* JADX INFO: renamed from: n */
    public static final AbstractC4310e.a<Boolean> f61959n;

    /* JADX INFO: renamed from: o */
    public static final AbstractC4310e.a<String> f61960o;

    /* JADX INFO: renamed from: p */
    public static final AbstractC4310e.a<Boolean> f61961p;

    /* JADX INFO: renamed from: q */
    public static final AbstractC4310e.a<Boolean> f61962q;

    /* JADX INFO: renamed from: r */
    public static final AbstractC4310e.a<Boolean> f61963r;

    /* JADX INFO: renamed from: s */
    public static final AbstractC4310e.a<String> f61964s;

    /* JADX INFO: renamed from: t */
    public static final String f61965t;

    /* JADX INFO: renamed from: u */
    public static final AbstractC4310e.a<String> f61966u;

    /* JADX INFO: renamed from: v */
    public static final String f61967v;

    /* JADX INFO: renamed from: w */
    public static final AbstractC4310e.a<Boolean> f61968w;

    /* JADX INFO: renamed from: x */
    public static final AbstractC4310e.a<Boolean> f61969x;

    /* JADX INFO: renamed from: y */
    public static final AbstractC4310e.a<Boolean> f61970y;

    /* JADX INFO: renamed from: z */
    public static final AbstractC4310e.a<Boolean> f61971z;

    /* JADX INFO: renamed from: ja.B$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.DebugPreferencesManager$cachedIsChromecastAllTypes$2$initial$1", m24904f = "DebugPreferencesManager.kt", m24905l = {C13449BR.isButtonEnabled}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f61972a;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f61972a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19367B c19367b = C19367B.f61946a;
            C4855b0 c4855b0 = new C4855b0(C19367B.m25674b().m25678c(C19367B.f61947b, Boolean.FALSE), new C19369C(2, null));
            this.f61972a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    static {
        C4313h.m6545d("key_debug_uid");
        C4313h.m6545d("key_debug_guid");
        C4313h.m6542a("key_debug_whats_new");
        C4313h.m6542a("key_debug_in_app_banner");
        C4313h.m6545d("key_random_audio_flavor");
        C4313h.m6545d("key_flavors_configuration");
        C4313h.m6542a("key_capture_logs");
        C4313h.m6545d("key_debug_paf_file");
        C4313h.m6542a("key_debug_library_init_optimisation");
        f61959n = C4313h.m6542a("key_debug_force_data_saver");
        C4313h.m6542a("key_debug_crash_apple_music");
        C4313h.m6542a("key_debug_launch_taste_profile");
        f61960o = C4313h.m6545d("key_debug_downloader_connections");
        f61961p = C4313h.m6542a("key_debug_libraryaudit");
        C4313h.m6545d("key_debug_developer_token");
        C4313h.m6542a("key_debug_force_playstore_installed");
        C4313h.m6542a("key_debug_bit_stream_switching");
        C4313h.m6542a("key_debug_hls_always");
        C4313h.m6542a("key_debug_use_default_bandwidth_meter");
        C4313h.m6542a("key_debug_experimental_adaptive_track_selection");
        f61962q = C4313h.m6542a("key_debug_force_pricechange_onapplaunch");
        f61963r = C4313h.m6542a("key_memory_usage");
        C4313h.m6542a("key_debug_mock_last_nearby_location");
        f61964s = C4313h.m6545d("key_presto_app_id");
        f61965t = "";
        f61966u = C4313h.m6545d("key_idms_env");
        f61967v = "Production";
        f61968w = C4313h.m6542a("key_enable_ams_flow");
        C4313h.m6542a("key_debug_ams_heartbeat");
        C4313h.m6542a("key_debug_sonos_ui");
        f61969x = C4313h.m6542a("key_debug_always_show_tooltips");
        C4313h.m6542a("key_debug_consumptiononly_ui");
        f61970y = C4313h.m6542a("key_enable_fallback_anthem");
        C4313h.m6542a("key_beta_email_private_folder_structure");
        f61971z = C4313h.m6542a("key_leakcanary");
        f61944A = C4313h.m6542a("key_compose_page_banner");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m25673a() {
        Boolean bool = f61945B;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f61946a) {
            Boolean bool2 = f61945B;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            C7858c c7858c = C4087Y.f13770a;
            Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new a(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f61945B = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C19374E0 m25674b() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().m15187e();
    }
}
