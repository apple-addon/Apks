package p712ja;

import ai.C8541r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Set;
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

/* JADX INFO: renamed from: ja.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19403T0 {

    /* JADX INFO: renamed from: a */
    public static final C19403T0 f62133a = new C19403T0();

    /* JADX INFO: renamed from: b */
    public static final AbstractC4310e.a<Boolean> f62134b = C4313h.m6542a("explicit_profiles_connect");

    /* JADX INFO: renamed from: c */
    public static final AbstractC4310e.a<Boolean> f62135c = C4313h.m6542a("has_social_profile");

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<Boolean> f62136d = C4313h.m6542a("is_blocked_social_onboarded");

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<Boolean> f62137e = C4313h.m6542a("key_is_collaboration_playlist_tooltip_dismissed");

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<Boolean> f62138f = C4313h.m6542a("is_social_onboarded");

    /* JADX INFO: renamed from: g */
    public static final AbstractC4310e.a<Boolean> f62139g = C4313h.m6542a("is_social_onboarding_cancelled");

    /* JADX INFO: renamed from: h */
    public static final AbstractC4310e.a<Set<String>> f62140h = C4313h.m6546e("key_onboarding_follow_ids");

    /* JADX INFO: renamed from: i */
    public static final AbstractC4310e.a<Integer> f62141i = C4313h.m6543b("key_private_profile_invitation_count");

    /* JADX INFO: renamed from: j */
    public static final AbstractC4310e.a<String> f62142j = C4313h.m6545d("updated_profile_image_uri");

    /* JADX INFO: renamed from: k */
    public static final AbstractC4310e.a<Set<String>> f62143k = C4313h.m6546e("key_share_palylist_ids");

    /* JADX INFO: renamed from: l */
    public static final AbstractC4310e.a<Boolean> f62144l;

    /* JADX INFO: renamed from: m */
    public static final AbstractC4310e.a<Boolean> f62145m;

    /* JADX INFO: renamed from: n */
    public static final AbstractC4310e.a<Boolean> f62146n;

    /* JADX INFO: renamed from: o */
    public static volatile Boolean f62147o;

    /* JADX INFO: renamed from: p */
    public static volatile Boolean f62148p;

    /* JADX INFO: renamed from: q */
    public static volatile Boolean f62149q;

    /* JADX INFO: renamed from: r */
    public static volatile Boolean f62150r;

    /* JADX INFO: renamed from: s */
    public static volatile Boolean f62151s;

    /* JADX INFO: renamed from: ja.T0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.SocialPreferencesManager$cachedIsAllowExplicitProfilesConnect$2$initial$1", m24904f = "SocialPreferencesManager.kt", m24905l = {126}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62152a;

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
            int i10 = this.f62152a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19403T0 c19403t0 = C19403T0.f62133a;
            C4855b0 c4855b0 = new C4855b0(C19403T0.m25717e().m25678c(C19403T0.f62134b, Boolean.TRUE), new C19405U0(2, null));
            this.f62152a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX INFO: renamed from: ja.T0$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.SocialPreferencesManager$cachedIsBlockedSocialOnboarded$2$initial$1", m24904f = "SocialPreferencesManager.kt", m24905l = {C13449BR.isTabletPortrait}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62153a;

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
            int i10 = this.f62153a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19403T0 c19403t0 = C19403T0.f62133a;
            C4855b0 c4855b0 = new C4855b0(C19403T0.m25717e().m25678c(C19403T0.f62136d, Boolean.FALSE), new C19407V0(2, null));
            this.f62153a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX INFO: renamed from: ja.T0$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.SocialPreferencesManager$cachedIsCollaborationPlaylistTooltipDismissed$2$initial$1", m24904f = "SocialPreferencesManager.kt", m24905l = {C13449BR.monthTextColor}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62154a;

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
            int i10 = this.f62154a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            this.f62154a = 1;
            Object objM25680e = C19403T0.m25717e().m25680e(C19403T0.f62137e, Boolean.FALSE, this);
            return objM25680e == enumC18475a ? enumC18475a : objM25680e;
        }
    }

    static {
        C4313h.m6542a("show_social_reminder_collection");
        C4313h.m6542a("show_social_reminder_for_you");
        C4313h.m6542a("show_social_reminder_left_nav");
        f62144l = C4313h.m6542a("key_show_social_onboarding_on_launch");
        f62145m = C4313h.m6542a("refresh_social_badge");
        f62146n = C4313h.m6542a("refresh_social_profile");
        C4313h.m6546e("key_social_profile_recommended_ids");
        C4313h.m6544c("userprofile_lastvalidated_at");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m25713a() {
        Boolean bool = f62147o;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f62133a) {
            Boolean bool2 = f62147o;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            C7858c c7858c = C4087Y.f13770a;
            Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new a(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f62147o = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m25714b() {
        Boolean bool = f62149q;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f62133a) {
            Boolean bool2 = f62149q;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            C7858c c7858c = C4087Y.f13770a;
            Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new b(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f62149q = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m25715c() {
        Boolean bool = f62150r;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f62133a) {
            Boolean bool2 = f62150r;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            C7858c c7858c = C4087Y.f13770a;
            Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new c(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f62150r = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m25716d() {
        Boolean bool = f62151s;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f62133a) {
            Boolean bool2 = f62151s;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Boolean bool3 = (Boolean) m25717e().m25679d(f62138f, Boolean.FALSE);
            boolean zBooleanValue = bool3.booleanValue();
            f62151s = bool3;
            return zBooleanValue;
        }
    }

    /* JADX INFO: renamed from: e */
    public static C19374E0 m25717e() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().m15187e();
    }

    /* JADX INFO: renamed from: f */
    public static final Object m25718f(AbstractC18781i abstractC18781i) {
        return m25717e().m25680e(f62135c, Boolean.FALSE, abstractC18781i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public static final Object m25719g(AbstractC18775c abstractC18775c) {
        C19409W0 c19409w0;
        if (abstractC18775c instanceof C19409W0) {
            c19409w0 = (C19409W0) abstractC18775c;
            int i10 = c19409w0.f62162b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19409w0.f62162b = i10 - Integer.MIN_VALUE;
            } else {
                c19409w0 = new C19409W0(abstractC18775c);
            }
        } else {
            c19409w0 = new C19409W0(abstractC18775c);
        }
        Object objM25680e = c19409w0.f62161a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19409w0.f62162b;
        if (i11 == 0) {
            C8541r.m11034b(objM25680e);
            C19374E0 c19374e0M25717e = m25717e();
            Boolean bool = Boolean.TRUE;
            c19409w0.f62162b = 1;
            objM25680e = c19374e0M25717e.m25680e(f62134b, bool, c19409w0);
            if (objM25680e != enumC18475a) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM25680e);
            return objM25680e;
        }
        C8541r.m11034b(objM25680e);
        if (!((Boolean) objM25680e).booleanValue()) {
            return Boolean.FALSE;
        }
        C19374E0 c19374e0M25717e2 = m25717e();
        Boolean bool2 = Boolean.FALSE;
        c19409w0.f62162b = 2;
        Object objM25680e2 = c19374e0M25717e2.m25680e(f62138f, bool2, c19409w0);
        return objM25680e2 == enumC18475a ? enumC18475a : objM25680e2;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m25720h() {
        return ((Boolean) m25717e().m25679d(f62138f, Boolean.FALSE)).booleanValue();
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m25721i() {
        if (((Boolean) m25717e().m25679d(f62134b, Boolean.TRUE)).booleanValue()) {
            return m25720h();
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static final void m25722j(boolean z10) {
        synchronized (f62133a) {
            f62147o = Boolean.valueOf(z10);
            Unit unit = Unit.f64582a;
        }
        m25717e().m25683h(f62134b, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: k */
    public static final void m25723k(boolean z10) {
        synchronized (f62133a) {
            f62149q = Boolean.valueOf(z10);
            Unit unit = Unit.f64582a;
        }
        m25717e().m25683h(f62136d, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: l */
    public static final void m25724l(boolean z10) {
        synchronized (f62133a) {
            f62148p = Boolean.valueOf(z10);
            Unit unit = Unit.f64582a;
        }
        m25717e().m25683h(f62135c, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: m */
    public static final void m25725m(boolean z10) {
        synchronized (f62133a) {
            f62151s = Boolean.valueOf(z10);
            Unit unit = Unit.f64582a;
        }
        m25717e().m25683h(f62138f, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: n */
    public static final void m25726n(boolean z10) {
        m25717e().m25683h(f62146n, Boolean.valueOf(z10));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public static final Object m25727o(AbstractC18775c abstractC18775c) {
        C19413Y0 c19413y0;
        if (abstractC18775c instanceof C19413Y0) {
            c19413y0 = (C19413Y0) abstractC18775c;
            int i10 = c19413y0.f62209b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19413y0.f62209b = i10 - Integer.MIN_VALUE;
            } else {
                c19413y0 = new C19413Y0(abstractC18775c);
            }
        } else {
            c19413y0 = new C19413Y0(abstractC18775c);
        }
        Object objM16692v = c19413y0.f62208a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19413y0.f62209b;
        if (i11 == 0) {
            C8541r.m11034b(objM16692v);
            if (f62147o != null) {
                return Unit.f64582a;
            }
            C4855b0 c4855b0 = new C4855b0(m25717e().m25678c(f62134b, Boolean.TRUE), new C19405U0(2, null));
            c19413y0.f62209b = 1;
            objM16692v = C12947Q0.m16692v(c4855b0, c19413y0);
            if (objM16692v == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM16692v);
        }
        Boolean bool = (Boolean) objM16692v;
        bool.booleanValue();
        synchronized (f62133a) {
            if (f62147o == null) {
                f62147o = bool;
            }
        }
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: p */
    public static final Object m25728p(AbstractC18775c abstractC18775c) {
        C19415Z0 c19415z0;
        if (abstractC18775c instanceof C19415Z0) {
            c19415z0 = (C19415Z0) abstractC18775c;
            int i10 = c19415z0.f62215b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19415z0.f62215b = i10 - Integer.MIN_VALUE;
            } else {
                c19415z0 = new C19415Z0(abstractC18775c);
            }
        } else {
            c19415z0 = new C19415Z0(abstractC18775c);
        }
        Object objM16692v = c19415z0.f62214a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19415z0.f62215b;
        if (i11 == 0) {
            C8541r.m11034b(objM16692v);
            if (f62151s != null) {
                return Unit.f64582a;
            }
            C4855b0 c4855b0 = new C4855b0(m25717e().m25678c(f62138f, Boolean.FALSE), new C19411X0(2, null));
            c19415z0.f62215b = 1;
            objM16692v = C12947Q0.m16692v(c4855b0, c19415z0);
            if (objM16692v == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM16692v);
        }
        Boolean bool = (Boolean) objM16692v;
        bool.booleanValue();
        synchronized (f62133a) {
            if (f62151s == null) {
                f62151s = bool;
            }
        }
        return Unit.f64582a;
    }
}
