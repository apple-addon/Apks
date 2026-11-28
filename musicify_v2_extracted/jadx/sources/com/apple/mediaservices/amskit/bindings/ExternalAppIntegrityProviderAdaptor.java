package com.apple.mediaservices.amskit.bindings;

import N5.b0;
import Nj.G;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.BytePointer;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "provider", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;)V", "Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;", "getAppIntegrityToken", "()Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "getProvider", "()Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExternalAppIntegrityProviderAdaptor extends IExternalAppIntegrityProvider {
    private final com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider provider;
    private final G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1", f = "ExternalAppIntegrityProviderAdaptor.kt", l = {15}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AppIntegrityDataOptionalTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AppIntegrityDataOptionalTask.Completable completable, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExternalAppIntegrityProviderAdaptor.this.new AnonymousClass1(this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            AppIntegrityDataOptional appIntegrityDataOptional;
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider provider = ExternalAppIntegrityProviderAdaptor.this.getProvider();
                this.label = 1;
                obj = provider.getAppIntegrityToken(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider.AppIntegrityData appIntegrityData = (com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider.AppIntegrityData) obj;
            if (appIntegrityData != null) {
                IExternalAppIntegrityProvider.AppIntegrityData appIntegrityData2 = new IExternalAppIntegrityProvider.AppIntegrityData();
                BytePointer bytePointer = new BytePointer(appIntegrityData.getAppIntegrityToken());
                try {
                    appIntegrityData2.appIntegrityToken(bytePointer);
                    bytePointer.close();
                    BytePointer bytePointer2 = new BytePointer(appIntegrityData.getIntegrityApiContextString());
                    try {
                        appIntegrityData2.integrityApiContextString(bytePointer2);
                        bytePointer2.close();
                        appIntegrityDataOptional = new AppIntegrityDataOptional(appIntegrityData2);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            b0.b(bytePointer2, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        b0.b(bytePointer, th4);
                        throw th5;
                    }
                }
            } else {
                appIntegrityDataOptional = new AppIntegrityDataOptional();
            }
            this.$task.complete(new ExpectedAppIntegrityDataOptional(appIntegrityDataOptional));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    public ExternalAppIntegrityProviderAdaptor(G scope, com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider provider) {
        l.g(scope, "scope");
        l.g(provider, "provider");
        this.scope = scope;
        this.provider = provider;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider
    public AppIntegrityDataOptionalTask getAppIntegrityToken() {
        AppIntegrityDataOptionalTask.Completable completableMake = AppIntegrityDataOptionalTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new AnonymousClass1(completableMake, null));
        AppIntegrityDataOptionalTask appIntegrityDataOptionalTaskTakeTask = completableMake.takeTask();
        l.f(appIntegrityDataOptionalTaskTakeTask, "takeTask(...)");
        return appIntegrityDataOptionalTaskTakeTask;
    }

    public final com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider getProvider() {
        return this.provider;
    }

    public final G getScope() {
        return this.scope;
    }
}
