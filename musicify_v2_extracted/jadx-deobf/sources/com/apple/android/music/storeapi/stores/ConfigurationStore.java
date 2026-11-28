package com.apple.android.music.storeapi.stores;

import ai.C8541r;
import android.content.Context;
import android.util.Log;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.model.BagConfig;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import li.C20405d;
import p000A.C0002c;
import p035Bd.C0354c;
import p067D1.C0767v;
import p087E.C0911a;
import p292Nj.C4054H;
import p292Nj.C4060K;
import p292Nj.C4073Q0;
import p292Nj.C4076S0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p306Oc.C4446c;
import p334Pj.EnumC4675a;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4869i0;
import p355Qj.InterfaceC4879n0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p548a9.C8453j;
import p713jb.C19485j;
import p713jb.C19489n;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000bJ \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0087@¢\u0006\u0004\b\u0011\u0010\u0012JS\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u00152\u001c\b\u0002\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJK\u0010\u001c\u001a\u00020\u00062\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u00152\u001c\b\u0002\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001eJ+\u0010 \u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u0015H\u0007¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\"¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u0013H\u0007¢\u0006\u0004\b&\u0010'R\u001c\u0010)\u001a\n (*\u0004\u0018\u00010\"0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\t0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\t018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00064"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/ConfigurationStore;", "", "<init>", "()V", "Lcom/apple/android/music/storeapi/model/Bag;", "bag", "", "processNewBag", "(Lcom/apple/android/music/storeapi/model/Bag;)V", "Lcom/apple/android/music/storeapi/model/BagConfig;", "tryToLoadFromCache", "()Lcom/apple/android/music/storeapi/model/BagConfig;", "reset", "lastBagConfig", "", "readFromCacheIfEmpty", "LQj/g;", "bagConfigFlow", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/G;", "scope", "Lkotlin/Function1;", "onSuccess", "Lkotlin/Function2;", "", "onError", "", "timeout", "awaitBagConfigWithTimeout", "(LNj/G;Loi/l;Loi/p;J)V", "(Loi/l;Loi/p;J)V", "onNewBagConfig", "setBagConfigListener", "(LNj/G;Loi/l;)V", "", "storeFrontLanguageOrDefault", "()Ljava/lang/String;", "countryCodeOrDefault", "UNIT_TESTS_GET_SCOPE", "()LNj/G;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "DEFAULT_COUNTRY_CODE", "storeConfiguration", "Lcom/apple/android/music/storeapi/model/BagConfig;", "LQj/i0;", "_configFlow", "LQj/i0;", "LQj/n0;", "configFlow", "LQj/n0;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ConfigurationStore {
    private final InterfaceC4869i0<BagConfig> _configFlow;
    private final InterfaceC4879n0<BagConfig> configFlow;
    private BagConfig storeConfiguration;
    private final String TAG = "ConfigurationStore";
    private final String DEFAULT_COUNTRY_CODE = "us";

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2", m24904f = "ConfigurationStore.kt", m24905l = {C13449BR.hasCollab}, m24906m = "invokeSuspend")
    public static final class C153352 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC21233l<BagConfig, Unit> $onSuccess;
        final /* synthetic */ long $timeout;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ConfigurationStore this$0;

        /* JADX INFO: renamed from: com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
        @InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2$1", m24904f = "ConfigurationStore.kt", m24905l = {C13449BR.hasOwnerRequestedToFollow, C13449BR.hasOwnerRequestedToFollow}, m24906m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
            final /* synthetic */ InterfaceC21233l<BagConfig, Unit> $onSuccess;
            int label;
            final /* synthetic */ ConfigurationStore this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(ConfigurationStore configurationStore, InterfaceC21233l<? super BagConfig, Unit> interfaceC21233l, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = configurationStore;
                this.$onSuccess = interfaceC21233l;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$onSuccess, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
            
                if (r6 == r0) goto L15;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.label;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    ConfigurationStore configurationStore = this.this$0;
                    this.label = 1;
                    obj = ConfigurationStore.bagConfigFlow$default(configurationStore, false, this, 1, null);
                    if (obj != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                String unused = this.this$0.TAG;
                this.$onSuccess.invoke((BagConfig) obj);
                return Unit.f64582a;
                this.label = 2;
                obj = C12947Q0.m16692v((InterfaceC4864g) obj, this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C153352(long j10, ConfigurationStore configurationStore, InterfaceC21233l<? super BagConfig, Unit> interfaceC21233l, Continuation<? super C153352> continuation) {
            super(2, continuation);
            this.$timeout = j10;
            this.this$0 = configurationStore;
            this.$onSuccess = interfaceC21233l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C153352 c153352 = new C153352(this.$timeout, this.this$0, this.$onSuccess, continuation);
            c153352.L$0 = obj;
            return c153352;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C153352) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            C4073Q0 e10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.L$0;
                try {
                    long j10 = this.$timeout;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$onSuccess, null);
                    this.L$0 = interfaceC4052G2;
                    this.label = 1;
                    if (C4076S0.m6183b(j10, anonymousClass1, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } catch (C4073Q0 e11) {
                    interfaceC4052G = interfaceC4052G2;
                    e10 = e11;
                    C4054H.m6144c(interfaceC4052G, "awaitStoreConfiguration(): Waiting for a new store config from StoreApi did not complete within the timeout (" + this.$timeout + " ms)", e10);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.L$0;
                try {
                    C8541r.m11034b(obj);
                } catch (C4073Q0 e12) {
                    e10 = e12;
                    C4054H.m6144c(interfaceC4052G, "awaitStoreConfiguration(): Waiting for a new store config from StoreApi did not complete within the timeout (" + this.$timeout + " ms)", e10);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.stores.ConfigurationStore$bagConfigFlow$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.stores.ConfigurationStore", m24904f = "ConfigurationStore.kt", m24905l = {115}, m24906m = "bagConfigFlow")
    public static final class C153361 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C153361(Continuation<? super C153361> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConfigurationStore.this.bagConfigFlow(false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.stores.ConfigurationStore$setBagConfigListener$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.stores.ConfigurationStore$setBagConfigListener$1", m24904f = "ConfigurationStore.kt", m24905l = {C13449BR.isButtonEnabled, C13449BR.isButtonEnabled}, m24906m = "invokeSuspend")
    public static final class C153371 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC21233l<BagConfig, Unit> $onNewBagConfig;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C153371(InterfaceC21233l<? super BagConfig, Unit> interfaceC21233l, Continuation<? super C153371> continuation) {
            super(2, continuation);
            this.$onNewBagConfig = interfaceC21233l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C153371(this.$onNewBagConfig, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C153371) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (((p355Qj.InterfaceC4864g) r6).collect(r1, r5) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            ConfigurationStore configurationStoreM26792d = C0767v.m1394e().m26792d();
            this.label = 1;
            obj = ConfigurationStore.bagConfigFlow$default(configurationStoreM26792d, false, this, 1, null);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
            final InterfaceC21233l<BagConfig, Unit> interfaceC21233l = this.$onNewBagConfig;
            InterfaceC4866h interfaceC4866h = new InterfaceC4866h() { // from class: com.apple.android.music.storeapi.stores.ConfigurationStore.setBagConfigListener.1.1
                @Override // p355Qj.InterfaceC4866h
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((BagConfig) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(BagConfig bagConfig, Continuation<? super Unit> continuation) {
                    interfaceC21233l.invoke(bagConfig);
                    return Unit.f64582a;
                }
            };
            this.label = 2;
        }
    }

    public ConfigurationStore() {
        C4881o0 c4881o0M7124a = C4885q0.m7124a(1, 0, EnumC4675a.DROP_OLDEST);
        this._configFlow = c4881o0M7124a;
        this.configFlow = c4881o0M7124a;
        C20307b c20307bM1394e = C0767v.m1394e();
        C15338a c15338a = new C15338a(this, 0);
        C19485j c19485j = c20307bM1394e.f65935a;
        c19485j.getClass();
        c19485j.f62644d.add(c15338a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(ConfigurationStore configurationStore, Bag bag, Context context) {
        C19981l.m26525g(bag, "bag");
        String str = configurationStore.TAG;
        configurationStore.processNewBag(bag);
        return Unit.f64582a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void awaitBagConfigWithTimeout$default(ConfigurationStore configurationStore, InterfaceC4052G interfaceC4052G, InterfaceC21233l interfaceC21233l, InterfaceC21237p interfaceC21237p, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            interfaceC21237p = null;
        }
        InterfaceC21237p interfaceC21237p2 = interfaceC21237p;
        if ((i10 & 8) != 0) {
            j10 = 5000;
        }
        configurationStore.awaitBagConfigWithTimeout(interfaceC4052G, interfaceC21233l, interfaceC21237p2, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit awaitBagConfigWithTimeout$lambda$2(ConfigurationStore configurationStore, InterfaceC21237p interfaceC21237p, InterfaceC4052G interfaceC4052G, Throwable th2) {
        if (th2 == null) {
            String str = configurationStore.TAG;
        } else {
            String str2 = configurationStore.TAG;
            if (interfaceC21237p != null) {
                interfaceC21237p.invoke(th2, interfaceC4052G);
            }
        }
        return Unit.f64582a;
    }

    public static /* synthetic */ Object bagConfigFlow$default(ConfigurationStore configurationStore, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return configurationStore.bagConfigFlow(z10, continuation);
    }

    private final void processNewBag(Bag bag) {
        Objects.toString(bag);
        BagConfig bagConfig = new BagConfig(bag);
        this.storeConfiguration = bagConfig;
        File fileM26784i = C4446c.m6770h().m26784i();
        String strMo26515i = C19965G.f64588a.mo26494b(BagConfig.class).mo26515i();
        if (strMo26515i == null) {
            strMo26515i = PlaybackSource.UNKNOWN;
        }
        String strConcat = strMo26515i.concat(".json");
        File file = new File(fileM26784i, strConcat);
        File file2 = new File(fileM26784i, C0002c.m10d(strConcat, ".tmp"));
        File file3 = new File(fileM26784i, C0002c.m10d(strConcat, ".bak"));
        C19489n.f62662a.getClass();
        file.getAbsolutePath();
        synchronized (BagConfig.class) {
            try {
                String json = C19489n.m25845c().toJson(bagConfig, BagConfig.class);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        C19981l.m26522d(json);
                        Charset UTF_8 = StandardCharsets.UTF_8;
                        C19981l.m26524f(UTF_8, "UTF_8");
                        byte[] bytes = json.getBytes(UTF_8);
                        C19981l.m26524f(bytes, "getBytes(...)");
                        fileOutputStream.write(bytes);
                        fileOutputStream.getFD().sync();
                        Unit unit = Unit.f64582a;
                        fileOutputStream.close();
                        if (file.exists()) {
                            try {
                                C19489n.m25844b(file, file3);
                            } catch (Exception unused) {
                                C19489n.f62662a.getClass();
                            }
                            try {
                                C19489n.f62662a.getClass();
                                C19489n.m25843a(file2, file);
                            } catch (Exception e10) {
                                C19489n.m25847e(C19489n.f62662a, "Atomic move failed", e10, file2, 16);
                                C0911a.m1573e(file2);
                            }
                            C19489n.f62662a.getClass();
                            Files.deleteIfExists(file2.toPath());
                            Unit unit2 = Unit.f64582a;
                        } else {
                            C19489n.f62662a.getClass();
                            C19489n.m25843a(file2, file);
                            C19489n.f62662a.getClass();
                            Files.deleteIfExists(file2.toPath());
                            Unit unit3 = Unit.f64582a;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C0354c.m563g(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Exception e11) {
                    C19489n.m25847e(C19489n.f62662a, "Failed to write temp file", e11, file2, 24);
                    C0911a.m1573e(file2);
                    throw e11;
                }
            } catch (Throwable th4) {
                C19489n.f62662a.getClass();
                Files.deleteIfExists(file2.toPath());
                throw th4;
            }
            throw th;
        }
        this._configFlow.mo7104a(bagConfig);
    }

    private final BagConfig tryToLoadFromCache() {
        boolean zExists;
        Object objFromJson;
        File fileM26784i = C4446c.m6770h().m26784i();
        C19966H c19966h = C19965G.f64588a;
        String strMo26515i = c19966h.mo26494b(BagConfig.class).mo26515i();
        if (strMo26515i == null) {
            strMo26515i = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileM26784i, strMo26515i.concat(".json"));
        C19489n.f62662a.getClass();
        file.getAbsolutePath();
        synchronized (BagConfig.class) {
            zExists = file.exists();
        }
        if (zExists) {
            try {
                File fileM26784i2 = C4446c.m6770h().m26784i();
                String strMo26515i2 = c19966h.mo26494b(BagConfig.class).mo26515i();
                if (strMo26515i2 == null) {
                    strMo26515i2 = PlaybackSource.UNKNOWN;
                }
                File file2 = new File(fileM26784i2, strMo26515i2.concat(".json"));
                file2.getAbsolutePath();
                synchronized (BagConfig.class) {
                    try {
                        if (file2.exists()) {
                            try {
                                Charset UTF_8 = StandardCharsets.UTF_8;
                                C19981l.m26524f(UTF_8, "UTF_8");
                                String strM26884j = C20405d.m26884j(file2, UTF_8);
                                if (strM26884j.length() == 0) {
                                    file2.getAbsolutePath();
                                } else {
                                    try {
                                        objFromJson = C19489n.m25845c().fromJson(strM26884j, (Class<Object>) BagConfig.class);
                                        if (objFromJson == null) {
                                            objFromJson = null;
                                        }
                                    } catch (Exception e10) {
                                        C19489n.f62662a.getClass();
                                        C19489n.m25846d("Failed to parse JSON", e10, file2, true, strM26884j);
                                        FirebaseCrashlytics.getInstance().recordException(new RuntimeException("Content: ".concat(strM26884j), e10));
                                        FirebaseCrashlytics.getInstance().sendUnsentReports();
                                        C0911a.m1573e(file2);
                                        throw e10;
                                    }
                                }
                            } catch (Exception e11) {
                                C19489n.m25847e(C19489n.f62662a, "Failed to read preferences file", e11, file2, 24);
                                C0911a.m1573e(file2);
                                throw e11;
                            }
                        } else {
                            file2.getAbsolutePath();
                        }
                        objFromJson = null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.storeConfiguration = (BagConfig) objFromJson;
                C4446c.m6770h().m26785k();
                BagConfig bagConfig = this.storeConfiguration;
                if (!C19981l.m26521c(bagConfig != null ? bagConfig.getStoreVersionCode() : null, "1626")) {
                    BagConfig bagConfig2 = this.storeConfiguration;
                    if (bagConfig2 != null) {
                        bagConfig2.getStoreVersionCode();
                    }
                    this.storeConfiguration = null;
                    File fileM26784i3 = C4446c.m6770h().m26784i();
                    String strMo26515i3 = c19966h.mo26494b(BagConfig.class).mo26515i();
                    if (strMo26515i3 == null) {
                        strMo26515i3 = PlaybackSource.UNKNOWN;
                    }
                    File file3 = new File(fileM26784i3, strMo26515i3.concat(".json"));
                    synchronized (BagConfig.class) {
                        file3.delete();
                    }
                }
                return this.storeConfiguration;
            } catch (Exception e12) {
                e12.getMessage();
                File fileM26784i4 = C4446c.m6770h().m26784i();
                String strMo26515i4 = C19965G.f64588a.mo26494b(BagConfig.class).mo26515i();
                if (strMo26515i4 == null) {
                    strMo26515i4 = PlaybackSource.UNKNOWN;
                }
                File file4 = new File(fileM26784i4, strMo26515i4.concat(".json"));
                synchronized (BagConfig.class) {
                    file4.delete();
                }
            }
        }
        return null;
    }

    public final InterfaceC4052G UNIT_TESTS_GET_SCOPE() {
        C7858c c7858c = C4087Y.f13770a;
        return C4054H.m6142a(ExecutorC7857b.f26834b);
    }

    public final void awaitBagConfigWithTimeout(InterfaceC4052G scope, InterfaceC21233l<? super BagConfig, Unit> onSuccess) {
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(onSuccess, "onSuccess");
        awaitBagConfigWithTimeout$default(this, scope, onSuccess, null, 0L, 12, null);
    }

    public final Object bagConfigFlow(Continuation<? super InterfaceC4864g<BagConfig>> continuation) {
        return bagConfigFlow$default(this, false, continuation, 1, null);
    }

    public final String countryCodeOrDefault() {
        String countryCode;
        BagConfig bagConfigLastBagConfig = lastBagConfig();
        return (bagConfigLastBagConfig == null || (countryCode = bagConfigLastBagConfig.getCountryCode()) == null) ? this.DEFAULT_COUNTRY_CODE : countryCode;
    }

    public final BagConfig lastBagConfig() {
        if (this.storeConfiguration == null) {
            this.storeConfiguration = tryToLoadFromCache();
        }
        return this.storeConfiguration;
    }

    public final void reset() {
        this.storeConfiguration = null;
        File fileM26784i = C4446c.m6770h().m26784i();
        String strMo26515i = C19965G.f64588a.mo26494b(BagConfig.class).mo26515i();
        if (strMo26515i == null) {
            strMo26515i = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileM26784i, strMo26515i.concat(".json"));
        synchronized (BagConfig.class) {
            file.delete();
        }
    }

    public final void setBagConfigListener(InterfaceC4052G scope, InterfaceC21233l<? super BagConfig, Unit> onNewBagConfig) {
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(onNewBagConfig, "onNewBagConfig");
        C4101g.m6221c(scope, null, null, new C153371(onNewBagConfig, null), 3);
    }

    public final String storeFrontLanguageOrDefault() {
        String languageTag = Locale.getDefault().toLanguageTag();
        C19981l.m26524f(languageTag, "toLanguageTag(...)");
        return languageTag;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void awaitBagConfigWithTimeout$default(ConfigurationStore configurationStore, InterfaceC21233l interfaceC21233l, InterfaceC21237p interfaceC21237p, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC21237p = null;
        }
        if ((i10 & 4) != 0) {
            j10 = 5000;
        }
        configurationStore.awaitBagConfigWithTimeout((InterfaceC21233l<? super BagConfig, Unit>) interfaceC21233l, (InterfaceC21237p<? super Throwable, ? super InterfaceC4052G, Unit>) interfaceC21237p, j10);
    }

    public final void awaitBagConfigWithTimeout(InterfaceC4052G scope, InterfaceC21233l<? super BagConfig, Unit> onSuccess, InterfaceC21237p<? super Throwable, ? super InterfaceC4052G, Unit> interfaceC21237p) {
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(onSuccess, "onSuccess");
        awaitBagConfigWithTimeout$default(this, scope, onSuccess, interfaceC21237p, 0L, 8, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object bagConfigFlow(boolean z10, Continuation<? super InterfaceC4864g<BagConfig>> continuation) {
        C153361 c153361;
        if (continuation instanceof C153361) {
            c153361 = (C153361) continuation;
            int i10 = c153361.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c153361.label = i10 - Integer.MIN_VALUE;
            } else {
                c153361 = new C153361(continuation);
            }
        } else {
            c153361 = new C153361(continuation);
        }
        Object objM26789b = c153361.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c153361.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM26789b);
                if (this._configFlow.mo7097d().isEmpty()) {
                    if (z10) {
                        this.storeConfiguration = tryToLoadFromCache();
                    }
                    BagConfig bagConfig = this.storeConfiguration;
                    if (bagConfig == null) {
                        C20307b c20307bM1394e = C0767v.m1394e();
                        c153361.L$0 = this;
                        c153361.label = 1;
                        objM26789b = C20307b.m26789b(c20307bM1394e, null, c153361, 3);
                        if (objM26789b == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        this._configFlow.mo7104a(bagConfig);
                    }
                }
                return this.configFlow;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (ConfigurationStore) c153361.L$0;
            C8541r.m11034b(objM26789b);
            Bag bag = (Bag) objM26789b;
            if (bag.getSource() == Bag.Source.Cache) {
                this.processNewBag(bag);
            }
            Unit unit = Unit.f64582a;
        } catch (Exception e10) {
            C4060K.m6151c(Log.i(this.TAG, "Failed to get the bag: " + e10));
        }
        return this.configFlow;
    }

    public final void awaitBagConfigWithTimeout(InterfaceC21233l<? super BagConfig, Unit> onSuccess) {
        C19981l.m26525g(onSuccess, "onSuccess");
        awaitBagConfigWithTimeout$default(this, onSuccess, null, 0L, 6, null);
    }

    public final void awaitBagConfigWithTimeout(InterfaceC21233l<? super BagConfig, Unit> onSuccess, InterfaceC21237p<? super Throwable, ? super InterfaceC4052G, Unit> interfaceC21237p) {
        C19981l.m26525g(onSuccess, "onSuccess");
        awaitBagConfigWithTimeout$default(this, onSuccess, interfaceC21237p, 0L, 4, null);
    }

    public final void awaitBagConfigWithTimeout(InterfaceC4052G scope, InterfaceC21233l<? super BagConfig, Unit> onSuccess, InterfaceC21237p<? super Throwable, ? super InterfaceC4052G, Unit> onError, long timeout) {
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(onSuccess, "onSuccess");
        BagConfig bagConfigLastBagConfig = lastBagConfig();
        if (bagConfigLastBagConfig != null) {
            onSuccess.invoke(bagConfigLastBagConfig);
        } else {
            C4101g.m6221c(scope, null, null, new C153352(timeout, this, onSuccess, null), 3).mo6129G(new C8453j(this, onError, scope, 2));
        }
    }

    public final void awaitBagConfigWithTimeout(InterfaceC21233l<? super BagConfig, Unit> onSuccess, InterfaceC21237p<? super Throwable, ? super InterfaceC4052G, Unit> onError, long timeout) {
        C19981l.m26525g(onSuccess, "onSuccess");
        C7858c c7858c = C4087Y.f13770a;
        awaitBagConfigWithTimeout(C4054H.m6142a(ExecutorC7857b.f26834b), onSuccess, onError, timeout);
    }
}
