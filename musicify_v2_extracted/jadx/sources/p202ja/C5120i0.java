package p202ja;

import K2.C1580h;
import K2.InterfaceC1577e;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import O2.h;
import Qj.C1824b0;
import T4.C2367q;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.O;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.q;
import p020ai.r;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5120i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5120i0 f60834a = new C5120i0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O2.e.a<Integer> f60835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f60836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<Integer> f60838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final O2.e.a<String> f60841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final O2.e.a<Integer> f60842i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f60843j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60844k;
    public static final O2.e.a<Boolean> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60845m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile Integer f60846n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile Boolean f60847o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile Integer f60848p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile Boolean f60849q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static volatile O f60850r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static volatile Boolean f60851s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static volatile Boolean f60852t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static volatile Boolean f60853u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final g f60854v;

    /* JADX INFO: renamed from: ja.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedIsPlayerReturnToLyrics$initial$1", f = "LyricsPreferencesManager.kt", l = {540}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60855a;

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
            int i10 = this.f60855a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            C5120i0 c5120i0 = C5120i0.f60834a;
            C1824b0 c1824b0 = new C1824b0(C5120i0.h().c(C5120i0.f60845m, Boolean.FALSE), new C5124k0(2, null));
            this.f60855a = 1;
            Object objV = Q0.v(c1824b0, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX INFO: renamed from: ja.i0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedKaraokeAnimationMode$2$initial$1", f = "LyricsPreferencesManager.kt", l = {BR.explicit}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Integer>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60856a;

        public b() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Integer> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60856a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            C5120i0 c5120i0 = C5120i0.f60834a;
            this.f60856a = 1;
            Object objE = C5120i0.h().e(C5120i0.f60835b, new Integer(C5120i0.f60836c), this);
            return objE == aVar ? aVar : objE;
        }
    }

    /* JADX INFO: renamed from: ja.i0$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedLyricsLargerTextOption$initial$1", f = "LyricsPreferencesManager.kt", l = {BR.shuffleActionAllowed}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super O>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60857a;

        public c() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super O> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60857a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            C5120i0 c5120i0 = C5120i0.f60834a;
            C1824b0 c1824b0I = C5120i0.i();
            this.f60857a = 1;
            Object objV = Q0.v(c1824b0I, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX INFO: renamed from: ja.i0$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedLyricsTranslationsBubbleTipDismissed$2$initial$1", f = "LyricsPreferencesManager.kt", l = {192}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60858a;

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
            int i10 = this.f60858a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            C5120i0 c5120i0 = C5120i0.f60834a;
            C1824b0 c1824b0 = new C1824b0(C5120i0.h().c(C5120i0.f60837d, Boolean.FALSE), new C5130n0(2, null));
            this.f60858a = 1;
            Object objV = Q0.v(c1824b0, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX INFO: renamed from: ja.i0$e */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedLyricsTranslationsButtonDisplayCount$initial$1", f = "LyricsPreferencesManager.kt", l = {BR.isPiP}, m = "invokeSuspend")
    public static final class e extends i implements p<G, Continuation<? super Integer>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60859a;

        public e() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Integer> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60859a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            C5120i0 c5120i0 = C5120i0.f60834a;
            C1824b0 c1824b0 = new C1824b0(C5120i0.h().c(C5120i0.f60838e, 0), new C5132o0(2, null));
            this.f60859a = 1;
            Object objV = Q0.v(c1824b0, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX INFO: renamed from: ja.i0$f */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedPlayerLyricsTranslationSelected$initial$1", f = "LyricsPreferencesManager.kt", l = {486}, m = "invokeSuspend")
    public static final class f extends i implements p<G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60860a;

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
            int i10 = this.f60860a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            C5120i0 c5120i0 = C5120i0.f60834a;
            C1824b0 c1824b0J = C5120i0.j();
            this.f60860a = 1;
            Object objV = Q0.v(c1824b0J, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX INFO: renamed from: ja.i0$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements InterfaceC1577e<O2.e> {
        @Override // K2.InterfaceC1577e
        public final Unit e() {
            return Unit.f62964a;
        }

        @Override // K2.InterfaceC1577e
        public final Object f(O2.e eVar, Continuation continuation) {
            return Boolean.valueOf(eVar.b(C5120i0.f60841h));
        }

        @Override // K2.InterfaceC1577e
        public final Object g(Object obj, C1580h c1580h) {
            Object objA;
            O2.a aVarD = ((O2.e) obj).d();
            String str = (String) aVarD.c(C5120i0.f60841h);
            if (str != null) {
                try {
                    objA = O.valueOf(str);
                } catch (Throwable th2) {
                    objA = r.a(th2);
                }
                Object obj2 = O.LYRICS;
                if (objA instanceof q.a) {
                    objA = obj2;
                }
                O o10 = (O) objA;
                if (o10 == O.PRONUNCIATION) {
                    o10 = O.TRANSLITERATION;
                }
                aVarD.h(C5120i0.f60842i, new Integer(o10.ordinal()));
            }
            aVarD.g(C5120i0.f60841h);
            return aVarD.e();
        }
    }

    static {
        h.a("key_automation_disable_lyrics");
        h.a("key_is_offline_lyrics_enabled");
        f60835b = h.b("key_karaoke_animation_mode");
        f60836c = 2;
        f60837d = h.a("key_lyrics_translations_bubble_tip_dismissed");
        f60838e = h.b("key_lyrics_translations_button_display_count");
        f60839f = h.a("key_needs_lyrics_feature");
        f60840g = h.a("key_player_is_lyrics_feature_defaults_init");
        f60841h = h.d("key_player_lyrics_larger_text_option");
        f60842i = h.b("key_player_lyrics_larger_text_option_int");
        f60843j = O.LYRICS.ordinal();
        f60844k = h.a("key_player_lyrics_pronunciation_selected");
        l = h.a("key_player_lyrics_translation_selected");
        f60845m = h.a("key_player_return_to_lyrics");
        f60854v = new g();
    }

    public static final boolean a() {
        Boolean bool = f60853u;
        if (bool != null) {
            return bool.booleanValue();
        }
        Xj.c cVar = Y.f13596a;
        Boolean bool2 = (Boolean) C1699g.d(Xj.b.f26480b, new a(2, null));
        boolean zBooleanValue = bool2.booleanValue();
        f60853u = bool2;
        return zBooleanValue;
    }

    public static final int b() {
        Integer num = f60846n;
        if (num != null) {
            return num.intValue();
        }
        synchronized (f60834a) {
            Integer num2 = f60846n;
            if (num2 != null) {
                return num2.intValue();
            }
            Xj.c cVar = Y.f13596a;
            int iIntValue = ((Number) C1699g.d(Xj.b.f26480b, new b(2, null))).intValue();
            f60846n = Integer.valueOf(iIntValue);
            return iIntValue;
        }
    }

    public static final O c() {
        O o10 = f60850r;
        if (o10 != null) {
            return o10;
        }
        Xj.c cVar = Y.f13596a;
        O o11 = (O) C1699g.d(Xj.b.f26480b, new c(2, null));
        f60850r = o11;
        return o11;
    }

    public static final boolean d() {
        Boolean bool = f60847o;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60834a) {
            Boolean bool2 = f60847o;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Xj.c cVar = Y.f13596a;
            Boolean bool3 = (Boolean) C1699g.d(Xj.b.f26480b, new d(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f60847o = bool3;
            return zBooleanValue;
        }
    }

    public static final int e() {
        Integer num = f60848p;
        if (num != null) {
            return num.intValue();
        }
        Xj.c cVar = Y.f13596a;
        int iIntValue = ((Number) C1699g.d(Xj.b.f26480b, new e(2, null))).intValue();
        f60848p = Integer.valueOf(iIntValue);
        return iIntValue;
    }

    public static final boolean f() {
        Boolean bool = f60849q;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = (Boolean) h().d(f60840g, Boolean.FALSE);
        boolean zBooleanValue = bool2.booleanValue();
        f60849q = bool2;
        return zBooleanValue;
    }

    public static final boolean g() {
        Boolean bool = f60852t;
        if (bool != null) {
            return bool.booleanValue();
        }
        Xj.c cVar = Y.f13596a;
        Boolean bool2 = (Boolean) C1699g.d(Xj.b.f26480b, new f(2, null));
        boolean zBooleanValue = bool2.booleanValue();
        f60852t = bool2;
        return zBooleanValue;
    }

    public static E0 h() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.c().e();
    }

    public static C1824b0 i() {
        return new C1824b0(new C2367q(h().c(f60842i, Integer.valueOf(f60843j)), 1), new C5128m0(2, null));
    }

    public static C1824b0 j() {
        return new C1824b0(h().c(l, Boolean.TRUE), new C5136q0(2, null));
    }

    public static final void k(O option) {
        l.g(option, "option");
        if (option == O.PRONUNCIATION) {
            option = O.TRANSLITERATION;
        }
        f60850r = option;
        h().h(f60842i, Integer.valueOf(option.ordinal()));
    }

    public static final void l() {
        Boolean bool = Boolean.TRUE;
        f60849q = bool;
        h().h(f60840g, bool);
    }

    public static final void m(boolean z10) {
        f60851s = Boolean.valueOf(z10);
        h().h(f60844k, Boolean.valueOf(z10));
    }

    public static final void n(boolean z10) {
        f60852t = Boolean.valueOf(z10);
        h().h(l, Boolean.valueOf(z10));
    }

    public static final void o(boolean z10) {
        f60853u = Boolean.valueOf(z10);
        h().h(f60845m, Boolean.valueOf(z10));
    }
}
