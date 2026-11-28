package com.apple.mediaservices.amskit.bindings;

import Nj.G;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bag.BagImpl;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "provider", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;)V", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "data", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "bag", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "bundleInfoWrapper", "", "type", "Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "sign", "(Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;B)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "getProvider", "()Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FairPlayDeviceIdentityProviderAdaptor extends FairPlayDeviceIdentityProviderImpl {
    private final com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider provider;
    private final G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor$sign$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor$sign$1", f = "FairPlayDeviceIdentityProviderImpl.kt", l = {88}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ IBag $bag;
        final /* synthetic */ BundleInfoWrapper $bundleInfoWrapper;
        final /* synthetic */ DataBufferView $data;
        final /* synthetic */ DataBufferTask.Completable $task;
        final /* synthetic */ byte $type;
        int label;
        final /* synthetic */ FairPlayDeviceIdentityProviderAdaptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(byte b10, FairPlayDeviceIdentityProviderAdaptor fairPlayDeviceIdentityProviderAdaptor, DataBufferView dataBufferView, IBag iBag, BundleInfoWrapper bundleInfoWrapper, DataBufferTask.Completable completable, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$type = b10;
            this.this$0 = fairPlayDeviceIdentityProviderAdaptor;
            this.$data = dataBufferView;
            this.$bag = iBag;
            this.$bundleInfoWrapper = bundleInfoWrapper;
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$type, this.this$0, this.$data, this.$bag, this.$bundleInfoWrapper, this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType next;
            AnonymousClass1 anonymousClass1;
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                p169hi.a<com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType> entries = com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.getEntries();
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
                anonymousClass1 = this;
                obj = provider.sign(data, bagImpl, androidBundleInfo, fairPlayDeviceIdentityType, anonymousClass1);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                anonymousClass1 = this;
            }
            anonymousClass1.$task.complete(new ExpectedDataBuffer(new DataBuffer((byte[]) obj)));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    public FairPlayDeviceIdentityProviderAdaptor(G scope, com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider provider) {
        l.g(scope, "scope");
        l.g(provider, "provider");
        this.scope = scope;
        this.provider = provider;
    }

    public final com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider getProvider() {
        return this.provider;
    }

    public final G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl
    public DataBufferTask sign(DataBufferView data, IBag bag, BundleInfoWrapper bundleInfoWrapper, byte type) {
        l.g(data, "data");
        l.g(bag, "bag");
        l.g(bundleInfoWrapper, "bundleInfoWrapper");
        DataBufferTask.Completable completableMake = DataBufferTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new AnonymousClass1(type, this, data, bag, bundleInfoWrapper, completableMake, null));
        DataBufferTask dataBufferTaskTakeTask = completableMake.takeTask();
        l.f(dataBufferTaskTakeTask, "takeTask(...)");
        return dataBufferTaskTakeTask;
    }
}
