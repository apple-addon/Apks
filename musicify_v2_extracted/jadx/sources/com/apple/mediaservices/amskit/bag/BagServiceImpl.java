package com.apple.mediaservices.amskit.bag;

import N5.b0;
import Pj.t;
import Qj.InterfaceC1832g;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bindings.BagUtils;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.IBag;
import com.apple.mediaservices.amskit.bindings.IBagTask;
import com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p042bi.v;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\rJ.\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0097@¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;", "Lcom/apple/mediaservices/amskit/bag/BagService;", "Lcom/apple/mediaservices/amskit/bindings/BagService;", "bag", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/BagService;)V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "", "profile", "profileVersion", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;", "expiredDataUsage", "Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;", "autoUpdatePolicy", "", "permitPersistedData", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bag/Bag;", "createBag", "(Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limitedToKeys", "LQj/g;", "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;", "addChangeObserver", "(Ljava/util/Set;)LQj/g;", "", "addInvalidatedObserver", "()LQj/g;", "Lcom/apple/mediaservices/amskit/bindings/BagService;", "getBag", "()Lcom/apple/mediaservices/amskit/bindings/BagService;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BagServiceImpl implements BagService {
    private final com.apple.mediaservices.amskit.bindings.BagService bag;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LPj/t;", "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;", "", "<anonymous>", "(LPj/t;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1", f = "BagServiceImpl.kt", l = {121}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<t<? super BagService.BagChange>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Set<String> $limitedToKeys;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BagServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Set<String> set, BagServiceImpl bagServiceImpl, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$limitedToKeys = set;
            this.this$0 = bagServiceImpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$4(BagUtils.ChangeObserverToken changeObserverToken, BagServiceImpl$addChangeObserver$1$callback$1 bagServiceImpl$addChangeObserver$1$callback$1) {
            changeObserverToken.reset();
            changeObserverToken.close();
            bagServiceImpl$addChangeObserver$1$callback$1.close();
            return Unit.f62964a;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$limitedToKeys, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1$callback$1, com.apple.mediaservices.amskit.bindings.BagUtils$Callback] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            final BagUtils.ChangeObserverToken changeObserverTokenObserveChanged;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                final t tVar = (t) this.L$0;
                final BagServiceImpl bagServiceImpl = this.this$0;
                final ?? r10 = new BagUtils.Callback() { // from class: com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1$callback$1
                    @Override // com.apple.mediaservices.amskit.bindings.BagUtils.Callback
                    public void call(BagUtils.Changes changes) throws Exception {
                        l.g(changes, "changes");
                        try {
                            Set setS0 = v.S0(v.S0(Fj.t.N(changes.changedKeys().asSequence()), Fj.t.N(changes.addedKeys().asSequence())), Fj.t.N(changes.removedKeys().asSequence()));
                            changes.close();
                            tVar.j().e(new BagService.BagChange(setS0, bagServiceImpl));
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                b0.b(changes, th2);
                                throw th3;
                            }
                        }
                    }
                };
                if (this.$limitedToKeys == null) {
                    BagUtils.ChangeObserver changeObserverCreateChangeObserver = BagUtils.createChangeObserver(r10);
                    try {
                        changeObserverTokenObserveChanged = this.this$0.getBag().observeChanged(changeObserverCreateChangeObserver);
                        b0.b(changeObserverCreateChangeObserver, null);
                        l.d(changeObserverTokenObserveChanged);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            b0.b(changeObserverCreateChangeObserver, th2);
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
                            b0.b(changeObserverCreateChangeObserver2, null);
                            l.d(changeObserverTokenObserveChanged2);
                            changeObserverTokenObserveChanged = changeObserverTokenObserveChanged2;
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                b0.b(changeObserverCreateChangeObserver2, th4);
                                throw th5;
                            }
                        }
                    } catch (Throwable th6) {
                        try {
                            throw th6;
                        } catch (Throwable th7) {
                            b0.b(stringSet, th6);
                            throw th7;
                        }
                    }
                }
                p308oi.a aVar2 = new p308oi.a() { // from class: com.apple.mediaservices.amskit.bag.a
                    @Override // p308oi.a
                    public final Object invoke() {
                        return BagServiceImpl.AnonymousClass1.invokeSuspend$lambda$4(changeObserverTokenObserveChanged, r10);
                    }
                };
                this.label = 1;
                if (Pj.r.a(tVar, aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(t<? super BagService.BagChange> tVar, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LPj/t;", "", "<anonymous>", "(LPj/t;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1", f = "BagServiceImpl.kt", l = {BR.extendGradientColor}, m = "invokeSuspend")
    public static final class C42241 extends i implements p<t<? super Unit>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C42241(Continuation<? super C42241> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(BagUtils.InvalidatedObserverToken invalidatedObserverToken, BagServiceImpl$addInvalidatedObserver$1$callback$1 bagServiceImpl$addInvalidatedObserver$1$callback$1) {
            invalidatedObserverToken.reset();
            invalidatedObserverToken.close();
            bagServiceImpl$addInvalidatedObserver$1$callback$1.close();
            return Unit.f62964a;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C42241 c42241 = BagServiceImpl.this.new C42241(continuation);
            c42241.L$0 = obj;
            return c42241;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1$callback$1, com.apple.mediaservices.amskit.bindings.BagUtils$InvalidateCallback] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                final t tVar = (t) this.L$0;
                final ?? r10 = new BagUtils.InvalidateCallback() { // from class: com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1$callback$1
                    @Override // com.apple.mediaservices.amskit.bindings.BagUtils.InvalidateCallback
                    public void call() {
                        tVar.j().e(Unit.f62964a);
                    }
                };
                BagUtils.InvalidatedObserver invalidatedObserverCreateInvalidateObserver = BagUtils.createInvalidateObserver(r10);
                try {
                    final BagUtils.InvalidatedObserverToken invalidatedObserverTokenObserveInvalidated = BagServiceImpl.this.getBag().observeInvalidated(invalidatedObserverCreateInvalidateObserver);
                    b0.b(invalidatedObserverCreateInvalidateObserver, null);
                    p308oi.a aVar2 = new p308oi.a() { // from class: com.apple.mediaservices.amskit.bag.b
                        @Override // p308oi.a
                        public final Object invoke() {
                            return BagServiceImpl.C42241.invokeSuspend$lambda$1(invalidatedObserverTokenObserveInvalidated, r10);
                        }
                    };
                    this.label = 1;
                    if (Pj.r.a(tVar, aVar2, this) == aVar) {
                        return aVar;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        b0.b(invalidatedObserverCreateInvalidateObserver, th2);
                        throw th3;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(t<? super Unit> tVar, Continuation<? super Unit> continuation) {
            return ((C42241) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bag.BagServiceImpl$createBag$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.bag.BagServiceImpl", f = "BagServiceImpl.kt", l = {75}, m = "createBag")
    public static final class C42251 extends c {
        int label;
        /* synthetic */ Object result;

        public C42251(Continuation<? super C42251> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BagServiceImpl.this.createBag(null, null, false, this);
        }
    }

    public BagServiceImpl(com.apple.mediaservices.amskit.bindings.BagService bag) {
        l.g(bag, "bag");
        this.bag = bag;
    }

    @Override // com.apple.mediaservices.amskit.bag.BagService
    public InterfaceC1832g<BagService.BagChange> addChangeObserver(Set<String> limitedToKeys) {
        return Q0.h(new AnonymousClass1(limitedToKeys, this, null));
    }

    @Override // com.apple.mediaservices.amskit.bag.BagService
    public InterfaceC1832g<Unit> addInvalidatedObserver() {
        return Q0.h(new C42241(null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.bag.BagService
    public Object createBag(BagService.ExpiredDataUsage expiredDataUsage, BagService.AutoUpdatePolicy autoUpdatePolicy, boolean z10, Continuation<? super Expected<Bag>> continuation) {
        C42251 c42251;
        SynchronousBagPolicy.ExpiredDataPermission expiredDataPermissionPermittedWithMaxExpirationDuration;
        if (continuation instanceof C42251) {
            c42251 = (C42251) continuation;
            int i10 = c42251.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42251.label = i10 - Integer.MIN_VALUE;
            } else {
                c42251 = new C42251(continuation);
            }
        } else {
            c42251 = new C42251(continuation);
        }
        Object objAwait = c42251.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42251.label;
        if (i11 == 0) {
            r.b(objAwait);
            SynchronousBagPolicy synchronousBagPolicy = new SynchronousBagPolicy();
            if (l.c(expiredDataUsage, BagService.ExpiredDataUsage.NotPermitted.INSTANCE)) {
                expiredDataPermissionPermittedWithMaxExpirationDuration = SynchronousBagPolicy.ExpiredDataPermission.notPermitted();
            } else if (l.c(expiredDataUsage, BagService.ExpiredDataUsage.Permitted.INSTANCE)) {
                expiredDataPermissionPermittedWithMaxExpirationDuration = SynchronousBagPolicy.ExpiredDataPermission.permitted();
            } else {
                if (!(expiredDataUsage instanceof BagService.ExpiredDataUsage.permittedWithMaxExpirationDuration)) {
                    throw new n();
                }
                long jM206getMaxExpirationDurationUwyO8pc = ((BagService.ExpiredDataUsage.permittedWithMaxExpirationDuration) expiredDataUsage).m206getMaxExpirationDurationUwyO8pc();
                int i12 = Hj.a.f6551d;
                expiredDataPermissionPermittedWithMaxExpirationDuration = SynchronousBagPolicy.ExpiredDataPermission.permittedWithMaxExpirationDuration(new Chrono.Seconds(Hj.a.t(jM206getMaxExpirationDurationUwyO8pc, Hj.c.SECONDS)));
            }
            synchronousBagPolicy.expiredDataPermission(expiredDataPermissionPermittedWithMaxExpirationDuration);
            int i13 = WhenMappings.$EnumSwitchMapping$0[autoUpdatePolicy.ordinal()];
            if (i13 == 1) {
                synchronousBagPolicy.mutability(0);
            } else {
                if (i13 != 2) {
                    throw new n();
                }
                synchronousBagPolicy.mutability(1);
            }
            synchronousBagPolicy.permittedDataOrigin(z10 ? 3 : 2);
            IBagTask synchronousBag = this.bag.getSynchronousBag(synchronousBagPolicy);
            com.apple.mediaservices.amskit.bindings.BagService bagService = this.bag;
            c42251.label = 1;
            objAwait = synchronousBag.await(bagService, c42251);
            if (objAwait == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwait);
        }
        Expected expected = (Expected) objAwait;
        if (!(expected instanceof Expected.Success)) {
            if (expected instanceof Expected.Failure) {
                return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
            }
            throw new n();
        }
        IBag iBag = (IBag) ((Expected.Success) expected).getValue();
        Expected.Companion companion = Expected.INSTANCE;
        l.d(iBag);
        return companion.success(new BagImpl(iBag));
    }

    public final com.apple.mediaservices.amskit.bindings.BagService getBag() {
        return this.bag;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BagServiceImpl(AMSKit amsKit, String profile, String profileVersion, AndroidBundleInfo bundleInfo) {
        this(new com.apple.mediaservices.amskit.bindings.BagService(amsKit.getSessionOrThrow(), profile, profileVersion, BundleInfoWrapper.INSTANCE.invoke(bundleInfo)));
        l.g(amsKit, "amsKit");
        l.g(profile, "profile");
        l.g(profileVersion, "profileVersion");
        l.g(bundleInfo, "bundleInfo");
    }
}
