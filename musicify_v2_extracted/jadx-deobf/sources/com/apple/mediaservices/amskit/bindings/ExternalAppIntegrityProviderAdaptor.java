package com.apple.mediaservices.amskit.bindings;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p279N5.C3874b0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "provider", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;)V", "Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;", "getAppIntegrityToken", "()Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "getProvider", "()Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ExternalAppIntegrityProviderAdaptor extends IExternalAppIntegrityProvider {
    private final com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider provider;
    private final InterfaceC4052G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1", m24904f = "ExternalAppIntegrityProviderAdaptor.kt", m24905l = {15}, m24906m = "invokeSuspend")
    public static final class C158021 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AppIntegrityDataOptionalTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158021(AppIntegrityDataOptionalTask.Completable completable, Continuation<? super C158021> continuation) {
            super(2, continuation);
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExternalAppIntegrityProviderAdaptor.this.new C158021(this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            AppIntegrityDataOptional appIntegrityDataOptional;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider provider = ExternalAppIntegrityProviderAdaptor.this.getProvider();
                this.label = 1;
                obj = provider.getAppIntegrityToken(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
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
                            C3874b0.m5957b(bytePointer2, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        C3874b0.m5957b(bytePointer, th4);
                        throw th5;
                    }
                }
            } else {
                appIntegrityDataOptional = new AppIntegrityDataOptional();
            }
            this.$task.complete(new ExpectedAppIntegrityDataOptional(appIntegrityDataOptional));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158021) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    public ExternalAppIntegrityProviderAdaptor(InterfaceC4052G scope, com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider provider) {
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(provider, "provider");
        this.scope = scope;
        this.provider = provider;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider
    public AppIntegrityDataOptionalTask getAppIntegrityToken() {
        AppIntegrityDataOptionalTask.Completable completableMake = AppIntegrityDataOptionalTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158021(completableMake, null));
        AppIntegrityDataOptionalTask appIntegrityDataOptionalTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(appIntegrityDataOptionalTaskTakeTask, "takeTask(...)");
        return appIntegrityDataOptionalTaskTakeTask;
    }

    public final com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider getProvider() {
        return this.provider;
    }

    public final InterfaceC4052G getScope() {
        return this.scope;
    }
}
