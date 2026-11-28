package com.apple.android.music.storeapi.stores;

import D1.v;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.K;
import Nj.Q0;
import Nj.S0;
import Nj.Y;
import Qj.InterfaceC1832g;
import Qj.i0;
import Qj.n0;
import Qj.o0;
import Qj.q0;
import android.content.Context;
import android.util.Log;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.model.BagConfig;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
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
import li.d;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p203jb.j;
import p203jb.n;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000bJ \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0087@¢\u0006\u0004\b\u0011\u0010\u0012JS\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u00152\u001c\b\u0002\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJK\u0010\u001c\u001a\u00020\u00062\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u00152\u001c\b\u0002\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001eJ+\u0010 \u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u0015H\u0007¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\"¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u0013H\u0007¢\u0006\u0004\b&\u0010'R\u001c\u0010)\u001a\n (*\u0004\u0018\u00010\"0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\t0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\t018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/apple/android/music/storeapi/stores/ConfigurationStore;", "", "<init>", "()V", "Lcom/apple/android/music/storeapi/model/Bag;", "bag", "", "processNewBag", "(Lcom/apple/android/music/storeapi/model/Bag;)V", "Lcom/apple/android/music/storeapi/model/BagConfig;", "tryToLoadFromCache", "()Lcom/apple/android/music/storeapi/model/BagConfig;", "reset", "lastBagConfig", "", "readFromCacheIfEmpty", "LQj/g;", "bagConfigFlow", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/G;", "scope", "Lkotlin/Function1;", "onSuccess", "Lkotlin/Function2;", "", "onError", "", "timeout", "awaitBagConfigWithTimeout", "(LNj/G;Loi/l;Loi/p;J)V", "(Loi/l;Loi/p;J)V", "onNewBagConfig", "setBagConfigListener", "(LNj/G;Loi/l;)V", "", "storeFrontLanguageOrDefault", "()Ljava/lang/String;", "countryCodeOrDefault", "UNIT_TESTS_GET_SCOPE", "()LNj/G;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "DEFAULT_COUNTRY_CODE", "storeConfiguration", "Lcom/apple/android/music/storeapi/model/BagConfig;", "LQj/i0;", "_configFlow", "LQj/i0;", "LQj/n0;", "configFlow", "LQj/n0;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfigurationStore {
    private final i0<BagConfig> _configFlow;
    private final n0<BagConfig> configFlow;
    private BagConfig storeConfiguration;
    private final String TAG = "ConfigurationStore";
    private final String DEFAULT_COUNTRY_CODE = "us";

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2", f = "ConfigurationStore.kt", l = {BR.hasCollab}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ l<BagConfig, Unit> $onSuccess;
        final /* synthetic */ long $timeout;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ConfigurationStore this$0;

        /* JADX INFO: renamed from: com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
        @e(c = "com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2$1", f = "ConfigurationStore.kt", l = {BR.hasOwnerRequestedToFollow, BR.hasOwnerRequestedToFollow}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
            final /* synthetic */ l<BagConfig, Unit> $onSuccess;
            int label;
            final /* synthetic */ ConfigurationStore this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(ConfigurationStore configurationStore, l<? super BagConfig, Unit> lVar, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = configurationStore;
                this.$onSuccess = lVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$onSuccess, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
            
                if (r6 == r0) goto L15;
             */
            @Override // p150gi.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r5.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1c
                    if (r1 == r3) goto L18
                    if (r1 != r2) goto L10
                    p020ai.r.b(r6)
                    goto L37
                L10:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L18:
                    p020ai.r.b(r6)
                    goto L2c
                L1c:
                    p020ai.r.b(r6)
                    com.apple.android.music.storeapi.stores.ConfigurationStore r6 = r5.this$0
                    r5.label = r3
                    r1 = 0
                    r4 = 0
                    java.lang.Object r6 = com.apple.android.music.storeapi.stores.ConfigurationStore.bagConfigFlow$default(r6, r1, r5, r3, r4)
                    if (r6 != r0) goto L2c
                    goto L36
                L2c:
                    Qj.g r6 = (Qj.InterfaceC1832g) r6
                    r5.label = r2
                    java.lang.Object r6 = com.apple.android.music.library3.Q0.v(r6, r5)
                    if (r6 != r0) goto L37
                L36:
                    return r0
                L37:
                    com.apple.android.music.storeapi.model.BagConfig r6 = (com.apple.android.music.storeapi.model.BagConfig) r6
                    com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r5.this$0
                    com.apple.android.music.storeapi.stores.ConfigurationStore.access$getTAG$p(r0)
                    oi.l<com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r5 = r5.$onSuccess
                    r5.invoke(r6)
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.storeapi.stores.ConfigurationStore.AnonymousClass2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(long j10, ConfigurationStore configurationStore, l<? super BagConfig, Unit> lVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$timeout = j10;
            this.this$0 = configurationStore;
            this.$onSuccess = lVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$timeout, this.this$0, this.$onSuccess, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            Q0 e10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                G g11 = (G) this.L$0;
                try {
                    long j10 = this.$timeout;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$onSuccess, null);
                    this.L$0 = g11;
                    this.label = 1;
                    if (S0.b(j10, anonymousClass1, this) == aVar) {
                        return aVar;
                    }
                } catch (Q0 e11) {
                    g10 = g11;
                    e10 = e11;
                    H.c(g10, "awaitStoreConfiguration(): Waiting for a new store config from StoreApi did not complete within the timeout (" + this.$timeout + " ms)", e10);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.L$0;
                try {
                    r.b(obj);
                } catch (Q0 e12) {
                    e10 = e12;
                    H.c(g10, "awaitStoreConfiguration(): Waiting for a new store config from StoreApi did not complete within the timeout (" + this.$timeout + " ms)", e10);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.stores.ConfigurationStore$bagConfigFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.storeapi.stores.ConfigurationStore", f = "ConfigurationStore.kt", l = {115}, m = "bagConfigFlow")
    public static final class AnonymousClass1 extends p150gi.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConfigurationStore.this.bagConfigFlow(false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.stores.ConfigurationStore$setBagConfigListener$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.storeapi.stores.ConfigurationStore$setBagConfigListener$1", f = "ConfigurationStore.kt", l = {BR.isButtonEnabled, BR.isButtonEnabled}, m = "invokeSuspend")
    public static final class C40811 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ l<BagConfig, Unit> $onNewBagConfig;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C40811(l<? super BagConfig, Unit> lVar, Continuation<? super C40811> continuation) {
            super(2, continuation);
            this.$onNewBagConfig = lVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C40811(this.$onNewBagConfig, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C40811) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (((Qj.InterfaceC1832g) r6).collect(r1, r5) == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r6)
                goto L44
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                p020ai.r.b(r6)
                goto L32
            L1c:
                p020ai.r.b(r6)
                lb.b r6 = D1.v.e()
                com.apple.android.music.storeapi.stores.ConfigurationStore r6 = r6.d()
                r5.label = r3
                r1 = 0
                r4 = 0
                java.lang.Object r6 = com.apple.android.music.storeapi.stores.ConfigurationStore.bagConfigFlow$default(r6, r1, r5, r3, r4)
                if (r6 != r0) goto L32
                goto L43
            L32:
                Qj.g r6 = (Qj.InterfaceC1832g) r6
                com.apple.android.music.storeapi.stores.ConfigurationStore$setBagConfigListener$1$1 r1 = new com.apple.android.music.storeapi.stores.ConfigurationStore$setBagConfigListener$1$1
                oi.l<com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r3 = r5.$onNewBagConfig
                r1.<init>()
                r5.label = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L44
            L43:
                return r0
            L44:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.storeapi.stores.ConfigurationStore.C40811.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ConfigurationStore() {
        o0 o0VarA = q0.a(1, 0, Pj.a.DROP_OLDEST);
        this._configFlow = o0VarA;
        this.configFlow = o0VarA;
        p243lb.b bVarE = v.e();
        a aVar = new a(this, 0);
        j jVar = bVarE.f64294a;
        jVar.getClass();
        jVar.f61055d.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(ConfigurationStore configurationStore, Bag bag, Context context) {
        kotlin.jvm.internal.l.g(bag, "bag");
        String str = configurationStore.TAG;
        configurationStore.processNewBag(bag);
        return Unit.f62964a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void awaitBagConfigWithTimeout$default(ConfigurationStore configurationStore, G g10, l lVar, p pVar, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            pVar = null;
        }
        p pVar2 = pVar;
        if ((i10 & 8) != 0) {
            j10 = 5000;
        }
        configurationStore.awaitBagConfigWithTimeout(g10, lVar, pVar2, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit awaitBagConfigWithTimeout$lambda$2(ConfigurationStore configurationStore, p pVar, G g10, Throwable th2) {
        if (th2 == null) {
            String str = configurationStore.TAG;
        } else {
            String str2 = configurationStore.TAG;
            if (pVar != null) {
                pVar.invoke(th2, g10);
            }
        }
        return Unit.f62964a;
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
        File fileI = Oc.c.h().i();
        String strI = kotlin.jvm.internal.G.f62970a.b(BagConfig.class).i();
        if (strI == null) {
            strI = PlaybackSource.UNKNOWN;
        }
        String strConcat = strI.concat(".json");
        File file = new File(fileI, strConcat);
        File file2 = new File(fileI, A.c.d(strConcat, ".tmp"));
        File file3 = new File(fileI, A.c.d(strConcat, ".bak"));
        n.f61073a.getClass();
        file.getAbsolutePath();
        synchronized (BagConfig.class) {
            try {
                String json = n.c().toJson(bagConfig, BagConfig.class);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        kotlin.jvm.internal.l.d(json);
                        Charset UTF_8 = StandardCharsets.UTF_8;
                        kotlin.jvm.internal.l.f(UTF_8, "UTF_8");
                        byte[] bytes = json.getBytes(UTF_8);
                        kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                        fileOutputStream.write(bytes);
                        fileOutputStream.getFD().sync();
                        Unit unit = Unit.f62964a;
                        fileOutputStream.close();
                        if (file.exists()) {
                            try {
                                n.b(file, file3);
                            } catch (Exception unused) {
                                n.f61073a.getClass();
                            }
                            try {
                                n.f61073a.getClass();
                                n.a(file2, file);
                            } catch (Exception e10) {
                                n.e(n.f61073a, "Atomic move failed", e10, file2, 16);
                                E.a.e(file2);
                            }
                            n.f61073a.getClass();
                            Files.deleteIfExists(file2.toPath());
                            Unit unit2 = Unit.f62964a;
                        } else {
                            n.f61073a.getClass();
                            n.a(file2, file);
                            n.f61073a.getClass();
                            Files.deleteIfExists(file2.toPath());
                            Unit unit3 = Unit.f62964a;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            Bd.c.g(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Exception e11) {
                    n.e(n.f61073a, "Failed to write temp file", e11, file2, 24);
                    E.a.e(file2);
                    throw e11;
                }
            } catch (Throwable th4) {
                n.f61073a.getClass();
                Files.deleteIfExists(file2.toPath());
                throw th4;
            }
            throw th;
        }
        this._configFlow.a(bagConfig);
    }

    private final BagConfig tryToLoadFromCache() {
        boolean zExists;
        Object objFromJson;
        File fileI = Oc.c.h().i();
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        String strI = h3.b(BagConfig.class).i();
        if (strI == null) {
            strI = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileI, strI.concat(".json"));
        n.f61073a.getClass();
        file.getAbsolutePath();
        synchronized (BagConfig.class) {
            zExists = file.exists();
        }
        if (zExists) {
            try {
                File fileI2 = Oc.c.h().i();
                String strI2 = h3.b(BagConfig.class).i();
                if (strI2 == null) {
                    strI2 = PlaybackSource.UNKNOWN;
                }
                File file2 = new File(fileI2, strI2.concat(".json"));
                file2.getAbsolutePath();
                synchronized (BagConfig.class) {
                    try {
                        if (file2.exists()) {
                            try {
                                Charset UTF_8 = StandardCharsets.UTF_8;
                                kotlin.jvm.internal.l.f(UTF_8, "UTF_8");
                                String strJ = d.j(file2, UTF_8);
                                if (strJ.length() == 0) {
                                    file2.getAbsolutePath();
                                } else {
                                    try {
                                        objFromJson = n.c().fromJson(strJ, (Class<Object>) BagConfig.class);
                                        if (objFromJson == null) {
                                            objFromJson = null;
                                        }
                                    } catch (Exception e10) {
                                        n.f61073a.getClass();
                                        n.d("Failed to parse JSON", e10, file2, true, strJ);
                                        FirebaseCrashlytics.getInstance().recordException(new RuntimeException("Content: ".concat(strJ), e10));
                                        FirebaseCrashlytics.getInstance().sendUnsentReports();
                                        E.a.e(file2);
                                        throw e10;
                                    }
                                }
                            } catch (Exception e11) {
                                n.e(n.f61073a, "Failed to read preferences file", e11, file2, 24);
                                E.a.e(file2);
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
                Oc.c.h().k();
                BagConfig bagConfig = this.storeConfiguration;
                if (!kotlin.jvm.internal.l.c(bagConfig != null ? bagConfig.getStoreVersionCode() : null, "1626")) {
                    BagConfig bagConfig2 = this.storeConfiguration;
                    if (bagConfig2 != null) {
                        bagConfig2.getStoreVersionCode();
                    }
                    this.storeConfiguration = null;
                    File fileI3 = Oc.c.h().i();
                    String strI3 = h3.b(BagConfig.class).i();
                    if (strI3 == null) {
                        strI3 = PlaybackSource.UNKNOWN;
                    }
                    File file3 = new File(fileI3, strI3.concat(".json"));
                    synchronized (BagConfig.class) {
                        file3.delete();
                    }
                }
                return this.storeConfiguration;
            } catch (Exception e12) {
                e12.getMessage();
                File fileI4 = Oc.c.h().i();
                String strI4 = kotlin.jvm.internal.G.f62970a.b(BagConfig.class).i();
                if (strI4 == null) {
                    strI4 = PlaybackSource.UNKNOWN;
                }
                File file4 = new File(fileI4, strI4.concat(".json"));
                synchronized (BagConfig.class) {
                    file4.delete();
                }
            }
        }
        return null;
    }

    public final G UNIT_TESTS_GET_SCOPE() {
        Xj.c cVar = Y.f13596a;
        return H.a(Xj.b.f26480b);
    }

    public final void awaitBagConfigWithTimeout(G scope, l<? super BagConfig, Unit> onSuccess) {
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(onSuccess, "onSuccess");
        awaitBagConfigWithTimeout$default(this, scope, onSuccess, null, 0L, 12, null);
    }

    public final Object bagConfigFlow(Continuation<? super InterfaceC1832g<BagConfig>> continuation) {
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
        File fileI = Oc.c.h().i();
        String strI = kotlin.jvm.internal.G.f62970a.b(BagConfig.class).i();
        if (strI == null) {
            strI = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileI, strI.concat(".json"));
        synchronized (BagConfig.class) {
            file.delete();
        }
    }

    public final void setBagConfigListener(G scope, l<? super BagConfig, Unit> onNewBagConfig) {
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(onNewBagConfig, "onNewBagConfig");
        C1699g.c(scope, null, null, new C40811(onNewBagConfig, null), 3);
    }

    public final String storeFrontLanguageOrDefault() {
        String languageTag = Locale.getDefault().toLanguageTag();
        kotlin.jvm.internal.l.f(languageTag, "toLanguageTag(...)");
        return languageTag;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void awaitBagConfigWithTimeout$default(ConfigurationStore configurationStore, l lVar, p pVar, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            pVar = null;
        }
        if ((i10 & 4) != 0) {
            j10 = 5000;
        }
        configurationStore.awaitBagConfigWithTimeout((l<? super BagConfig, Unit>) lVar, (p<? super Throwable, ? super G, Unit>) pVar, j10);
    }

    public final void awaitBagConfigWithTimeout(G scope, l<? super BagConfig, Unit> onSuccess, p<? super Throwable, ? super G, Unit> pVar) {
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(onSuccess, "onSuccess");
        awaitBagConfigWithTimeout$default(this, scope, onSuccess, pVar, 0L, 8, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object bagConfigFlow(boolean z10, Continuation<? super InterfaceC1832g<BagConfig>> continuation) {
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
        Object objB = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                r.b(objB);
                if (this._configFlow.d().isEmpty()) {
                    if (z10) {
                        this.storeConfiguration = tryToLoadFromCache();
                    }
                    BagConfig bagConfig = this.storeConfiguration;
                    if (bagConfig == null) {
                        p243lb.b bVarE = v.e();
                        anonymousClass1.L$0 = this;
                        anonymousClass1.label = 1;
                        objB = p243lb.b.b(bVarE, null, anonymousClass1, 3);
                        if (objB == aVar) {
                            return aVar;
                        }
                    } else {
                        this._configFlow.a(bagConfig);
                    }
                }
                return this.configFlow;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (ConfigurationStore) anonymousClass1.L$0;
            r.b(objB);
            Bag bag = (Bag) objB;
            if (bag.getSource() == Bag.Source.Cache) {
                this.processNewBag(bag);
            }
            Unit unit = Unit.f62964a;
        } catch (Exception e10) {
            K.c(Log.i(this.TAG, "Failed to get the bag: " + e10));
        }
        return this.configFlow;
    }

    public final void awaitBagConfigWithTimeout(l<? super BagConfig, Unit> onSuccess) {
        kotlin.jvm.internal.l.g(onSuccess, "onSuccess");
        awaitBagConfigWithTimeout$default(this, onSuccess, null, 0L, 6, null);
    }

    public final void awaitBagConfigWithTimeout(l<? super BagConfig, Unit> onSuccess, p<? super Throwable, ? super G, Unit> pVar) {
        kotlin.jvm.internal.l.g(onSuccess, "onSuccess");
        awaitBagConfigWithTimeout$default(this, onSuccess, pVar, 0L, 4, null);
    }

    public final void awaitBagConfigWithTimeout(G scope, l<? super BagConfig, Unit> onSuccess, p<? super Throwable, ? super G, Unit> onError, long timeout) {
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(onSuccess, "onSuccess");
        BagConfig bagConfigLastBagConfig = lastBagConfig();
        if (bagConfigLastBagConfig != null) {
            onSuccess.invoke(bagConfigLastBagConfig);
        } else {
            C1699g.c(scope, null, null, new AnonymousClass2(timeout, this, onSuccess, null), 3).G(new p011a9.j(this, onError, scope, 2));
        }
    }

    public final void awaitBagConfigWithTimeout(l<? super BagConfig, Unit> onSuccess, p<? super Throwable, ? super G, Unit> onError, long timeout) {
        kotlin.jvm.internal.l.g(onSuccess, "onSuccess");
        Xj.c cVar = Y.f13596a;
        awaitBagConfigWithTimeout(H.a(Xj.b.f26480b), onSuccess, onError, timeout);
    }
}
