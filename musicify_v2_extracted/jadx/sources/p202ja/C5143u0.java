package p202ja;

import Gj.v;
import K2.C1580h;
import K2.InterfaceC1577e;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Qj.C1824b0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import p020ai.r;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5143u0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static volatile Boolean f60956A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static volatile Boolean f60957B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static volatile Float f60958C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final O2.e.a<String> f60959D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final h f60960E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5143u0 f60961a = new C5143u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final O2.e.a<String> f60963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f60964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final O2.e.a<String> f60968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final O2.e.a<String> f60969i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60970j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60971k;
    public static final O2.e.a<Boolean> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60972m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60973n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60974o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final O2.e.a<Integer> f60975p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60976q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60977r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final O2.e.a<Float> f60978s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static volatile Boolean f60979t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static volatile Boolean f60980u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static volatile boolean f60981v;
    public static volatile Boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static volatile Boolean f60982x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static volatile Boolean f60983y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static volatile Boolean f60984z;

    /* JADX INFO: renamed from: ja.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsAllowStreamingOnCellular$2$initial$1", f = "PlaybackPreferencesManager.kt", l = {BR.tracklistGradientVisible}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60985a;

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
            int i10 = this.f60985a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            C5143u0.f60961a.getClass();
            C1824b0 c1824b0 = new C1824b0(C5143u0.j().c(C5143u0.l, Boolean.TRUE), new C5145v0(2, null));
            this.f60985a = 1;
            Object objV = Q0.v(c1824b0, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX INFO: renamed from: ja.u0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsMotionEnabled$2$initial$1", f = "PlaybackPreferencesManager.kt", l = {BR.isSelectAllChecked}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60986a;

        public b() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60986a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            C5143u0.f60961a.getClass();
            C1824b0 c1824b0L = C5143u0.l();
            this.f60986a = 1;
            Object objV = Q0.v(c1824b0L, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX INFO: renamed from: ja.u0$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsPlaybackUseListeningHistory$2$initial$1", f = "PlaybackPreferencesManager.kt", l = {495}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60987a;

        public c() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60987a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            C5143u0.f60961a.getClass();
            C1824b0 c1824b0 = new C1824b0(C5143u0.j().c(C5143u0.f60972m, Boolean.TRUE), new C5147w0(2, null));
            this.f60987a = 1;
            Object objV = Q0.v(c1824b0, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX INFO: renamed from: ja.u0$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsPlayerMotionReduced$2$initial$1", f = "PlaybackPreferencesManager.kt", l = {BR.networkBadgeUrl}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60988a;

        public d() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60988a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            C1824b0 c1824b0K = C5143u0.k();
            this.f60988a = 1;
            Object objV = Q0.v(c1824b0K, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX INFO: renamed from: ja.u0$e */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsVocalAttenuationBubbleTipDismissed$2$initial$1", f = "PlaybackPreferencesManager.kt", l = {605}, m = "invokeSuspend")
    public static final class e extends i implements p<G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60989a;

        public e() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60989a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            C5143u0.f60961a.getClass();
            C1824b0 c1824b0 = new C1824b0(C5143u0.j().c(C5143u0.f60976q, Boolean.FALSE), new A0(2, null));
            this.f60989a = 1;
            Object objV = Q0.v(c1824b0, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX INFO: renamed from: ja.u0$f */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsVocalAttenuationEnabled$2$initial$1", f = "PlaybackPreferencesManager.kt", l = {651}, m = "invokeSuspend")
    public static final class f extends i implements p<G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60990a;

        public f() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60990a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            C5143u0 c5143u0 = C5143u0.f60961a;
            this.f60990a = 1;
            c5143u0.getClass();
            Object objE = C5143u0.j().e(C5143u0.f60977r, Boolean.FALSE, this);
            return objE == aVar ? aVar : objE;
        }
    }

    /* JADX INFO: renamed from: ja.u0$g */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedUseCellularDataSaver$2$initial$1", f = "PlaybackPreferencesManager.kt", l = {561}, m = "invokeSuspend")
    public static final class g extends i implements p<G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60991a;

        public g() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60991a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            C5143u0.f60961a.getClass();
            C1824b0 c1824b0 = new C1824b0(C5143u0.j().c(C5143u0.f60974o, Boolean.FALSE), new C5153z0(2, null));
            this.f60991a = 1;
            Object objV = Q0.v(c1824b0, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX INFO: renamed from: ja.u0$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements InterfaceC1577e<O2.e> {
        @Override // K2.InterfaceC1577e
        public final Unit e() {
            return Unit.f62964a;
        }

        @Override // K2.InterfaceC1577e
        public final Object f(O2.e eVar, Continuation continuation) {
            return Boolean.valueOf(eVar.a().get(C5143u0.f60959D) instanceof String);
        }

        @Override // K2.InterfaceC1577e
        public final Object g(Object obj, C1580h c1580h) {
            Integer numQ;
            O2.e eVar = (O2.e) obj;
            O2.a aVarD = eVar.d();
            Object obj2 = eVar.a().get(C5143u0.f60959D);
            String str = obj2 instanceof String ? (String) obj2 : null;
            C5143u0.f60961a.getClass();
            aVarD.h(C5143u0.f60975p, new Integer((str == null || (numQ = v.q(str)) == null) ? 200 : numQ.intValue()));
            return aVarD.e();
        }
    }

    static {
        O2.h.a("use_data_streaming");
        O2.h.a("key_automation_disable_playback_animation");
        f60962b = O2.h.a("key_dolby_atmos_download_enabled");
        f60963c = O2.h.d("key_download_audio_quality");
        f60964d = "HIGH_QUALITY";
        f60965e = O2.h.a("purge_has_playbackv1_cache");
        f60966f = O2.h.a("key_is_motion_enabled");
        f60967g = O2.h.a("key_is_player_motion_reduced");
        f60968h = O2.h.d("key_is_playback_error_dialog_pending_to_show");
        f60969i = O2.h.d("key_player_current_mode");
        O2.h.a("key_preference_media_playback_completed");
        O2.h.a("now_playing_controls_tutorial");
        O2.h.a("stream_high_quality_cellular");
        O2.h.a("equalizer");
        f60970j = O2.h.a("key_sound_check");
        f60971k = O2.h.a("key_equalizer_warning_dialog");
        l = O2.h.a("key_allow_streaming_on_cellular");
        f60972m = O2.h.a("playback_use_listening_history");
        O2.h.a("key_playback_show_lockscreen_art");
        O2.h.a("key_dolby_atmos_preference");
        O2.h.a("key_dolby_atmos_download_preference");
        O2.h.b("key_crossfade_duration");
        O2.h.a("key_enable_crossfade");
        f60973n = O2.h.a("key_use_cellular_data");
        f60974o = O2.h.a("key_use_cellular_data_saver");
        f60975p = O2.h.b("key_streaming_cache_size");
        f60976q = O2.h.a("key_vocal_attenuation_bubble_tip_dismissed");
        f60977r = O2.h.a("key_vocal_attenuation_enabled");
        f60978s = new O2.e.a<>("key_vocal_attenuation_level");
        f60959D = O2.h.d("key_streaming_cache_size");
        f60960E = new h();
    }

    public static final boolean a() {
        Boolean bool = f60982x;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60961a) {
            Boolean bool2 = f60982x;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Xj.c cVar = Y.f13596a;
            Boolean bool3 = (Boolean) C1699g.d(Xj.b.f26480b, new a(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f60982x = bool3;
            return zBooleanValue;
        }
    }

    public static final boolean b() {
        Boolean bool = w;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60961a) {
            Boolean bool2 = w;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Boolean bool3 = (Boolean) j().d(f60971k, Boolean.FALSE);
            boolean zBooleanValue = bool3.booleanValue();
            w = bool3;
            return zBooleanValue;
        }
    }

    public static final boolean c() {
        Boolean bool = f60979t;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60961a) {
            Boolean bool2 = f60979t;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Xj.c cVar = Y.f13596a;
            Boolean bool3 = (Boolean) C1699g.d(Xj.b.f26480b, new b(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f60979t = bool3;
            return zBooleanValue;
        }
    }

    public static final boolean d() {
        Boolean bool = f60983y;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60961a) {
            Boolean bool2 = f60983y;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Xj.c cVar = Y.f13596a;
            Boolean bool3 = (Boolean) C1699g.d(Xj.b.f26480b, new c(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f60983y = bool3;
            return zBooleanValue;
        }
    }

    public static final boolean e() {
        Boolean bool = f60980u;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60961a) {
            Boolean bool2 = f60980u;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Xj.c cVar = Y.f13596a;
            Boolean bool3 = (Boolean) C1699g.d(Xj.b.f26480b, new d(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f60980u = bool3;
            return zBooleanValue;
        }
    }

    public static final boolean f() {
        Boolean bool = f60956A;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60961a) {
            Boolean bool2 = f60956A;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Xj.c cVar = Y.f13596a;
            Boolean bool3 = (Boolean) C1699g.d(Xj.b.f26480b, new e(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f60956A = bool3;
            return zBooleanValue;
        }
    }

    public static final boolean g() {
        Boolean bool = f60957B;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60961a) {
            Boolean bool2 = f60957B;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Xj.c cVar = Y.f13596a;
            Boolean bool3 = (Boolean) C1699g.d(Xj.b.f26480b, new f(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f60957B = bool3;
            return zBooleanValue;
        }
    }

    public static final boolean h() {
        Boolean bool = f60984z;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60961a) {
            Boolean bool2 = f60984z;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Xj.c cVar = Y.f13596a;
            Boolean bool3 = (Boolean) C1699g.d(Xj.b.f26480b, new g(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f60984z = bool3;
            return zBooleanValue;
        }
    }

    public static final String i() {
        if (!MediaPlaybackPreferences.getInstance().isLosslessEnabled()) {
            return "NONE";
        }
        f60961a.getClass();
        return (String) j().d(f60963c, f60964d);
    }

    public static E0 j() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.c().e();
    }

    public static final C1824b0 k() {
        f60961a.getClass();
        return new C1824b0(j().c(f60967g, Boolean.FALSE), new C5149x0(2, null));
    }

    public static C1824b0 l() {
        return new C1824b0(j().c(f60966f, Boolean.TRUE), new C5151y0(2, null));
    }

    public static final void m(ArrayList<String> arrayList) {
        f60981v = arrayList == null;
        String string = arrayList == null ? null : new JSONArray((Collection) arrayList).toString();
        f60961a.getClass();
        j().h(f60968h, string);
    }
}
