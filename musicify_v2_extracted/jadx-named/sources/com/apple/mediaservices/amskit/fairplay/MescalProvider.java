package com.apple.mediaservices.amskit.fairplay;

import ai.C8541r;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.DataBuffer;
import com.apple.mediaservices.amskit.bindings.DataBufferTask;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.MescalProviderImpl;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p279N5.C3874b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/fairplay/MescalProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "mescalProviderImpl", "Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;", "getMescalProviderImpl", "()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;", "sign", "", "data", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reason", "Lcom/apple/mediaservices/amskit/fairplay/PrimeReason;", "(Lcom/apple/mediaservices/amskit/fairplay/PrimeReason;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MescalProvider implements IMescalProvider {
    private final AMSKit amsKit;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.MescalProvider$sign$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.fairplay.MescalProvider", m24904f = "MescalProvider.kt", m24905l = {38}, m24906m = "sign")
    public static final class C158661 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C158661(Continuation<? super C158661> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MescalProvider.this.sign((byte[]) null, (Bag) null, (AndroidBundleInfo) null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.MescalProvider$sign$3 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.fairplay.MescalProvider", m24904f = "MescalProvider.kt", m24905l = {51}, m24906m = "sign")
    public static final class C158673 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C158673(Continuation<? super C158673> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MescalProvider.this.sign((PrimeReason) null, (Bag) null, (AndroidBundleInfo) null, this);
        }
    }

    public MescalProvider(AMSKit amsKit) {
        C19981l.m26525g(amsKit, "amsKit");
        this.amsKit = amsKit;
    }

    private final MescalProviderImpl getMescalProviderImpl() {
        MescalProviderImpl mescalProvider$AMSKit_fullRelease = this.amsKit.getMescalProvider$AMSKit_fullRelease();
        C19981l.m26524f(mescalProvider$AMSKit_fullRelease, "<get-mescalProvider>(...)");
        return mescalProvider$AMSKit_fullRelease;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IMescalProvider
    public Object sign(PrimeReason primeReason, Bag bag, AndroidBundleInfo androidBundleInfo, Continuation<? super byte[]> continuation) {
        C158673 c158673;
        if (continuation instanceof C158673) {
            c158673 = (C158673) continuation;
            int i10 = c158673.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158673.label = i10 - Integer.MIN_VALUE;
            } else {
                c158673 = new C158673(continuation);
            }
        } else {
            c158673 = new C158673(continuation);
        }
        Object objAwait = c158673.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158673.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            MescalProviderImpl mescalProviderImpl = getMescalProviderImpl();
            byte value = primeReason.getValue();
            C19981l.m26523e(bag, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl");
            DataBufferTask dataBufferTaskSign = mescalProviderImpl.sign(value, ((BagImpl) bag).getBag(), BundleInfoWrapper.INSTANCE.invoke(androidBundleInfo));
            MescalProviderImpl mescalProviderImpl2 = getMescalProviderImpl();
            c158673.label = 1;
            objAwait = dataBufferTaskSign.await(mescalProviderImpl2, c158673);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        return ((DataBuffer) ((Expected) objAwait).getOrThrow()).getData();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IMescalProvider
    public Object sign(byte[] bArr, Bag bag, AndroidBundleInfo androidBundleInfo, Continuation<? super byte[]> continuation) {
        C158661 c158661;
        Throwable th2;
        AutoCloseable autoCloseable;
        AutoCloseable autoCloseable2;
        if (continuation instanceof C158661) {
            c158661 = (C158661) continuation;
            int i10 = c158661.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158661.label = i10 - Integer.MIN_VALUE;
            } else {
                c158661 = new C158661(continuation);
            }
        } else {
            c158661 = new C158661(continuation);
        }
        Object obj = c158661.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158661.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            DataBuffer dataBuffer = new DataBuffer(bArr);
            try {
                MescalProviderImpl mescalProviderImpl = getMescalProviderImpl();
                C19981l.m26523e(bag, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl");
                DataBufferTask dataBufferTaskSign = mescalProviderImpl.sign(dataBuffer, ((BagImpl) bag).getBag(), BundleInfoWrapper.INSTANCE.invoke(androidBundleInfo));
                MescalProviderImpl mescalProviderImpl2 = getMescalProviderImpl();
                c158661.L$0 = dataBuffer;
                c158661.label = 1;
                Object objAwait = dataBufferTaskSign.await(mescalProviderImpl2, c158661);
                if (objAwait == enumC18475a) {
                    return enumC18475a;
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
            autoCloseable = (AutoCloseable) c158661.L$0;
            try {
                C8541r.m11034b(obj);
                autoCloseable = autoCloseable;
            } catch (Throwable th4) {
                th2 = th4;
                autoCloseable2 = autoCloseable;
                try {
                    throw th2;
                } catch (Throwable th5) {
                    C3874b0.m5957b(autoCloseable2, th2);
                    throw th5;
                }
            }
        }
        byte[] data = ((DataBuffer) ((Expected) obj).getOrThrow()).getData();
        C3874b0.m5957b(autoCloseable, null);
        return data;
    }
}
