package p617e7;

import ai.C8537n;
import ai.C8541r;
import bi.C10075n;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.utils.C15505L;
import com.apple.android.music.utils.C15532W;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.DialogHandler;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.net.URL;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p334Pj.C4677c;
import p334Pj.EnumC4675a;
import p355Qj.C4828D;
import p355Qj.C4841O;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p376Rj.C5497l;
import p484X6.C7680e;
import p625ei.C18311f;

/* JADX INFO: renamed from: e7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18247c implements DialogHandler {

    /* JADX INFO: renamed from: e7.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f58641a;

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
            f58641a = iArr;
        }
    }

    /* JADX INFO: renamed from: e7.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC4864g<Error> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4828D f58642a;

        /* JADX INFO: renamed from: e7.c$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h f58643a;

            /* JADX INFO: renamed from: e7.c$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.bootstrapper.amskit.AMSKitInitializer$initModule$5$presentAuthDialog$$inlined$filter$1$2", m24904f = "AMSKitInitializer.kt", m24905l = {50}, m24906m = "emit")
            public static final class C26211a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f58644a;

                /* JADX INFO: renamed from: b */
                public int f58645b;

                public C26211a(Continuation continuation) {
                    super(continuation);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f58644a = obj;
                    this.f58645b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC4866h interfaceC4866h) {
                this.f58643a = interfaceC4866h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C26211a c26211a;
                if (continuation instanceof C26211a) {
                    c26211a = (C26211a) continuation;
                    int i10 = c26211a.f58645b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26211a.f58645b = i10 - Integer.MIN_VALUE;
                    } else {
                        c26211a = new C26211a(continuation);
                    }
                } else {
                    c26211a = new C26211a(continuation);
                }
                Object obj2 = c26211a.f58644a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26211a.f58645b;
                if (i11 == 0) {
                    C8541r.m11034b(obj2);
                    if (((Error) obj) != null) {
                        c26211a.f58645b = 1;
                        if (this.f58643a.emit(obj, c26211a) == enumC18475a) {
                            return enumC18475a;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj2);
                }
                return Unit.f64582a;
            }
        }

        public b(C4828D c4828d) {
            this.f58642a = c4828d;
        }

        @Override // p355Qj.InterfaceC4864g
        public final Object collect(InterfaceC4866h<? super Error> interfaceC4866h, Continuation continuation) {
            Object objCollect = this.f58642a.collect(new a(interfaceC4866h), continuation);
            return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: e7.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC4864g<Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ b f58647a;

        /* JADX INFO: renamed from: e7.c$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h f58648a;

            /* JADX INFO: renamed from: e7.c$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.bootstrapper.amskit.AMSKitInitializer$initModule$5$presentAuthDialog$$inlined$map$1$2", m24904f = "AMSKitInitializer.kt", m24905l = {50}, m24906m = "emit")
            public static final class C26212a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f58649a;

                /* JADX INFO: renamed from: b */
                public int f58650b;

                public C26212a(Continuation continuation) {
                    super(continuation);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f58649a = obj;
                    this.f58650b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC4866h interfaceC4866h) {
                this.f58648a = interfaceC4866h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C26212a c26212a;
                if (continuation instanceof C26212a) {
                    c26212a = (C26212a) continuation;
                    int i10 = c26212a.f58650b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26212a.f58650b = i10 - Integer.MIN_VALUE;
                    } else {
                        c26212a = new C26212a(continuation);
                    }
                } else {
                    c26212a = new C26212a(continuation);
                }
                Object obj2 = c26212a.f58649a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26212a.f58650b;
                if (i11 == 0) {
                    C8541r.m11034b(obj2);
                    Boolean bool = Boolean.FALSE;
                    c26212a.f58650b = 1;
                    if (this.f58648a.emit(bool, c26212a) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj2);
                }
                return Unit.f64582a;
            }
        }

        public c(b bVar) {
            this.f58647a = bVar;
        }

        @Override // p355Qj.InterfaceC4864g
        public final Object collect(InterfaceC4866h<? super Boolean> interfaceC4866h, Continuation continuation) {
            Object objCollect = this.f58647a.collect(new a(interfaceC4866h), continuation);
            return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
        }
    }

    @Override // com.apple.mediaservices.amsfacade.DialogHandler
    public final Object openUrl(URL url, Continuation<? super Unit> continuation) {
        return Unit.f64582a;
    }

    @Override // com.apple.mediaservices.amsfacade.DialogHandler
    public final Object presentAuthDialog(AmsApi.AuthType authType, Continuation<? super Boolean> continuation) {
        AuthenticateRequest.Type type;
        C7680e.f26212a.getClass();
        C7680e.f26216e.setValue(null);
        int i10 = a.f58641a[authType.ordinal()];
        if (i10 == 1) {
            type = AuthenticateRequest.Type.Silent;
        } else if (i10 == 2) {
            type = AuthenticateRequest.Type.SilentPreferred;
        } else {
            if (i10 != 3) {
                throw new C8537n();
            }
            type = AuthenticateRequest.Type.Interactive;
        }
        C4677c c4677c = C15532W.f52575a;
        C15532W.m19381a(new C15505L(type));
        InterfaceC4864g[] interfaceC4864gArr = {C7680e.f26222k, new c(new b(C12947Q0.m16686p(C7680e.f26217f, 1)))};
        int i11 = C4841O.f16209a;
        return C12947Q0.m16692v(new C5497l(C10075n.m14351K(interfaceC4864gArr), C18311f.f58862a, -2, EnumC4675a.SUSPEND), continuation);
    }
}
