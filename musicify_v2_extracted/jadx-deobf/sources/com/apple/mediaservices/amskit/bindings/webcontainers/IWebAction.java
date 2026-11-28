package com.apple.mediaservices.amskit.bindings.webcontainers;

import ai.C8541r;
import com.apple.android.music.player2.C13908A0;
import com.apple.mediaservices.amskit.bindings.AMSAnyImplTask;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Web Containers/Actions/WebAction.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebActionRegistry.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086@¢\u0006\u0002\u0010\u0007¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "run", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class IWebAction extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 ¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction$Companion;", "", "<init>", "()V", "runAction", "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "action", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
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

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction$run$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction", m24904f = "WebAction.kt", m24905l = {33}, m24906m = "run")
    public static final class C158581 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C158581(Continuation<? super C158581> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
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
        C158581 c158581;
        if (continuation instanceof C158581) {
            c158581 = (C158581) continuation;
            int i10 = c158581.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158581.label = i10 - Integer.MIN_VALUE;
            } else {
                c158581 = new C158581(continuation);
            }
        } else {
            c158581 = new C158581(continuation);
        }
        Object objAwait = c158581.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158581.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            AMSAnyImplTask aMSAnyImplTaskRunAction = INSTANCE.runAction(this);
            c158581.label = 1;
            objAwait = aMSAnyImplTaskRunAction.await(this, c158581);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new C13908A0(4));
    }
}
