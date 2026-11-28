package com.apple.mediaservices.amskit.bindings;

import ai.C8541r;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.fairplay.PrimeReason;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.annotation.SharedPtr;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "provider", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;)V", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "data", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "bag", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "bundleInfoWrapper", "Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "sign", "(Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "", "reason", "(ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "getProvider", "()Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MescalProviderAdaptor extends MescalProviderImpl {
    private final com.apple.mediaservices.amskit.fairplay.IMescalProvider provider;
    private final InterfaceC4052G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$1", m24904f = "MescalProviderImpl.kt", m24905l = {84}, m24906m = "invokeSuspend")
    public static final class C158241 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ IBag $bag;
        final /* synthetic */ BundleInfoWrapper $bundleInfoWrapper;
        final /* synthetic */ DataBufferView $data;
        final /* synthetic */ DataBufferTask.Completable $task;
        int label;
        final /* synthetic */ MescalProviderAdaptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158241(BundleInfoWrapper bundleInfoWrapper, MescalProviderAdaptor mescalProviderAdaptor, DataBufferView dataBufferView, IBag iBag, DataBufferTask.Completable completable, Continuation<? super C158241> continuation) {
            super(2, continuation);
            this.$bundleInfoWrapper = bundleInfoWrapper;
            this.this$0 = mescalProviderAdaptor;
            this.$data = dataBufferView;
            this.$bag = iBag;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C158241(this.$bundleInfoWrapper, this.this$0, this.$data, this.$bag, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AndroidBundleInfo androidBundleInfo = this.$bundleInfoWrapper.toAndroidBundleInfo();
                com.apple.mediaservices.amskit.fairplay.IMescalProvider provider = this.this$0.getProvider();
                byte[] data = this.$data.getData();
                BagImpl bagImpl = new BagImpl(this.$bag);
                this.label = 1;
                obj = provider.sign(data, bagImpl, androidBundleInfo, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            this.$task.complete(new ExpectedDataBuffer(new DataBuffer((byte[]) obj)));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158241) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$2", m24904f = "MescalProviderImpl.kt", m24905l = {103}, m24906m = "invokeSuspend")
    public static final class C158252 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ IBag $bag;
        final /* synthetic */ BundleInfoWrapper $bundleInfoWrapper;
        final /* synthetic */ int $reason;
        final /* synthetic */ DataBufferTask.Completable $task;
        int label;
        final /* synthetic */ MescalProviderAdaptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158252(BundleInfoWrapper bundleInfoWrapper, MescalProviderAdaptor mescalProviderAdaptor, int i10, IBag iBag, DataBufferTask.Completable completable, Continuation<? super C158252> continuation) {
            super(2, continuation);
            this.$bundleInfoWrapper = bundleInfoWrapper;
            this.this$0 = mescalProviderAdaptor;
            this.$reason = i10;
            this.$bag = iBag;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C158252(this.$bundleInfoWrapper, this.this$0, this.$reason, this.$bag, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AndroidBundleInfo androidBundleInfo = this.$bundleInfoWrapper.toAndroidBundleInfo();
                com.apple.mediaservices.amskit.fairplay.IMescalProvider provider = this.this$0.getProvider();
                PrimeReason primeReasonFromByte = PrimeReason.INSTANCE.fromByte((byte) this.$reason);
                if (primeReasonFromByte == null) {
                    throw new IllegalArgumentException("Unknown PrimeReason value: " + this.$reason);
                }
                BagImpl bagImpl = new BagImpl(this.$bag);
                this.label = 1;
                obj = provider.sign(primeReasonFromByte, bagImpl, androidBundleInfo, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            this.$task.complete(new ExpectedDataBuffer(new DataBuffer((byte[]) obj)));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158252) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    public MescalProviderAdaptor(InterfaceC4052G scope, com.apple.mediaservices.amskit.fairplay.IMescalProvider provider) {
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(provider, "provider");
        this.scope = scope;
        this.provider = provider;
    }

    public final com.apple.mediaservices.amskit.fairplay.IMescalProvider getProvider() {
        return this.provider;
    }

    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amskit.bindings.MescalProviderImpl
    public DataBufferTask sign(DataBufferView data, @SharedPtr IBag bag, @SharedPtr BundleInfoWrapper bundleInfoWrapper) {
        C19981l.m26525g(data, "data");
        C19981l.m26525g(bag, "bag");
        C19981l.m26525g(bundleInfoWrapper, "bundleInfoWrapper");
        DataBufferTask.Completable completableMake = DataBufferTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158241(bundleInfoWrapper, this, data, bag, completableMake, null));
        DataBufferTask dataBufferTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(dataBufferTaskTakeTask, "takeTask(...)");
        return dataBufferTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.MescalProviderImpl
    public DataBufferTask sign(int reason, IBag bag, BundleInfoWrapper bundleInfoWrapper) {
        C19981l.m26525g(bag, "bag");
        C19981l.m26525g(bundleInfoWrapper, "bundleInfoWrapper");
        DataBufferTask.Completable completableMake = DataBufferTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158252(bundleInfoWrapper, this, reason, bag, completableMake, null));
        DataBufferTask dataBufferTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(dataBufferTaskTakeTask, "takeTask(...)");
        return dataBufferTaskTakeTask;
    }
}
