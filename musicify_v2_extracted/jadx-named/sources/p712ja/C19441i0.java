package p712ja;

import ai.C8540q;
import ai.C8541r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.EnumC13614O;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p215K2.C3123h;
import p215K2.InterfaceC3117e;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p296O2.C4313h;
import p355Qj.C4855b0;
import p402T4.C6339q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19441i0 {

    /* JADX INFO: renamed from: a */
    public static final C19441i0 f62417a = new C19441i0();

    /* JADX INFO: renamed from: b */
    public static final AbstractC4310e.a<Integer> f62418b;

    /* JADX INFO: renamed from: c */
    public static final int f62419c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<Boolean> f62420d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<Integer> f62421e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<Boolean> f62422f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC4310e.a<Boolean> f62423g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC4310e.a<String> f62424h;

    /* JADX INFO: renamed from: i */
    public static final AbstractC4310e.a<Integer> f62425i;

    /* JADX INFO: renamed from: j */
    public static final int f62426j;

    /* JADX INFO: renamed from: k */
    public static final AbstractC4310e.a<Boolean> f62427k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC4310e.a<Boolean> f62428l;

    /* JADX INFO: renamed from: m */
    public static final AbstractC4310e.a<Boolean> f62429m;

    /* JADX INFO: renamed from: n */
    public static volatile Integer f62430n;

    /* JADX INFO: renamed from: o */
    public static volatile Boolean f62431o;

    /* JADX INFO: renamed from: p */
    public static volatile Integer f62432p;

    /* JADX INFO: renamed from: q */
    public static volatile Boolean f62433q;

    /* JADX INFO: renamed from: r */
    public static volatile EnumC13614O f62434r;

    /* JADX INFO: renamed from: s */
    public static volatile Boolean f62435s;

    /* JADX INFO: renamed from: t */
    public static volatile Boolean f62436t;

    /* JADX INFO: renamed from: u */
    public static volatile Boolean f62437u;

    /* JADX INFO: renamed from: v */
    public static final g f62438v;

    /* JADX INFO: renamed from: ja.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedIsPlayerReturnToLyrics$initial$1", m24904f = "LyricsPreferencesManager.kt", m24905l = {540}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62439a;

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
            int i10 = this.f62439a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19441i0 c19441i0 = C19441i0.f62417a;
            C4855b0 c4855b0 = new C4855b0(C19441i0.m25796h().m25678c(C19441i0.f62429m, Boolean.FALSE), new C19445k0(2, null));
            this.f62439a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX INFO: renamed from: ja.i0$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedKaraokeAnimationMode$2$initial$1", m24904f = "LyricsPreferencesManager.kt", m24905l = {C13449BR.explicit}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Integer>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62440a;

        public b() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Integer> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62440a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19441i0 c19441i0 = C19441i0.f62417a;
            this.f62440a = 1;
            Object objM25680e = C19441i0.m25796h().m25680e(C19441i0.f62418b, new Integer(C19441i0.f62419c), this);
            return objM25680e == enumC18475a ? enumC18475a : objM25680e;
        }
    }

    /* JADX INFO: renamed from: ja.i0$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedLyricsLargerTextOption$initial$1", m24904f = "LyricsPreferencesManager.kt", m24905l = {C13449BR.shuffleActionAllowed}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super EnumC13614O>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62441a;

        public c() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super EnumC13614O> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62441a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19441i0 c19441i0 = C19441i0.f62417a;
            C4855b0 c4855b0M25797i = C19441i0.m25797i();
            this.f62441a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0M25797i, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX INFO: renamed from: ja.i0$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedLyricsTranslationsBubbleTipDismissed$2$initial$1", m24904f = "LyricsPreferencesManager.kt", m24905l = {192}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62442a;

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
            int i10 = this.f62442a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19441i0 c19441i0 = C19441i0.f62417a;
            C4855b0 c4855b0 = new C4855b0(C19441i0.m25796h().m25678c(C19441i0.f62420d, Boolean.FALSE), new C19451n0(2, null));
            this.f62442a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX INFO: renamed from: ja.i0$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedLyricsTranslationsButtonDisplayCount$initial$1", m24904f = "LyricsPreferencesManager.kt", m24905l = {C13449BR.isPiP}, m24906m = "invokeSuspend")
    public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Integer>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62443a;

        public e() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Integer> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62443a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19441i0 c19441i0 = C19441i0.f62417a;
            C4855b0 c4855b0 = new C4855b0(C19441i0.m25796h().m25678c(C19441i0.f62421e, 0), new C19453o0(2, null));
            this.f62443a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX INFO: renamed from: ja.i0$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedPlayerLyricsTranslationSelected$initial$1", m24904f = "LyricsPreferencesManager.kt", m24905l = {486}, m24906m = "invokeSuspend")
    public static final class f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62444a;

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
            int i10 = this.f62444a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19441i0 c19441i0 = C19441i0.f62417a;
            C4855b0 c4855b0M25798j = C19441i0.m25798j();
            this.f62444a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0M25798j, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX INFO: renamed from: ja.i0$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements InterfaceC3117e<AbstractC4310e> {
        @Override // p215K2.InterfaceC3117e
        /* JADX INFO: renamed from: e */
        public final Unit mo4917e() {
            return Unit.f64582a;
        }

        @Override // p215K2.InterfaceC3117e
        /* JADX INFO: renamed from: f */
        public final Object mo4918f(AbstractC4310e abstractC4310e, Continuation continuation) {
            return Boolean.valueOf(abstractC4310e.mo6533b(C19441i0.f62424h));
        }

        @Override // p215K2.InterfaceC3117e
        /* JADX INFO: renamed from: g */
        public final Object mo4919g(Object obj, C3123h c3123h) {
            Object objM11033a;
            C4306a c4306aM6539d = ((AbstractC4310e) obj).m6539d();
            String str = (String) c4306aM6539d.mo6534c(C19441i0.f62424h);
            if (str != null) {
                try {
                    objM11033a = EnumC13614O.valueOf(str);
                } catch (Throwable th2) {
                    objM11033a = C8541r.m11033a(th2);
                }
                Object obj2 = EnumC13614O.LYRICS;
                if (objM11033a instanceof C8540q.a) {
                    objM11033a = obj2;
                }
                EnumC13614O enumC13614O = (EnumC13614O) objM11033a;
                if (enumC13614O == EnumC13614O.PRONUNCIATION) {
                    enumC13614O = EnumC13614O.TRANSLITERATION;
                }
                c4306aM6539d.m6537h(C19441i0.f62425i, new Integer(enumC13614O.ordinal()));
            }
            c4306aM6539d.m6536g(C19441i0.f62424h);
            return c4306aM6539d.m6540e();
        }
    }

    static {
        C4313h.m6542a("key_automation_disable_lyrics");
        C4313h.m6542a("key_is_offline_lyrics_enabled");
        f62418b = C4313h.m6543b("key_karaoke_animation_mode");
        f62419c = 2;
        f62420d = C4313h.m6542a("key_lyrics_translations_bubble_tip_dismissed");
        f62421e = C4313h.m6543b("key_lyrics_translations_button_display_count");
        f62422f = C4313h.m6542a("key_needs_lyrics_feature");
        f62423g = C4313h.m6542a("key_player_is_lyrics_feature_defaults_init");
        f62424h = C4313h.m6545d("key_player_lyrics_larger_text_option");
        f62425i = C4313h.m6543b("key_player_lyrics_larger_text_option_int");
        f62426j = EnumC13614O.LYRICS.ordinal();
        f62427k = C4313h.m6542a("key_player_lyrics_pronunciation_selected");
        f62428l = C4313h.m6542a("key_player_lyrics_translation_selected");
        f62429m = C4313h.m6542a("key_player_return_to_lyrics");
        f62438v = new g();
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m25789a() {
        Boolean bool = f62437u;
        if (bool != null) {
            return bool.booleanValue();
        }
        C7858c c7858c = C4087Y.f13770a;
        Boolean bool2 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new a(2, null));
        boolean zBooleanValue = bool2.booleanValue();
        f62437u = bool2;
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: b */
    public static final int m25790b() {
        Integer num = f62430n;
        if (num != null) {
            return num.intValue();
        }
        synchronized (f62417a) {
            Integer num2 = f62430n;
            if (num2 != null) {
                return num2.intValue();
            }
            C7858c c7858c = C4087Y.f13770a;
            int iIntValue = ((Number) C4101g.m6222d(ExecutorC7857b.f26834b, new b(2, null))).intValue();
            f62430n = Integer.valueOf(iIntValue);
            return iIntValue;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final EnumC13614O m25791c() {
        EnumC13614O enumC13614O = f62434r;
        if (enumC13614O != null) {
            return enumC13614O;
        }
        C7858c c7858c = C4087Y.f13770a;
        EnumC13614O enumC13614O2 = (EnumC13614O) C4101g.m6222d(ExecutorC7857b.f26834b, new c(2, null));
        f62434r = enumC13614O2;
        return enumC13614O2;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m25792d() {
        Boolean bool = f62431o;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f62417a) {
            Boolean bool2 = f62431o;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            C7858c c7858c = C4087Y.f13770a;
            Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new d(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f62431o = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final int m25793e() {
        Integer num = f62432p;
        if (num != null) {
            return num.intValue();
        }
        C7858c c7858c = C4087Y.f13770a;
        int iIntValue = ((Number) C4101g.m6222d(ExecutorC7857b.f26834b, new e(2, null))).intValue();
        f62432p = Integer.valueOf(iIntValue);
        return iIntValue;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m25794f() {
        Boolean bool = f62433q;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = (Boolean) m25796h().m25679d(f62423g, Boolean.FALSE);
        boolean zBooleanValue = bool2.booleanValue();
        f62433q = bool2;
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m25795g() {
        Boolean bool = f62436t;
        if (bool != null) {
            return bool.booleanValue();
        }
        C7858c c7858c = C4087Y.f13770a;
        Boolean bool2 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new f(2, null));
        boolean zBooleanValue = bool2.booleanValue();
        f62436t = bool2;
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: h */
    public static C19374E0 m25796h() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().m15187e();
    }

    /* JADX INFO: renamed from: i */
    public static C4855b0 m25797i() {
        return new C4855b0(new C6339q(m25796h().m25678c(f62425i, Integer.valueOf(f62426j)), 1), new C19449m0(2, null));
    }

    /* JADX INFO: renamed from: j */
    public static C4855b0 m25798j() {
        return new C4855b0(m25796h().m25678c(f62428l, Boolean.TRUE), new C19457q0(2, null));
    }

    /* JADX INFO: renamed from: k */
    public static final void m25799k(EnumC13614O option) {
        C19981l.m26525g(option, "option");
        if (option == EnumC13614O.PRONUNCIATION) {
            option = EnumC13614O.TRANSLITERATION;
        }
        f62434r = option;
        m25796h().m25683h(f62425i, Integer.valueOf(option.ordinal()));
    }

    /* JADX INFO: renamed from: l */
    public static final void m25800l() {
        Boolean bool = Boolean.TRUE;
        f62433q = bool;
        m25796h().m25683h(f62423g, bool);
    }

    /* JADX INFO: renamed from: m */
    public static final void m25801m(boolean z10) {
        f62435s = Boolean.valueOf(z10);
        m25796h().m25683h(f62427k, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: n */
    public static final void m25802n(boolean z10) {
        f62436t = Boolean.valueOf(z10);
        m25796h().m25683h(f62428l, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: o */
    public static final void m25803o(boolean z10) {
        f62437u = Boolean.valueOf(z10);
        m25796h().m25683h(f62429m, Boolean.valueOf(z10));
    }
}
