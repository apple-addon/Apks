package com.apple.mediaservices.amskit.icloud;

import ai.C8541r;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.AMSURLKt;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.HTTPResponseTask;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.net.URL;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p170I.C2083V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/icloud/ICloudAuthenticateTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "url", "Ljava/net/URL;", "userName", "", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Ljava/net/URL;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ICloudAuthenticateTask {
    public static final ICloudAuthenticateTask INSTANCE = new ICloudAuthenticateTask();

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask$perform$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask", m24904f = "ICloudAuthenticateTask.kt", m24905l = {29}, m24906m = "perform")
    public static final class C158691 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C158691(Continuation<? super C158691> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ICloudAuthenticateTask.this.perform(null, null, null, null, this);
        }
    }

    private ICloudAuthenticateTask() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HTTPResponse perform$lambda$0(com.apple.mediaservices.amskit.bindings.HTTPResponse hTTPResponse) {
        C19981l.m26522d(hTTPResponse);
        return new HTTPResponse(hTTPResponse);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object perform(AMSKit aMSKit, IdMSBagService idMSBagService, URL url, String str, Continuation<? super Expected<HTTPResponse>> continuation) {
        C158691 c158691;
        if (continuation instanceof C158691) {
            c158691 = (C158691) continuation;
            int i10 = c158691.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158691.label = i10 - Integer.MIN_VALUE;
            } else {
                c158691 = new C158691(continuation);
            }
        } else {
            c158691 = new C158691(continuation);
        }
        Object objAwait = c158691.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158691.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            HTTPResponseTask hTTPResponseTaskPerformICloudAuthentication = AppleMediaServicesCore.performICloudAuthentication(aMSKit.getSessionOrThrow(), idMSBagService.getInternal(), AMSURLKt.toAMSURL(url), str);
            c158691.label = 1;
            objAwait = hTTPResponseTaskPerformICloudAuthentication.await(null, c158691);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new C2083V0(5));
    }
}
