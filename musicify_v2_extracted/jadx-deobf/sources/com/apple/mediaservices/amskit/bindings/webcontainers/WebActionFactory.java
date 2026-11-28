package com.apple.mediaservices.amskit.bindings.webcontainers;

import ai.C8537n;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Error;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedIWebAction;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.apple.mediaservices.amskit.webcontainers.WebActionKt;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import p279N5.C3874b0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0011\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u001c\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0017¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "allocate", "", "call", "Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebAction;", "jsObject", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "context", "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class WebActionFactory extends FunctionPointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0010\u001a\u00020\u000f2\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0004j\u0002`\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;", "func", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory;", "make", "(Loi/p;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;)Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final WebActionFactory make(final InterfaceC21237p<? super AMSAnyMap, ? super WebClientContext, ? extends Expected<com.apple.mediaservices.amskit.webcontainers.IWebAction>> func, final InterfaceC4052G scope, final AMSKit amsKit) {
            C19981l.m26525g(func, "func");
            C19981l.m26525g(scope, "scope");
            C19981l.m26525g(amsKit, "amsKit");
            return new WebActionFactory() { // from class: com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory$Companion$make$1
                @Override // com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory
                public ExpectedIWebAction call(AMSAnyMapImpl jsObject, com.apple.mediaservices.amskit.bindings.WebClientContext context) {
                    C19981l.m26525g(jsObject, "jsObject");
                    C19981l.m26525g(context, "context");
                    Expected<com.apple.mediaservices.amskit.webcontainers.IWebAction> expectedInvoke = func.invoke(new AMSAnyMap(jsObject), new WebClientContext(amsKit, scope, context));
                    if (!(expectedInvoke instanceof Expected.Success)) {
                        if (!(expectedInvoke instanceof Expected.Failure)) {
                            throw new C8537n();
                        }
                        return new ExpectedIWebAction(Error.INSTANCE.exceptionToError(((Expected.Failure) expectedInvoke).getException()));
                    }
                    AndroidWebAction androidWebActionNativeWrapper = WebActionKt.nativeWrapper((com.apple.mediaservices.amskit.webcontainers.IWebAction) ((Expected.Success) expectedInvoke).getValue(), jsObject, context, scope, amsKit);
                    try {
                        ExpectedIWebAction expectedIWebAction = new ExpectedIWebAction(androidWebActionNativeWrapper);
                        C3874b0.m5957b(androidWebActionNativeWrapper, null);
                        return expectedIWebAction;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C3874b0.m5957b(androidWebActionNativeWrapper, th2);
                            throw th3;
                        }
                    }
                }
            };
        }

        private Companion() {
        }
    }

    public WebActionFactory() {
        allocate();
    }

    private final native void allocate();

    @ByVal
    public ExpectedIWebAction call(@ByVal AMSAnyMapImpl jsObject, @ByVal @Cast({"", "std::shared_ptr<AMSCore::WebClientContext>"}) @SharedPtr com.apple.mediaservices.amskit.bindings.WebClientContext context) {
        C19981l.m26525g(jsObject, "jsObject");
        C19981l.m26525g(context, "context");
        throw new IllegalStateException("this should never be called");
    }
}
