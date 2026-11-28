package p712ja;

import ai.C8541r;
import bi.C10085x;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.List;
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
import p569bk.C10097i;
import p603dc.C18088c;
import p803oi.InterfaceC21237p;
import p950x9.C25000a2;

/* JADX INFO: renamed from: ja.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19390M0 {

    /* JADX INFO: renamed from: a */
    public static final C19390M0 f62101a = new C19390M0();

    /* JADX INFO: renamed from: b */
    public static final AbstractC4310e.a<Boolean> f62102b = C4313h.m6542a("key_is_show_search_weights_enabled");

    /* JADX INFO: renamed from: c */
    public static final AbstractC4310e.a<Long> f62103c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<String> f62104d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<Integer> f62105e;

    /* JADX INFO: renamed from: f */
    public static volatile Long f62106f;

    /* JADX INFO: renamed from: g */
    public static volatile Integer f62107g;

    /* JADX INFO: renamed from: ja.M0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.SearchPreferencesManager$cachedLastUsedSearchTab$2$initial$1", m24904f = "SearchPreferencesManager.kt", m24905l = {188}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Integer>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62108a;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Integer> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62108a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19390M0.f62101a.getClass();
            C4855b0 c4855b0 = new C4855b0(C19390M0.m25705c().m25678c(C19390M0.f62105e, 0), new C19398Q0(2, null));
            this.f62108a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    static {
        C4313h.m6542a("key_search2_show_recently_searched_widget");
        f62103c = C4313h.m6544c("key_search_nonsub_upsell_close_time");
        C4313h.m6545d("recent_search");
        f62104d = C4313h.m6545d("recent_search_media_entity");
        f62105e = C4313h.m6543b("last_used_search_tab_ordinal");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final Serializable m25703a(C19390M0 c19390m0, AbstractC18775c abstractC18775c) {
        C19394O0 c19394o0;
        c19390m0.getClass();
        if (abstractC18775c instanceof C19394O0) {
            c19394o0 = (C19394O0) abstractC18775c;
            int i10 = c19394o0.f62117c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19394o0.f62117c = i10 - Integer.MIN_VALUE;
            } else {
                c19394o0 = new C19394O0(c19390m0, abstractC18775c);
            }
        } else {
            c19394o0 = new C19394O0(c19390m0, abstractC18775c);
        }
        Object objM25681f = c19394o0.f62115a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19394o0.f62117c;
        AbstractC4310e.a<String> aVar = f62104d;
        if (i11 == 0) {
            C8541r.m11034b(objM25681f);
            C19374E0 c19374e0M25705c = m25705c();
            c19394o0.f62117c = 1;
            objM25681f = c19374e0M25705c.m25681f(aVar, c19394o0);
            if (objM25681f != obj) {
            }
            return (Serializable) obj;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(objM25681f);
        String str = (String) objM25681f;
        obj = C10085x.f36819a;
        if (str != null && str.length() != 0) {
            try {
                List<MediaEntity> listM31160c = C25000a2.m31160c(str);
                if (listM31160c != null) {
                    obj = listM31160c;
                }
            } catch (C10097i e10) {
                e10.getMessage();
                C18088c.m24076c(new Exception("getRecentSearchesMediaEntity(): Exception while json parsing", e10));
                f62101a.getClass();
                m25705c().m25683h(aVar, null);
            }
        }
        return (Serializable) obj;
    }

    /* JADX INFO: renamed from: b */
    public static final int m25704b() {
        Integer num = f62107g;
        if (num != null) {
            return num.intValue();
        }
        synchronized (f62101a) {
            Integer num2 = f62107g;
            if (num2 != null) {
                return num2.intValue();
            }
            C7858c c7858c = C4087Y.f13770a;
            int iIntValue = ((Number) C4101g.m6222d(ExecutorC7857b.f26834b, new a(2, null))).intValue();
            f62107g = Integer.valueOf(iIntValue);
            return iIntValue;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C19374E0 m25705c() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().m15187e();
    }
}
