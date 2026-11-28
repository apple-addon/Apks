package p202ja;

import Nj.C1699g;
import Nj.G;
import Nj.Y;
import O2.e;
import O2.h;
import Qj.C1824b0;
import Xj.b;
import Xj.c;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final e.a<Boolean> f60373A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static volatile Boolean f60374B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f60375a = new B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e.a<Boolean> f60376b = h.a("key_chromecast_all_types");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e.a<Boolean> f60377c = h.a("key_chromecast_qa_enabled");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e.a<String> f60378d = h.d("key_chromecast_app_id");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<Boolean> f60379e = h.a("key_cpu_logging_when_backgrounded");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e.a<String> f60380f = h.d("key_debug_apns_environment");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f60381g = "PRODUCTION";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e.a<Boolean> f60382h = h.a("key_debug_enable_apns_channel_subscriptions");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e.a<Boolean> f60383i = h.a("key_anthem_fallback_enabled");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e.a<Boolean> f60384j = h.a("key_save_page_render_metrics_disk");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e.a<Boolean> f60385k = h.a("key_has_debug_preferences");
    public static final e.a<Boolean> l = h.a("key_show_user_debug_preference");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final e.a<String> f60386m = h.d("key_debug_jingle_ip");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e.a<Boolean> f60387n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final e.a<String> f60388o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final e.a<Boolean> f60389p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e.a<Boolean> f60390q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final e.a<Boolean> f60391r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final e.a<String> f60392s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f60393t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final e.a<String> f60394u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f60395v;
    public static final e.a<Boolean> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final e.a<Boolean> f60396x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final e.a<Boolean> f60397y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final e.a<Boolean> f60398z;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.DebugPreferencesManager$cachedIsChromecastAllTypes$2$initial$1", f = "DebugPreferencesManager.kt", l = {BR.isButtonEnabled}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60399a;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60399a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            B b10 = B.f60375a;
            C1824b0 c1824b0 = new C1824b0(B.b().c(B.f60376b, Boolean.FALSE), new C(2, null));
            this.f60399a = 1;
            Object objV = Q0.v(c1824b0, this);
            return objV == aVar ? aVar : objV;
        }
    }

    static {
        h.d("key_debug_uid");
        h.d("key_debug_guid");
        h.a("key_debug_whats_new");
        h.a("key_debug_in_app_banner");
        h.d("key_random_audio_flavor");
        h.d("key_flavors_configuration");
        h.a("key_capture_logs");
        h.d("key_debug_paf_file");
        h.a("key_debug_library_init_optimisation");
        f60387n = h.a("key_debug_force_data_saver");
        h.a("key_debug_crash_apple_music");
        h.a("key_debug_launch_taste_profile");
        f60388o = h.d("key_debug_downloader_connections");
        f60389p = h.a("key_debug_libraryaudit");
        h.d("key_debug_developer_token");
        h.a("key_debug_force_playstore_installed");
        h.a("key_debug_bit_stream_switching");
        h.a("key_debug_hls_always");
        h.a("key_debug_use_default_bandwidth_meter");
        h.a("key_debug_experimental_adaptive_track_selection");
        f60390q = h.a("key_debug_force_pricechange_onapplaunch");
        f60391r = h.a("key_memory_usage");
        h.a("key_debug_mock_last_nearby_location");
        f60392s = h.d("key_presto_app_id");
        f60393t = "";
        f60394u = h.d("key_idms_env");
        f60395v = "Production";
        w = h.a("key_enable_ams_flow");
        h.a("key_debug_ams_heartbeat");
        h.a("key_debug_sonos_ui");
        f60396x = h.a("key_debug_always_show_tooltips");
        h.a("key_debug_consumptiononly_ui");
        f60397y = h.a("key_enable_fallback_anthem");
        h.a("key_beta_email_private_folder_structure");
        f60398z = h.a("key_leakcanary");
        f60373A = h.a("key_compose_page_banner");
    }

    public static final boolean a() {
        Boolean bool = f60374B;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60375a) {
            Boolean bool2 = f60374B;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            c cVar = Y.f13596a;
            Boolean bool3 = (Boolean) C1699g.d(b.f26480b, new a(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f60374B = bool3;
            return zBooleanValue;
        }
    }

    public static E0 b() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.c().e();
    }
}
