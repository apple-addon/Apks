package com.apple.android.music.viewmodel;

import D1.v;
import F7.C1127f;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.Y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.n0;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4175t0;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.l;
import p020ai.k;
import p020ai.r;
import p042bi.y;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0010\u001a.\u0012*\u0012(\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e0\r0\u000b0\n0\t¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"RG\u0010(\u001a.\u0012*\u0012(\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e0\r0\u000b0\n0$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R4\u0010*\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e0\r0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R&\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0,0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+¨\u00060"}, d2 = {"Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "loadSocialBadgingMap", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "getSocialBadgingLiveResult", "()Landroidx/lifecycle/H;", "", "ids", "lookupSocialProfiles", "(Ljava/util/Collection;)V", "", "forceEvictCache", "reload", "(Z)V", "onCleared", "LNj/r0;", "socialJob", "LNj/r0;", "Lw9/a;", "mMediaApi$delegate", "Lai/k;", "getMMediaApi", "()Lw9/a;", "mMediaApi", "Landroidx/lifecycle/MutableLiveData;", "mSocialBadgingResult$delegate", "getMSocialBadgingResult", "()Landroidx/lifecycle/MutableLiveData;", "mSocialBadgingResult", "", "mSocialBadgingMergeMap", "Ljava/util/Map;", "", "mProfileIdToAdamIdsBackMap", "Companion", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialBadgingViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    public static final int SOCIAL_PROFILE_LOOKUP_LIMIT = 10;
    private static final String TAG = "SocialBadgingViewModel";

    /* JADX INFO: renamed from: mMediaApi$delegate, reason: from kotlin metadata */
    private final k mMediaApi;
    private final Map<String, List<String>> mProfileIdToAdamIdsBackMap;
    private final Map<String, List<C4175t0<String, SocialProfile>>> mSocialBadgingMergeMap;

    /* JADX INFO: renamed from: mSocialBadgingResult$delegate, reason: from kotlin metadata */
    private final k mSocialBadgingResult;
    private InterfaceC1721r0 socialJob;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$1", f = "SocialBadgingViewModel.kt", l = {48}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51534a;

        /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$1$2", f = "SocialBadgingViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class C0618a extends i implements p<P9.a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ SocialBadgingViewModel f51536a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0618a(SocialBadgingViewModel socialBadgingViewModel, Continuation<? super C0618a> continuation) {
                super(2, continuation);
                this.f51536a = socialBadgingViewModel;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0618a(this.f51536a, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(P9.a aVar, Continuation<? super Unit> continuation) {
                return ((C0618a) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                this.f51536a.reload(true);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC1832g<P9.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ n0 f51537a;

            /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0619a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC1833h f51538a;

                /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$1$invokeSuspend$$inlined$filter$1$2", f = "SocialBadgingViewModel.kt", l = {50}, m = "emit")
                public static final class C0620a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f51539a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f51540b;

                    public C0620a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.f51539a = obj;
                        this.f51540b |= Integer.MIN_VALUE;
                        return C0619a.this.emit(null, this);
                    }
                }

                public C0619a(InterfaceC1833h interfaceC1833h) {
                    this.f51538a = interfaceC1833h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    C0620a c0620a;
                    if (continuation instanceof C0620a) {
                        c0620a = (C0620a) continuation;
                        int i10 = c0620a.f51540b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0620a.f51540b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0620a = new C0620a(continuation);
                        }
                    } else {
                        c0620a = new C0620a(continuation);
                    }
                    Object obj2 = c0620a.f51539a;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i11 = c0620a.f51540b;
                    if (i11 == 0) {
                        r.b(obj2);
                        if (((P9.a) obj).f15327a == com.apple.android.music.viewmodel.e.SOCIAL_ONBOARDED_CHANGED) {
                            c0620a.f51540b = 1;
                            if (this.f51538a.emit(obj, c0620a) == aVar) {
                                return aVar;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r.b(obj2);
                    }
                    return Unit.f62964a;
                }
            }

            public b(n0 n0Var) {
                this.f51537a = n0Var;
            }

            @Override // Qj.InterfaceC1832g
            public final Object collect(InterfaceC1833h<? super P9.a> interfaceC1833h, Continuation continuation) {
                Object objCollect = this.f51537a.collect(new C0619a(interfaceC1833h), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialBadgingViewModel.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f51534a;
            if (i10 == 0) {
                r.b(obj);
                P9.f.f15333a.getClass();
                b bVar = new b(P9.f.f15342j);
                C0618a c0618a = new C0618a(SocialBadgingViewModel.this, null);
                this.f51534a = 1;
                if (Q0.k(bVar, c0618a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialBadgingViewModel f51542a;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(SocialBadgingViewModel socialBadgingViewModel) {
            D.a aVar = D.a.f13561a;
            this.f51542a = socialBadgingViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = SocialBadgingViewModel.TAG;
            this.f51542a.getMSocialBadgingResult().postValue(new T0(U0.FAIL, y.f36259a, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$loadSocialBadgingMap$1", f = "SocialBadgingViewModel.kt", l = {87, 93}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f51544b;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = SocialBadgingViewModel.this.new d(continuation);
            dVar.f51544b = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
        
            if (r13 == r0) goto L19;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 384
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.viewmodel.SocialBadgingViewModel.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialBadgingViewModel f51546a;

        /* JADX WARN: Illegal instructions before constructor call */
        public e(SocialBadgingViewModel socialBadgingViewModel) {
            D.a aVar = D.a.f13561a;
            this.f51546a = socialBadgingViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = SocialBadgingViewModel.TAG;
            this.f51546a.getMSocialBadgingResult().postValue(new T0(U0.NETWORK_FAIL, y.f36259a, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$lookupSocialProfiles$1", f = "SocialBadgingViewModel.kt", l = {BR.footerAction}, m = "invokeSuspend")
    public static final class f extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51547a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Collection<String> f51549c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Collection<String> collection, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f51549c = collection;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialBadgingViewModel.this.new f(this.f51549c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f51547a;
            SocialBadgingViewModel socialBadgingViewModel = SocialBadgingViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                String strStoreFrontLanguageOrDefault = v.e().d().storeFrontLanguageOrDefault();
                InterfaceC6589a mMediaApi = socialBadgingViewModel.getMMediaApi();
                Set setR0 = p042bi.v.R0(this.f51549c);
                this.f51547a = 1;
                obj = mMediaApi.i(setR0, strStoreFrontLanguageOrDefault, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            B b10 = new B();
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                for (MediaEntity mediaEntity : data) {
                    List list = (List) socialBadgingViewModel.mProfileIdToAdamIdsBackMap.get(mediaEntity.getId());
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            List<C4175t0> list2 = (List) socialBadgingViewModel.mSocialBadgingMergeMap.get((String) it.next());
                            if (list2 != null) {
                                for (C4175t0 c4175t0 : list2) {
                                    if (((String) c4175t0.f51435a).equals(mediaEntity.getId())) {
                                        SocialProfile socialProfile = mediaEntity instanceof SocialProfile ? (SocialProfile) mediaEntity : null;
                                        if (socialProfile != null) {
                                            String unused = SocialBadgingViewModel.TAG;
                                            socialProfile.getId();
                                            b10.f62965a = true;
                                        } else {
                                            socialProfile = null;
                                        }
                                        c4175t0.f51436b = socialProfile;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (b10.f62965a) {
                socialBadgingViewModel.getMSocialBadgingResult().postValue(new T0(U0.SUCCESS, socialBadgingViewModel.mSocialBadgingMergeMap, null));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = SocialBadgingViewModel.TAG;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialBadgingViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.socialJob = C1699g.c(c0.a(this), new g(D.a.f13561a), null, new a(null), 2);
        this.mMediaApi = p020ai.l.b(new N0.i(3));
        this.mSocialBadgingResult = p020ai.l.b(new C1127f(this, 11));
        Map<String, List<C4175t0<String, SocialProfile>>> mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        l.f(mapSynchronizedMap, "synchronizedMap(...)");
        this.mSocialBadgingMergeMap = mapSynchronizedMap;
        Map<String, List<String>> mapSynchronizedMap2 = Collections.synchronizedMap(new HashMap());
        l.f(mapSynchronizedMap2, "synchronizedMap(...)");
        this.mProfileIdToAdamIdsBackMap = mapSynchronizedMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC6589a getMMediaApi() {
        return (InterfaceC6589a) this.mMediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<T0<Map<String, List<C4175t0<String, SocialProfile>>>>> getMSocialBadgingResult() {
        return (MutableLiveData) this.mSocialBadgingResult.getValue();
    }

    private final void loadSocialBadgingMap() {
        c cVar = new c(this);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar2 = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(cVar), null, new d(null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC6589a mMediaApi_delegate$lambda$1() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mSocialBadgingResult_delegate$lambda$3(SocialBadgingViewModel socialBadgingViewModel) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        socialBadgingViewModel.loadSocialBadgingMap();
        return mutableLiveData;
    }

    public final H<T0<Map<String, List<C4175t0<String, SocialProfile>>>>> getSocialBadgingLiveResult() {
        return getMSocialBadgingResult();
    }

    public final void lookupSocialProfiles(Collection<String> ids) {
        l.g(ids, "ids");
        e eVar = new e(this);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(eVar), null, new f(ids, null), 2);
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        InterfaceC1721r0 interfaceC1721r0 = this.socialJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.socialJob = null;
    }

    public final void reload(boolean forceEvictCache) {
        loadSocialBadgingMap();
    }
}
