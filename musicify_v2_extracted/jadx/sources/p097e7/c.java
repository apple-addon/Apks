package p097e7;

import Qj.D;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.O;
import Rj.l;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.utils.L;
import com.apple.android.music.utils.W;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.DialogHandler;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import java.net.URL;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.n;
import p020ai.r;
import p108ei.f;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements DialogHandler {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57126a;

        static {
            int[] iArr = new int[AmsApi.AuthType.values().length];
            try {
                iArr[AmsApi.AuthType.Silent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AmsApi.AuthType.SilentPreferred.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AmsApi.AuthType.Interactive.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f57126a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC1832g<Error> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ D f57127a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h f57128a;

            /* JADX INFO: renamed from: e7.c$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @e(c = "com.apple.android.music.bootstrapper.amskit.AMSKitInitializer$initModule$5$presentAuthDialog$$inlined$filter$1$2", f = "AMSKitInitializer.kt", l = {50}, m = "emit")
            public static final class C0670a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f57129a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f57130b;

                public C0670a(Continuation continuation) {
                    super(continuation);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f57129a = obj;
                    this.f57130b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC1833h interfaceC1833h) {
                this.f57128a = interfaceC1833h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                C0670a c0670a;
                if (continuation instanceof C0670a) {
                    c0670a = (C0670a) continuation;
                    int i10 = c0670a.f57130b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0670a.f57130b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0670a = new C0670a(continuation);
                    }
                } else {
                    c0670a = new C0670a(continuation);
                }
                Object obj2 = c0670a.f57129a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0670a.f57130b;
                if (i11 == 0) {
                    r.b(obj2);
                    if (((Error) obj) != null) {
                        c0670a.f57130b = 1;
                        if (this.f57128a.emit(obj, c0670a) == aVar) {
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

        public b(D d10) {
            this.f57127a = d10;
        }

        @Override // Qj.InterfaceC1832g
        public final Object collect(InterfaceC1833h<? super Error> interfaceC1833h, Continuation continuation) {
            Object objCollect = this.f57127a.collect(new a(interfaceC1833h), continuation);
            return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: e7.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0671c implements InterfaceC1832g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f57132a;

        /* JADX INFO: renamed from: e7.c$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h f57133a;

            /* JADX INFO: renamed from: e7.c$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @e(c = "com.apple.android.music.bootstrapper.amskit.AMSKitInitializer$initModule$5$presentAuthDialog$$inlined$map$1$2", f = "AMSKitInitializer.kt", l = {50}, m = "emit")
            public static final class C0672a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f57134a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f57135b;

                public C0672a(Continuation continuation) {
                    super(continuation);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f57134a = obj;
                    this.f57135b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC1833h interfaceC1833h) {
                this.f57133a = interfaceC1833h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                C0672a c0672a;
                if (continuation instanceof C0672a) {
                    c0672a = (C0672a) continuation;
                    int i10 = c0672a.f57135b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0672a.f57135b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0672a = new C0672a(continuation);
                    }
                } else {
                    c0672a = new C0672a(continuation);
                }
                Object obj2 = c0672a.f57134a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0672a.f57135b;
                if (i11 == 0) {
                    r.b(obj2);
                    Boolean bool = Boolean.FALSE;
                    c0672a.f57135b = 1;
                    if (this.f57133a.emit(bool, c0672a) == aVar) {
                        return aVar;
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

        public C0671c(b bVar) {
            this.f57132a = bVar;
        }

        @Override // Qj.InterfaceC1832g
        public final Object collect(InterfaceC1833h<? super Boolean> interfaceC1833h, Continuation continuation) {
            Object objCollect = this.f57132a.collect(new a(interfaceC1833h), continuation);
            return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
        }
    }

    @Override // com.apple.mediaservices.amsfacade.DialogHandler
    public final Object openUrl(URL url, Continuation<? super Unit> continuation) {
        return Unit.f62964a;
    }

    @Override // com.apple.mediaservices.amsfacade.DialogHandler
    public final Object presentAuthDialog(AmsApi.AuthType authType, Continuation<? super Boolean> continuation) {
        AuthenticateRequest.Type type;
        X6.e.f25863a.getClass();
        X6.e.f25867e.setValue(null);
        int i10 = a.f57126a[authType.ordinal()];
        if (i10 == 1) {
            type = AuthenticateRequest.Type.Silent;
        } else if (i10 == 2) {
            type = AuthenticateRequest.Type.SilentPreferred;
        } else {
            if (i10 != 3) {
                throw new n();
            }
            type = AuthenticateRequest.Type.Interactive;
        }
        Pj.c cVar = W.f51194a;
        W.a(new L(type));
        InterfaceC1832g[] interfaceC1832gArr = {X6.e.f25873k, new C0671c(new b(Q0.p(X6.e.f25868f, 1)))};
        int i11 = O.f16010a;
        return Q0.v(new l(p042bi.n.K(interfaceC1832gArr), f.f57341a, -2, Pj.a.SUSPEND), continuation);
    }
}
