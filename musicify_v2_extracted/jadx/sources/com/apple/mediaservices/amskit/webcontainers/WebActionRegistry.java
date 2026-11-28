package com.apple.mediaservices.amskit.webcontainers;

import N5.b0;
import Nj.G;
import Sa.E;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.StringView;
import com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import kotlin.Metadata;
import kotlin.Unit;
import org.bytedeco.javacpp.BytePointer;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\"\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\r0\u0013j\u0002`\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\b\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;", "internal", "owner", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;Ljava/lang/Object;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "arg", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/RunnableIWebAction;", "makeAction", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "actionClass", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;", "factory", "", "registerActionClass", "(Ljava/lang/String;Loi/p;)V", "unregisterActionClass", "(Ljava/lang/String;)V", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/AMSKit;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;", "Ljava/lang/Object;", "getOwner$AMSKit_fullRelease", "()Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebActionRegistry {
    private final AMSKit amsKit;
    private final com.apple.mediaservices.amskit.bindings.WebActionRegistry internal;
    private final Object owner;
    private final G scope;

    public WebActionRegistry(AMSKit amsKit, G scope, com.apple.mediaservices.amskit.bindings.WebActionRegistry internal, Object owner) {
        kotlin.jvm.internal.l.g(amsKit, "amsKit");
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(internal, "internal");
        kotlin.jvm.internal.l.g(owner, "owner");
        this.amsKit = amsKit;
        this.scope = scope;
        this.internal = internal;
        this.owner = owner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RunnableIWebAction makeAction$lambda$0(com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction iWebAction) {
        kotlin.jvm.internal.l.d(iWebAction);
        return new RunnableIWebAction(iWebAction);
    }

    /* JADX INFO: renamed from: getAmsKit$AMSKit_fullRelease, reason: from getter */
    public final AMSKit getAmsKit() {
        return this.amsKit;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.WebActionRegistry getInternal() {
        return this.internal;
    }

    /* JADX INFO: renamed from: getOwner$AMSKit_fullRelease, reason: from getter */
    public final Object getOwner() {
        return this.owner;
    }

    public final G getScope() {
        return this.scope;
    }

    public final Expected<RunnableIWebAction> makeAction(AMSAnyMap arg) {
        kotlin.jvm.internal.l.g(arg, "arg");
        return ExpectedKt.map(this.internal.makeAction(arg.getInternal()).toExpected(), new E(5));
    }

    public final void registerActionClass(String actionClass, p<? super AMSAnyMap, ? super WebClientContext, ? extends Expected<IWebAction>> factory) {
        kotlin.jvm.internal.l.g(actionClass, "actionClass");
        kotlin.jvm.internal.l.g(factory, "factory");
        this.internal.registerActionClass(actionClass, WebActionFactory.INSTANCE.make(factory, this.scope, this.amsKit));
    }

    public final void unregisterActionClass(String actionClass) throws Exception {
        kotlin.jvm.internal.l.g(actionClass, "actionClass");
        StringView.Companion companion = StringView.INSTANCE;
        BytePointer bytePointer = new BytePointer(actionClass);
        try {
            StringView stringView = new StringView(bytePointer, actionClass.length(), null);
            try {
                this.internal.unregisterActionClass(stringView);
                Unit unit = Unit.f62964a;
                stringView.close();
                bytePointer.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    b0.b(stringView, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                b0.b(bytePointer, th4);
                throw th5;
            }
        }
    }
}
