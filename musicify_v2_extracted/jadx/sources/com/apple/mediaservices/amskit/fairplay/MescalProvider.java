package com.apple.mediaservices.amskit.fairplay;

import N5.b0;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.DataBuffer;
import com.apple.mediaservices.amskit.bindings.DataBufferTask;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.MescalProviderImpl;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/MescalProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "mescalProviderImpl", "Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;", "getMescalProviderImpl", "()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;", "sign", "", "data", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reason", "Lcom/apple/mediaservices/amskit/fairplay/PrimeReason;", "(Lcom/apple/mediaservices/amskit/fairplay/PrimeReason;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MescalProvider implements IMescalProvider {
    private final AMSKit amsKit;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.MescalProvider$sign$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.fairplay.MescalProvider", f = "MescalProvider.kt", l = {38}, m = "sign")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MescalProvider.this.sign((byte[]) null, (Bag) null, (AndroidBundleInfo) null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.MescalProvider$sign$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.fairplay.MescalProvider", f = "MescalProvider.kt", l = {51}, m = "sign")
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
            return MescalProvider.this.sign((PrimeReason) null, (Bag) null, (AndroidBundleInfo) null, this);
        }
    }

    public MescalProvider(AMSKit amsKit) {
        l.g(amsKit, "amsKit");
        this.amsKit = amsKit;
    }

    private final MescalProviderImpl getMescalProviderImpl() {
        MescalProviderImpl mescalProvider$AMSKit_fullRelease = this.amsKit.getMescalProvider$AMSKit_fullRelease();
        l.f(mescalProvider$AMSKit_fullRelease, "<get-mescalProvider>(...)");
        return mescalProvider$AMSKit_fullRelease;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IMescalProvider
    public Object sign(PrimeReason primeReason, Bag bag, AndroidBundleInfo androidBundleInfo, Continuation<? super byte[]> continuation) {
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
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass3.label;
        if (i11 == 0) {
            r.b(objAwait);
            MescalProviderImpl mescalProviderImpl = getMescalProviderImpl();
            byte value = primeReason.getValue();
            l.e(bag, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl");
            DataBufferTask dataBufferTaskSign = mescalProviderImpl.sign(value, ((BagImpl) bag).getBag(), BundleInfoWrapper.INSTANCE.invoke(androidBundleInfo));
            MescalProviderImpl mescalProviderImpl2 = getMescalProviderImpl();
            anonymousClass3.label = 1;
            objAwait = dataBufferTaskSign.await(mescalProviderImpl2, anonymousClass3);
            if (objAwait == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwait);
        }
        return ((DataBuffer) ((Expected) objAwait).getOrThrow()).getData();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IMescalProvider
    public Object sign(byte[] bArr, Bag bag, AndroidBundleInfo androidBundleInfo, Continuation<? super byte[]> continuation) {
        AnonymousClass1 anonymousClass1;
        Throwable th2;
        AutoCloseable autoCloseable;
        AutoCloseable autoCloseable2;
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
        Object obj = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(obj);
            DataBuffer dataBuffer = new DataBuffer(bArr);
            try {
                MescalProviderImpl mescalProviderImpl = getMescalProviderImpl();
                l.e(bag, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl");
                DataBufferTask dataBufferTaskSign = mescalProviderImpl.sign(dataBuffer, ((BagImpl) bag).getBag(), BundleInfoWrapper.INSTANCE.invoke(androidBundleInfo));
                MescalProviderImpl mescalProviderImpl2 = getMescalProviderImpl();
                anonymousClass1.L$0 = dataBuffer;
                anonymousClass1.label = 1;
                Object objAwait = dataBufferTaskSign.await(mescalProviderImpl2, anonymousClass1);
                if (objAwait == aVar) {
                    return aVar;
                }
                obj = objAwait;
                autoCloseable = dataBuffer;
            } catch (Throwable th3) {
                th2 = th3;
                autoCloseable2 = dataBuffer;
                throw th2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            autoCloseable = (AutoCloseable) anonymousClass1.L$0;
            try {
                r.b(obj);
                autoCloseable = autoCloseable;
            } catch (Throwable th4) {
                th2 = th4;
                autoCloseable2 = autoCloseable;
                try {
                    throw th2;
                } catch (Throwable th5) {
                    b0.b(autoCloseable2, th2);
                    throw th5;
                }
            }
        }
        byte[] data = ((DataBuffer) ((Expected) obj).getOrThrow()).getData();
        b0.b(autoCloseable, null);
        return data;
    }
}
