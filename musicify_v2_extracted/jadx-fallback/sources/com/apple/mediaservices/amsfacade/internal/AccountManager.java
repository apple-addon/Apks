package com.apple.mediaservices.amsfacade.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0080@¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\bH\u0080@¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0080@¢\u0006\u0004\b\u000e\u0010\nJ\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getActiveAccount$app_fuseRelease", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveAccount", "getLocalAccount$app_fuseRelease", "getLocalAccount", "getActiveOrLocalAccount$app_fuseRelease", "getActiveOrLocalAccount", "account", "", "saveAccount$app_fuseRelease", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAccount", "removeAccount$app_fuseRelease", "removeAccount", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "Lcom/apple/mediaservices/amskit/accounts/AccountProvider;", "accountProvider$delegate", "Lai/k;", "getAccountProvider", "()Lcom/apple/mediaservices/amskit/accounts/AccountProvider;", "accountProvider", "", "getClientIdentifier", "()Ljava/lang/String;", "clientIdentifier", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountManager {
    public static final int $stable = 8;
    private final p020ai.k accountProvider$delegate;
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final com.apple.mediaservices.amskit.AndroidBundleInfo bundleInfo;

    public AccountManager(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "bundleInfo"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.amsKit = r2
            r1.bundleInfo = r3
            Ck.G r2 = new Ck.G
            r3 = 6
            r2.<init>(r1, r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.accountProvider$delegate = r2
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.accounts.AccountProvider a(com.apple.mediaservices.amsfacade.internal.AccountManager r0) {
            com.apple.mediaservices.amskit.accounts.AccountProvider r0 = accountProvider_delegate$lambda$0(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.accounts.AccountProvider accountProvider_delegate$lambda$0(com.apple.mediaservices.amsfacade.internal.AccountManager r1) {
            com.apple.mediaservices.amskit.accounts.AccountProvider r0 = new com.apple.mediaservices.amskit.accounts.AccountProvider
            com.apple.mediaservices.amskit.AMSKit r1 = r1.amsKit
            r0.<init>(r1)
            return r0
    }

    private final com.apple.mediaservices.amskit.accounts.AccountProvider getAccountProvider() {
            r0 = this;
            ai.k r0 = r0.accountProvider$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.accounts.AccountProvider r0 = (com.apple.mediaservices.amskit.accounts.AccountProvider) r0
            return r0
    }

    private final java.lang.String getClientIdentifier() {
            r1 = this;
            com.apple.mediaservices.amskit.AndroidBundleInfo r1 = r1.bundleInfo
            java.lang.String r1 = r1.getAccountClientIdentifier()
            java.lang.String r0 = "getAccountClientIdentifier(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.Object getActiveAccount$app_fuseRelease(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.MediaAccount> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.mediaservices.amsfacade.internal.AccountManager$getActiveAccount$1
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.mediaservices.amsfacade.internal.AccountManager$getActiveAccount$1 r0 = (com.apple.mediaservices.amsfacade.internal.AccountManager$getActiveAccount$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsfacade.internal.AccountManager$getActiveAccount$1 r0 = new com.apple.mediaservices.amsfacade.internal.AccountManager$getActiveAccount$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            goto L43
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            com.apple.mediaservices.amskit.accounts.AccountProvider r5 = r4.getAccountProvider()     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            java.lang.String r4 = r4.getClientIdentifier()     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            r0.label = r3     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            java.lang.Object r5 = r5.getActiveMediaAccount(r4, r0)     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            if (r5 != r1) goto L43
            return r1
        L43:
            com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            java.lang.Object r4 = r5.getOrNull()     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            com.apple.mediaservices.amskit.accounts.MediaAccount r4 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r4     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            return r4
        L4c:
            r4 = 0
            return r4
        L4e:
            r4 = move-exception
            throw r4
    }

    public final java.lang.Object getActiveOrLocalAccount$app_fuseRelease(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.MediaAccount> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.mediaservices.amsfacade.internal.AccountManager$getActiveOrLocalAccount$1
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.mediaservices.amsfacade.internal.AccountManager$getActiveOrLocalAccount$1 r0 = (com.apple.mediaservices.amsfacade.internal.AccountManager$getActiveOrLocalAccount$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsfacade.internal.AccountManager$getActiveOrLocalAccount$1 r0 = new com.apple.mediaservices.amsfacade.internal.AccountManager$getActiveOrLocalAccount$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            goto L43
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            com.apple.mediaservices.amskit.accounts.AccountProvider r5 = r4.getAccountProvider()     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            java.lang.String r4 = r4.getClientIdentifier()     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            r0.label = r3     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            java.lang.Object r5 = r5.getActiveOrLocalMediaAccount(r4, r0)     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            if (r5 != r1) goto L43
            return r1
        L43:
            com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            java.lang.Object r4 = r5.getOrNull()     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            com.apple.mediaservices.amskit.accounts.MediaAccount r4 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r4     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            return r4
        L4c:
            r4 = 0
            return r4
        L4e:
            r4 = move-exception
            throw r4
    }

    public final java.lang.Object getLocalAccount$app_fuseRelease(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.MediaAccount> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.mediaservices.amsfacade.internal.AccountManager$getLocalAccount$1
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.mediaservices.amsfacade.internal.AccountManager$getLocalAccount$1 r0 = (com.apple.mediaservices.amsfacade.internal.AccountManager$getLocalAccount$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsfacade.internal.AccountManager$getLocalAccount$1 r0 = new com.apple.mediaservices.amsfacade.internal.AccountManager$getLocalAccount$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            goto L43
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            com.apple.mediaservices.amskit.accounts.AccountProvider r5 = r4.getAccountProvider()     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            java.lang.String r4 = r4.getClientIdentifier()     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            r0.label = r3     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            java.lang.Object r5 = r5.getLocalMediaAccount(r4, r0)     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            if (r5 != r1) goto L43
            return r1
        L43:
            com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            java.lang.Object r4 = r5.getOrNull()     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            com.apple.mediaservices.amskit.accounts.MediaAccount r4 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r4     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> L4e
            return r4
        L4c:
            r4 = 0
            return r4
        L4e:
            r4 = move-exception
            throw r4
    }

    public final java.lang.Object removeAccount$app_fuseRelease(com.apple.mediaservices.amskit.accounts.MediaAccount r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.mediaservices.amsfacade.internal.AccountManager$removeAccount$1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amsfacade.internal.AccountManager$removeAccount$1 r0 = (com.apple.mediaservices.amsfacade.internal.AccountManager$removeAccount$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsfacade.internal.AccountManager$removeAccount$1 r0 = new com.apple.mediaservices.amsfacade.internal.AccountManager$removeAccount$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L3f
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            com.apple.mediaservices.amskit.accounts.AccountProvider r4 = r4.getAccountProvider()
            r0.label = r3
            java.lang.Object r6 = r4.removeAccount(r5, r0)
            if (r6 != r1) goto L3f
            return r1
        L3f:
            com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6
            r6.getOrThrow()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public final java.lang.Object saveAccount$app_fuseRelease(com.apple.mediaservices.amskit.accounts.MediaAccount r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            r7 = this;
            boolean r0 = r9 instanceof com.apple.mediaservices.amsfacade.internal.AccountManager$saveAccount$1
            if (r0 == 0) goto L14
            r0 = r9
            com.apple.mediaservices.amsfacade.internal.AccountManager$saveAccount$1 r0 = (com.apple.mediaservices.amsfacade.internal.AccountManager$saveAccount$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            com.apple.mediaservices.amsfacade.internal.AccountManager$saveAccount$1 r0 = new com.apple.mediaservices.amsfacade.internal.AccountManager$saveAccount$1
            r0.<init>(r7, r9)
            goto L12
        L1a:
            java.lang.Object r9 = r4.result
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            p020ai.r.b(r9)
            goto L45
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p020ai.r.b(r9)
            com.apple.mediaservices.amskit.accounts.AccountProvider r1 = r7.getAccountProvider()
            r4.label = r2
            r3 = 0
            r5 = 2
            r6 = 0
            r2 = r8
            java.lang.Object r9 = com.apple.mediaservices.amskit.accounts.IAccountProvider.saveAccount$default(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto L45
            return r0
        L45:
            com.apple.mediaservices.amskit.bindings.Expected r9 = (com.apple.mediaservices.amskit.bindings.Expected) r9
            r9.getOrThrow()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
