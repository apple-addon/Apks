package com.apple.mediaservices.amskit.ratings;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bag.BagServiceImpl;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.RatingsStorefrontTask;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.bindings.StringView;
import com.apple.mediaservices.amskit.bindings.ratings.RatingsProviderTaskBindings;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p279N5.C3874b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0087@¢\u0006\u0002\u0010\r¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ratings/RatingsProviderTask;", "", "<init>", "()V", "getVideo", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/ratings/RatingsStorefront;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", CastRemoteClient.STOREFRONT_KEY, "", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RatingsProviderTask {
    public static final RatingsProviderTask INSTANCE = new RatingsProviderTask();

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ratings.RatingsProviderTask$getVideo$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.ratings.RatingsProviderTask", m24904f = "RatingsProviderTask.kt", m24905l = {87}, m24906m = "getVideo")
    public static final class C159111 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C159111(Continuation<? super C159111> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RatingsProviderTask.this.getVideo(null, null, null, this);
        }
    }

    private RatingsProviderTask() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, org.bytedeco.javacpp.BytePointer] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.AutoCloseable] */
    public final Object getVideo(AMSKit aMSKit, BagService bagService, String str, Continuation<? super Expected<RatingsStorefront>> continuation) throws Exception {
        C159111 c159111;
        ?? bytePointer;
        AutoCloseable autoCloseable;
        if (continuation instanceof C159111) {
            c159111 = (C159111) continuation;
            int i10 = c159111.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c159111.label = i10 - Integer.MIN_VALUE;
            } else {
                c159111 = new C159111(continuation);
            }
        } else {
            c159111 = new C159111(continuation);
        }
        Object objAwait = c159111.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c159111.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            Session sessionOrThrow = aMSKit.getSessionOrThrow();
            C19981l.m26523e(bagService, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl");
            com.apple.mediaservices.amskit.bindings.BagService bag = ((BagServiceImpl) bagService).getBag();
            StringView.Companion companion = StringView.INSTANCE;
            bytePointer = new BytePointer(str);
            try {
                StringView stringView = new StringView(bytePointer, str.length(), null);
                try {
                    RatingsStorefrontTask video = RatingsProviderTaskBindings.getVideo(sessionOrThrow, bag, stringView);
                    c159111.L$0 = bytePointer;
                    c159111.L$1 = stringView;
                    c159111.label = 1;
                    objAwait = video.await(null, c159111);
                    if (objAwait == enumC18475a) {
                        return enumC18475a;
                    }
                    autoCloseable = stringView;
                    bytePointer = bytePointer;
                } catch (Throwable th2) {
                    th = th2;
                    autoCloseable = stringView;
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    C3874b0.m5957b(bytePointer, th3);
                    throw th4;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            autoCloseable = (AutoCloseable) c159111.L$1;
            bytePointer = (AutoCloseable) c159111.L$0;
            try {
                C8541r.m11034b(objAwait);
                bytePointer = bytePointer;
            } catch (Throwable th5) {
                th = th5;
                try {
                    throw th;
                } catch (Throwable th6) {
                    C3874b0.m5957b(autoCloseable, th);
                    throw th6;
                }
            }
        }
        Expected expected = (Expected) objAwait;
        C3874b0.m5957b(autoCloseable, null);
        C3874b0.m5957b(bytePointer, null);
        if (!(expected instanceof Expected.Success)) {
            if (!(expected instanceof Expected.Failure)) {
                throw new C8537n();
            }
            return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
        }
        com.apple.mediaservices.amskit.bindings.RatingsStorefront ratingsStorefront = (com.apple.mediaservices.amskit.bindings.RatingsStorefront) ((Expected.Success) expected).getValue();
        try {
            C19981l.m26522d(ratingsStorefront);
            RatingsStorefront ratingsStorefront2 = RatingsProviderTaskKt.toPublic(ratingsStorefront);
            ratingsStorefront.close();
            return Expected.INSTANCE.success(ratingsStorefront2);
        } catch (Throwable th7) {
            try {
                throw th7;
            } catch (Throwable th8) {
                C3874b0.m5957b(ratingsStorefront, th7);
                throw th8;
            }
        }
    }
}
