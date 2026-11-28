package p202ja;

import Nj.C1699g;
import Nj.G;
import Nj.Y;
import O2.e;
import O2.h;
import Qj.C1824b0;
import Xj.b;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.x;
import p150gi.c;
import p150gi.i;
import p308oi.p;
import p474x9.a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M0 f60526a = new M0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e.a<Boolean> f60527b = h.a("key_is_show_search_weights_enabled");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e.a<Long> f60528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e.a<String> f60529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<Integer> f60530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile Long f60531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile Integer f60532g;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.SearchPreferencesManager$cachedLastUsedSearchTab$2$initial$1", f = "SearchPreferencesManager.kt", l = {188}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Integer>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60533a;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Integer> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60533a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            M0.f60526a.getClass();
            C1824b0 c1824b0 = new C1824b0(M0.c().c(M0.f60530e, 0), new Q0(2, null));
            this.f60533a = 1;
            Object objV = Q0.v(c1824b0, this);
            return objV == aVar ? aVar : objV;
        }
    }

    static {
        h.a("key_search2_show_recently_searched_widget");
        f60528c = h.c("key_search_nonsub_upsell_close_time");
        h.d("recent_search");
        f60529d = h.d("recent_search_media_entity");
        f60530e = h.b("last_used_search_tab_ordinal");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Serializable a(M0 m10, c cVar) {
        O0 o10;
        m10.getClass();
        if (cVar instanceof O0) {
            o10 = (O0) cVar;
            int i10 = o10.f60542c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                o10.f60542c = i10 - Integer.MIN_VALUE;
            } else {
                o10 = new O0(m10, cVar);
            }
        } else {
            o10 = new O0(m10, cVar);
        }
        Object objF = o10.f60540a;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = o10.f60542c;
        e.a<String> aVar = f60529d;
        if (i11 == 0) {
            r.b(objF);
            E0 e0C = c();
            o10.f60542c = 1;
            objF = e0C.f(aVar, o10);
            if (objF != obj) {
            }
            return (Serializable) obj;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(objF);
        String str = (String) objF;
        obj = x.f36258a;
        if (str != null && str.length() != 0) {
            try {
                List<MediaEntity> listC = a2.c(str);
                if (listC != null) {
                    obj = listC;
                }
            } catch (p044bk.i e10) {
                e10.getMessage();
                p080dc.c.c(new Exception("getRecentSearchesMediaEntity(): Exception while json parsing", e10));
                f60526a.getClass();
                c().h(aVar, null);
            }
        }
        return (Serializable) obj;
    }

    public static final int b() {
        Integer num = f60532g;
        if (num != null) {
            return num.intValue();
        }
        synchronized (f60526a) {
            Integer num2 = f60532g;
            if (num2 != null) {
                return num2.intValue();
            }
            Xj.c cVar = Y.f13596a;
            int iIntValue = ((Number) C1699g.d(b.f26480b, new a(2, null))).intValue();
            f60532g = Integer.valueOf(iIntValue);
            return iIntValue;
        }
    }

    public static E0 c() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.c().e();
    }
}
