package com.apple.mediaservices.amskit.privacy;

import ai.C8541r;
import com.apple.android.music.data.emoji.p584db.dao.C12327d;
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
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p212K.C2947D;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0087@¢\u0006\u0002\u0010\fJ4\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0087@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask;", "", "<init>", "()V", "sync", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "account", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SyncPrivacyTask {
    public static final SyncPrivacyTask INSTANCE = new SyncPrivacyTask();

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.privacy.SyncPrivacyTask$sync$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.privacy.SyncPrivacyTask", m24904f = "SyncPrivacyTask.kt", m24905l = {36}, m24906m = "sync")
    public static final class C158891 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C158891(Continuation<? super C158891> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SyncPrivacyTask.this.sync(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.privacy.SyncPrivacyTask$sync$3 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.privacy.SyncPrivacyTask", m24904f = "SyncPrivacyTask.kt", m24905l = {62}, m24906m = "sync")
    public static final class C158903 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C158903(Continuation<? super C158903> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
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
        C19981l.m26522d(mediaAccountAdaptor);
        return new MediaAccount(mediaAccountAdaptor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaAccount sync$lambda$1(MediaAccountAdaptor mediaAccountAdaptor) {
        C19981l.m26522d(mediaAccountAdaptor);
        return new MediaAccount(mediaAccountAdaptor);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sync(AMSKit aMSKit, MediaAccount mediaAccount, Bag bag, AndroidBundleInfo androidBundleInfo, Continuation<? super Expected<MediaAccount>> continuation) {
        C158903 c158903;
        if (continuation instanceof C158903) {
            c158903 = (C158903) continuation;
            int i10 = c158903.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158903.label = i10 - Integer.MIN_VALUE;
            } else {
                c158903 = new C158903(continuation);
            }
        } else {
            c158903 = new C158903(continuation);
        }
        Object objAwait = c158903.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158903.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            Session sessionOrThrow = aMSKit.getSessionOrThrow();
            MediaAccountAdaptor internal = mediaAccount.getInternal();
            C19981l.m26523e(bag, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl");
            MediaAccountAdaptorTask mediaAccountAdaptorTaskSync = SyncPrivacyTaskBindings.sync(sessionOrThrow, internal, ((BagImpl) bag).getBag(), BundleInfoWrapper.INSTANCE.invoke(androidBundleInfo));
            c158903.label = 1;
            objAwait = mediaAccountAdaptorTaskSync.await(null, c158903);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new C12327d(1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sync(AMSKit aMSKit, MediaAccount mediaAccount, BagService bagService, Continuation<? super Expected<MediaAccount>> continuation) {
        C158891 c158891;
        if (continuation instanceof C158891) {
            c158891 = (C158891) continuation;
            int i10 = c158891.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158891.label = i10 - Integer.MIN_VALUE;
            } else {
                c158891 = new C158891(continuation);
            }
        } else {
            c158891 = new C158891(continuation);
        }
        Object objAwait = c158891.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158891.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            Session sessionOrThrow = aMSKit.getSessionOrThrow();
            MediaAccountAdaptor internal = mediaAccount.getInternal();
            C19981l.m26523e(bagService, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl");
            MediaAccountAdaptorTask mediaAccountAdaptorTaskSync = SyncPrivacyTaskBindings.sync(sessionOrThrow, internal, ((BagServiceImpl) bagService).getBag());
            c158891.label = 1;
            objAwait = mediaAccountAdaptorTaskSync.await(null, c158891);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new C2947D(5));
    }
}
