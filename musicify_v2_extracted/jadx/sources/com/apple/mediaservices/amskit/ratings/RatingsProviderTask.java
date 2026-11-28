package com.apple.mediaservices.amskit.ratings;

import N5.b0;
import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bag.BagServiceImpl;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.RatingsStorefrontTask;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.bindings.StringView;
import com.apple.mediaservices.amskit.bindings.ratings.RatingsProviderTaskBindings;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.BytePointer;
import p020ai.n;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0087@¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/ratings/RatingsProviderTask;", "", "<init>", "()V", "getVideo", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/ratings/RatingsStorefront;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", CastRemoteClient.STOREFRONT_KEY, "", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RatingsProviderTask {
    public static final RatingsProviderTask INSTANCE = new RatingsProviderTask();

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ratings.RatingsProviderTask$getVideo$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.ratings.RatingsProviderTask", f = "RatingsProviderTask.kt", l = {87}, m = "getVideo")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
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
        AnonymousClass1 anonymousClass1;
        ?? bytePointer;
        AutoCloseable autoCloseable;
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
            Session sessionOrThrow = aMSKit.getSessionOrThrow();
            l.e(bagService, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl");
            com.apple.mediaservices.amskit.bindings.BagService bag = ((BagServiceImpl) bagService).getBag();
            StringView.Companion companion = StringView.INSTANCE;
            bytePointer = new BytePointer(str);
            try {
                StringView stringView = new StringView(bytePointer, str.length(), null);
                try {
                    RatingsStorefrontTask video = RatingsProviderTaskBindings.getVideo(sessionOrThrow, bag, stringView);
                    anonymousClass1.L$0 = bytePointer;
                    anonymousClass1.L$1 = stringView;
                    anonymousClass1.label = 1;
                    objAwait = video.await(null, anonymousClass1);
                    if (objAwait == aVar) {
                        return aVar;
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
                    b0.b(bytePointer, th3);
                    throw th4;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            autoCloseable = (AutoCloseable) anonymousClass1.L$1;
            bytePointer = (AutoCloseable) anonymousClass1.L$0;
            try {
                r.b(objAwait);
                bytePointer = bytePointer;
            } catch (Throwable th5) {
                th = th5;
                try {
                    throw th;
                } catch (Throwable th6) {
                    b0.b(autoCloseable, th);
                    throw th6;
                }
            }
        }
        Expected expected = (Expected) objAwait;
        b0.b(autoCloseable, null);
        b0.b(bytePointer, null);
        if (!(expected instanceof Expected.Success)) {
            if (!(expected instanceof Expected.Failure)) {
                throw new n();
            }
            return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
        }
        com.apple.mediaservices.amskit.bindings.RatingsStorefront ratingsStorefront = (com.apple.mediaservices.amskit.bindings.RatingsStorefront) ((Expected.Success) expected).getValue();
        try {
            l.d(ratingsStorefront);
            RatingsStorefront ratingsStorefront2 = RatingsProviderTaskKt.toPublic(ratingsStorefront);
            ratingsStorefront.close();
            return Expected.INSTANCE.success(ratingsStorefront2);
        } catch (Throwable th7) {
            try {
                throw th7;
            } catch (Throwable th8) {
                b0.b(ratingsStorefront, th7);
                throw th8;
            }
        }
    }
}
