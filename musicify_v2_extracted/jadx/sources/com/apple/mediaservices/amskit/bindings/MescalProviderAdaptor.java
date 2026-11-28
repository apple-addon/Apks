package com.apple.mediaservices.amskit.bindings;

import Nj.G;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.fairplay.PrimeReason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.annotation.SharedPtr;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "provider", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;)V", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "data", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "bag", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "bundleInfoWrapper", "Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "sign", "(Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "", "reason", "(ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "getProvider", "()Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MescalProviderAdaptor extends MescalProviderImpl {
    private final com.apple.mediaservices.amskit.fairplay.IMescalProvider provider;
    private final G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$1", f = "MescalProviderImpl.kt", l = {84}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ IBag $bag;
        final /* synthetic */ BundleInfoWrapper $bundleInfoWrapper;
        final /* synthetic */ DataBufferView $data;
        final /* synthetic */ DataBufferTask.Completable $task;
        int label;
        final /* synthetic */ MescalProviderAdaptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BundleInfoWrapper bundleInfoWrapper, MescalProviderAdaptor mescalProviderAdaptor, DataBufferView dataBufferView, IBag iBag, DataBufferTask.Completable completable, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$bundleInfoWrapper = bundleInfoWrapper;
            this.this$0 = mescalProviderAdaptor;
            this.$data = dataBufferView;
            this.$bag = iBag;
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$bundleInfoWrapper, this.this$0, this.$data, this.$bag, this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                AndroidBundleInfo androidBundleInfo = this.$bundleInfoWrapper.toAndroidBundleInfo();
                com.apple.mediaservices.amskit.fairplay.IMescalProvider provider = this.this$0.getProvider();
                byte[] data = this.$data.getData();
                BagImpl bagImpl = new BagImpl(this.$bag);
                this.label = 1;
                obj = provider.sign(data, bagImpl, androidBundleInfo, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            this.$task.complete(new ExpectedDataBuffer(new DataBuffer((byte[]) obj)));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$2", f = "MescalProviderImpl.kt", l = {103}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ IBag $bag;
        final /* synthetic */ BundleInfoWrapper $bundleInfoWrapper;
        final /* synthetic */ int $reason;
        final /* synthetic */ DataBufferTask.Completable $task;
        int label;
        final /* synthetic */ MescalProviderAdaptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BundleInfoWrapper bundleInfoWrapper, MescalProviderAdaptor mescalProviderAdaptor, int i10, IBag iBag, DataBufferTask.Completable completable, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$bundleInfoWrapper = bundleInfoWrapper;
            this.this$0 = mescalProviderAdaptor;
            this.$reason = i10;
            this.$bag = iBag;
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$bundleInfoWrapper, this.this$0, this.$reason, this.$bag, this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                AndroidBundleInfo androidBundleInfo = this.$bundleInfoWrapper.toAndroidBundleInfo();
                com.apple.mediaservices.amskit.fairplay.IMescalProvider provider = this.this$0.getProvider();
                PrimeReason primeReasonFromByte = PrimeReason.INSTANCE.fromByte((byte) this.$reason);
                if (primeReasonFromByte == null) {
                    throw new IllegalArgumentException("Unknown PrimeReason value: " + this.$reason);
                }
                BagImpl bagImpl = new BagImpl(this.$bag);
                this.label = 1;
                obj = provider.sign(primeReasonFromByte, bagImpl, androidBundleInfo, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            this.$task.complete(new ExpectedDataBuffer(new DataBuffer((byte[]) obj)));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    public MescalProviderAdaptor(G scope, com.apple.mediaservices.amskit.fairplay.IMescalProvider provider) {
        l.g(scope, "scope");
        l.g(provider, "provider");
        this.scope = scope;
        this.provider = provider;
    }

    public final com.apple.mediaservices.amskit.fairplay.IMescalProvider getProvider() {
        return this.provider;
    }

    public final G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amskit.bindings.MescalProviderImpl
    public DataBufferTask sign(DataBufferView data, @SharedPtr IBag bag, @SharedPtr BundleInfoWrapper bundleInfoWrapper) {
        l.g(data, "data");
        l.g(bag, "bag");
        l.g(bundleInfoWrapper, "bundleInfoWrapper");
        DataBufferTask.Completable completableMake = DataBufferTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new AnonymousClass1(bundleInfoWrapper, this, data, bag, completableMake, null));
        DataBufferTask dataBufferTaskTakeTask = completableMake.takeTask();
        l.f(dataBufferTaskTakeTask, "takeTask(...)");
        return dataBufferTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.MescalProviderImpl
    public DataBufferTask sign(int reason, IBag bag, BundleInfoWrapper bundleInfoWrapper) {
        l.g(bag, "bag");
        l.g(bundleInfoWrapper, "bundleInfoWrapper");
        DataBufferTask.Completable completableMake = DataBufferTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new AnonymousClass2(bundleInfoWrapper, this, reason, bag, completableMake, null));
        DataBufferTask dataBufferTaskTakeTask = completableMake.takeTask();
        l.f(dataBufferTaskTakeTask, "takeTask(...)");
        return dataBufferTaskTakeTask;
    }
}
