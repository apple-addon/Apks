package com.apple.mediaservices.amskit.idms;

import F9.c;
import I.W0;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.IdMSStaticBagTask;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p150gi.e;
import p169hi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\nJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0086@¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;)V", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "environment", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;", "getStaticBag", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEnvironment", "Environment", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IdMSBagService {
    private final com.apple.mediaservices.amskit.bindings.IdMSBagService internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue", "()B", "Production", "QA1", "QA2", "toNative", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Environment;", "toNative$AMSKit_fullRelease", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Environment {
        Production((byte) 0),
        QA1((byte) 1),
        QA2((byte) 2);

        private final byte value;
        private static final /* synthetic */ a $ENTRIES = C4609h0.e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment$Companion;", "", "<init>", "()V", "fromValue", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "value", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public final Environment fromValue(byte value) {
                if (value == 0) {
                    return Environment.Production;
                }
                if (value == 1) {
                    return Environment.QA1;
                }
                if (value == 2) {
                    return Environment.QA2;
                }
                throw new IllegalArgumentException(c.a(value, "Unknown environment value: "));
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Environment.values().length];
                try {
                    iArr[Environment.Production.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Environment.QA1.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Environment.QA2.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        Environment(byte b10) {
            this.value = b10;
        }

        public static a<Environment> getEntries() {
            return $ENTRIES;
        }

        public final byte getValue() {
            return this.value;
        }

        public final AppleMediaServicesCore.Environment toNative$AMSKit_fullRelease() {
            int i10 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i10 == 1) {
                return AppleMediaServicesCore.Environment.Production;
            }
            if (i10 == 2) {
                return AppleMediaServicesCore.Environment.QA1;
            }
            if (i10 == 3) {
                return AppleMediaServicesCore.Environment.QA2;
            }
            throw new n();
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.idms.IdMSBagService$getStaticBag$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.idms.IdMSBagService", f = "IdMSBagService.kt", l = {22}, m = "getStaticBag")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdMSBagService.this.getStaticBag(this);
        }
    }

    public IdMSBagService(com.apple.mediaservices.amskit.bindings.IdMSBagService internal) {
        l.g(internal, "internal");
        this.internal = internal;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IdMSStaticBag getStaticBag$lambda$0(com.apple.mediaservices.amskit.bindings.IdMSStaticBag idMSStaticBag) {
        l.d(idMSStaticBag);
        return new IdMSStaticBag(idMSStaticBag);
    }

    public final Environment getEnvironment() {
        return Environment.INSTANCE.fromValue(this.internal.getEnvironment());
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.IdMSBagService getInternal() {
        return this.internal;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getStaticBag(Continuation<? super Expected<IdMSStaticBag>> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objAwait = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(objAwait);
            IdMSStaticBagTask configuration = this.internal.getConfiguration();
            com.apple.mediaservices.amskit.bindings.IdMSBagService idMSBagService = this.internal;
            anonymousClass1.label = 1;
            objAwait = configuration.await(idMSBagService, anonymousClass1);
            if (objAwait == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new W0(5));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IdMSBagService(AMSKit amsKit, Environment environment) {
        l.g(amsKit, "amsKit");
        l.g(environment, "environment");
        com.apple.mediaservices.amskit.bindings.IdMSBagService idMSBagServiceCreateIdMSBagService = AppleMediaServicesCore.createIdMSBagService(amsKit.getSessionOrThrow(), environment.getValue());
        l.f(idMSBagServiceCreateIdMSBagService, "createIdMSBagService(...)");
        this(idMSBagServiceCreateIdMSBagService);
    }
}
