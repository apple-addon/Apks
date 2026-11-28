package com.apple.mediaservices.amskit.webcontainers;

import ai.C8541r;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorTask;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1468q;
import p388Sa.C5766C;
import p449Vb.C7109N;
import p477X.C7540c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0087@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0087@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0087@¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/JSAccountOption;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/JSAccountOption;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/JSAccountOption;", "isNull", "", "()Z", "resolveAccount", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "context", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "(Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveAccountWithCreateFallback", "resolveAccountWithContextFallback", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class JSAccountOption {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.apple.mediaservices.amskit.bindings.JSAccountOption internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;", "data", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final JSAccountOption make$lambda$0(com.apple.mediaservices.amskit.bindings.JSAccountOption jSAccountOption) {
            C19981l.m26522d(jSAccountOption);
            return new JSAccountOption(jSAccountOption);
        }

        public final Expected<JSAccountOption> make(AMSAnyMap data) {
            C19981l.m26525g(data, "data");
            return ExpectedKt.map(com.apple.mediaservices.amskit.bindings.JSAccountOption.make(data.getInternal()).toExpected(), new C5766C(5));
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccount$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.webcontainers.JSAccountOption", m24904f = "JSAccountOption.kt", m24905l = {18}, m24906m = "resolveAccount")
    public static final class C159161 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C159161(Continuation<? super C159161> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JSAccountOption.this.resolveAccount(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccountWithContextFallback$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.webcontainers.JSAccountOption", m24904f = "JSAccountOption.kt", m24905l = {36}, m24906m = "resolveAccountWithContextFallback")
    public static final class C159171 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C159171(Continuation<? super C159171> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JSAccountOption.this.resolveAccountWithContextFallback(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccountWithCreateFallback$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.webcontainers.JSAccountOption", m24904f = "JSAccountOption.kt", m24905l = {27}, m24906m = "resolveAccountWithCreateFallback")
    public static final class C159181 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C159181(Continuation<? super C159181> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JSAccountOption.this.resolveAccountWithCreateFallback(null, this);
        }
    }

    public JSAccountOption(com.apple.mediaservices.amskit.bindings.JSAccountOption internal) {
        C19981l.m26525g(internal, "internal");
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
        C19981l.m26522d(mediaAccountAdaptor);
        return new MediaAccount(mediaAccountAdaptor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaAccount resolveAccountWithCreateFallback$lambda$1(MediaAccountAdaptor mediaAccountAdaptor) {
        C19981l.m26522d(mediaAccountAdaptor);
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
        C159161 c159161;
        if (continuation instanceof C159161) {
            c159161 = (C159161) continuation;
            int i10 = c159161.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c159161.label = i10 - Integer.MIN_VALUE;
            } else {
                c159161 = new C159161(continuation);
            }
        } else {
            c159161 = new C159161(continuation);
        }
        Object objAwaitNullable = c159161.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c159161.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwaitNullable);
            MediaAccountAdaptorTask mediaAccountAdaptorTaskResolveAccount = this.internal.resolveAccount(webClientContext.getInternal());
            com.apple.mediaservices.amskit.bindings.JSAccountOption jSAccountOption = this.internal;
            c159161.label = 1;
            objAwaitNullable = mediaAccountAdaptorTaskResolveAccount.awaitNullable(jSAccountOption, c159161);
            if (objAwaitNullable == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwaitNullable);
        }
        return ExpectedKt.map((Expected) objAwaitNullable, new C7540c(4));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resolveAccountWithContextFallback(WebClientContext webClientContext, Continuation<? super Expected<MediaAccount>> continuation) {
        C159171 c159171;
        if (continuation instanceof C159171) {
            c159171 = (C159171) continuation;
            int i10 = c159171.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c159171.label = i10 - Integer.MIN_VALUE;
            } else {
                c159171 = new C159171(continuation);
            }
        } else {
            c159171 = new C159171(continuation);
        }
        Object objAwait = c159171.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c159171.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            MediaAccountAdaptorTask mediaAccountAdaptorTaskResolveAccountWithContextFallback = this.internal.resolveAccountWithContextFallback(webClientContext.getInternal());
            com.apple.mediaservices.amskit.bindings.JSAccountOption jSAccountOption = this.internal;
            c159171.label = 1;
            objAwait = mediaAccountAdaptorTaskResolveAccountWithContextFallback.await(jSAccountOption, c159171);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new C7109N(3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resolveAccountWithCreateFallback(WebClientContext webClientContext, Continuation<? super Expected<MediaAccount>> continuation) {
        C159181 c159181;
        if (continuation instanceof C159181) {
            c159181 = (C159181) continuation;
            int i10 = c159181.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c159181.label = i10 - Integer.MIN_VALUE;
            } else {
                c159181 = new C159181(continuation);
            }
        } else {
            c159181 = new C159181(continuation);
        }
        Object objAwait = c159181.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c159181.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            MediaAccountAdaptorTask mediaAccountAdaptorTaskResolveAccountWithCreateFallback = this.internal.resolveAccountWithCreateFallback(webClientContext.getInternal());
            com.apple.mediaservices.amskit.bindings.JSAccountOption jSAccountOption = this.internal;
            c159181.label = 1;
            objAwait = mediaAccountAdaptorTaskResolveAccountWithCreateFallback.await(jSAccountOption, c159181);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new C1468q(4));
    }
}
