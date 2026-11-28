package com.apple.mediaservices.amskit.network;

import ai.C8531h;
import ai.C8541r;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings;
import com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestResultTask;
import com.apple.mediaservices.amskit.bindings.Expected;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p163Hd.C1938a;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¨\u0006\u0002"}, m26487d2 = {"T", "LNj/G;", "com/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2", "<anonymous>"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1", m24904f = "ExecuteHTTPRequestTask.kt", m24905l = {38}, m24906m = "invokeSuspend")
public final class C15878x52845488 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Expected<ExecuteHTTPRequestBindings.Result>>, Object> {
    final /* synthetic */ AMSKit $amsKit$inlined;
    final /* synthetic */ EncodeHTTPRequestTask.Result $encodeResult$inlined;
    final /* synthetic */ ExecuteHTTPRequestTask.Options $option$inlined;
    final /* synthetic */ ExecuteHTTPRequestTask.Options $option$inlined$1;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V", "com/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2$1"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1$1", m24904f = "ExecuteHTTPRequestTask.kt", m24905l = {27}, m24906m = "invokeSuspend")
    public static final class AnonymousClass1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ ExecuteHTTPRequestTask.Options $option$inlined;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Continuation continuation, ExecuteHTTPRequestTask.Options options) {
            super(2, continuation);
            this.$option$inlined = options;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation, this.$option$inlined);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.label = 1;
                    if (C4075S.m6177a(this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                throw new C8531h();
            } catch (CancellationException e10) {
                C4054H.m6144c(this.$option$inlined.getHandlerCoroutineScope(), "cleaning up ExecuteHTTPRequestTask", e10);
                return Unit.f64582a;
            }
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15878x52845488(Continuation continuation, AMSKit aMSKit, EncodeHTTPRequestTask.Result result, ExecuteHTTPRequestTask.Options options, ExecuteHTTPRequestTask.Options options2) {
        super(2, continuation);
        this.$amsKit$inlined = aMSKit;
        this.$encodeResult$inlined = result;
        this.$option$inlined = options;
        this.$option$inlined$1 = options2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C15878x52845488 c15878x52845488 = new C15878x52845488(continuation, this.$amsKit$inlined, this.$encodeResult$inlined, this.$option$inlined, this.$option$inlined$1);
        c15878x52845488.L$0 = obj;
        return c15878x52845488;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        InterfaceC4124r0 interfaceC4124r0;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4124r0 = (InterfaceC4124r0) this.L$0;
            try {
                C8541r.m11034b(obj);
                if (interfaceC4124r0 != null) {
                    interfaceC4124r0.mo6132a(new CancellationException(C1938a.m3233c(Expected.class, "cleaning up task for ")));
                }
                return obj;
            } catch (Throwable th3) {
                th2 = th3;
                if (interfaceC4124r0 != null) {
                    interfaceC4124r0.mo6132a(new CancellationException(C1938a.m3233c(Expected.class, "cleaning up task for ")));
                }
                throw th2;
            }
        }
        C8541r.m11034b(obj);
        try {
            C4059J0 c4059j0M6221c = C4101g.m6221c((InterfaceC4052G) this.L$0, null, EnumC4056I.UNDISPATCHED, new AnonymousClass1(null, this.$option$inlined$1), 1);
            try {
                ExecuteHTTPRequestResultTask executeHTTPRequestResultTaskPerform = ExecuteHTTPRequestBindings.INSTANCE.perform(this.$amsKit$inlined.getSessionOrThrow(), this.$encodeResult$inlined.getNative(), this.$option$inlined.getNative());
                this.L$0 = c4059j0M6221c;
                this.label = 1;
                Object objAwait = executeHTTPRequestResultTaskPerform.await(null, this);
                if (objAwait == enumC18475a) {
                    return enumC18475a;
                }
                obj = objAwait;
                interfaceC4124r0 = c4059j0M6221c;
                if (interfaceC4124r0 != null) {
                    interfaceC4124r0.mo6132a(new CancellationException(C1938a.m3233c(Expected.class, "cleaning up task for ")));
                }
                return obj;
            } catch (Throwable th4) {
                th2 = th4;
                interfaceC4124r0 = c4059j0M6221c;
                if (interfaceC4124r0 != null) {
                    interfaceC4124r0.mo6132a(new CancellationException(C1938a.m3233c(Expected.class, "cleaning up task for ")));
                }
                throw th2;
            }
        } catch (Throwable th5) {
            th2 = th5;
            interfaceC4124r0 = null;
        }
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Expected<ExecuteHTTPRequestBindings.Result>> continuation) {
        return ((C15878x52845488) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }
}
