package com.apple.mediaservices.amskit.channellinking;

import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.I;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Nj.S;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.ChannelLinkResultTask;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.h;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¨\u0006\u0002"}, d2 = {"T", "LNj/G;", "com/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$perform$$inlined$launchWithCancellationListener$1", f = "ChannelLinkTask.kt", l = {37}, m = "invokeSuspend")
public final class ChannelLinkTask$perform$$inlined$launchWithCancellationListener$1 extends i implements p<G, Continuation<? super Expected<ChannelLinkResult>>, Object> {
    final /* synthetic */ AMSKit $amsKit$inlined;
    final /* synthetic */ ChannelLinkTask.Options $options$inlined;
    final /* synthetic */ ChannelLinkTask.Options $options$inlined$1;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$perform$$inlined$launchWithCancellationListener$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V", "com/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2$1"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$perform$$inlined$launchWithCancellationListener$1$1", f = "ChannelLinkTask.kt", l = {27}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ ChannelLinkTask.Options $options$inlined;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Continuation continuation, ChannelLinkTask.Options options) {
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
                H.c(this.$options$inlined.getHandlerCoroutineScope(), "cleaning up ChannelLinkTask", e10);
                return Unit.f62964a;
            }
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelLinkTask$perform$$inlined$launchWithCancellationListener$1(Continuation continuation, AMSKit aMSKit, ChannelLinkTask.Options options, ChannelLinkTask.Options options2) {
        super(2, continuation);
        this.$amsKit$inlined = aMSKit;
        this.$options$inlined = options;
        this.$options$inlined$1 = options2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChannelLinkTask$perform$$inlined$launchWithCancellationListener$1 channelLinkTask$perform$$inlined$launchWithCancellationListener$1 = new ChannelLinkTask$perform$$inlined$launchWithCancellationListener$1(continuation, this.$amsKit$inlined, this.$options$inlined, this.$options$inlined$1);
        channelLinkTask$perform$$inlined$launchWithCancellationListener$1.L$0 = obj;
        return channelLinkTask$perform$$inlined$launchWithCancellationListener$1;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        InterfaceC1721r0 interfaceC1721r0;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            r.b(obj);
            J0 j10 = null;
            try {
                J0 j0C = C1699g.c((G) this.L$0, null, I.UNDISPATCHED, new AnonymousClass1(null, this.$options$inlined$1), 1);
                try {
                    ChannelLinkResultTask channelLinkResultTaskPerform = AppleMediaServicesCore.perform(this.$amsKit$inlined.getSessionOrThrow(), this.$options$inlined.getInternal());
                    this.L$0 = j0C;
                    this.label = 1;
                    Object objAwait = channelLinkResultTaskPerform.await(null, this);
                    if (objAwait == aVar) {
                        return aVar;
                    }
                    obj = objAwait;
                    interfaceC1721r0 = j0C;
                } catch (Throwable th3) {
                    th = th3;
                    j10 = j0C;
                    th2 = th;
                    interfaceC1721r0 = j10;
                    if (interfaceC1721r0 != null) {
                        interfaceC1721r0.a(new CancellationException(Hd.a.c(Expected.class, "cleaning up task for ")));
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1721r0 = (InterfaceC1721r0) this.L$0;
            try {
                r.b(obj);
            } catch (Throwable th5) {
                th2 = th5;
                if (interfaceC1721r0 != null) {
                    interfaceC1721r0.a(new CancellationException(Hd.a.c(Expected.class, "cleaning up task for ")));
                }
                throw th2;
            }
        }
        Expected map = ExpectedKt.map((Expected) obj, new l<com.apple.mediaservices.amskit.bindings.ChannelLinkResult, ChannelLinkResult>() { // from class: com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$perform$3$1
            @Override // p308oi.l
            public final ChannelLinkResult invoke(com.apple.mediaservices.amskit.bindings.ChannelLinkResult channelLinkResult) {
                kotlin.jvm.internal.l.d(channelLinkResult);
                return new ChannelLinkResult(channelLinkResult);
            }
        });
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(new CancellationException(Hd.a.c(Expected.class, "cleaning up task for ")));
        }
        return map;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Expected<ChannelLinkResult>> continuation) {
        return ((ChannelLinkTask$perform$$inlined$launchWithCancellationListener$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }
}
