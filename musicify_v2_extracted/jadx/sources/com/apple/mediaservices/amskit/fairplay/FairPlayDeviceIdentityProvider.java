package com.apple.mediaservices.amskit.fairplay;

import N5.b0;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.DataBuffer;
import com.apple.mediaservices.amskit.bindings.DataBufferTask;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "fairPlayDeviceIdentityProviderImpl", "Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;", "getFairPlayDeviceIdentityProviderImpl", "()Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;", "sign", "", "data", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "fairPlayDeviceIdentityType", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;", "([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FairPlayDeviceIdentityProvider implements IFairPlayDeviceIdentityProvider {
    private final AMSKit amsKit;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider$sign$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider", f = "FairPlayDeviceIdentityProvider.kt", l = {65}, m = "sign")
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
            return FairPlayDeviceIdentityProvider.this.sign(null, null, null, null, this);
        }
    }

    public FairPlayDeviceIdentityProvider(AMSKit amsKit) {
        l.g(amsKit, "amsKit");
        this.amsKit = amsKit;
    }

    private final FairPlayDeviceIdentityProviderImpl getFairPlayDeviceIdentityProviderImpl() {
        FairPlayDeviceIdentityProviderImpl fairPlayDeviceIdentityProvider$AMSKit_fullRelease = this.amsKit.getFairPlayDeviceIdentityProvider$AMSKit_fullRelease();
        if (fairPlayDeviceIdentityProvider$AMSKit_fullRelease != null) {
            return fairPlayDeviceIdentityProvider$AMSKit_fullRelease;
        }
        throw new AMSException(AMSException.ErrorCode.notSupported, AMSException.Category.Generic, "FPDI not implemented", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider
    public Object sign(byte[] bArr, Bag bag, AndroidBundleInfo androidBundleInfo, IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType fairPlayDeviceIdentityType, Continuation<? super byte[]> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object obj = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(obj);
            DataBuffer dataBuffer = new DataBuffer(bArr);
            try {
                FairPlayDeviceIdentityProviderImpl fairPlayDeviceIdentityProviderImpl = getFairPlayDeviceIdentityProviderImpl();
                l.e(bag, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl");
                DataBufferTask dataBufferTaskSign = fairPlayDeviceIdentityProviderImpl.sign(dataBuffer, ((BagImpl) bag).getBag(), BundleInfoWrapper.INSTANCE.invoke(androidBundleInfo), fairPlayDeviceIdentityType.getValue().value);
                anonymousClass1.L$0 = dataBuffer;
                anonymousClass1.label = 1;
                Object objAwait = dataBufferTaskSign.await(fairPlayDeviceIdentityProviderImpl, anonymousClass1);
                if (objAwait == aVar) {
                    return aVar;
                }
                obj = objAwait;
                autoCloseable = dataBuffer;
            } catch (Throwable th2) {
                th = th2;
                autoCloseable = dataBuffer;
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            autoCloseable = (AutoCloseable) anonymousClass1.L$0;
            try {
                r.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    b0.b(autoCloseable, th);
                    throw th4;
                }
            }
        }
        byte[] data = ((DataBuffer) ((Expected) obj).getOrThrow()).getData();
        b0.b(autoCloseable, null);
        return data;
    }
}
