package p765m9;

import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.utils.C15497H;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p355Qj.InterfaceC4864g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p569bk.C10097i;
import p603dc.C18088c;
import p712ja.C19374E0;
import p712ja.C19385K;
import p712ja.C19390M0;
import p712ja.C19391N;
import p712ja.C19396P0;
import p712ja.C19402T;
import p712ja.C19403T0;
import p803oi.InterfaceC21237p;
import p871s9.InterfaceC23132c;
import p950x9.C25000a2;

/* JADX INFO: renamed from: m9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20598b implements InterfaceC23132c {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap<String, Long> f66822a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: m9.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.MediaApiSharedPreferencesImpl$getTimestamp$1$fromDisk$1", m24904f = "MediaApiSharedPreferencesImpl.kt", m24905l = {78}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Long>, Object> {

        /* JADX INFO: renamed from: a */
        public int f66823a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f66824b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f66824b = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f66824b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Long> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f66823a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            C19374E0 c19374e0M15187e = AppleMusicApplication.C10541a.m15195c().m15187e();
            AbstractC4310e.a<Long> aVarM6544c = C4313h.m6544c(this.f66824b);
            Long l = new Long(0L);
            this.f66823a = 1;
            Object objM25680e = c19374e0M15187e.m25680e(aVarM6544c, l, this);
            return objM25680e == enumC18475a ? enumC18475a : objM25680e;
        }
    }

    @Override // p871s9.InterfaceC23132c
    /* JADX INFO: renamed from: a */
    public final boolean mo27147a() {
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return mediaPlaybackPreferences.getUseCellularData(AppleMusicApplication.C10541a.m15193a());
    }

    @Override // p871s9.InterfaceC23132c
    /* JADX INFO: renamed from: b */
    public final void mo27148b(String str, String token) {
        C19981l.m26525g(token, "token");
        C19402T.m25709f(str, token);
    }

    @Override // p871s9.InterfaceC23132c
    /* JADX INFO: renamed from: c */
    public final void mo27149c() {
        C19390M0.f62101a.getClass();
        C19390M0.m25705c().m25683h(C19390M0.f62104d, null);
    }

    @Override // p871s9.InterfaceC23132c
    /* JADX INFO: renamed from: d */
    public final boolean mo27150d() {
        return C19403T0.m25721i();
    }

    @Override // p871s9.InterfaceC23132c
    /* JADX INFO: renamed from: e */
    public final ArrayList mo27151e() {
        C19390M0 c19390m0 = C19390M0.f62101a;
        C7858c c7858c = C4087Y.f13770a;
        return C10083v.m14428O0((List) C4101g.m6222d(ExecutorC7857b.f26834b, new C19396P0(2, null)));
    }

    @Override // p871s9.InterfaceC23132c
    /* JADX INFO: renamed from: f */
    public final long mo27152f(String str) {
        ConcurrentHashMap<String, Long> concurrentHashMap = this.f66822a;
        Long l = concurrentHashMap.get(str);
        if (l != null) {
            return l.longValue();
        }
        try {
            C7858c c7858c = C4087Y.f13770a;
            long jLongValue = ((Number) C4101g.m6222d(ExecutorC7857b.f26834b, new a(str, null))).longValue();
            Long lPutIfAbsent = concurrentHashMap.putIfAbsent(str, Long.valueOf(jLongValue));
            return lPutIfAbsent != null ? lPutIfAbsent.longValue() : jLongValue;
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // p871s9.InterfaceC23132c
    /* JADX INFO: renamed from: g */
    public final void mo27153g(String str) {
        C19402T.f62131a.getClass();
        String TAG = C19402T.f62132b;
        C19981l.m26524f(TAG, "TAG");
        C7858c c7858c = C4087Y.f13770a;
        C15497H.m19337a(TAG, ExecutorC7857b.f26834b, new C19391N("key_music_user_token", str, null));
    }

    @Override // p871s9.InterfaceC23132c
    public final String getMusicUserToken() {
        C19402T.f62131a.getClass();
        C7858c c7858c = C4087Y.f13770a;
        return (String) C4101g.m6222d(ExecutorC7857b.f26834b, new C19385K("key_music_user_token", null));
    }

    @Override // p871s9.InterfaceC23132c
    /* JADX INFO: renamed from: h */
    public final void mo27154h(List<MediaEntity> recentlySearchedList) {
        C19981l.m26525g(recentlySearchedList, "recentlySearchedList");
        C19390M0 c19390m0 = C19390M0.f62101a;
        try {
            String strM31162e = C25000a2.m31162e(recentlySearchedList);
            C19390M0.f62101a.getClass();
            C19390M0.m25705c().m25683h(C19390M0.f62104d, strM31162e);
        } catch (C10097i e10) {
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
            C18088c.m24076c(new Exception(sb2.toString(), e10));
            e10.getMessage();
        }
    }

    @Override // p871s9.InterfaceC23132c
    /* JADX INFO: renamed from: i */
    public final String mo27155i(String str) {
        C19402T c19402t = C19402T.f62131a;
        String strConcat = "key_api_token_".concat(str);
        C19402T.f62131a.getClass();
        C7858c c7858c = C4087Y.f13770a;
        return (String) C4101g.m6222d(ExecutorC7857b.f26834b, new C19385K(strConcat, null));
    }

    @Override // p871s9.InterfaceC23132c
    /* JADX INFO: renamed from: j */
    public final void mo27156j(long j10, String str) {
        this.f66822a.put(str, Long.valueOf(j10));
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15195c().m15187e().m25683h(C4313h.m6544c(str), Long.valueOf(j10));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: k */
    public final Object m27157k(String[] strArr, AbstractC18775c abstractC18775c) {
        C20599c c20599c;
        if (abstractC18775c instanceof C20599c) {
            c20599c = (C20599c) abstractC18775c;
            int i10 = c20599c.f66829e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20599c.f66829e = i10 - Integer.MIN_VALUE;
            } else {
                c20599c = new C20599c(this, abstractC18775c);
            }
        } else {
            c20599c = new C20599c(this, abstractC18775c);
        }
        Object objM16692v = c20599c.f66827c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20599c.f66829e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM16692v);
                if (strArr.length == 0) {
                    return Unit.f64582a;
                }
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                InterfaceC4864g<AbstractC4310e> data = AppleMusicApplication.C10541a.m15195c().m15187e().f61991a.getData();
                c20599c.f66825a = this;
                c20599c.f66826b = strArr;
                c20599c.f66829e = 1;
                objM16692v = C12947Q0.m16692v(data, c20599c);
                if (objM16692v == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                strArr = c20599c.f66826b;
                this = c20599c.f66825a;
                C8541r.m11034b(objM16692v);
            }
            AbstractC4310e abstractC4310e = (AbstractC4310e) objM16692v;
            for (String str : strArr) {
                ConcurrentHashMap<String, Long> concurrentHashMap = this.f66822a;
                Long l = (Long) abstractC4310e.mo6534c(C4313h.m6544c(str));
                concurrentHashMap.putIfAbsent(str, new Long(l != null ? l.longValue() : 0L));
            }
            return Unit.f64582a;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            return Unit.f64582a;
        }
    }
}
