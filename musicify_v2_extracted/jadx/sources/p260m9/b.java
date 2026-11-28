package p260m9;

import Nj.C1699g;
import Nj.G;
import Nj.Y;
import O2.h;
import Qj.InterfaceC1832g;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.utils.H;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p150gi.e;
import p150gi.i;
import p202ja.E0;
import p202ja.K;
import p202ja.M0;
import p202ja.N;
import p202ja.P0;
import p202ja.T;
import p202ja.T0;
import p308oi.p;
import p380s9.c;
import p474x9.a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, Long> f65170a = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.mediaapi.MediaApiSharedPreferencesImpl$getTimestamp$1$fromDisk$1", f = "MediaApiSharedPreferencesImpl.kt", l = {78}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Long>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f65171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f65172b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f65172b = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f65172b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Long> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f65171a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            E0 e0E = AppleMusicApplication.a.c().e();
            O2.e.a<Long> aVarC = h.c(this.f65172b);
            Long l = new Long(0L);
            this.f65171a = 1;
            Object objE = e0E.e(aVarC, l, this);
            return objE == aVar ? aVar : objE;
        }
    }

    @Override // p380s9.c
    public final boolean a() {
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return mediaPlaybackPreferences.getUseCellularData(AppleMusicApplication.a.a());
    }

    @Override // p380s9.c
    public final void b(String str, String token) {
        l.g(token, "token");
        T.f(str, token);
    }

    @Override // p380s9.c
    public final void c() {
        M0.f60526a.getClass();
        M0.c().h(M0.f60529d, null);
    }

    @Override // p380s9.c
    public final boolean d() {
        return T0.i();
    }

    @Override // p380s9.c
    public final ArrayList e() {
        M0 m10 = M0.f60526a;
        Xj.c cVar = Y.f13596a;
        return v.O0((List) C1699g.d(Xj.b.f26480b, new P0(2, null)));
    }

    @Override // p380s9.c
    public final long f(String str) {
        ConcurrentHashMap<String, Long> concurrentHashMap = this.f65170a;
        Long l = concurrentHashMap.get(str);
        if (l != null) {
            return l.longValue();
        }
        try {
            Xj.c cVar = Y.f13596a;
            long jLongValue = ((Number) C1699g.d(Xj.b.f26480b, new a(str, null))).longValue();
            Long lPutIfAbsent = concurrentHashMap.putIfAbsent(str, Long.valueOf(jLongValue));
            return lPutIfAbsent != null ? lPutIfAbsent.longValue() : jLongValue;
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // p380s9.c
    public final void g(String str) {
        T.f60556a.getClass();
        String TAG = T.f60557b;
        l.f(TAG, "TAG");
        Xj.c cVar = Y.f13596a;
        H.a(TAG, Xj.b.f26480b, new N("key_music_user_token", str, null));
    }

    @Override // p380s9.c
    public final String getMusicUserToken() {
        T.f60556a.getClass();
        Xj.c cVar = Y.f13596a;
        return (String) C1699g.d(Xj.b.f26480b, new K("key_music_user_token", null));
    }

    @Override // p380s9.c
    public final void h(List<MediaEntity> recentlySearchedList) {
        l.g(recentlySearchedList, "recentlySearchedList");
        M0 m10 = M0.f60526a;
        try {
            String strE = a2.e(recentlySearchedList);
            M0.f60526a.getClass();
            M0.c().h(M0.f60529d, strE);
        } catch (p044bk.i e10) {
            StringBuilder sb2 = new StringBuilder();
            for (MediaEntity mediaEntity : recentlySearchedList) {
                sb2.append(mediaEntity.getId());
                sb2.append("-");
                sb2.append(mediaEntity.getTitle());
                sb2.append("-");
                sb2.append(mediaEntity.getContentType());
                sb2.append("-");
                sb2.append(mediaEntity.getLibraryAttributes());
                sb2.append("\n");
            }
            p080dc.c.c(new Exception(sb2.toString(), e10));
            e10.getMessage();
        }
    }

    @Override // p380s9.c
    public final String i(String str) {
        T t9 = T.f60556a;
        String strConcat = "key_api_token_".concat(str);
        T.f60556a.getClass();
        Xj.c cVar = Y.f13596a;
        return (String) C1699g.d(Xj.b.f26480b, new K(strConcat, null));
    }

    @Override // p380s9.c
    public final void j(long j10, String str) {
        this.f65170a.put(str, Long.valueOf(j10));
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.c().e().h(h.c(str), Long.valueOf(j10));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object k(String[] strArr, p150gi.c cVar) {
        c cVar2;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f65177e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f65177e = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object objV = cVar2.f65175c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f65177e;
        try {
            if (i11 == 0) {
                r.b(objV);
                if (strArr.length == 0) {
                    return Unit.f62964a;
                }
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                InterfaceC1832g<O2.e> data = AppleMusicApplication.a.c().e().f60418a.getData();
                cVar2.f65173a = this;
                cVar2.f65174b = strArr;
                cVar2.f65177e = 1;
                objV = Q0.v(data, cVar2);
                if (objV == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                strArr = cVar2.f65174b;
                this = cVar2.f65173a;
                r.b(objV);
            }
            O2.e eVar = (O2.e) objV;
            for (String str : strArr) {
                ConcurrentHashMap<String, Long> concurrentHashMap = this.f65170a;
                Long l = (Long) eVar.c(h.c(str));
                concurrentHashMap.putIfAbsent(str, new Long(l != null ? l.longValue() : 0L));
            }
            return Unit.f62964a;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            return Unit.f62964a;
        }
    }
}
