package com.apple.mediaservices.amskit.bindings;

import ai.C8541r;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bag.BagImpl;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "provider", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;)V", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "data", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "bag", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "bundleInfoWrapper", "", "type", "Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "sign", "(Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;B)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "getProvider", "()Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FairPlayDeviceIdentityProviderAdaptor extends FairPlayDeviceIdentityProviderImpl {
    private final com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider provider;
    private final InterfaceC4052G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor$sign$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor$sign$1", m24904f = "FairPlayDeviceIdentityProviderImpl.kt", m24905l = {88}, m24906m = "invokeSuspend")
    public static final class C158031 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ IBag $bag;
        final /* synthetic */ BundleInfoWrapper $bundleInfoWrapper;
        final /* synthetic */ DataBufferView $data;
        final /* synthetic */ DataBufferTask.Completable $task;
        final /* synthetic */ byte $type;
        int label;
        final /* synthetic */ FairPlayDeviceIdentityProviderAdaptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158031(byte b10, FairPlayDeviceIdentityProviderAdaptor fairPlayDeviceIdentityProviderAdaptor, DataBufferView dataBufferView, IBag iBag, BundleInfoWrapper bundleInfoWrapper, DataBufferTask.Completable completable, Continuation<? super C158031> continuation) {
            super(2, continuation);
            this.$type = b10;
            this.this$0 = fairPlayDeviceIdentityProviderAdaptor;
            this.$data = dataBufferView;
            this.$bag = iBag;
            this.$bundleInfoWrapper = bundleInfoWrapper;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C158031(this.$type, this.this$0, this.$data, this.$bag, this.$bundleInfoWrapper, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType next;
            C158031 c158031;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC18961a<com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType> entries = com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.getEntries();
                byte b10 = this.$type;
                Iterator<com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType> it = entries.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (next.getValue().value != b10);
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType fairPlayDeviceIdentityType = next;
                if (fairPlayDeviceIdentityType == null) {
                    throw new IllegalStateException(("Unknown enum type for FPDIType " + ((int) this.$type)).toString());
                }
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider provider = this.this$0.getProvider();
                byte[] data = this.$data.getData();
                BagImpl bagImpl = new BagImpl(this.$bag);
                AndroidBundleInfo androidBundleInfo = this.$bundleInfoWrapper.toAndroidBundleInfo();
                this.label = 1;
                c158031 = this;
                obj = provider.sign(data, bagImpl, androidBundleInfo, fairPlayDeviceIdentityType, c158031);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                c158031 = this;
            }
            c158031.$task.complete(new ExpectedDataBuffer(new DataBuffer((byte[]) obj)));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158031) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    public FairPlayDeviceIdentityProviderAdaptor(InterfaceC4052G scope, com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider provider) {
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(provider, "provider");
        this.scope = scope;
        this.provider = provider;
    }

    public final com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider getProvider() {
        return this.provider;
    }

    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl
    public DataBufferTask sign(DataBufferView data, IBag bag, BundleInfoWrapper bundleInfoWrapper, byte type) {
        C19981l.m26525g(data, "data");
        C19981l.m26525g(bag, "bag");
        C19981l.m26525g(bundleInfoWrapper, "bundleInfoWrapper");
        DataBufferTask.Completable completableMake = DataBufferTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158031(type, this, data, bag, bundleInfoWrapper, completableMake, null));
        DataBufferTask dataBufferTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(dataBufferTaskTakeTask, "takeTask(...)");
        return dataBufferTaskTakeTask;
    }
}
