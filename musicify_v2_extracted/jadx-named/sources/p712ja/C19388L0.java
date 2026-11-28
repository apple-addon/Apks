package p712ja;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import com.apple.android.music.AppleMusicApplication;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import p064Ck.C0721v0;
import p149Gj.C1725p;
import p149Gj.C1731v;
import p279N5.C3865U;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p346Qa.C4775a;
import p346Qa.C4776b;
import p355Qj.InterfaceC4899x0;
import p368Rb.C5067m;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;

/* JADX INFO: renamed from: ja.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19388L0 {

    /* JADX INFO: renamed from: a */
    public static final C19388L0 f62081a = new C19388L0();

    /* JADX INFO: renamed from: b */
    public static final C6877d f62082b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC4310e.a<Boolean> f62083c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<Boolean> f62084d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<String> f62085e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<String> f62086f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC4310e.a<String> f62087g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC4310e.a<String> f62088h;

    /* JADX INFO: renamed from: i */
    public static final AbstractC4310e.a<Boolean> f62089i;

    /* JADX INFO: renamed from: j */
    public static final AbstractC4310e.a<String> f62090j;

    /* JADX INFO: renamed from: k */
    public static final AbstractC4310e.a<Boolean> f62091k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC4310e.a<Boolean> f62092l;

    /* JADX INFO: renamed from: m */
    public static final AbstractC4310e.a<Boolean> f62093m;

    /* JADX INFO: renamed from: n */
    public static final AbstractC4310e.a<Boolean> f62094n;

    /* JADX INFO: renamed from: o */
    public static final C8543t f62095o;

    /* JADX INFO: renamed from: p */
    public static final C8543t f62096p;

    /* JADX INFO: renamed from: q */
    public static final C8543t f62097q;

    /* JADX INFO: renamed from: r */
    public static final C8543t f62098r;

    static {
        C7858c c7858c = C4087Y.f13770a;
        f62082b = C4054H.m6142a(ExecutorC7857b.f26834b.plus(C1725p.m2943c()));
        f62083c = C4313h.m6542a("key_allow_explicit_content");
        f62084d = C4313h.m6542a("key_explicit_set");
        f62085e = C4313h.m6545d("PIN");
        C4313h.m6545d("key_rating_movies");
        C4313h.m6545d("key_rating_tv_shows");
        f62086f = C4313h.m6545d("key_rating_movies_new");
        f62087g = C4313h.m6545d("key_rating_tv_shows_new");
        f62088h = C4313h.m6545d("explicit_badge_indicator");
        C4313h.m6545d("explicit_indicator_text");
        f62089i = C4313h.m6542a("explicit_general_restrictions_enabled");
        f62090j = C4313h.m6545d("key_is_account_restricted");
        f62091k = C4313h.m6542a("key_music_videos_allowed");
        C4313h.m6542a("key_allow_music_video_content_switch");
        f62092l = C4313h.m6542a("atpwatl_dialog");
        f62093m = C4313h.m6542a("explicit_default_dialog_shown");
        C4313h.m6543b("content_explicit_default_dialog_show_count");
        f62094n = C4313h.m6542a("key_explicit_content_default");
        f62095o = C8535l.m11031b(new C0721v0(9));
        f62096p = C8535l.m11031b(new C5067m(3));
        C8535l.m11031b(new C4775a(5));
        f62097q = C8535l.m11031b(new C4776b(7));
        f62098r = C8535l.m11031b(new C3865U(6));
    }

    /* JADX INFO: renamed from: a */
    public static C19374E0 m25696a() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().m15187e();
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m25697d() {
        return ((Boolean) ((InterfaceC4899x0) f62095o.getValue()).getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m25698e() {
        return ((Boolean) m25696a().m25679d(f62084d, Boolean.FALSE)).booleanValue();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m25699f() {
        return ((Boolean) m25696a().m25679d(f62089i, Boolean.FALSE)).booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public static final void m25700g(boolean z10) {
        m25696a().m25683h(f62083c, Boolean.valueOf(z10));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m25701b(AbstractC18775c abstractC18775c) {
        C19384J0 c19384j0;
        if (abstractC18775c instanceof C19384J0) {
            c19384j0 = (C19384J0) abstractC18775c;
            int i10 = c19384j0.f62070c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19384j0.f62070c = i10 - Integer.MIN_VALUE;
            } else {
                c19384j0 = new C19384J0(this, abstractC18775c);
            }
        } else {
            c19384j0 = new C19384J0(this, abstractC18775c);
        }
        Object objM25680e = c19384j0.f62068a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19384j0.f62070c;
        if (i11 == 0) {
            C8541r.m11034b(objM25680e);
            C19374E0 c19374e0M25696a = m25696a();
            c19384j0.f62070c = 1;
            objM25680e = c19374e0M25696a.m25680e(f62086f, "", c19384j0);
            if (objM25680e == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM25680e);
        }
        Integer numM2967q = C1731v.m2967q((String) objM25680e);
        return new Integer(numM2967q != null ? numM2967q.intValue() : 900);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m25702c(AbstractC18775c abstractC18775c) {
        C19386K0 c19386k0;
        if (abstractC18775c instanceof C19386K0) {
            c19386k0 = (C19386K0) abstractC18775c;
            int i10 = c19386k0.f62075c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19386k0.f62075c = i10 - Integer.MIN_VALUE;
            } else {
                c19386k0 = new C19386K0(this, abstractC18775c);
            }
        } else {
            c19386k0 = new C19386K0(this, abstractC18775c);
        }
        Object objM25680e = c19386k0.f62073a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19386k0.f62075c;
        if (i11 == 0) {
            C8541r.m11034b(objM25680e);
            C19374E0 c19374e0M25696a = m25696a();
            c19386k0.f62075c = 1;
            objM25680e = c19374e0M25696a.m25680e(f62087g, "", c19386k0);
            if (objM25680e == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM25680e);
        }
        Integer numM2967q = C1731v.m2967q((String) objM25680e);
        return new Integer(numM2967q != null ? numM2967q.intValue() : 900);
    }
}
