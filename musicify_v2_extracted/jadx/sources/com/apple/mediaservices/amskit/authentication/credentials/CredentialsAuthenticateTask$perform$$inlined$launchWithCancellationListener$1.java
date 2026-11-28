package com.apple.mediaservices.amskit.authentication.credentials;

import N5.b0;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.I;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Nj.S;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.AuthenticateResultTask;
import com.apple.mediaservices.amskit.bindings.Expected;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.h;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¨\u0006\u0002"}, d2 = {"T", "LNj/G;", "com/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1", f = "CredentialsAuthenticateTask.kt", l = {38}, m = "invokeSuspend")
public final class CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1 extends i implements p<G, Continuation<? super Expected<AuthenticateResult>>, Object> {
    final /* synthetic */ AMSKit $amsKit$inlined;
    final /* synthetic */ CredentialsAuthenticateTask.Options $options$inlined;
    final /* synthetic */ CredentialsAuthenticateTask.Options $options$inlined$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V", "com/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2$1"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1", f = "CredentialsAuthenticateTask.kt", l = {27}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ CredentialsAuthenticateTask.Options $options$inlined;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Continuation continuation, CredentialsAuthenticateTask.Options options) {
            super(2, continuation);
            this.$options$inlined = options;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation, this.$options$inlined);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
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
                H.c(this.$options$inlined.getHandlerCoroutineScope(), "cleaning up CredentialsAuthenticateTask", e10);
                return Unit.f62964a;
            }
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1(Continuation continuation, AMSKit aMSKit, CredentialsAuthenticateTask.Options options, CredentialsAuthenticateTask.Options options2) {
        super(2, continuation);
        this.$amsKit$inlined = aMSKit;
        this.$options$inlined = options;
        this.$options$inlined$1 = options2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1 credentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1 = new CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1(continuation, this.$amsKit$inlined, this.$options$inlined, this.$options$inlined$1);
        credentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1.L$0 = obj;
        return credentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [Nj.r0] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        InterfaceC1721r0 interfaceC1721r0;
        AutoCloseable autoCloseable;
        AutoCloseable autoCloseable2;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        J0 j10 = null;
        try {
            if (i10 == 0) {
                r.b(obj);
                try {
                    J0 j0C = C1699g.c((G) this.L$0, null, I.UNDISPATCHED, new AnonymousClass1(null, this.$options$inlined$1), 1);
                    try {
                        AuthenticateResultTask authenticateResultTaskPerform = AppleMediaServicesCore.perform(this.$amsKit$inlined.getSessionOrThrow(), this.$options$inlined.getInternal());
                        try {
                            this.L$0 = j0C;
                            this.L$1 = authenticateResultTaskPerform;
                            this.label = 1;
                            Object objAwait = authenticateResultTaskPerform.await(null, this);
                            if (objAwait == aVar) {
                                return aVar;
                            }
                            obj = objAwait;
                            interfaceC1721r0 = j0C;
                            autoCloseable = authenticateResultTaskPerform;
                        } catch (Throwable th3) {
                            th2 = th3;
                            this = j0C;
                            autoCloseable2 = authenticateResultTaskPerform;
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        j10 = j0C;
                        th = th;
                        this = j10;
                        if (this != 0) {
                            this.a(new CancellationException(Hd.a.c(Expected.class, "cleaning up task for ")));
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                autoCloseable = (AutoCloseable) this.L$1;
                interfaceC1721r0 = (InterfaceC1721r0) this.L$0;
                try {
                    r.b(obj);
                    autoCloseable = autoCloseable;
                    interfaceC1721r0 = interfaceC1721r0;
                } catch (Throwable th6) {
                    th2 = th6;
                    autoCloseable2 = autoCloseable;
                    this = interfaceC1721r0;
                    try {
                        throw th2;
                    } catch (Throwable th7) {
                        b0.b(autoCloseable2, th2);
                        throw th7;
                    }
                }
            }
            Expected expected = (Expected) obj;
            b0.b(autoCloseable, null);
            if (interfaceC1721r0 != null) {
                interfaceC1721r0.a(new CancellationException(Hd.a.c(Expected.class, "cleaning up task for ")));
            }
            return expected;
        } catch (Throwable th8) {
            th = th8;
            if (this != 0) {
                this.a(new CancellationException(Hd.a.c(Expected.class, "cleaning up task for ")));
            }
            throw th;
        }
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Expected<AuthenticateResult>> continuation) {
        return ((CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }
}
