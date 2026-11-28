package com.apple.mediaservices.amskit.network;

import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.I;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Nj.S;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings;
import com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestResultTask;
import com.apple.mediaservices.amskit.bindings.Expected;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.h;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¨\u0006\u0002"}, d2 = {"T", "LNj/G;", "com/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1", f = "ExecuteHTTPRequestTask.kt", l = {38}, m = "invokeSuspend")
public final class ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1 extends i implements p<G, Continuation<? super Expected<ExecuteHTTPRequestBindings.Result>>, Object> {
    final /* synthetic */ AMSKit $amsKit$inlined;
    final /* synthetic */ EncodeHTTPRequestTask.Result $encodeResult$inlined;
    final /* synthetic */ ExecuteHTTPRequestTask.Options $option$inlined;
    final /* synthetic */ ExecuteHTTPRequestTask.Options $option$inlined$1;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V", "com/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2$1"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1$1", f = "ExecuteHTTPRequestTask.kt", l = {27}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ ExecuteHTTPRequestTask.Options $option$inlined;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Continuation continuation, ExecuteHTTPRequestTask.Options options) {
            super(2, continuation);
            this.$option$inlined = options;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation, this.$option$inlined);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    this.label = 1;
                    if (S.a(this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                throw new h();
            } catch (CancellationException e10) {
                H.c(this.$option$inlined.getHandlerCoroutineScope(), "cleaning up ExecuteHTTPRequestTask", e10);
                return Unit.f62964a;
            }
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1(Continuation continuation, AMSKit aMSKit, EncodeHTTPRequestTask.Result result, ExecuteHTTPRequestTask.Options options, ExecuteHTTPRequestTask.Options options2) {
        super(2, continuation);
        this.$amsKit$inlined = aMSKit;
        this.$encodeResult$inlined = result;
        this.$option$inlined = options;
        this.$option$inlined$1 = options2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1 executeHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1 = new ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1(continuation, this.$amsKit$inlined, this.$encodeResult$inlined, this.$option$inlined, this.$option$inlined$1);
        executeHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1.L$0 = obj;
        return executeHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        InterfaceC1721r0 interfaceC1721r0;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1721r0 = (InterfaceC1721r0) this.L$0;
            try {
                r.b(obj);
                if (interfaceC1721r0 != null) {
                    interfaceC1721r0.a(new CancellationException(Hd.a.c(Expected.class, "cleaning up task for ")));
                }
                return obj;
            } catch (Throwable th3) {
                th2 = th3;
                if (interfaceC1721r0 != null) {
                    interfaceC1721r0.a(new CancellationException(Hd.a.c(Expected.class, "cleaning up task for ")));
                }
                throw th2;
            }
        }
        r.b(obj);
        try {
            J0 j0C = C1699g.c((G) this.L$0, null, I.UNDISPATCHED, new AnonymousClass1(null, this.$option$inlined$1), 1);
            try {
                ExecuteHTTPRequestResultTask executeHTTPRequestResultTaskPerform = ExecuteHTTPRequestBindings.INSTANCE.perform(this.$amsKit$inlined.getSessionOrThrow(), this.$encodeResult$inlined.getNative(), this.$option$inlined.getNative());
                this.L$0 = j0C;
                this.label = 1;
                Object objAwait = executeHTTPRequestResultTaskPerform.await(null, this);
                if (objAwait == aVar) {
                    return aVar;
                }
                obj = objAwait;
                interfaceC1721r0 = j0C;
                if (interfaceC1721r0 != null) {
                    interfaceC1721r0.a(new CancellationException(Hd.a.c(Expected.class, "cleaning up task for ")));
                }
                return obj;
            } catch (Throwable th4) {
                th2 = th4;
                interfaceC1721r0 = j0C;
                if (interfaceC1721r0 != null) {
                    interfaceC1721r0.a(new CancellationException(Hd.a.c(Expected.class, "cleaning up task for ")));
                }
                throw th2;
            }
        } catch (Throwable th5) {
            th2 = th5;
            interfaceC1721r0 = null;
        }
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Expected<ExecuteHTTPRequestBindings.Result>> continuation) {
        return ((ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }
}
