package p202ja;

import Ck.v0;
import Gj.p;
import Gj.v;
import N5.U;
import Nj.H;
import Nj.Y;
import O2.e;
import O2.h;
import Qa.a;
import Qj.x0;
import Rb.m;
import Uj.C2505d;
import Xj.b;
import Xj.c;
import com.apple.android.music.AppleMusicApplication;
import p020ai.l;
import p020ai.r;
import p020ai.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final L0 f60507a = new L0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2505d f60508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e.a<Boolean> f60509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e.a<Boolean> f60510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<String> f60511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e.a<String> f60512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e.a<String> f60513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e.a<String> f60514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e.a<Boolean> f60515i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e.a<String> f60516j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e.a<Boolean> f60517k;
    public static final e.a<Boolean> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final e.a<Boolean> f60518m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e.a<Boolean> f60519n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final t f60520o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final t f60521p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final t f60522q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final t f60523r;

    static {
        c cVar = Y.f13596a;
        f60508b = H.a(b.f26480b.plus(p.c()));
        f60509c = h.a("key_allow_explicit_content");
        f60510d = h.a("key_explicit_set");
        f60511e = h.d("PIN");
        h.d("key_rating_movies");
        h.d("key_rating_tv_shows");
        f60512f = h.d("key_rating_movies_new");
        f60513g = h.d("key_rating_tv_shows_new");
        f60514h = h.d("explicit_badge_indicator");
        h.d("explicit_indicator_text");
        f60515i = h.a("explicit_general_restrictions_enabled");
        f60516j = h.d("key_is_account_restricted");
        f60517k = h.a("key_music_videos_allowed");
        h.a("key_allow_music_video_content_switch");
        l = h.a("atpwatl_dialog");
        f60518m = h.a("explicit_default_dialog_shown");
        h.b("content_explicit_default_dialog_show_count");
        f60519n = h.a("key_explicit_content_default");
        f60520o = l.b(new v0(9));
        f60521p = l.b(new m(3));
        l.b(new a(5));
        f60522q = l.b(new Qa.b(7));
        f60523r = l.b(new U(6));
    }

    public static E0 a() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.c().e();
    }

    public static final boolean d() {
        return ((Boolean) ((x0) f60520o.getValue()).getValue()).booleanValue();
    }

    public static final boolean e() {
        return ((Boolean) a().d(f60510d, Boolean.FALSE)).booleanValue();
    }

    public static final boolean f() {
        return ((Boolean) a().d(f60515i, Boolean.FALSE)).booleanValue();
    }

    public static final void g(boolean z10) {
        a().h(f60509c, Boolean.valueOf(z10));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(p150gi.c cVar) {
        J0 j10;
        if (cVar instanceof J0) {
            j10 = (J0) cVar;
            int i10 = j10.f60496c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                j10.f60496c = i10 - Integer.MIN_VALUE;
            } else {
                j10 = new J0(this, cVar);
            }
        } else {
            j10 = new J0(this, cVar);
        }
        Object objE = j10.f60494a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = j10.f60496c;
        if (i11 == 0) {
            r.b(objE);
            E0 e0A = a();
            j10.f60496c = 1;
            objE = e0A.e(f60512f, "", j10);
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objE);
        }
        Integer numQ = v.q((String) objE);
        return new Integer(numQ != null ? numQ.intValue() : 900);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(p150gi.c cVar) {
        K0 k10;
        if (cVar instanceof K0) {
            k10 = (K0) cVar;
            int i10 = k10.f60501c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                k10.f60501c = i10 - Integer.MIN_VALUE;
            } else {
                k10 = new K0(this, cVar);
            }
        } else {
            k10 = new K0(this, cVar);
        }
        Object objE = k10.f60499a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = k10.f60501c;
        if (i11 == 0) {
            r.b(objE);
            E0 e0A = a();
            k10.f60501c = 1;
            objE = e0A.e(f60513g, "", k10);
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objE);
        }
        Integer numQ = v.q((String) objE);
        return new Integer(numQ != null ? numQ.intValue() : 900);
    }
}
