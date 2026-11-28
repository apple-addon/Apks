package com.apple.mediaservices.amskit.bag;

import ai.C8537n;
import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bindings.BagUtils;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.IBag;
import com.apple.mediaservices.amskit.bindings.IBagTask;
import com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1471t;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p279N5.C3874b0;
import p334Pj.C4692r;
import p334Pj.InterfaceC4694t;
import p355Qj.InterfaceC4864g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\rJ.\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0097@¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;", "Lcom/apple/mediaservices/amskit/bag/BagService;", "Lcom/apple/mediaservices/amskit/bindings/BagService;", "bag", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/BagService;)V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "", "profile", "profileVersion", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;", "expiredDataUsage", "Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;", "autoUpdatePolicy", "", "permitPersistedData", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bag/Bag;", "createBag", "(Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limitedToKeys", "LQj/g;", "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;", "addChangeObserver", "(Ljava/util/Set;)LQj/g;", "", "addInvalidatedObserver", "()LQj/g;", "Lcom/apple/mediaservices/amskit/bindings/BagService;", "getBag", "()Lcom/apple/mediaservices/amskit/bindings/BagService;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BagServiceImpl implements BagService {
    private final com.apple.mediaservices.amskit.bindings.BagService bag;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BagService.AutoUpdatePolicy.values().length];
            try {
                iArr[BagService.AutoUpdatePolicy.Never.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BagService.AutoUpdatePolicy.Opportunistically.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LPj/t;", "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;", "", "<anonymous>", "(LPj/t;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1", m24904f = "BagServiceImpl.kt", m24905l = {121}, m24906m = "invokeSuspend")
    public static final class C157701 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super BagService.BagChange>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Set<String> $limitedToKeys;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BagServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C157701(Set<String> set, BagServiceImpl bagServiceImpl, Continuation<? super C157701> continuation) {
            super(2, continuation);
            this.$limitedToKeys = set;
            this.this$0 = bagServiceImpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$4(BagUtils.ChangeObserverToken changeObserverToken, BagServiceImpl$addChangeObserver$1$callback$1 bagServiceImpl$addChangeObserver$1$callback$1) {
            changeObserverToken.reset();
            changeObserverToken.close();
            bagServiceImpl$addChangeObserver$1$callback$1.close();
            return Unit.f64582a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C157701 c157701 = new C157701(this.$limitedToKeys, this.this$0, continuation);
            c157701.L$0 = obj;
            return c157701;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1$callback$1, com.apple.mediaservices.amskit.bindings.BagUtils$Callback] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            final BagUtils.ChangeObserverToken changeObserverTokenObserveChanged;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                final InterfaceC4694t interfaceC4694t = (InterfaceC4694t) this.L$0;
                final BagServiceImpl bagServiceImpl = this.this$0;
                final ?? r10 = new BagUtils.Callback() { // from class: com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1$callback$1
                    @Override // com.apple.mediaservices.amskit.bindings.BagUtils.Callback
                    public void call(BagUtils.Changes changes) throws Exception {
                        C19981l.m26525g(changes, "changes");
                        try {
                            Set setM14435S0 = C10083v.m14435S0(C10083v.m14435S0(C1471t.m2522N(changes.changedKeys().asSequence()), C1471t.m2522N(changes.addedKeys().asSequence())), C1471t.m2522N(changes.removedKeys().asSequence()));
                            changes.close();
                            interfaceC4694t.mo6984j().mo6950e(new BagService.BagChange(setM14435S0, bagServiceImpl));
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                C3874b0.m5957b(changes, th2);
                                throw th3;
                            }
                        }
                    }
                };
                if (this.$limitedToKeys == null) {
                    BagUtils.ChangeObserver changeObserverCreateChangeObserver = BagUtils.createChangeObserver(r10);
                    try {
                        changeObserverTokenObserveChanged = this.this$0.getBag().observeChanged(changeObserverCreateChangeObserver);
                        C3874b0.m5957b(changeObserverCreateChangeObserver, null);
                        C19981l.m26522d(changeObserverTokenObserveChanged);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C3874b0.m5957b(changeObserverCreateChangeObserver, th2);
                            throw th3;
                        }
                    }
                } else {
                    BagUtils.StringSet stringSet = new BagUtils.StringSet();
                    Iterator<T> it = this.$limitedToKeys.iterator();
                    while (it.hasNext()) {
                        stringSet.insert((String) it.next());
                    }
                    BagUtils.ChangeObserver changeObserverCreateChangeObserver2 = BagUtils.createChangeObserver(r10);
                    try {
                        try {
                            BagUtils.ChangeObserverToken changeObserverTokenObserveChanged2 = this.this$0.getBag().observeChanged(stringSet, changeObserverCreateChangeObserver2);
                            stringSet.close();
                            C3874b0.m5957b(changeObserverCreateChangeObserver2, null);
                            C19981l.m26522d(changeObserverTokenObserveChanged2);
                            changeObserverTokenObserveChanged = changeObserverTokenObserveChanged2;
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                C3874b0.m5957b(changeObserverCreateChangeObserver2, th4);
                                throw th5;
                            }
                        }
                    } catch (Throwable th6) {
                        try {
                            throw th6;
                        } catch (Throwable th7) {
                            C3874b0.m5957b(stringSet, th6);
                            throw th7;
                        }
                    }
                }
                InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: com.apple.mediaservices.amskit.bag.a
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return BagServiceImpl.C157701.invokeSuspend$lambda$4(changeObserverTokenObserveChanged, r10);
                    }
                };
                this.label = 1;
                if (C4692r.m6982a(interfaceC4694t, interfaceC21222a, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4694t<? super BagService.BagChange> interfaceC4694t, Continuation<? super Unit> continuation) {
            return ((C157701) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LPj/t;", "", "<anonymous>", "(LPj/t;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1", m24904f = "BagServiceImpl.kt", m24905l = {C13449BR.extendGradientColor}, m24906m = "invokeSuspend")
    public static final class C157711 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super Unit>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C157711(Continuation<? super C157711> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(BagUtils.InvalidatedObserverToken invalidatedObserverToken, BagServiceImpl$addInvalidatedObserver$1$callback$1 bagServiceImpl$addInvalidatedObserver$1$callback$1) {
            invalidatedObserverToken.reset();
            invalidatedObserverToken.close();
            bagServiceImpl$addInvalidatedObserver$1$callback$1.close();
            return Unit.f64582a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C157711 c157711 = BagServiceImpl.this.new C157711(continuation);
            c157711.L$0 = obj;
            return c157711;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1$callback$1, com.apple.mediaservices.amskit.bindings.BagUtils$InvalidateCallback] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                final InterfaceC4694t interfaceC4694t = (InterfaceC4694t) this.L$0;
                final ?? r10 = new BagUtils.InvalidateCallback() { // from class: com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1$callback$1
                    @Override // com.apple.mediaservices.amskit.bindings.BagUtils.InvalidateCallback
                    public void call() {
                        interfaceC4694t.mo6984j().mo6950e(Unit.f64582a);
                    }
                };
                BagUtils.InvalidatedObserver invalidatedObserverCreateInvalidateObserver = BagUtils.createInvalidateObserver(r10);
                try {
                    final BagUtils.InvalidatedObserverToken invalidatedObserverTokenObserveInvalidated = BagServiceImpl.this.getBag().observeInvalidated(invalidatedObserverCreateInvalidateObserver);
                    C3874b0.m5957b(invalidatedObserverCreateInvalidateObserver, null);
                    InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: com.apple.mediaservices.amskit.bag.b
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            return BagServiceImpl.C157711.invokeSuspend$lambda$1(invalidatedObserverTokenObserveInvalidated, r10);
                        }
                    };
                    this.label = 1;
                    if (C4692r.m6982a(interfaceC4694t, interfaceC21222a, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C3874b0.m5957b(invalidatedObserverCreateInvalidateObserver, th2);
                        throw th3;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4694t<? super Unit> interfaceC4694t, Continuation<? super Unit> continuation) {
            return ((C157711) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bag.BagServiceImpl$createBag$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bag.BagServiceImpl", m24904f = "BagServiceImpl.kt", m24905l = {75}, m24906m = "createBag")
    public static final class C157721 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C157721(Continuation<? super C157721> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BagServiceImpl.this.createBag(null, null, false, this);
        }
    }

    public BagServiceImpl(com.apple.mediaservices.amskit.bindings.BagService bag) {
        C19981l.m26525g(bag, "bag");
        this.bag = bag;
    }

    @Override // com.apple.mediaservices.amskit.bag.BagService
    public InterfaceC4864g<BagService.BagChange> addChangeObserver(Set<String> limitedToKeys) {
        return C12947Q0.m16678h(new C157701(limitedToKeys, this, null));
    }

    @Override // com.apple.mediaservices.amskit.bag.BagService
    public InterfaceC4864g<Unit> addInvalidatedObserver() {
        return C12947Q0.m16678h(new C157711(null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.bag.BagService
    public Object createBag(BagService.ExpiredDataUsage expiredDataUsage, BagService.AutoUpdatePolicy autoUpdatePolicy, boolean z10, Continuation<? super Expected<Bag>> continuation) {
        C157721 c157721;
        SynchronousBagPolicy.ExpiredDataPermission expiredDataPermissionPermittedWithMaxExpirationDuration;
        if (continuation instanceof C157721) {
            c157721 = (C157721) continuation;
            int i10 = c157721.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157721.label = i10 - Integer.MIN_VALUE;
            } else {
                c157721 = new C157721(continuation);
            }
        } else {
            c157721 = new C157721(continuation);
        }
        Object objAwait = c157721.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157721.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            SynchronousBagPolicy synchronousBagPolicy = new SynchronousBagPolicy();
            if (C19981l.m26521c(expiredDataUsage, BagService.ExpiredDataUsage.NotPermitted.INSTANCE)) {
                expiredDataPermissionPermittedWithMaxExpirationDuration = SynchronousBagPolicy.ExpiredDataPermission.notPermitted();
            } else if (C19981l.m26521c(expiredDataUsage, BagService.ExpiredDataUsage.Permitted.INSTANCE)) {
                expiredDataPermissionPermittedWithMaxExpirationDuration = SynchronousBagPolicy.ExpiredDataPermission.permitted();
            } else {
                if (!(expiredDataUsage instanceof BagService.ExpiredDataUsage.permittedWithMaxExpirationDuration)) {
                    throw new C8537n();
                }
                long jM32511getMaxExpirationDurationUwyO8pc = ((BagService.ExpiredDataUsage.permittedWithMaxExpirationDuration) expiredDataUsage).m32511getMaxExpirationDurationUwyO8pc();
                int i12 = C2035a.f6615d;
                expiredDataPermissionPermittedWithMaxExpirationDuration = SynchronousBagPolicy.ExpiredDataPermission.permittedWithMaxExpirationDuration(new Chrono.Seconds(C2035a.m3379t(jM32511getMaxExpirationDurationUwyO8pc, EnumC2037c.SECONDS)));
            }
            synchronousBagPolicy.expiredDataPermission(expiredDataPermissionPermittedWithMaxExpirationDuration);
            int i13 = WhenMappings.$EnumSwitchMapping$0[autoUpdatePolicy.ordinal()];
            if (i13 == 1) {
                synchronousBagPolicy.mutability(0);
            } else {
                if (i13 != 2) {
                    throw new C8537n();
                }
                synchronousBagPolicy.mutability(1);
            }
            synchronousBagPolicy.permittedDataOrigin(z10 ? 3 : 2);
            IBagTask synchronousBag = this.bag.getSynchronousBag(synchronousBagPolicy);
            com.apple.mediaservices.amskit.bindings.BagService bagService = this.bag;
            c157721.label = 1;
            objAwait = synchronousBag.await(bagService, c157721);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        Expected expected = (Expected) objAwait;
        if (!(expected instanceof Expected.Success)) {
            if (expected instanceof Expected.Failure) {
                return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
            }
            throw new C8537n();
        }
        IBag iBag = (IBag) ((Expected.Success) expected).getValue();
        Expected.Companion companion = Expected.INSTANCE;
        C19981l.m26522d(iBag);
        return companion.success(new BagImpl(iBag));
    }

    public final com.apple.mediaservices.amskit.bindings.BagService getBag() {
        return this.bag;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BagServiceImpl(AMSKit amsKit, String profile, String profileVersion, AndroidBundleInfo bundleInfo) {
        this(new com.apple.mediaservices.amskit.bindings.BagService(amsKit.getSessionOrThrow(), profile, profileVersion, BundleInfoWrapper.INSTANCE.invoke(bundleInfo)));
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(profile, "profile");
        C19981l.m26525g(profileVersion, "profileVersion");
        C19981l.m26525g(bundleInfo, "bundleInfo");
    }
}
