package com.apple.mediaservices.amskit.bindings.accounts;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.accounts.AccountChangedSubject;
import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.apple.mediaservices.amskit.accounts.IAccountProvider;
import com.apple.mediaservices.amskit.accounts.ICookieProvider;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Error;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedHTTPCookieProviderImpl;
import com.apple.mediaservices.amskit.bindings.ExpectedIMediaAccountVector;
import com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr;
import com.apple.mediaservices.amskit.bindings.ExpectedUnit;
import com.apple.mediaservices.amskit.bindings.HTTPCookieProviderImplTask;
import com.apple.mediaservices.amskit.bindings.IMediaAccountVector;
import com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask;
import com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask;
import com.apple.mediaservices.amskit.bindings.TaskKt;
import com.apple.mediaservices.amskit.bindings.UnitTask;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ5\u0010\u0011\u001a\u00020\u00102$\u0010\u000f\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\nH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u001d\u0010\u0016J\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0017¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u0018H\u0017¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020&2\u0006\u0010%\u001a\u00020\u00182\u0006\u0010*\u001a\u00020)H\u0017¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/¨\u00060"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderImpl;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "accountProvider", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;", "accountChangedSubject", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "", "cb", "Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "handleMediaAccount", "(Loi/l;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "", "clientIdentifier", "getActiveOrLocalMediaAccount", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "getActiveMediaAccount", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "account", "Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;", "getCookieProvider", "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;", "getLocalMediaAccount", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "identity", "getMediaAccount", "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask;", "getMediaAccounts", "()Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask;", "iMediaAccount", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "removeAccount", "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "", "option", "saveAccount", "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;B)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "LNj/G;", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ObservableAccountProviderAdaptor extends ObservableAccountProviderImpl {
    private final AccountChangedSubject accountChangedSubject;
    private final IAccountProvider accountProvider;
    private final InterfaceC4052G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveMediaAccount$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n"}, m26487d2 = {"<anonymous>", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveMediaAccount$1", m24904f = "ObservableAccountProviderAdaptor.kt", m24905l = {59}, m24906m = "invokeSuspend")
    public static final class C158471 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Expected<MediaAccount>>, Object> {
        final /* synthetic */ String $clientIdentifier;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158471(String str, Continuation<? super C158471> continuation) {
            super(1, continuation);
            this.$clientIdentifier = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ObservableAccountProviderAdaptor.this.new C158471(this.$clientIdentifier, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
            String str = this.$clientIdentifier;
            this.label = 1;
            Object activeMediaAccount = iAccountProvider.getActiveMediaAccount(str, this);
            return activeMediaAccount == enumC18475a ? enumC18475a : activeMediaAccount;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super Expected<MediaAccount>> continuation) {
            return ((C158471) create(continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveOrLocalMediaAccount$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveOrLocalMediaAccount$1", m24904f = "ObservableAccountProviderAdaptor.kt", m24905l = {39}, m24906m = "invokeSuspend")
    public static final class C158481 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $clientIdentifier;
        final /* synthetic */ MediaAccountAdaptorUptrTask.Completable $task;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158481(String str, MediaAccountAdaptorUptrTask.Completable completable, Continuation<? super C158481> continuation) {
            super(2, continuation);
            this.$clientIdentifier = str;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C158481 c158481 = ObservableAccountProviderAdaptor.this.new C158481(this.$clientIdentifier, this.$task, continuation);
            c158481.L$0 = obj;
            return c158481;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaAccountAdaptor internal;
            MediaAccountAdaptorUptr mediaAccountAdaptorUptrClone;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.L$0;
                IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
                String str = this.$clientIdentifier;
                this.L$0 = interfaceC4052G;
                this.label = 1;
                obj = iAccountProvider.getLocalMediaAccount(str, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            MediaAccountAdaptorUptrTask.Completable completable = this.$task;
            if (expected instanceof Expected.Success) {
                MediaAccount mediaAccount = (MediaAccount) ((Expected.Success) expected).getValue();
                this.$task.complete((mediaAccount == null || (internal = mediaAccount.getInternal()) == null || (mediaAccountAdaptorUptrClone = internal.clone()) == null) ? new ExpectedMediaAccountAdaptorUptr((MediaAccountAdaptorUptr) null) : new ExpectedMediaAccountAdaptorUptr(mediaAccountAdaptorUptrClone));
                return Unit.f64582a;
            }
            if (!(expected instanceof Expected.Failure)) {
                throw new C8537n();
            }
            completable.complete(new ExpectedMediaAccountAdaptorUptr(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158481) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getCookieProvider$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getCookieProvider$1", m24904f = "ObservableAccountProviderAdaptor.kt", m24905l = {66}, m24906m = "invokeSuspend")
    public static final class C158491 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaAccountAdaptor $account;
        final /* synthetic */ HTTPCookieProviderImplTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158491(MediaAccountAdaptor mediaAccountAdaptor, HTTPCookieProviderImplTask.Completable completable, Continuation<? super C158491> continuation) {
            super(2, continuation);
            this.$account = mediaAccountAdaptor;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ObservableAccountProviderAdaptor.this.new C158491(this.$account, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
                MediaAccount mediaAccount = new MediaAccount(this.$account);
                this.label = 1;
                obj = iAccountProvider.getCookieProvider(mediaAccount, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            if (expected instanceof Expected.Failure) {
                this.$task.complete(new ExpectedHTTPCookieProviderImpl(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
            } else {
                if (!(expected instanceof Expected.Success)) {
                    throw new C8537n();
                }
                this.$task.complete(new ExpectedHTTPCookieProviderImpl(new HTTPCookieProviderAdaptor(ObservableAccountProviderAdaptor.this.scope, (ICookieProvider) ((Expected.Success) expected).getValue())));
            }
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158491) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getLocalMediaAccount$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getLocalMediaAccount$1", m24904f = "ObservableAccountProviderAdaptor.kt", m24905l = {88}, m24906m = "invokeSuspend")
    public static final class C158501 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $clientIdentifier;
        final /* synthetic */ MediaAccountAdaptorUptrTask.Completable $task;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158501(String str, MediaAccountAdaptorUptrTask.Completable completable, Continuation<? super C158501> continuation) {
            super(2, continuation);
            this.$clientIdentifier = str;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C158501 c158501 = ObservableAccountProviderAdaptor.this.new C158501(this.$clientIdentifier, this.$task, continuation);
            c158501.L$0 = obj;
            return c158501;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.L$0;
                IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
                String str = this.$clientIdentifier;
                this.L$0 = interfaceC4052G;
                this.label = 1;
                obj = iAccountProvider.getLocalMediaAccount(str, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            MediaAccountAdaptorUptrTask.Completable completable = this.$task;
            if (!(expected instanceof Expected.Success)) {
                if (!(expected instanceof Expected.Failure)) {
                    throw new C8537n();
                }
                completable.complete(new ExpectedMediaAccountAdaptorUptr(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
                return Unit.f64582a;
            }
            MediaAccount mediaAccount = (MediaAccount) ((Expected.Success) expected).getValue();
            if (mediaAccount == null) {
                this.$task.complete(new ExpectedMediaAccountAdaptorUptr());
                return Unit.f64582a;
            }
            this.$task.complete(new ExpectedMediaAccountAdaptorUptr(mediaAccount.getInternal().clone()));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158501) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccount$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n"}, m26487d2 = {"<anonymous>", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccount$1", m24904f = "ObservableAccountProviderAdaptor.kt", m24905l = {111}, m24906m = "invokeSuspend")
    public static final class C158511 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Expected<MediaAccount>>, Object> {
        final /* synthetic */ AccountIdentityImpl $identity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158511(AccountIdentityImpl accountIdentityImpl, Continuation<? super C158511> continuation) {
            super(1, continuation);
            this.$identity = accountIdentityImpl;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ObservableAccountProviderAdaptor.this.new C158511(this.$identity, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
            AccountIdentity accountIdentity = new AccountIdentity(this.$identity);
            this.label = 1;
            Object mediaAccount = iAccountProvider.getMediaAccount(accountIdentity, this);
            return mediaAccount == enumC18475a ? enumC18475a : mediaAccount;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super Expected<MediaAccount>> continuation) {
            return ((C158511) create(continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccounts$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccounts$1", m24904f = "ObservableAccountProviderAdaptor.kt", m24905l = {C13449BR.duration}, m24906m = "invokeSuspend")
    public static final class C158521 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ IMediaAccountVectorTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158521(IMediaAccountVectorTask.Completable completable, Continuation<? super C158521> continuation) {
            super(2, continuation);
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ObservableAccountProviderAdaptor.this.new C158521(this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
                this.label = 1;
                obj = iAccountProvider.getMediaAccounts(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            IMediaAccountVectorTask.Completable completable = this.$task;
            if (!(expected instanceof Expected.Success)) {
                if (!(expected instanceof Expected.Failure)) {
                    throw new C8537n();
                }
                completable.complete(new ExpectedIMediaAccountVector(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
                return Unit.f64582a;
            }
            List<MediaAccount> list = (List) ((Expected.Success) expected).getValue();
            IMediaAccountVector iMediaAccountVector = new IMediaAccountVector();
            for (MediaAccount mediaAccount : list) {
                if (mediaAccount.getInternal().getIsLocal()) {
                    mediaAccount.getInternal().getActiveClients().empty();
                }
                MediaAccountAdaptor.INSTANCE.addToVector(iMediaAccountVector, mediaAccount.getInternal().clone());
            }
            this.$task.complete(new ExpectedIMediaAccountVector(iMediaAccountVector));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158521) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$handleMediaAccount$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$handleMediaAccount$1", m24904f = "ObservableAccountProviderAdaptor.kt", m24905l = {188}, m24906m = "invokeSuspend")
    public static final class C158531 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC21233l<Continuation<? super Expected<MediaAccount>>, Object> $cb;
        final /* synthetic */ MediaAccountAdaptorUptrTask.Completable $task;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C158531(InterfaceC21233l<? super Continuation<? super Expected<MediaAccount>>, ? extends Object> interfaceC21233l, MediaAccountAdaptorUptrTask.Completable completable, Continuation<? super C158531> continuation) {
            super(2, continuation);
            this.$cb = interfaceC21233l;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C158531 c158531 = new C158531(this.$cb, this.$task, continuation);
            c158531.L$0 = obj;
            return c158531;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.L$0;
                InterfaceC21233l<Continuation<? super Expected<MediaAccount>>, Object> interfaceC21233l = this.$cb;
                this.L$0 = interfaceC4052G;
                this.label = 1;
                obj = interfaceC21233l.invoke(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            MediaAccountAdaptorUptrTask.Completable completable = this.$task;
            if (!(expected instanceof Expected.Success)) {
                if (!(expected instanceof Expected.Failure)) {
                    throw new C8537n();
                }
                completable.complete(new ExpectedMediaAccountAdaptorUptr(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
                return Unit.f64582a;
            }
            MediaAccount mediaAccount = (MediaAccount) ((Expected.Success) expected).getValue();
            if (mediaAccount == null) {
                this.$task.complete(new ExpectedMediaAccountAdaptorUptr());
                return Unit.f64582a;
            }
            if (mediaAccount.getInternal().getIsLocal()) {
                mediaAccount.getInternal().getActiveClients().empty();
            }
            this.$task.complete(new ExpectedMediaAccountAdaptorUptr(mediaAccount.getInternal().clone()));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158531) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$removeAccount$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$removeAccount$1", m24904f = "ObservableAccountProviderAdaptor.kt", m24905l = {C13449BR.footerAction}, m24906m = "invokeSuspend")
    public static final class C158541 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaAccountAdaptor $iMediaAccount;
        final /* synthetic */ UnitTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158541(MediaAccountAdaptor mediaAccountAdaptor, UnitTask.Completable completable, Continuation<? super C158541> continuation) {
            super(2, continuation);
            this.$iMediaAccount = mediaAccountAdaptor;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ObservableAccountProviderAdaptor.this.new C158541(this.$iMediaAccount, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
                MediaAccount mediaAccount = new MediaAccount(this.$iMediaAccount);
                this.label = 1;
                obj = iAccountProvider.removeAccount(mediaAccount, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            UnitTask.Completable completable = this.$task;
            if (expected instanceof Expected.Success) {
                ((Expected.Success) expected).getValue();
                this.$task.complete(new ExpectedUnit());
                return Unit.f64582a;
            }
            if (!(expected instanceof Expected.Failure)) {
                throw new C8537n();
            }
            completable.complete(new ExpectedUnit(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158541) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1", m24904f = "ObservableAccountProviderAdaptor.kt", m24905l = {C13449BR.hideEllipse}, m24906m = "invokeSuspend")
    public static final class C158551 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaAccountAdaptor $iMediaAccount;
        final /* synthetic */ byte $option;
        final /* synthetic */ UnitTask.Completable $task;
        int label;

        /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1$EntriesMappings */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
        public /* synthetic */ class EntriesMappings {
            public static final /* synthetic */ InterfaceC18961a<AppleMediaServicesCore.AccountSaveOption> entries$0 = C17167h0.m21477e(AppleMediaServicesCore.AccountSaveOption.values());
        }

        /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AppleMediaServicesCore.AccountSaveOption.values().length];
                try {
                    iArr[AppleMediaServicesCore.AccountSaveOption.Update.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AppleMediaServicesCore.AccountSaveOption.Create.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158551(MediaAccountAdaptor mediaAccountAdaptor, UnitTask.Completable completable, byte b10, Continuation<? super C158551> continuation) {
            super(2, continuation);
            this.$iMediaAccount = mediaAccountAdaptor;
            this.$task = completable;
            this.$option = b10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ObservableAccountProviderAdaptor.this.new C158551(this.$iMediaAccount, this.$task, this.$option, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            AppleMediaServicesCore.AccountSaveOption next;
            IAccountProvider.AccountSaveOption accountSaveOption;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC18961a<AppleMediaServicesCore.AccountSaveOption> interfaceC18961a = EntriesMappings.entries$0;
                byte b10 = this.$option;
                Iterator<AppleMediaServicesCore.AccountSaveOption> it = interfaceC18961a.iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    next = it.next();
                } while (next.value != b10);
                int i11 = WhenMappings.$EnumSwitchMapping$0[next.ordinal()];
                if (i11 == 1) {
                    accountSaveOption = IAccountProvider.AccountSaveOption.Update;
                } else {
                    if (i11 != 2) {
                        throw new C8537n();
                    }
                    accountSaveOption = IAccountProvider.AccountSaveOption.Create;
                }
                IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
                MediaAccount mediaAccount = new MediaAccount(this.$iMediaAccount);
                this.label = 1;
                obj = iAccountProvider.saveAccount(mediaAccount, accountSaveOption, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            UnitTask.Completable completable = this.$task;
            if (expected instanceof Expected.Success) {
                ((Expected.Success) expected).getValue();
                this.$task.complete(new ExpectedUnit());
                return Unit.f64582a;
            }
            if (!(expected instanceof Expected.Failure)) {
                throw new C8537n();
            }
            completable.complete(new ExpectedUnit(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158551) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObservableAccountProviderAdaptor(InterfaceC4052G scope, IAccountProvider accountProvider, AccountChangedSubject accountChangedSubject) {
        super(accountChangedSubject.getAccountChangedSubjectImpl());
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(accountProvider, "accountProvider");
        C19981l.m26525g(accountChangedSubject, "accountChangedSubject");
        this.scope = scope;
        this.accountProvider = accountProvider;
        this.accountChangedSubject = accountChangedSubject;
    }

    private final MediaAccountAdaptorUptrTask handleMediaAccount(InterfaceC21233l<? super Continuation<? super Expected<MediaAccount>>, ? extends Object> cb2) {
        MediaAccountAdaptorUptrTask.Completable completableMake = MediaAccountAdaptorUptrTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158531(cb2, completableMake, null));
        MediaAccountAdaptorUptrTask mediaAccountAdaptorUptrTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(mediaAccountAdaptorUptrTaskTakeTask, "takeTask(...)");
        return mediaAccountAdaptorUptrTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public MediaAccountAdaptorUptrTask getActiveMediaAccount(String clientIdentifier) {
        C19981l.m26525g(clientIdentifier, "clientIdentifier");
        return handleMediaAccount(new C158471(clientIdentifier, null));
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public MediaAccountAdaptorUptrTask getActiveOrLocalMediaAccount(String clientIdentifier) {
        C19981l.m26525g(clientIdentifier, "clientIdentifier");
        MediaAccountAdaptorUptrTask.Completable completableMake = MediaAccountAdaptorUptrTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158481(clientIdentifier, completableMake, null));
        MediaAccountAdaptorUptrTask mediaAccountAdaptorUptrTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(mediaAccountAdaptorUptrTaskTakeTask, "takeTask(...)");
        return mediaAccountAdaptorUptrTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public HTTPCookieProviderImplTask getCookieProvider(MediaAccountAdaptor account) {
        C19981l.m26525g(account, "account");
        HTTPCookieProviderImplTask.Completable completableMake = HTTPCookieProviderImplTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158491(account, completableMake, null));
        HTTPCookieProviderImplTask hTTPCookieProviderImplTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(hTTPCookieProviderImplTaskTakeTask, "takeTask(...)");
        return hTTPCookieProviderImplTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public MediaAccountAdaptorUptrTask getLocalMediaAccount(String clientIdentifier) {
        C19981l.m26525g(clientIdentifier, "clientIdentifier");
        MediaAccountAdaptorUptrTask.Completable completableMake = MediaAccountAdaptorUptrTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158501(clientIdentifier, completableMake, null));
        MediaAccountAdaptorUptrTask mediaAccountAdaptorUptrTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(mediaAccountAdaptorUptrTaskTakeTask, "takeTask(...)");
        return mediaAccountAdaptorUptrTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public MediaAccountAdaptorUptrTask getMediaAccount(AccountIdentityImpl identity) {
        C19981l.m26525g(identity, "identity");
        return handleMediaAccount(new C158511(identity, null));
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public IMediaAccountVectorTask getMediaAccounts() {
        IMediaAccountVectorTask.Completable completableMake = IMediaAccountVectorTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158521(completableMake, null));
        IMediaAccountVectorTask iMediaAccountVectorTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(iMediaAccountVectorTaskTakeTask, "takeTask(...)");
        return iMediaAccountVectorTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public UnitTask removeAccount(MediaAccountAdaptor iMediaAccount) {
        C19981l.m26525g(iMediaAccount, "iMediaAccount");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158541(iMediaAccount, completableMake, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public UnitTask saveAccount(MediaAccountAdaptor iMediaAccount, byte option) {
        C19981l.m26525g(iMediaAccount, "iMediaAccount");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158551(iMediaAccount, completableMake, option, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }
}
