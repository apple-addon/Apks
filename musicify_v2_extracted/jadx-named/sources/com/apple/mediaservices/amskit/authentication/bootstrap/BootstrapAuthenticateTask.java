package com.apple.mediaservices.amskit.authentication.bootstrap;

import ai.C8541r;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bag.BagServiceImpl;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.AuthenticateResultTask;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1468q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/bootstrap/BootstrapAuthenticateTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "mediaAccount", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BootstrapAuthenticateTask {
    public static final BootstrapAuthenticateTask INSTANCE = new BootstrapAuthenticateTask();

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask$perform$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask", m24904f = "BootstrapAuthenticateTask.kt", m24905l = {29}, m24906m = "perform")
    public static final class C157671 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C157671(Continuation<? super C157671> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BootstrapAuthenticateTask.this.perform(null, null, null, null, this);
        }
    }

    private BootstrapAuthenticateTask() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthenticateResult perform$lambda$0(com.apple.mediaservices.amskit.bindings.AuthenticateResult authenticateResult) {
        C19981l.m26522d(authenticateResult);
        return new AuthenticateResult(authenticateResult);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object perform(AMSKit aMSKit, BagService bagService, IdMSBagService idMSBagService, MediaAccount mediaAccount, Continuation<? super Expected<AuthenticateResult>> continuation) {
        C157671 c157671;
        if (continuation instanceof C157671) {
            c157671 = (C157671) continuation;
            int i10 = c157671.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157671.label = i10 - Integer.MIN_VALUE;
            } else {
                c157671 = new C157671(continuation);
            }
        } else {
            c157671 = new C157671(continuation);
        }
        Object objAwait = c157671.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157671.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            Session sessionOrThrow = aMSKit.getSessionOrThrow();
            C19981l.m26523e(bagService, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl");
            AuthenticateResultTask authenticateResultTaskPerform = AppleMediaServicesCore.perform(sessionOrThrow, ((BagServiceImpl) bagService).getBag(), idMSBagService.getInternal(), mediaAccount.getInternal());
            c157671.label = 1;
            objAwait = authenticateResultTaskPerform.await(null, c157671);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new C1468q(3));
    }
}
