package com.apple.mediaservices.amskit.bindings.webcontainers;

import com.apple.android.music.player2.A0;
import com.apple.mediaservices.amskit.bindings.AMSAnyImplTask;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Web Containers/Actions/WebAction.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebActionRegistry.hpp"})
@Namespace("AMSCore")
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086@¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "run", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class IWebAction extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 ¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction$Companion;", "", "<init>", "()V", "runAction", "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "action", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @ByVal
        @Name({"runAction"})
        @Namespace("::AMSCore::AndroidWebActionRegistry")
        public final AMSAnyImplTask runAction(@ByVal @SharedPtr IWebAction action) {
            return IWebAction.runAction(action);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction", f = "WebAction.kt", l = {33}, m = "run")
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IWebAction.this.run(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"runAction"})
    @Namespace("::AMSCore::AndroidWebActionRegistry")
    public static final native AMSAnyImplTask runAction(@ByVal @SharedPtr IWebAction iWebAction);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object run(Continuation<? super Expected<AMSAny>> continuation) {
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
        Object objAwait = anonymousClass1.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(objAwait);
            AMSAnyImplTask aMSAnyImplTaskRunAction = INSTANCE.runAction(this);
            anonymousClass1.label = 1;
            objAwait = aMSAnyImplTaskRunAction.await(this, anonymousClass1);
            if (objAwait == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new A0(4));
    }
}
