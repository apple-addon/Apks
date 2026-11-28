package com.apple.mediaservices.amskit.fairplay;

import ai.C8541r;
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
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p279N5.C3874b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "fairPlayDeviceIdentityProviderImpl", "Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;", "getFairPlayDeviceIdentityProviderImpl", "()Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;", "sign", "", "data", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "fairPlayDeviceIdentityType", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;", "([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FairPlayDeviceIdentityProvider implements IFairPlayDeviceIdentityProvider {
    private final AMSKit amsKit;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider$sign$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider", m24904f = "FairPlayDeviceIdentityProvider.kt", m24905l = {65}, m24906m = "sign")
    public static final class C158651 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C158651(Continuation<? super C158651> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FairPlayDeviceIdentityProvider.this.sign(null, null, null, null, this);
        }
    }

    public FairPlayDeviceIdentityProvider(AMSKit amsKit) {
        C19981l.m26525g(amsKit, "amsKit");
        this.amsKit = amsKit;
    }

    private final FairPlayDeviceIdentityProviderImpl getFairPlayDeviceIdentityProviderImpl() {
        FairPlayDeviceIdentityProviderImpl fairPlayDeviceIdentityProvider$AMSKit_fullRelease = this.amsKit.getFairPlayDeviceIdentityProvider$AMSKit_fullRelease();
        if (fairPlayDeviceIdentityProvider$AMSKit_fullRelease != null) {
            return fairPlayDeviceIdentityProvider$AMSKit_fullRelease;
        }
        throw new AMSException(AMSException.ErrorCode.notSupported, AMSException.Category.Generic, "FPDI not implemented", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider
    public Object sign(byte[] bArr, Bag bag, AndroidBundleInfo androidBundleInfo, IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType fairPlayDeviceIdentityType, Continuation<? super byte[]> continuation) {
        C158651 c158651;
        AutoCloseable autoCloseable;
        if (continuation instanceof C158651) {
            c158651 = (C158651) continuation;
            int i10 = c158651.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158651.label = i10 - Integer.MIN_VALUE;
            } else {
                c158651 = new C158651(continuation);
            }
        } else {
            c158651 = new C158651(continuation);
        }
        Object obj = c158651.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158651.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            DataBuffer dataBuffer = new DataBuffer(bArr);
            try {
                FairPlayDeviceIdentityProviderImpl fairPlayDeviceIdentityProviderImpl = getFairPlayDeviceIdentityProviderImpl();
                C19981l.m26523e(bag, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl");
                DataBufferTask dataBufferTaskSign = fairPlayDeviceIdentityProviderImpl.sign(dataBuffer, ((BagImpl) bag).getBag(), BundleInfoWrapper.INSTANCE.invoke(androidBundleInfo), fairPlayDeviceIdentityType.getValue().value);
                c158651.L$0 = dataBuffer;
                c158651.label = 1;
                Object objAwait = dataBufferTaskSign.await(fairPlayDeviceIdentityProviderImpl, c158651);
                if (objAwait == enumC18475a) {
                    return enumC18475a;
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
            autoCloseable = (AutoCloseable) c158651.L$0;
            try {
                C8541r.m11034b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    C3874b0.m5957b(autoCloseable, th);
                    throw th4;
                }
            }
        }
        byte[] data = ((DataBuffer) ((Expected) obj).getOrThrow()).getData();
        C3874b0.m5957b(autoCloseable, null);
        return data;
    }
}
