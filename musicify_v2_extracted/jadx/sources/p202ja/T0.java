package p202ja;

import Nj.C1699g;
import Nj.G;
import Nj.Y;
import O2.e;
import O2.h;
import Qj.C1824b0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T0 f60558a = new T0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e.a<Boolean> f60559b = h.a("explicit_profiles_connect");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e.a<Boolean> f60560c = h.a("has_social_profile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e.a<Boolean> f60561d = h.a("is_blocked_social_onboarded");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<Boolean> f60562e = h.a("key_is_collaboration_playlist_tooltip_dismissed");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e.a<Boolean> f60563f = h.a("is_social_onboarded");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e.a<Boolean> f60564g = h.a("is_social_onboarding_cancelled");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e.a<Set<String>> f60565h = h.e("key_onboarding_follow_ids");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e.a<Integer> f60566i = h.b("key_private_profile_invitation_count");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e.a<String> f60567j = h.d("updated_profile_image_uri");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e.a<Set<String>> f60568k = h.e("key_share_palylist_ids");
    public static final e.a<Boolean> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final e.a<Boolean> f60569m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e.a<Boolean> f60570n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile Boolean f60571o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile Boolean f60572p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile Boolean f60573q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static volatile Boolean f60574r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static volatile Boolean f60575s;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.SocialPreferencesManager$cachedIsAllowExplicitProfilesConnect$2$initial$1", f = "SocialPreferencesManager.kt", l = {126}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60576a;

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
            int i10 = this.f60576a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            T0 t9 = T0.f60558a;
            C1824b0 c1824b0 = new C1824b0(T0.e().c(T0.f60559b, Boolean.TRUE), new U0(2, null));
            this.f60576a = 1;
            Object objV = Q0.v(c1824b0, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.SocialPreferencesManager$cachedIsBlockedSocialOnboarded$2$initial$1", f = "SocialPreferencesManager.kt", l = {BR.isTabletPortrait}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60577a;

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
            int i10 = this.f60577a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            T0 t9 = T0.f60558a;
            C1824b0 c1824b0 = new C1824b0(T0.e().c(T0.f60561d, Boolean.FALSE), new V0(2, null));
            this.f60577a = 1;
            Object objV = Q0.v(c1824b0, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.SocialPreferencesManager$cachedIsCollaborationPlaylistTooltipDismissed$2$initial$1", f = "SocialPreferencesManager.kt", l = {BR.monthTextColor}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60578a;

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
            int i10 = this.f60578a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            this.f60578a = 1;
            Object objE = T0.e().e(T0.f60562e, Boolean.FALSE, this);
            return objE == aVar ? aVar : objE;
        }
    }

    static {
        h.a("show_social_reminder_collection");
        h.a("show_social_reminder_for_you");
        h.a("show_social_reminder_left_nav");
        l = h.a("key_show_social_onboarding_on_launch");
        f60569m = h.a("refresh_social_badge");
        f60570n = h.a("refresh_social_profile");
        h.e("key_social_profile_recommended_ids");
        h.c("userprofile_lastvalidated_at");
    }

    public static final boolean a() {
        Boolean bool = f60571o;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60558a) {
            Boolean bool2 = f60571o;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Xj.c cVar = Y.f13596a;
            Boolean bool3 = (Boolean) C1699g.d(Xj.b.f26480b, new a(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f60571o = bool3;
            return zBooleanValue;
        }
    }

    public static final boolean b() {
        Boolean bool = f60573q;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60558a) {
            Boolean bool2 = f60573q;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Xj.c cVar = Y.f13596a;
            Boolean bool3 = (Boolean) C1699g.d(Xj.b.f26480b, new b(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f60573q = bool3;
            return zBooleanValue;
        }
    }

    public static final boolean c() {
        Boolean bool = f60574r;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60558a) {
            Boolean bool2 = f60574r;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Xj.c cVar = Y.f13596a;
            Boolean bool3 = (Boolean) C1699g.d(Xj.b.f26480b, new c(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            f60574r = bool3;
            return zBooleanValue;
        }
    }

    public static final boolean d() {
        Boolean bool = f60575s;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (f60558a) {
            Boolean bool2 = f60575s;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Boolean bool3 = (Boolean) e().d(f60563f, Boolean.FALSE);
            boolean zBooleanValue = bool3.booleanValue();
            f60575s = bool3;
            return zBooleanValue;
        }
    }

    public static E0 e() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.c().e();
    }

    public static final Object f(i iVar) {
        return e().e(f60560c, Boolean.FALSE, iVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object g(p150gi.c cVar) {
        W0 w10;
        if (cVar instanceof W0) {
            w10 = (W0) cVar;
            int i10 = w10.f60586b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w10.f60586b = i10 - Integer.MIN_VALUE;
            } else {
                w10 = new W0(cVar);
            }
        } else {
            w10 = new W0(cVar);
        }
        Object objE = w10.f60585a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = w10.f60586b;
        if (i11 == 0) {
            r.b(objE);
            E0 e0E = e();
            Boolean bool = Boolean.TRUE;
            w10.f60586b = 1;
            objE = e0E.e(f60559b, bool, w10);
            if (objE != aVar) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objE);
            return objE;
        }
        r.b(objE);
        if (!((Boolean) objE).booleanValue()) {
            return Boolean.FALSE;
        }
        E0 e0E2 = e();
        Boolean bool2 = Boolean.FALSE;
        w10.f60586b = 2;
        Object objE2 = e0E2.e(f60563f, bool2, w10);
        return objE2 == aVar ? aVar : objE2;
    }

    public static final boolean h() {
        return ((Boolean) e().d(f60563f, Boolean.FALSE)).booleanValue();
    }

    public static final boolean i() {
        if (((Boolean) e().d(f60559b, Boolean.TRUE)).booleanValue()) {
            return h();
        }
        return false;
    }

    public static final void j(boolean z10) {
        synchronized (f60558a) {
            f60571o = Boolean.valueOf(z10);
            Unit unit = Unit.f62964a;
        }
        e().h(f60559b, Boolean.valueOf(z10));
    }

    public static final void k(boolean z10) {
        synchronized (f60558a) {
            f60573q = Boolean.valueOf(z10);
            Unit unit = Unit.f62964a;
        }
        e().h(f60561d, Boolean.valueOf(z10));
    }

    public static final void l(boolean z10) {
        synchronized (f60558a) {
            f60572p = Boolean.valueOf(z10);
            Unit unit = Unit.f62964a;
        }
        e().h(f60560c, Boolean.valueOf(z10));
    }

    public static final void m(boolean z10) {
        synchronized (f60558a) {
            f60575s = Boolean.valueOf(z10);
            Unit unit = Unit.f62964a;
        }
        e().h(f60563f, Boolean.valueOf(z10));
    }

    public static final void n(boolean z10) {
        e().h(f60570n, Boolean.valueOf(z10));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object o(p150gi.c cVar) {
        Y0 y10;
        if (cVar instanceof Y0) {
            y10 = (Y0) cVar;
            int i10 = y10.f60631b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                y10.f60631b = i10 - Integer.MIN_VALUE;
            } else {
                y10 = new Y0(cVar);
            }
        } else {
            y10 = new Y0(cVar);
        }
        Object objV = y10.f60630a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = y10.f60631b;
        if (i11 == 0) {
            r.b(objV);
            if (f60571o != null) {
                return Unit.f62964a;
            }
            C1824b0 c1824b0 = new C1824b0(e().c(f60559b, Boolean.TRUE), new U0(2, null));
            y10.f60631b = 1;
            objV = Q0.v(c1824b0, y10);
            if (objV == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objV);
        }
        Boolean bool = (Boolean) objV;
        bool.booleanValue();
        synchronized (f60558a) {
            if (f60571o == null) {
                f60571o = bool;
            }
        }
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object p(p150gi.c cVar) {
        Z0 z10;
        if (cVar instanceof Z0) {
            z10 = (Z0) cVar;
            int i10 = z10.f60637b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                z10.f60637b = i10 - Integer.MIN_VALUE;
            } else {
                z10 = new Z0(cVar);
            }
        } else {
            z10 = new Z0(cVar);
        }
        Object objV = z10.f60636a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = z10.f60637b;
        if (i11 == 0) {
            r.b(objV);
            if (f60575s != null) {
                return Unit.f62964a;
            }
            C1824b0 c1824b0 = new C1824b0(e().c(f60563f, Boolean.FALSE), new X0(2, null));
            z10.f60637b = 1;
            objV = Q0.v(c1824b0, z10);
            if (objV == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objV);
        }
        Boolean bool = (Boolean) objV;
        bool.booleanValue();
        synchronized (f60558a) {
            if (f60575s == null) {
                f60575s = bool;
            }
        }
        return Unit.f62964a;
    }
}
