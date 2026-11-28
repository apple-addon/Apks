package com.apple.mediaservices.amskit.privacy;

import K.D;
import com.apple.android.music.data.emoji.db.dao.d;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bag.BagServiceImpl;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorTask;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.bindings.privacy.SyncPrivacyTaskBindings;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0087@¢\u0006\u0002\u0010\fJ4\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0087@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask;", "", "<init>", "()V", "sync", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "account", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SyncPrivacyTask {
    public static final SyncPrivacyTask INSTANCE = new SyncPrivacyTask();

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.privacy.SyncPrivacyTask$sync$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.privacy.SyncPrivacyTask", f = "SyncPrivacyTask.kt", l = {36}, m = "sync")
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
            return SyncPrivacyTask.this.sync(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.privacy.SyncPrivacyTask$sync$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.privacy.SyncPrivacyTask", f = "SyncPrivacyTask.kt", l = {62}, m = "sync")
    public static final class AnonymousClass3 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SyncPrivacyTask.this.sync(null, null, null, null, this);
        }
    }

    private SyncPrivacyTask() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaAccount sync$lambda$0(MediaAccountAdaptor mediaAccountAdaptor) {
        l.d(mediaAccountAdaptor);
        return new MediaAccount(mediaAccountAdaptor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaAccount sync$lambda$1(MediaAccountAdaptor mediaAccountAdaptor) {
        l.d(mediaAccountAdaptor);
        return new MediaAccount(mediaAccountAdaptor);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sync(AMSKit aMSKit, MediaAccount mediaAccount, Bag bag, AndroidBundleInfo androidBundleInfo, Continuation<? super Expected<MediaAccount>> continuation) {
        AnonymousClass3 anonymousClass3;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            int i10 = anonymousClass3.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass3.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        } else {
            anonymousClass3 = new AnonymousClass3(continuation);
        }
        Object objAwait = anonymousClass3.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass3.label;
        if (i11 == 0) {
            r.b(objAwait);
            Session sessionOrThrow = aMSKit.getSessionOrThrow();
            MediaAccountAdaptor internal = mediaAccount.getInternal();
            l.e(bag, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl");
            MediaAccountAdaptorTask mediaAccountAdaptorTaskSync = SyncPrivacyTaskBindings.sync(sessionOrThrow, internal, ((BagImpl) bag).getBag(), BundleInfoWrapper.INSTANCE.invoke(androidBundleInfo));
            anonymousClass3.label = 1;
            objAwait = mediaAccountAdaptorTaskSync.await(null, anonymousClass3);
            if (objAwait == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new d(1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sync(AMSKit aMSKit, MediaAccount mediaAccount, BagService bagService, Continuation<? super Expected<MediaAccount>> continuation) {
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
            Session sessionOrThrow = aMSKit.getSessionOrThrow();
            MediaAccountAdaptor internal = mediaAccount.getInternal();
            l.e(bagService, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl");
            MediaAccountAdaptorTask mediaAccountAdaptorTaskSync = SyncPrivacyTaskBindings.sync(sessionOrThrow, internal, ((BagServiceImpl) bagService).getBag());
            anonymousClass1.label = 1;
            objAwait = mediaAccountAdaptorTaskSync.await(null, anonymousClass1);
            if (objAwait == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new D(5));
    }
}
