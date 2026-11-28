package com.apple.mediaservices.amsfacade.internal;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8534k;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.AccountProvider;
import com.apple.mediaservices.amskit.accounts.IAccountProvider;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bindings.Expected;
import fi.EnumC18475a;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0659G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0080@¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\bH\u0080@¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0080@¢\u0006\u0004\b\u000e\u0010\nJ\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m26487d2 = {"Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getActiveAccount$app_fuseRelease", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveAccount", "getLocalAccount$app_fuseRelease", "getLocalAccount", "getActiveOrLocalAccount$app_fuseRelease", "getActiveOrLocalAccount", "account", "", "saveAccount$app_fuseRelease", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAccount", "removeAccount$app_fuseRelease", "removeAccount", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "Lcom/apple/mediaservices/amskit/accounts/AccountProvider;", "accountProvider$delegate", "Lai/k;", "getAccountProvider", "()Lcom/apple/mediaservices/amskit/accounts/AccountProvider;", "accountProvider", "", "getClientIdentifier", "()Ljava/lang/String;", "clientIdentifier", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountManager {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: accountProvider$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k accountProvider;
    private final AMSKit amsKit;
    private final AndroidBundleInfo bundleInfo;

    public AccountManager(AMSKit amsKit, AndroidBundleInfo bundleInfo) {
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(bundleInfo, "bundleInfo");
        this.amsKit = amsKit;
        this.bundleInfo = bundleInfo;
        this.accountProvider = C8535l.m11031b(new C0659G(this, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccountProvider accountProvider_delegate$lambda$0(AccountManager accountManager) {
        return new AccountProvider(accountManager.amsKit);
    }

    private final AccountProvider getAccountProvider() {
        return (AccountProvider) this.accountProvider.getValue();
    }

    private final String getClientIdentifier() {
        String accountClientIdentifier = this.bundleInfo.getAccountClientIdentifier();
        C19981l.m26524f(accountClientIdentifier, "getAccountClientIdentifier(...)");
        return accountClientIdentifier;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getActiveAccount$app_fuseRelease(Continuation<? super MediaAccount> continuation) {
        AccountManager$getActiveAccount$1 accountManager$getActiveAccount$1;
        if (continuation instanceof AccountManager$getActiveAccount$1) {
            accountManager$getActiveAccount$1 = (AccountManager$getActiveAccount$1) continuation;
            int i10 = accountManager$getActiveAccount$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                accountManager$getActiveAccount$1.label = i10 - Integer.MIN_VALUE;
            } else {
                accountManager$getActiveAccount$1 = new AccountManager$getActiveAccount$1(this, continuation);
            }
        } else {
            accountManager$getActiveAccount$1 = new AccountManager$getActiveAccount$1(this, continuation);
        }
        Object activeMediaAccount = accountManager$getActiveAccount$1.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = accountManager$getActiveAccount$1.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(activeMediaAccount);
                AccountProvider accountProvider = getAccountProvider();
                String clientIdentifier = getClientIdentifier();
                accountManager$getActiveAccount$1.label = 1;
                activeMediaAccount = accountProvider.getActiveMediaAccount(clientIdentifier, accountManager$getActiveAccount$1);
                if (activeMediaAccount == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(activeMediaAccount);
            }
            return (MediaAccount) ((Expected) activeMediaAccount).getOrNull();
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getActiveOrLocalAccount$app_fuseRelease(Continuation<? super MediaAccount> continuation) {
        AccountManager$getActiveOrLocalAccount$1 accountManager$getActiveOrLocalAccount$1;
        if (continuation instanceof AccountManager$getActiveOrLocalAccount$1) {
            accountManager$getActiveOrLocalAccount$1 = (AccountManager$getActiveOrLocalAccount$1) continuation;
            int i10 = accountManager$getActiveOrLocalAccount$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                accountManager$getActiveOrLocalAccount$1.label = i10 - Integer.MIN_VALUE;
            } else {
                accountManager$getActiveOrLocalAccount$1 = new AccountManager$getActiveOrLocalAccount$1(this, continuation);
            }
        } else {
            accountManager$getActiveOrLocalAccount$1 = new AccountManager$getActiveOrLocalAccount$1(this, continuation);
        }
        Object activeOrLocalMediaAccount = accountManager$getActiveOrLocalAccount$1.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = accountManager$getActiveOrLocalAccount$1.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(activeOrLocalMediaAccount);
                AccountProvider accountProvider = getAccountProvider();
                String clientIdentifier = getClientIdentifier();
                accountManager$getActiveOrLocalAccount$1.label = 1;
                activeOrLocalMediaAccount = accountProvider.getActiveOrLocalMediaAccount(clientIdentifier, accountManager$getActiveOrLocalAccount$1);
                if (activeOrLocalMediaAccount == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(activeOrLocalMediaAccount);
            }
            return (MediaAccount) ((Expected) activeOrLocalMediaAccount).getOrNull();
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getLocalAccount$app_fuseRelease(Continuation<? super MediaAccount> continuation) {
        AccountManager$getLocalAccount$1 accountManager$getLocalAccount$1;
        if (continuation instanceof AccountManager$getLocalAccount$1) {
            accountManager$getLocalAccount$1 = (AccountManager$getLocalAccount$1) continuation;
            int i10 = accountManager$getLocalAccount$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                accountManager$getLocalAccount$1.label = i10 - Integer.MIN_VALUE;
            } else {
                accountManager$getLocalAccount$1 = new AccountManager$getLocalAccount$1(this, continuation);
            }
        } else {
            accountManager$getLocalAccount$1 = new AccountManager$getLocalAccount$1(this, continuation);
        }
        Object localMediaAccount = accountManager$getLocalAccount$1.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = accountManager$getLocalAccount$1.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(localMediaAccount);
                AccountProvider accountProvider = getAccountProvider();
                String clientIdentifier = getClientIdentifier();
                accountManager$getLocalAccount$1.label = 1;
                localMediaAccount = accountProvider.getLocalMediaAccount(clientIdentifier, accountManager$getLocalAccount$1);
                if (localMediaAccount == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(localMediaAccount);
            }
            return (MediaAccount) ((Expected) localMediaAccount).getOrNull();
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object removeAccount$app_fuseRelease(MediaAccount mediaAccount, Continuation<? super Unit> continuation) {
        AccountManager$removeAccount$1 accountManager$removeAccount$1;
        if (continuation instanceof AccountManager$removeAccount$1) {
            accountManager$removeAccount$1 = (AccountManager$removeAccount$1) continuation;
            int i10 = accountManager$removeAccount$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                accountManager$removeAccount$1.label = i10 - Integer.MIN_VALUE;
            } else {
                accountManager$removeAccount$1 = new AccountManager$removeAccount$1(this, continuation);
            }
        } else {
            accountManager$removeAccount$1 = new AccountManager$removeAccount$1(this, continuation);
        }
        Object objRemoveAccount = accountManager$removeAccount$1.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = accountManager$removeAccount$1.label;
        if (i11 == 0) {
            C8541r.m11034b(objRemoveAccount);
            AccountProvider accountProvider = getAccountProvider();
            accountManager$removeAccount$1.label = 1;
            objRemoveAccount = accountProvider.removeAccount(mediaAccount, accountManager$removeAccount$1);
            if (objRemoveAccount == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objRemoveAccount);
        }
        ((Expected) objRemoveAccount).getOrThrow();
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object saveAccount$app_fuseRelease(MediaAccount mediaAccount, Continuation<? super Unit> continuation) {
        AccountManager$saveAccount$1 accountManager$saveAccount$1;
        if (continuation instanceof AccountManager$saveAccount$1) {
            accountManager$saveAccount$1 = (AccountManager$saveAccount$1) continuation;
            int i10 = accountManager$saveAccount$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                accountManager$saveAccount$1.label = i10 - Integer.MIN_VALUE;
            } else {
                accountManager$saveAccount$1 = new AccountManager$saveAccount$1(this, continuation);
            }
        } else {
            accountManager$saveAccount$1 = new AccountManager$saveAccount$1(this, continuation);
        }
        AccountManager$saveAccount$1 accountManager$saveAccount$2 = accountManager$saveAccount$1;
        Object objSaveAccount$default = accountManager$saveAccount$2.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = accountManager$saveAccount$2.label;
        if (i11 == 0) {
            C8541r.m11034b(objSaveAccount$default);
            AccountProvider accountProvider = getAccountProvider();
            accountManager$saveAccount$2.label = 1;
            objSaveAccount$default = IAccountProvider.saveAccount$default(accountProvider, mediaAccount, null, accountManager$saveAccount$2, 2, null);
            if (objSaveAccount$default == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objSaveAccount$default);
        }
        ((Expected) objSaveAccount$default).getOrThrow();
        return Unit.f64582a;
    }
}
