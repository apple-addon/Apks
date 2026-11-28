package p712ja;

import ai.C8541r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import p149Gj.C1731v;
import p215K2.C3123h;
import p215K2.InterfaceC3117e;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p296O2.C4313h;
import p355Qj.C4855b0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19465u0 {

    /* JADX INFO: renamed from: A */
    public static volatile Boolean f62542A;

    /* JADX INFO: renamed from: B */
    public static volatile Boolean f62543B;

    /* JADX INFO: renamed from: C */
    public static volatile Float f62544C;

    /* JADX INFO: renamed from: D */
    public static final AbstractC4310e.a<String> f62545D;

    /* JADX INFO: renamed from: E */
    public static final h f62546E;

    /* JADX INFO: renamed from: a */
    public static final C19465u0 f62547a = new C19465u0();

    /* JADX INFO: renamed from: b */
    public static final AbstractC4310e.a<Boolean> f62548b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC4310e.a<String> f62549c;

    /* JADX INFO: renamed from: d */
    public static final String f62550d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<Boolean> f62551e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<Boolean> f62552f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC4310e.a<Boolean> f62553g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC4310e.a<String> f62554h;

    /* JADX INFO: renamed from: i */
    public static final AbstractC4310e.a<String> f62555i;

    /* JADX INFO: renamed from: j */
    public static final AbstractC4310e.a<Boolean> f62556j;

    /* JADX INFO: renamed from: k */
    public static final AbstractC4310e.a<Boolean> f62557k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC4310e.a<Boolean> f62558l;

    /* JADX INFO: renamed from: m */
    public static final AbstractC4310e.a<Boolean> f62559m;

    /* JADX INFO: renamed from: n */
    public static final AbstractC4310e.a<Boolean> f62560n;

    /* JADX INFO: renamed from: o */
    public static final AbstractC4310e.a<Boolean> f62561o;

    /* JADX INFO: renamed from: p */
    public static final AbstractC4310e.a<Integer> f62562p;

    /* JADX INFO: renamed from: q */
    public static final AbstractC4310e.a<Boolean> f62563q;

    /* JADX INFO: renamed from: r */
    public static final AbstractC4310e.a<Boolean> f62564r;

    /* JADX INFO: renamed from: s */
    public static final AbstractC4310e.a<Float> f62565s;

    /* JADX INFO: renamed from: t */
    public static volatile Boolean f62566t;

    /* JADX INFO: renamed from: u */
    public static volatile Boolean f62567u;

    /* JADX INFO: renamed from: v */
    public static volatile boolean f62568v;

    /* JADX INFO: renamed from: w */
    public static volatile Boolean f62569w;

    /* JADX INFO: renamed from: x */
    public static volatile Boolean f62570x;

    /* JADX INFO: renamed from: y */
    public static volatile Boolean f62571y;

    /* JADX INFO: renamed from: z */
    public static volatile Boolean f62572z;

    /* JADX INFO: renamed from: ja.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsAllowStreamingOnCellular$2$initial$1", m24904f = "PlaybackPreferencesManager.kt", m24905l = {C13449BR.tracklistGradientVisible}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62573a;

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
            int i10 = this.f62573a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19465u0.f62547a.getClass();
            C4855b0 c4855b0 = new C4855b0(C19465u0.m25828j().m25678c(C19465u0.f62558l, Boolean.TRUE), new C19467v0(2, null));
            this.f62573a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX INFO: renamed from: ja.u0$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsMotionEnabled$2$initial$1", m24904f = "PlaybackPreferencesManager.kt", m24905l = {C13449BR.isSelectAllChecked}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62574a;

        public b() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62574a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19465u0.f62547a.getClass();
            C4855b0 c4855b0M25830l = C19465u0.m25830l();
            this.f62574a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0M25830l, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX INFO: renamed from: ja.u0$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsPlaybackUseListeningHistory$2$initial$1", m24904f = "PlaybackPreferencesManager.kt", m24905l = {495}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62575a;

        public c() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62575a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19465u0.f62547a.getClass();
            C4855b0 c4855b0 = new C4855b0(C19465u0.m25828j().m25678c(C19465u0.f62559m, Boolean.TRUE), new C19469w0(2, null));
            this.f62575a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX INFO: renamed from: ja.u0$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsPlayerMotionReduced$2$initial$1", m24904f = "PlaybackPreferencesManager.kt", m24905l = {C13449BR.networkBadgeUrl}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62576a;

        public d() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62576a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C4855b0 c4855b0M25829k = C19465u0.m25829k();
            this.f62576a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0M25829k, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX INFO: renamed from: ja.u0$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsVocalAttenuationBubbleTipDismissed$2$initial$1", m24904f = "PlaybackPreferencesManager.kt", m24905l = {605}, m24906m = "invokeSuspend")
    public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62577a;

        public e() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62577a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19465u0.f62547a.getClass();
            C4855b0 c4855b0 = new C4855b0(C19465u0.m25828j().m25678c(C19465u0.f62563q, Boolean.FALSE), new C19366A0(2, null));
            this.f62577a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX INFO: renamed from: ja.u0$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsVocalAttenuationEnabled$2$initial$1", m24904f = "PlaybackPreferencesManager.kt", m24905l = {651}, m24906m = "invokeSuspend")
    public static final class f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62578a;

        public f() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
            return ((f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62578a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19465u0 c19465u0 = C19465u0.f62547a;
            this.f62578a = 1;
            c19465u0.getClass();
            Object objM25680e = C19465u0.m25828j().m25680e(C19465u0.f62564r, Boolean.FALSE, this);
            return objM25680e == enumC18475a ? enumC18475a : objM25680e;
        }
    }

    /* JADX INFO: renamed from: ja.u0$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedUseCellularDataSaver$2$initial$1", m24904f = "PlaybackPreferencesManager.kt", m24905l = {561}, m24906m = "invokeSuspend")
    public static final class g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62579a;

        public g() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
            return ((g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62579a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19465u0.f62547a.getClass();
            C4855b0 c4855b0 = new C4855b0(C19465u0.m25828j().m25678c(C19465u0.f62561o, Boolean.FALSE), new C19475z0(2, null));
            this.f62579a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX INFO: renamed from: ja.u0$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements InterfaceC3117e<AbstractC4310e> {
        @Override // p215K2.InterfaceC3117e
        /* JADX INFO: renamed from: e */
        public final Unit mo4917e() {
            return Unit.f64582a;
        }

        @Override // p215K2.InterfaceC3117e
        /* JADX INFO: renamed from: f */
        public final Object mo4918f(AbstractC4310e abstractC4310e, Continuation continuation) {
            return Boolean.valueOf(abstractC4310e.mo6532a().get(C19465u0.f62545D) instanceof String);
        }

        @Override // p215K2.InterfaceC3117e
        /* JADX INFO: renamed from: g */
        public final Object mo4919g(Object obj, C3123h c3123h) {
            Integer numM2967q;
            AbstractC4310e abstractC4310e = (AbstractC4310e) obj;
            C4306a c4306aM6539d = abstractC4310e.m6539d();
            Object obj2 = abstractC4310e.mo6532a().get(C19465u0.f62545D);
            String str = obj2 instanceof String ? (String) obj2 : null;
            C19465u0.f62547a.getClass();
            c4306aM6539d.m6537h(C19465u0.f62562p, new Integer((str == null || (numM2967q = C1731v.m2967q(str)) == null) ? 200 : numM2967q.intValue()));
            return c4306aM6539d.m6540e();
        }
    }

    static {
        C4313h.m6542a("use_data_streaming");
        C4313h.m6542a("key_automation_disable_playback_animation");
        f62548b = C4313h.m6542a("key_dolby_atmos_download_enabled");
        f62549c = C4313h.m6545d("key_download_audio_quality");
        f62550d = "HIGH_QUALITY";
        f62551e = C4313h.m6542a("purge_has_playbackv1_cache");
        f62552f = C4313h.m6542a("key_is_motion_enabled");
        f62553g = C4313h.m6542a("key_is_player_motion_reduced");
        f62554h = C4313h.m6545d("key_is_playback_error_dialog_pending_to_show");
        f62555i = C4313h.m6545d("key_player_current_mode");
        C4313h.m6542a("key_preference_media_playback_completed");
        C4313h.m6542a("now_playing_controls_tutorial");
        C4313h.m6542a("stream_high_quality_cellular");
        C4313h.m6542a("equalizer");
        f62556j = C4313h.m6542a("key_sound_check");
        f62557k = C4313h.m6542a("key_equalizer_warning_dialog");
        f62558l = C4313h.m6542a("key_allow_streaming_on_cellular");
        f62559m = C4313h.m6542a("playback_use_listening_history");
        C4313h.m6542a("key_playback_show_lockscreen_art");
        C4313h.m6542a("key_dolby_atmos_preference");
        C4313h.m6542a("key_dolby_atmos_download_preference");
        C4313h.m6543b("key_crossfade_duration");
        C4313h.m6542a("key_enable_crossfade");
        f62560n = C4313h.m6542a("key_use_cellular_data");
        f62561o = C4313h.m6542a("key_use_cellular_data_saver");
        f62562p = C4313h.m6543b("key_streaming_cache_size");
        f62563q = C4313h.m6542a("key_vocal_attenuation_bubble_tip_dismissed");
        f62564r = C4313h.m6542a("key_vocal_attenuation_enabled");
        f62565s = new AbstractC4310e.a<>("key_vocal_attenuation_level");
        f62545D = C4313h.m6545d("key_streaming_cache_size");
        f62546E = new h();
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m25819a() {
        Boolean bool = f62570x;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f62547a) {
            Boolean bool2 = f62570x;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            C7858c c7858c = C4087Y.f13770a;
            Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new a(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f62570x = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m25820b() {
        Boolean bool = f62569w;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f62547a) {
            Boolean bool2 = f62569w;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Boolean bool3 = (Boolean) m25828j().m25679d(f62557k, Boolean.FALSE);
            boolean zBooleanValue = bool3.booleanValue();
            f62569w = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m25821c() {
        Boolean bool = f62566t;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f62547a) {
            Boolean bool2 = f62566t;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            C7858c c7858c = C4087Y.f13770a;
            Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new b(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f62566t = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m25822d() {
        Boolean bool = f62571y;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f62547a) {
            Boolean bool2 = f62571y;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            C7858c c7858c = C4087Y.f13770a;
            Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new c(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f62571y = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m25823e() {
        Boolean bool = f62567u;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f62547a) {
            Boolean bool2 = f62567u;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            C7858c c7858c = C4087Y.f13770a;
            Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new d(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f62567u = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m25824f() {
        Boolean bool = f62542A;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f62547a) {
            Boolean bool2 = f62542A;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            C7858c c7858c = C4087Y.f13770a;
            Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new e(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f62542A = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m25825g() {
        Boolean bool = f62543B;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f62547a) {
            Boolean bool2 = f62543B;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            C7858c c7858c = C4087Y.f13770a;
            Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new f(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f62543B = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m25826h() {
        Boolean bool = f62572z;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f62547a) {
            Boolean bool2 = f62572z;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            C7858c c7858c = C4087Y.f13770a;
            Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new g(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f62572z = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final String m25827i() {
        if (!MediaPlaybackPreferences.getInstance().isLosslessEnabled()) {
            return "NONE";
        }
        f62547a.getClass();
        return (String) m25828j().m25679d(f62549c, f62550d);
    }

    /* JADX INFO: renamed from: j */
    public static C19374E0 m25828j() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().m15187e();
    }

    /* JADX INFO: renamed from: k */
    public static final C4855b0 m25829k() {
        f62547a.getClass();
        return new C4855b0(m25828j().m25678c(f62553g, Boolean.FALSE), new C19471x0(2, null));
    }

    /* JADX INFO: renamed from: l */
    public static C4855b0 m25830l() {
        return new C4855b0(m25828j().m25678c(f62552f, Boolean.TRUE), new C19473y0(2, null));
    }

    /* JADX INFO: renamed from: m */
    public static final void m25831m(ArrayList<String> arrayList) {
        f62568v = arrayList == null;
        String string = arrayList == null ? null : new JSONArray((Collection) arrayList).toString();
        f62547a.getClass();
        m25828j().m25683h(f62554h, string);
    }
}
