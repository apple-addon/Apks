package com.apple.android.music.sdk;

import ai.C8541r;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10076o;
import com.apple.android.music.storeapi.model.responses.UserToken;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p087E.C0911a;
import p129G.C1477b;
import p292Nj.C4068O;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p326Pb.C4603e;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;
import p994zb.C25790r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R&\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000e0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/sdk/SDKAuthViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "LNj/G;", "coroutineScope", "", "developerToken", "", "getMusicUserToken", "(LNj/G;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserStoreFront", "(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/H;", "Lkotlin/Pair;", "getTokenAndStoreFront", "()Landroidx/lifecycle/H;", "fetchMusicUserTokenAndStoreFront", "(Ljava/lang/String;)V", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "Landroidx/lifecycle/MutableLiveData;", "result", "Landroidx/lifecycle/MutableLiveData;", MVPDLinkQueryParameters.TOKEN, "userStoreFront", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SDKAuthViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private final String TAG = "SDKAuthViewModel";
    private final MutableLiveData<Pair<String, String>> result = new MutableLiveData<>();
    private String token = "";
    private String userStoreFront = "";

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKAuthViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14617a extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SDKAuthViewModel f50085a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C14617a(SDKAuthViewModel sDKAuthViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f50085a = sDKAuthViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            SDKAuthViewModel sDKAuthViewModel = this.f50085a;
            String unused = sDKAuthViewModel.TAG;
            th2.getMessage();
            sDKAuthViewModel.result.postValue(new Pair(sDKAuthViewModel.token, sDKAuthViewModel.userStoreFront));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKAuthViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SDKAuthViewModel$fetchMusicUserTokenAndStoreFront$1", m24904f = "SDKAuthViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C14618b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f50086a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f50088c;

        /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKAuthViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SDKAuthViewModel$fetchMusicUserTokenAndStoreFront$1$1", m24904f = "SDKAuthViewModel.kt", m24905l = {39}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f50089a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f50090b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ SDKAuthViewModel f50091c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ String f50092d;

            /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKAuthViewModel$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SDKAuthViewModel$fetchMusicUserTokenAndStoreFront$1$1$jobs$1", m24904f = "SDKAuthViewModel.kt", m24905l = {36}, m24906m = "invokeSuspend")
            public static final class C26178a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public int f50093a;

                /* JADX INFO: renamed from: b */
                public /* synthetic */ Object f50094b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ SDKAuthViewModel f50095c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f50096d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C26178a(SDKAuthViewModel sDKAuthViewModel, String str, Continuation<? super C26178a> continuation) {
                    super(2, continuation);
                    this.f50095c = sDKAuthViewModel;
                    this.f50096d = str;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C26178a c26178a = new C26178a(this.f50095c, this.f50096d, continuation);
                    c26178a.f50094b = obj;
                    return c26178a;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                    return ((C26178a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i10 = this.f50093a;
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f50094b;
                        this.f50093a = 1;
                        if (this.f50095c.getMusicUserToken(interfaceC4052G, this.f50096d, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return Unit.f64582a;
                }
            }

            /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKAuthViewModel$b$a$b */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SDKAuthViewModel$fetchMusicUserTokenAndStoreFront$1$1$jobs$2", m24904f = "SDKAuthViewModel.kt", m24905l = {37}, m24906m = "invokeSuspend")
            public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public int f50097a;

                /* JADX INFO: renamed from: b */
                public /* synthetic */ Object f50098b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ SDKAuthViewModel f50099c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(SDKAuthViewModel sDKAuthViewModel, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f50099c = sDKAuthViewModel;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    b bVar = new b(this.f50099c, continuation);
                    bVar.f50098b = obj;
                    return bVar;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                    return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i10 = this.f50097a;
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f50098b;
                        this.f50097a = 1;
                        if (this.f50099c.getUserStoreFront(interfaceC4052G, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return Unit.f64582a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SDKAuthViewModel sDKAuthViewModel, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f50091c = sDKAuthViewModel;
                this.f50092d = str;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f50091c, this.f50092d, continuation);
                aVar.f50090b = obj;
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f50089a;
                SDKAuthViewModel sDKAuthViewModel = this.f50091c;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f50090b;
                    List listM14390t = C10076o.m14390t(C4101g.m6221c(interfaceC4052G, null, null, new C26178a(sDKAuthViewModel, this.f50092d, null), 3), C4101g.m6221c(interfaceC4052G, null, null, new b(sDKAuthViewModel, null), 3));
                    this.f50089a = 1;
                    if (C1477b.m2538l(listM14390t, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                sDKAuthViewModel.result.postValue(new Pair(sDKAuthViewModel.token, sDKAuthViewModel.userStoreFront));
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14618b(String str, Continuation<? super C14618b> continuation) {
            super(2, continuation);
            this.f50088c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14618b c14618b = SDKAuthViewModel.this.new C14618b(this.f50088c, continuation);
            c14618b.f50086a = obj;
            return c14618b;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14618b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f50086a;
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new a(SDKAuthViewModel.this, this.f50088c, null), 2);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKAuthViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SDKAuthViewModel", m24904f = "SDKAuthViewModel.kt", m24905l = {52}, m24906m = "getMusicUserToken")
    public static final class C14619c extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public SDKAuthViewModel f50100a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f50101b;

        /* JADX INFO: renamed from: d */
        public int f50103d;

        public C14619c(Continuation<? super C14619c> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f50101b = obj;
            this.f50103d |= Integer.MIN_VALUE;
            return SDKAuthViewModel.this.getMusicUserToken(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKAuthViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SDKAuthViewModel", m24904f = "SDKAuthViewModel.kt", m24905l = {59}, m24906m = "getUserStoreFront")
    public static final class C14620d extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public SDKAuthViewModel f50104a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f50105b;

        /* JADX INFO: renamed from: d */
        public int f50107d;

        public C14620d(Continuation<? super C14620d> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f50105b = obj;
            this.f50107d |= Integer.MIN_VALUE;
            return SDKAuthViewModel.this.getUserStoreFront(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKAuthViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SDKAuthViewModel$getUserStoreFront$storeFrontDeferred$1", m24904f = "SDKAuthViewModel.kt", m24905l = {57}, m24906m = "invokeSuspend")
    public static final class C14621e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50108a;

        public C14621e() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14621e(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
            return ((C14621e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50108a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
            this.f50108a = 1;
            Object objMo30609f0 = ((C24445Q) interfaceC24474aM1576h).mo30609f0(this);
            return objMo30609f0 == enumC18475a ? enumC18475a : objMo30609f0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getMusicUserToken(InterfaceC4052G interfaceC4052G, String str, Continuation<? super Unit> continuation) {
        C14619c c14619c;
        String music_token;
        if (continuation instanceof C14619c) {
            c14619c = (C14619c) continuation;
            int i10 = c14619c.f50103d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14619c.f50103d = i10 - Integer.MIN_VALUE;
            } else {
                c14619c = new C14619c(continuation);
            }
        } else {
            c14619c = new C14619c(continuation);
        }
        Object objM6901b = c14619c.f50101b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14619c.f50103d;
        if (i11 == 0) {
            C8541r.m11034b(objM6901b);
            C0767v.m1394e();
            c14619c.f50100a = this;
            c14619c.f50103d = 1;
            objM6901b = C4603e.m6901b(new C25790r(str, null), c14619c);
            if (objM6901b == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c14619c.f50100a;
            C8541r.m11034b(objM6901b);
        }
        UserToken userToken = (UserToken) objM6901b;
        if (userToken == null || (music_token = userToken.getMusic_token()) == null) {
            music_token = "";
        }
        this.token = music_token;
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getUserStoreFront(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) throws Throwable {
        C14620d c14620d;
        if (continuation instanceof C14620d) {
            c14620d = (C14620d) continuation;
            int i10 = c14620d.f50107d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14620d.f50107d = i10 - Integer.MIN_VALUE;
            } else {
                c14620d = new C14620d(continuation);
            }
        } else {
            c14620d = new C14620d(continuation);
        }
        Object objM6278O = c14620d.f50105b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14620d.f50107d;
        if (i11 == 0) {
            C8541r.m11034b(objM6278O);
            C7858c c7858c = C4087Y.f13770a;
            C4068O c4068oM6219a = C4101g.m6219a(interfaceC4052G, ExecutorC7857b.f26834b, null, new C14621e(2, null), 2);
            c14620d.f50104a = this;
            c14620d.f50107d = 1;
            objM6278O = c4068oM6219a.m6278O(c14620d);
            if (objM6278O == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c14620d.f50104a;
            C8541r.m11034b(objM6278O);
        }
        String str = (String) objM6278O;
        if (str != null) {
            this.userStoreFront = str;
        }
        return Unit.f64582a;
    }

    public final void fetchMusicUserTokenAndStoreFront(String developerToken) {
        C19981l.m26525g(developerToken, "developerToken");
        C4101g.m6221c(C9161c0.m12808a(this), new C14617a(this), null, new C14618b(developerToken, null), 2);
    }

    public final AbstractC9138H<Pair<String, String>> getTokenAndStoreFront() {
        return this.result;
    }
}
