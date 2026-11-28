package com.apple.mediaservices.amskit.accounts;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.HTTPCookieProviderImplTask;
import com.apple.mediaservices.amskit.bindings.IMediaAccountVector;
import com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask;
import com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl;
import com.apple.mediaservices.amskit.bindings.accounts.CookieProvider;
import com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p298O4.C4368a;
import p355Qj.InterfaceC4864g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ \u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0087@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b\u0010\u0010\u000fJ\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\u0006\u0010\u0011\u001a\u00020\bH\u0097@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b\u0015\u0010\u000fJ \u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0097@¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0011\u001a\u00020\bH\u0097@¢\u0006\u0004\b\u0019\u0010\u0014J&\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0097@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u001e0\rH\u0097@¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010)\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountProvider;", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "identity", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "createMediaAccount", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "", "clientIdentifier", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "getActiveOrLocalMediaAccount", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveMediaAccount", "mediaAccount", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "getCookieProvider", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalMediaAccount", "getMediaAccount", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "removeAccount", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;", "option", "saveAccount", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getMediaAccounts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQj/g;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "observe", "()LQj/g;", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;", "getImpl", "()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;", "impl", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountProvider implements IAccountProvider {
    private final AMSKit amsKit;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IAccountProvider.AccountSaveOption.values().length];
            try {
                iArr[IAccountProvider.AccountSaveOption.Update.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IAccountProvider.AccountSaveOption.Create.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.AccountProvider$getCookieProvider$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.AccountProvider", m24904f = "AccountProvider.kt", m24905l = {34}, m24906m = "getCookieProvider")
    public static final class C157361 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C157361(Continuation<? super C157361> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AccountProvider.this.getCookieProvider(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.AccountProvider$getMediaAccounts$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.AccountProvider", m24904f = "AccountProvider.kt", m24905l = {66}, m24906m = "getMediaAccounts")
    public static final class C157371 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C157371(Continuation<? super C157371> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AccountProvider.this.getMediaAccounts(this);
        }
    }

    public AccountProvider(AMSKit amsKit) {
        C19981l.m26525g(amsKit, "amsKit");
        this.amsKit = amsKit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ICookieProvider getCookieProvider$lambda$0(HTTPCookieProviderImpl hTTPCookieProviderImpl) {
        C19981l.m26522d(hTTPCookieProviderImpl);
        return new CookieProvider(hTTPCookieProviderImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AccountProviderImpl getImpl() {
        AccountProviderImpl accountProvider$AMSKit_fullRelease = this.amsKit.getAccountProvider$AMSKit_fullRelease();
        C19981l.m26524f(accountProvider$AMSKit_fullRelease, "<get-accountProvider>(...)");
        return accountProvider$AMSKit_fullRelease;
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public MediaAccount createMediaAccount(AccountIdentity identity) {
        C19981l.m26525g(identity, "identity");
        return new MediaAccount(getImpl().createMediaAccount(identity.getNative()));
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public Object getActiveMediaAccount(String str, Continuation<? super Expected<MediaAccount>> continuation) {
        return AccountProviderKt.adapt(getImpl().getActiveMediaAccount(str), getImpl(), continuation);
    }

    public final Object getActiveOrLocalMediaAccount(String str, Continuation<? super Expected<MediaAccount>> continuation) {
        return AccountProviderKt.adapt(getImpl().getActiveOrLocalMediaAccount(str), getImpl(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public Object getCookieProvider(MediaAccount mediaAccount, Continuation<? super Expected<ICookieProvider>> continuation) {
        C157361 c157361;
        if (continuation instanceof C157361) {
            c157361 = (C157361) continuation;
            int i10 = c157361.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157361.label = i10 - Integer.MIN_VALUE;
            } else {
                c157361 = new C157361(continuation);
            }
        } else {
            c157361 = new C157361(continuation);
        }
        Object objAwait = c157361.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157361.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            HTTPCookieProviderImplTask cookieProvider = getImpl().getCookieProvider(mediaAccount.getInternal());
            AccountProviderImpl impl = getImpl();
            c157361.label = 1;
            objAwait = cookieProvider.await(impl, c157361);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new C4368a(4));
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public Object getLocalMediaAccount(String str, Continuation<? super Expected<MediaAccount>> continuation) {
        return AccountProviderKt.adapt(getImpl().getLocalMediaAccount(str), getImpl(), continuation);
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public Object getMediaAccount(AccountIdentity accountIdentity, Continuation<? super Expected<MediaAccount>> continuation) {
        return AccountProviderKt.adapt(getImpl().getMediaAccount(accountIdentity.getNative()), getImpl(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public Object getMediaAccounts(Continuation<? super Expected<List<MediaAccount>>> continuation) {
        C157371 c157371;
        if (continuation instanceof C157371) {
            c157371 = (C157371) continuation;
            int i10 = c157371.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157371.label = i10 - Integer.MIN_VALUE;
            } else {
                c157371 = new C157371(continuation);
            }
        } else {
            c157371 = new C157371(continuation);
        }
        Object objAwait = c157371.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157371.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            IMediaAccountVectorTask mediaAccounts = getImpl().getMediaAccounts();
            AccountProviderImpl impl = getImpl();
            c157371.label = 1;
            objAwait = mediaAccounts.await(impl, c157371);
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
            if (!(expected instanceof Expected.Failure)) {
                throw new C8537n();
            }
            return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
        }
        IMediaAccountVector iMediaAccountVector = (IMediaAccountVector) ((Expected.Success) expected).getValue();
        ArrayList arrayList = new ArrayList();
        long size = iMediaAccountVector.size();
        for (long j10 = 0; j10 < size; j10++) {
            MediaAccountAdaptor shared = iMediaAccountVector.toShared(j10);
            C19981l.m26522d(shared);
            arrayList.add(new MediaAccount(shared));
        }
        return Expected.INSTANCE.success(arrayList);
    }

    public final InterfaceC4864g<AccountChangedSubject.AccountChangedEvent> observe() {
        return C12947Q0.m16678h(new AccountProvider$observe$$inlined$observeAsFlow$1(null, this));
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public Object removeAccount(MediaAccount mediaAccount, Continuation<? super Expected<Unit>> continuation) {
        return getImpl().removeAccount(mediaAccount.getInternal()).await(getImpl(), continuation);
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public Object saveAccount(MediaAccount mediaAccount, IAccountProvider.AccountSaveOption accountSaveOption, Continuation<? super Expected<Unit>> continuation) {
        AppleMediaServicesCore.AccountSaveOption accountSaveOption2;
        int i10 = WhenMappings.$EnumSwitchMapping$0[accountSaveOption.ordinal()];
        if (i10 == 1) {
            accountSaveOption2 = AppleMediaServicesCore.AccountSaveOption.Update;
        } else {
            if (i10 != 2) {
                throw new C8537n();
            }
            accountSaveOption2 = AppleMediaServicesCore.AccountSaveOption.Create;
        }
        return getImpl().saveAccount(mediaAccount.getInternal(), accountSaveOption2.value).await(getImpl(), continuation);
    }
}
