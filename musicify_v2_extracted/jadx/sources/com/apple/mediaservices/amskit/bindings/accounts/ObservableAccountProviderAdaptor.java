package com.apple.mediaservices.amskit.bindings.accounts;

import Nj.G;
import com.apple.android.music.playback.BR;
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
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.n;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ5\u0010\u0011\u001a\u00020\u00102$\u0010\u000f\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\nH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u001d\u0010\u0016J\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0017¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u0018H\u0017¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020&2\u0006\u0010%\u001a\u00020\u00182\u0006\u0010*\u001a\u00020)H\u0017¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/¨\u00060"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderImpl;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "accountProvider", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;", "accountChangedSubject", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "", "cb", "Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "handleMediaAccount", "(Loi/l;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "", "clientIdentifier", "getActiveOrLocalMediaAccount", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "getActiveMediaAccount", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "account", "Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;", "getCookieProvider", "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;", "getLocalMediaAccount", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "identity", "getMediaAccount", "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask;", "getMediaAccounts", "()Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask;", "iMediaAccount", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "removeAccount", "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "", "option", "saveAccount", "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;B)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "LNj/G;", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ObservableAccountProviderAdaptor extends ObservableAccountProviderImpl {
    private final AccountChangedSubject accountChangedSubject;
    private final IAccountProvider accountProvider;
    private final G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveMediaAccount$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveMediaAccount$1", f = "ObservableAccountProviderAdaptor.kt", l = {59}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements l<Continuation<? super Expected<MediaAccount>>, Object> {
        final /* synthetic */ String $clientIdentifier;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$clientIdentifier = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ObservableAccountProviderAdaptor.this.new AnonymousClass1(this.$clientIdentifier, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
            String str = this.$clientIdentifier;
            this.label = 1;
            Object activeMediaAccount = iAccountProvider.getActiveMediaAccount(str, this);
            return activeMediaAccount == aVar ? aVar : activeMediaAccount;
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super Expected<MediaAccount>> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveOrLocalMediaAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveOrLocalMediaAccount$1", f = "ObservableAccountProviderAdaptor.kt", l = {39}, m = "invokeSuspend")
    public static final class C42311 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $clientIdentifier;
        final /* synthetic */ MediaAccountAdaptorUptrTask.Completable $task;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42311(String str, MediaAccountAdaptorUptrTask.Completable completable, Continuation<? super C42311> continuation) {
            super(2, continuation);
            this.$clientIdentifier = str;
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C42311 c42311 = ObservableAccountProviderAdaptor.this.new C42311(this.$clientIdentifier, this.$task, continuation);
            c42311.L$0 = obj;
            return c42311;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaAccountAdaptor internal;
            MediaAccountAdaptorUptr mediaAccountAdaptorUptrClone;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.L$0;
                IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
                String str = this.$clientIdentifier;
                this.L$0 = g10;
                this.label = 1;
                obj = iAccountProvider.getLocalMediaAccount(str, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Expected expected = (Expected) obj;
            MediaAccountAdaptorUptrTask.Completable completable = this.$task;
            if (expected instanceof Expected.Success) {
                MediaAccount mediaAccount = (MediaAccount) ((Expected.Success) expected).getValue();
                this.$task.complete((mediaAccount == null || (internal = mediaAccount.getInternal()) == null || (mediaAccountAdaptorUptrClone = internal.clone()) == null) ? new ExpectedMediaAccountAdaptorUptr((MediaAccountAdaptorUptr) null) : new ExpectedMediaAccountAdaptorUptr(mediaAccountAdaptorUptrClone));
                return Unit.f62964a;
            }
            if (!(expected instanceof Expected.Failure)) {
                throw new n();
            }
            completable.complete(new ExpectedMediaAccountAdaptorUptr(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42311) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getCookieProvider$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getCookieProvider$1", f = "ObservableAccountProviderAdaptor.kt", l = {66}, m = "invokeSuspend")
    public static final class C42321 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaAccountAdaptor $account;
        final /* synthetic */ HTTPCookieProviderImplTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42321(MediaAccountAdaptor mediaAccountAdaptor, HTTPCookieProviderImplTask.Completable completable, Continuation<? super C42321> continuation) {
            super(2, continuation);
            this.$account = mediaAccountAdaptor;
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ObservableAccountProviderAdaptor.this.new C42321(this.$account, this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
                MediaAccount mediaAccount = new MediaAccount(this.$account);
                this.label = 1;
                obj = iAccountProvider.getCookieProvider(mediaAccount, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Expected expected = (Expected) obj;
            if (expected instanceof Expected.Failure) {
                this.$task.complete(new ExpectedHTTPCookieProviderImpl(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
            } else {
                if (!(expected instanceof Expected.Success)) {
                    throw new n();
                }
                this.$task.complete(new ExpectedHTTPCookieProviderImpl(new HTTPCookieProviderAdaptor(ObservableAccountProviderAdaptor.this.scope, (ICookieProvider) ((Expected.Success) expected).getValue())));
            }
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42321) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getLocalMediaAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getLocalMediaAccount$1", f = "ObservableAccountProviderAdaptor.kt", l = {88}, m = "invokeSuspend")
    public static final class C42331 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $clientIdentifier;
        final /* synthetic */ MediaAccountAdaptorUptrTask.Completable $task;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42331(String str, MediaAccountAdaptorUptrTask.Completable completable, Continuation<? super C42331> continuation) {
            super(2, continuation);
            this.$clientIdentifier = str;
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C42331 c42331 = ObservableAccountProviderAdaptor.this.new C42331(this.$clientIdentifier, this.$task, continuation);
            c42331.L$0 = obj;
            return c42331;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.L$0;
                IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
                String str = this.$clientIdentifier;
                this.L$0 = g10;
                this.label = 1;
                obj = iAccountProvider.getLocalMediaAccount(str, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Expected expected = (Expected) obj;
            MediaAccountAdaptorUptrTask.Completable completable = this.$task;
            if (!(expected instanceof Expected.Success)) {
                if (!(expected instanceof Expected.Failure)) {
                    throw new n();
                }
                completable.complete(new ExpectedMediaAccountAdaptorUptr(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
                return Unit.f62964a;
            }
            MediaAccount mediaAccount = (MediaAccount) ((Expected.Success) expected).getValue();
            if (mediaAccount == null) {
                this.$task.complete(new ExpectedMediaAccountAdaptorUptr());
                return Unit.f62964a;
            }
            this.$task.complete(new ExpectedMediaAccountAdaptorUptr(mediaAccount.getInternal().clone()));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42331) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccount$1", f = "ObservableAccountProviderAdaptor.kt", l = {111}, m = "invokeSuspend")
    public static final class C42341 extends i implements l<Continuation<? super Expected<MediaAccount>>, Object> {
        final /* synthetic */ AccountIdentityImpl $identity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42341(AccountIdentityImpl accountIdentityImpl, Continuation<? super C42341> continuation) {
            super(1, continuation);
            this.$identity = accountIdentityImpl;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ObservableAccountProviderAdaptor.this.new C42341(this.$identity, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
            AccountIdentity accountIdentity = new AccountIdentity(this.$identity);
            this.label = 1;
            Object mediaAccount = iAccountProvider.getMediaAccount(accountIdentity, this);
            return mediaAccount == aVar ? aVar : mediaAccount;
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super Expected<MediaAccount>> continuation) {
            return ((C42341) create(continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccounts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccounts$1", f = "ObservableAccountProviderAdaptor.kt", l = {BR.duration}, m = "invokeSuspend")
    public static final class C42351 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ IMediaAccountVectorTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42351(IMediaAccountVectorTask.Completable completable, Continuation<? super C42351> continuation) {
            super(2, continuation);
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ObservableAccountProviderAdaptor.this.new C42351(this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
                this.label = 1;
                obj = iAccountProvider.getMediaAccounts(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Expected expected = (Expected) obj;
            IMediaAccountVectorTask.Completable completable = this.$task;
            if (!(expected instanceof Expected.Success)) {
                if (!(expected instanceof Expected.Failure)) {
                    throw new n();
                }
                completable.complete(new ExpectedIMediaAccountVector(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
                return Unit.f62964a;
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
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42351) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$handleMediaAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$handleMediaAccount$1", f = "ObservableAccountProviderAdaptor.kt", l = {188}, m = "invokeSuspend")
    public static final class C42361 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ l<Continuation<? super Expected<MediaAccount>>, Object> $cb;
        final /* synthetic */ MediaAccountAdaptorUptrTask.Completable $task;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C42361(l<? super Continuation<? super Expected<MediaAccount>>, ? extends Object> lVar, MediaAccountAdaptorUptrTask.Completable completable, Continuation<? super C42361> continuation) {
            super(2, continuation);
            this.$cb = lVar;
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C42361 c42361 = new C42361(this.$cb, this.$task, continuation);
            c42361.L$0 = obj;
            return c42361;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.L$0;
                l<Continuation<? super Expected<MediaAccount>>, Object> lVar = this.$cb;
                this.L$0 = g10;
                this.label = 1;
                obj = lVar.invoke(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Expected expected = (Expected) obj;
            MediaAccountAdaptorUptrTask.Completable completable = this.$task;
            if (!(expected instanceof Expected.Success)) {
                if (!(expected instanceof Expected.Failure)) {
                    throw new n();
                }
                completable.complete(new ExpectedMediaAccountAdaptorUptr(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
                return Unit.f62964a;
            }
            MediaAccount mediaAccount = (MediaAccount) ((Expected.Success) expected).getValue();
            if (mediaAccount == null) {
                this.$task.complete(new ExpectedMediaAccountAdaptorUptr());
                return Unit.f62964a;
            }
            if (mediaAccount.getInternal().getIsLocal()) {
                mediaAccount.getInternal().getActiveClients().empty();
            }
            this.$task.complete(new ExpectedMediaAccountAdaptorUptr(mediaAccount.getInternal().clone()));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42361) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$removeAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$removeAccount$1", f = "ObservableAccountProviderAdaptor.kt", l = {BR.footerAction}, m = "invokeSuspend")
    public static final class C42371 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaAccountAdaptor $iMediaAccount;
        final /* synthetic */ UnitTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42371(MediaAccountAdaptor mediaAccountAdaptor, UnitTask.Completable completable, Continuation<? super C42371> continuation) {
            super(2, continuation);
            this.$iMediaAccount = mediaAccountAdaptor;
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ObservableAccountProviderAdaptor.this.new C42371(this.$iMediaAccount, this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
                MediaAccount mediaAccount = new MediaAccount(this.$iMediaAccount);
                this.label = 1;
                obj = iAccountProvider.removeAccount(mediaAccount, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Expected expected = (Expected) obj;
            UnitTask.Completable completable = this.$task;
            if (expected instanceof Expected.Success) {
                ((Expected.Success) expected).getValue();
                this.$task.complete(new ExpectedUnit());
                return Unit.f62964a;
            }
            if (!(expected instanceof Expected.Failure)) {
                throw new n();
            }
            completable.complete(new ExpectedUnit(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42371) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1", f = "ObservableAccountProviderAdaptor.kt", l = {BR.hideEllipse}, m = "invokeSuspend")
    public static final class C42381 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaAccountAdaptor $iMediaAccount;
        final /* synthetic */ byte $option;
        final /* synthetic */ UnitTask.Completable $task;
        int label;

        /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1$EntriesMappings */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class EntriesMappings {
            public static final /* synthetic */ p169hi.a<AppleMediaServicesCore.AccountSaveOption> entries$0 = C4609h0.e(AppleMediaServicesCore.AccountSaveOption.values());
        }

        /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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
        public C42381(MediaAccountAdaptor mediaAccountAdaptor, UnitTask.Completable completable, byte b10, Continuation<? super C42381> continuation) {
            super(2, continuation);
            this.$iMediaAccount = mediaAccountAdaptor;
            this.$task = completable;
            this.$option = b10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ObservableAccountProviderAdaptor.this.new C42381(this.$iMediaAccount, this.$task, this.$option, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            AppleMediaServicesCore.AccountSaveOption next;
            IAccountProvider.AccountSaveOption accountSaveOption;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                p169hi.a<AppleMediaServicesCore.AccountSaveOption> aVar2 = EntriesMappings.entries$0;
                byte b10 = this.$option;
                Iterator<AppleMediaServicesCore.AccountSaveOption> it = aVar2.iterator();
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
                        throw new n();
                    }
                    accountSaveOption = IAccountProvider.AccountSaveOption.Create;
                }
                IAccountProvider iAccountProvider = ObservableAccountProviderAdaptor.this.accountProvider;
                MediaAccount mediaAccount = new MediaAccount(this.$iMediaAccount);
                this.label = 1;
                obj = iAccountProvider.saveAccount(mediaAccount, accountSaveOption, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Expected expected = (Expected) obj;
            UnitTask.Completable completable = this.$task;
            if (expected instanceof Expected.Success) {
                ((Expected.Success) expected).getValue();
                this.$task.complete(new ExpectedUnit());
                return Unit.f62964a;
            }
            if (!(expected instanceof Expected.Failure)) {
                throw new n();
            }
            completable.complete(new ExpectedUnit(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException())));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42381) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObservableAccountProviderAdaptor(G scope, IAccountProvider accountProvider, AccountChangedSubject accountChangedSubject) {
        super(accountChangedSubject.getAccountChangedSubjectImpl());
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(accountProvider, "accountProvider");
        kotlin.jvm.internal.l.g(accountChangedSubject, "accountChangedSubject");
        this.scope = scope;
        this.accountProvider = accountProvider;
        this.accountChangedSubject = accountChangedSubject;
    }

    private final MediaAccountAdaptorUptrTask handleMediaAccount(l<? super Continuation<? super Expected<MediaAccount>>, ? extends Object> cb2) {
        MediaAccountAdaptorUptrTask.Completable completableMake = MediaAccountAdaptorUptrTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42361(cb2, completableMake, null));
        MediaAccountAdaptorUptrTask mediaAccountAdaptorUptrTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(mediaAccountAdaptorUptrTaskTakeTask, "takeTask(...)");
        return mediaAccountAdaptorUptrTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public MediaAccountAdaptorUptrTask getActiveMediaAccount(String clientIdentifier) {
        kotlin.jvm.internal.l.g(clientIdentifier, "clientIdentifier");
        return handleMediaAccount(new AnonymousClass1(clientIdentifier, null));
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public MediaAccountAdaptorUptrTask getActiveOrLocalMediaAccount(String clientIdentifier) {
        kotlin.jvm.internal.l.g(clientIdentifier, "clientIdentifier");
        MediaAccountAdaptorUptrTask.Completable completableMake = MediaAccountAdaptorUptrTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42311(clientIdentifier, completableMake, null));
        MediaAccountAdaptorUptrTask mediaAccountAdaptorUptrTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(mediaAccountAdaptorUptrTaskTakeTask, "takeTask(...)");
        return mediaAccountAdaptorUptrTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public HTTPCookieProviderImplTask getCookieProvider(MediaAccountAdaptor account) {
        kotlin.jvm.internal.l.g(account, "account");
        HTTPCookieProviderImplTask.Completable completableMake = HTTPCookieProviderImplTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42321(account, completableMake, null));
        HTTPCookieProviderImplTask hTTPCookieProviderImplTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(hTTPCookieProviderImplTaskTakeTask, "takeTask(...)");
        return hTTPCookieProviderImplTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public MediaAccountAdaptorUptrTask getLocalMediaAccount(String clientIdentifier) {
        kotlin.jvm.internal.l.g(clientIdentifier, "clientIdentifier");
        MediaAccountAdaptorUptrTask.Completable completableMake = MediaAccountAdaptorUptrTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42331(clientIdentifier, completableMake, null));
        MediaAccountAdaptorUptrTask mediaAccountAdaptorUptrTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(mediaAccountAdaptorUptrTaskTakeTask, "takeTask(...)");
        return mediaAccountAdaptorUptrTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public MediaAccountAdaptorUptrTask getMediaAccount(AccountIdentityImpl identity) {
        kotlin.jvm.internal.l.g(identity, "identity");
        return handleMediaAccount(new C42341(identity, null));
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public IMediaAccountVectorTask getMediaAccounts() {
        IMediaAccountVectorTask.Completable completableMake = IMediaAccountVectorTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42351(completableMake, null));
        IMediaAccountVectorTask iMediaAccountVectorTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(iMediaAccountVectorTaskTakeTask, "takeTask(...)");
        return iMediaAccountVectorTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public UnitTask removeAccount(MediaAccountAdaptor iMediaAccount) {
        kotlin.jvm.internal.l.g(iMediaAccount, "iMediaAccount");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42371(iMediaAccount, completableMake, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public UnitTask saveAccount(MediaAccountAdaptor iMediaAccount, byte option) {
        kotlin.jvm.internal.l.g(iMediaAccount, "iMediaAccount");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42381(iMediaAccount, completableMake, option, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }
}
