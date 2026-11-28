package com.apple.mediaservices.amskit.webcontainers.action;

import Ba.C0974q;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.webcontainers.IWebAction;
import com.apple.mediaservices.amskit.webcontainers.WebActionContext;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p057cb.C3155c0;
import p308oi.p;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "internal", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)V", "runAction", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "webActionContext", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;", "(Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppleBuyAction implements IWebAction {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0004j\u0002`\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;", "makeFactory", "()Loi/p;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Expected makeFactory$lambda$1(AMSAnyMap data, WebClientContext context) {
            l.g(data, "data");
            l.g(context, "context");
            return ExpectedKt.map(AppleMediaServicesCore.makeBuyAction(data.getInternal(), context.getInternal()).toExpected(), new C0974q(6));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final IWebAction makeFactory$lambda$1$lambda$0(com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction iWebAction) {
            l.d(iWebAction);
            return new AppleBuyAction(iWebAction);
        }

        public final p<AMSAnyMap, WebClientContext, Expected<IWebAction>> makeFactory() {
            return new C3155c0(1);
        }

        private Companion() {
        }
    }

    public AppleBuyAction(com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction internal) {
        l.g(internal, "internal");
        this.internal = internal;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebAction
    public Object runAction(WebActionContext webActionContext, Continuation<? super Expected<AMSAny>> continuation) {
        return this.internal.run(continuation);
    }
}
