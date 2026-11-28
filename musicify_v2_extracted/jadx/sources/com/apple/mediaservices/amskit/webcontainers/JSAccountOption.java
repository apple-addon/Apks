package com.apple.mediaservices.amskit.webcontainers;

import Fj.q;
import Sa.C;
import Vb.N;
import X.C2676c;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorTask;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0087@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0087@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0087@¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/JSAccountOption;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/JSAccountOption;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/JSAccountOption;", "isNull", "", "()Z", "resolveAccount", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "context", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "(Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveAccountWithCreateFallback", "resolveAccountWithContextFallback", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JSAccountOption {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.apple.mediaservices.amskit.bindings.JSAccountOption internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;", "data", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final JSAccountOption make$lambda$0(com.apple.mediaservices.amskit.bindings.JSAccountOption jSAccountOption) {
            kotlin.jvm.internal.l.d(jSAccountOption);
            return new JSAccountOption(jSAccountOption);
        }

        public final Expected<JSAccountOption> make(AMSAnyMap data) {
            kotlin.jvm.internal.l.g(data, "data");
            return ExpectedKt.map(com.apple.mediaservices.amskit.bindings.JSAccountOption.make(data.getInternal()).toExpected(), new C(5));
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccount$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.JSAccountOption", f = "JSAccountOption.kt", l = {18}, m = "resolveAccount")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JSAccountOption.this.resolveAccount(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccountWithContextFallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.JSAccountOption", f = "JSAccountOption.kt", l = {36}, m = "resolveAccountWithContextFallback")
    public static final class C42531 extends p150gi.c {
        int label;
        /* synthetic */ Object result;

        public C42531(Continuation<? super C42531> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JSAccountOption.this.resolveAccountWithContextFallback(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccountWithCreateFallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.JSAccountOption", f = "JSAccountOption.kt", l = {27}, m = "resolveAccountWithCreateFallback")
    public static final class C42541 extends p150gi.c {
        int label;
        /* synthetic */ Object result;

        public C42541(Continuation<? super C42541> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JSAccountOption.this.resolveAccountWithCreateFallback(null, this);
        }
    }

    public JSAccountOption(com.apple.mediaservices.amskit.bindings.JSAccountOption internal) {
        kotlin.jvm.internal.l.g(internal, "internal");
        this.internal = internal;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaAccount resolveAccount$lambda$0(MediaAccountAdaptor mediaAccountAdaptor) {
        if (mediaAccountAdaptor != null) {
            return new MediaAccount(mediaAccountAdaptor);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaAccount resolveAccountWithContextFallback$lambda$2(MediaAccountAdaptor mediaAccountAdaptor) {
        kotlin.jvm.internal.l.d(mediaAccountAdaptor);
        return new MediaAccount(mediaAccountAdaptor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaAccount resolveAccountWithCreateFallback$lambda$1(MediaAccountAdaptor mediaAccountAdaptor) {
        kotlin.jvm.internal.l.d(mediaAccountAdaptor);
        return new MediaAccount(mediaAccountAdaptor);
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.JSAccountOption getInternal() {
        return this.internal;
    }

    public final boolean isNull() {
        return this.internal.isNull();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resolveAccount(WebClientContext webClientContext, Continuation<? super Expected<MediaAccount>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwaitNullable = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(objAwaitNullable);
            MediaAccountAdaptorTask mediaAccountAdaptorTaskResolveAccount = this.internal.resolveAccount(webClientContext.getInternal());
            com.apple.mediaservices.amskit.bindings.JSAccountOption jSAccountOption = this.internal;
            anonymousClass1.label = 1;
            objAwaitNullable = mediaAccountAdaptorTaskResolveAccount.awaitNullable(jSAccountOption, anonymousClass1);
            if (objAwaitNullable == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwaitNullable);
        }
        return ExpectedKt.map((Expected) objAwaitNullable, new C2676c(4));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resolveAccountWithContextFallback(WebClientContext webClientContext, Continuation<? super Expected<MediaAccount>> continuation) {
        C42531 c42531;
        if (continuation instanceof C42531) {
            c42531 = (C42531) continuation;
            int i10 = c42531.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42531.label = i10 - Integer.MIN_VALUE;
            } else {
                c42531 = new C42531(continuation);
            }
        } else {
            c42531 = new C42531(continuation);
        }
        Object objAwait = c42531.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42531.label;
        if (i11 == 0) {
            r.b(objAwait);
            MediaAccountAdaptorTask mediaAccountAdaptorTaskResolveAccountWithContextFallback = this.internal.resolveAccountWithContextFallback(webClientContext.getInternal());
            com.apple.mediaservices.amskit.bindings.JSAccountOption jSAccountOption = this.internal;
            c42531.label = 1;
            objAwait = mediaAccountAdaptorTaskResolveAccountWithContextFallback.await(jSAccountOption, c42531);
            if (objAwait == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new N(3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resolveAccountWithCreateFallback(WebClientContext webClientContext, Continuation<? super Expected<MediaAccount>> continuation) {
        C42541 c42541;
        if (continuation instanceof C42541) {
            c42541 = (C42541) continuation;
            int i10 = c42541.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42541.label = i10 - Integer.MIN_VALUE;
            } else {
                c42541 = new C42541(continuation);
            }
        } else {
            c42541 = new C42541(continuation);
        }
        Object objAwait = c42541.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42541.label;
        if (i11 == 0) {
            r.b(objAwait);
            MediaAccountAdaptorTask mediaAccountAdaptorTaskResolveAccountWithCreateFallback = this.internal.resolveAccountWithCreateFallback(webClientContext.getInternal());
            com.apple.mediaservices.amskit.bindings.JSAccountOption jSAccountOption = this.internal;
            c42541.label = 1;
            objAwait = mediaAccountAdaptorTaskResolveAccountWithCreateFallback.await(jSAccountOption, c42541);
            if (objAwait == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new q(4));
    }
}
