package com.apple.android.music.sdk;

import D1.v;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.O;
import Nj.Y;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.apple.android.music.storeapi.model.responses.UserToken;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.o;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;
import p455w9.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R&\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000e0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/sdk/SDKAuthViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "LNj/G;", "coroutineScope", "", "developerToken", "", "getMusicUserToken", "(LNj/G;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserStoreFront", "(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/H;", "Lkotlin/Pair;", "getTokenAndStoreFront", "()Landroidx/lifecycle/H;", "fetchMusicUserTokenAndStoreFront", "(Ljava/lang/String;)V", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "Landroidx/lifecycle/MutableLiveData;", "result", "Landroidx/lifecycle/MutableLiveData;", MVPDLinkQueryParameters.TOKEN, "userStoreFront", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SDKAuthViewModel extends b0 {
    public static final int $stable = 8;
    private final String TAG = "SDKAuthViewModel";
    private final MutableLiveData<Pair<String, String>> result = new MutableLiveData<>();
    private String token = "";
    private String userStoreFront = "";

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SDKAuthViewModel f48722a;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(SDKAuthViewModel sDKAuthViewModel) {
            D.a aVar = D.a.f13561a;
            this.f48722a = sDKAuthViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            SDKAuthViewModel sDKAuthViewModel = this.f48722a;
            String unused = sDKAuthViewModel.TAG;
            th2.getMessage();
            sDKAuthViewModel.result.postValue(new Pair(sDKAuthViewModel.token, sDKAuthViewModel.userStoreFront));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SDKAuthViewModel$fetchMusicUserTokenAndStoreFront$1", f = "SDKAuthViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f48723a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f48725c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.sdk.SDKAuthViewModel$fetchMusicUserTokenAndStoreFront$1$1", f = "SDKAuthViewModel.kt", l = {39}, m = "invokeSuspend")
        public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48726a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f48727b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ SDKAuthViewModel f48728c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ String f48729d;

            /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKAuthViewModel$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.sdk.SDKAuthViewModel$fetchMusicUserTokenAndStoreFront$1$1$jobs$1", f = "SDKAuthViewModel.kt", l = {36}, m = "invokeSuspend")
            public static final class C0567a extends i implements p<G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f48730a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ Object f48731b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ SDKAuthViewModel f48732c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f48733d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0567a(SDKAuthViewModel sDKAuthViewModel, String str, Continuation<? super C0567a> continuation) {
                    super(2, continuation);
                    this.f48732c = sDKAuthViewModel;
                    this.f48733d = str;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0567a c0567a = new C0567a(this.f48732c, this.f48733d, continuation);
                    c0567a.f48731b = obj;
                    return c0567a;
                }

                @Override // p308oi.p
                public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                    return ((C0567a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i10 = this.f48730a;
                    if (i10 == 0) {
                        r.b(obj);
                        G g10 = (G) this.f48731b;
                        this.f48730a = 1;
                        if (this.f48732c.getMusicUserToken(g10, this.f48733d, this) == aVar) {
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

            /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKAuthViewModel$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.sdk.SDKAuthViewModel$fetchMusicUserTokenAndStoreFront$1$1$jobs$2", f = "SDKAuthViewModel.kt", l = {37}, m = "invokeSuspend")
            public static final class C0568b extends i implements p<G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f48734a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ Object f48735b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ SDKAuthViewModel f48736c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0568b(SDKAuthViewModel sDKAuthViewModel, Continuation<? super C0568b> continuation) {
                    super(2, continuation);
                    this.f48736c = sDKAuthViewModel;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0568b c0568b = new C0568b(this.f48736c, continuation);
                    c0568b.f48735b = obj;
                    return c0568b;
                }

                @Override // p308oi.p
                public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                    return ((C0568b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i10 = this.f48734a;
                    if (i10 == 0) {
                        r.b(obj);
                        G g10 = (G) this.f48735b;
                        this.f48734a = 1;
                        if (this.f48736c.getUserStoreFront(g10, this) == aVar) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SDKAuthViewModel sDKAuthViewModel, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f48728c = sDKAuthViewModel;
                this.f48729d = str;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f48728c, this.f48729d, continuation);
                aVar.f48727b = obj;
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f48726a;
                SDKAuthViewModel sDKAuthViewModel = this.f48728c;
                if (i10 == 0) {
                    r.b(obj);
                    G g10 = (G) this.f48727b;
                    List listT = o.t(C1699g.c(g10, null, null, new C0567a(sDKAuthViewModel, this.f48729d, null), 3), C1699g.c(g10, null, null, new C0568b(sDKAuthViewModel, null), 3));
                    this.f48726a = 1;
                    if (G.b.l(listT, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                sDKAuthViewModel.result.postValue(new Pair(sDKAuthViewModel.token, sDKAuthViewModel.userStoreFront));
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f48725c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = SDKAuthViewModel.this.new b(this.f48725c, continuation);
            bVar.f48723a = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            G g10 = (G) this.f48723a;
            Xj.c cVar = Y.f13596a;
            C1699g.c(g10, Xj.b.f26480b, null, new a(SDKAuthViewModel.this, this.f48725c, null), 2);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SDKAuthViewModel", f = "SDKAuthViewModel.kt", l = {52}, m = "getMusicUserToken")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SDKAuthViewModel f48737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48738b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f48740d;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f48738b = obj;
            this.f48740d |= Integer.MIN_VALUE;
            return SDKAuthViewModel.this.getMusicUserToken(null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SDKAuthViewModel", f = "SDKAuthViewModel.kt", l = {59}, m = "getUserStoreFront")
    public static final class d extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SDKAuthViewModel f48741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48742b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f48744d;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f48742b = obj;
            this.f48744d |= Integer.MIN_VALUE;
            return SDKAuthViewModel.this.getUserStoreFront(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SDKAuthViewModel$getUserStoreFront$storeFrontDeferred$1", f = "SDKAuthViewModel.kt", l = {57}, m = "invokeSuspend")
    public static final class e extends i implements p<G, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48745a;

        public e() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super String> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48745a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            InterfaceC6589a interfaceC6589aH = E.a.h();
            this.f48745a = 1;
            Object objF0 = ((Q) interfaceC6589aH).f0(this);
            return objF0 == aVar ? aVar : objF0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getMusicUserToken(G g10, String str, Continuation<? super Unit> continuation) {
        c cVar;
        String music_token;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f48740d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f48740d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objB = cVar.f48738b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar.f48740d;
        if (i11 == 0) {
            r.b(objB);
            v.e();
            cVar.f48737a = this;
            cVar.f48740d = 1;
            objB = Pb.e.b(new p516zb.r(str, null), cVar);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = cVar.f48737a;
            r.b(objB);
        }
        UserToken userToken = (UserToken) objB;
        if (userToken == null || (music_token = userToken.getMusic_token()) == null) {
            music_token = "";
        }
        this.token = music_token;
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getUserStoreFront(G g10, Continuation<? super Unit> continuation) throws Throwable {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f48744d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f48744d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objO = dVar.f48742b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f48744d;
        if (i11 == 0) {
            r.b(objO);
            Xj.c cVar = Y.f13596a;
            O oA = C1699g.a(g10, Xj.b.f26480b, null, new e(2, null), 2);
            dVar.f48741a = this;
            dVar.f48744d = 1;
            objO = oA.O(dVar);
            if (objO == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = dVar.f48741a;
            r.b(objO);
        }
        String str = (String) objO;
        if (str != null) {
            this.userStoreFront = str;
        }
        return Unit.f62964a;
    }

    public final void fetchMusicUserTokenAndStoreFront(String developerToken) {
        l.g(developerToken, "developerToken");
        C1699g.c(c0.a(this), new a(this), null, new b(developerToken, null), 2);
    }

    public final H<Pair<String, String>> getTokenAndStoreFront() {
        return this.result;
    }
}
