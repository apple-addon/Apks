package com.apple.mediaservices.amskit.idms;

import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000fJ,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0087@¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/idms/HeartBeatTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "forceRequest", "", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HeartBeatTask {
    public static final HeartBeatTask INSTANCE = new HeartBeatTask();

    private HeartBeatTask() {
    }

    public final Object perform(AMSKit aMSKit, IdMSBagService idMSBagService, MediaAccount mediaAccount, boolean z10, Continuation<? super Expected<Chrono.TimePoint>> continuation) {
        Session sessionOrThrow = aMSKit.getSessionOrThrow();
        com.apple.mediaservices.amskit.bindings.IdMSBagService internal = idMSBagService.getInternal();
        MediaAccountAdaptor internal2 = mediaAccount.getInternal();
        Instant instantNow = Instant.now();
        C19981l.m26524f(instantNow, "now(...)");
        return AppleMediaServicesCore.performScheduled(sessionOrThrow, internal, internal2, z10, new Chrono.TimePoint(instantNow)).await(null, continuation);
    }

    public final Object perform(AMSKit aMSKit, IdMSBagService idMSBagService, MediaAccount mediaAccount, Continuation<? super Expected<Chrono.TimePoint>> continuation) {
        return AppleMediaServicesCore.performScheduled(aMSKit.getSessionOrThrow(), idMSBagService.getInternal(), mediaAccount.getInternal()).await(null, continuation);
    }
}
