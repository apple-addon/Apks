package com.apple.mediaservices.amskit.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H¦@¢\u0006\u0004\b\b\u0010\tJ,\u0010\u0011\u001a\u00020\u00072\n\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH¦@¢\u0006\u0004\b\u0011\u0010\u0012J\u001c\u0010\u0013\u001a\u00020\u00072\n\u0010\f\u001a\u00060\nj\u0002`\u000bH¦@¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00022\u0006\u0010\u0016\u001a\u00020\u0015H¦@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H¦@¢\u0006\u0004\b\u001b\u0010\u0019J(\u0010!\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u0017H¦@¢\u0006\u0004\b\u001f\u0010 J \u0010$\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\nH¦@¢\u0006\u0004\b\"\u0010#ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006%À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "", "", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getAccounts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "accounts", "", "saveNewAccount", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentifier;", "identifier", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "identity", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "changes", "updateAccount", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAccount", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lai/z;", "dsid", "Lcom/apple/mediaservices/amskit/accounts/Cookie;", "getCookieForAccount-4PLdz1A", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCookieForAccount", "removeAllCookieForAccount-4PLdz1A", "removeAllCookieForAccount", "key", "cookie", "addCookieForAccount-v3sQxsQ", "(JLjava/lang/String;Lcom/apple/mediaservices/amskit/accounts/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addCookieForAccount", "removeCookieForAccount-E0BElUM", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeCookieForAccount", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IBasicAccountProviderStorage {
    /* JADX INFO: renamed from: addCookieForAccount-v3sQxsQ, reason: not valid java name */
    java.lang.Object mo199addCookieForAccountv3sQxsQ(long r1, java.lang.String r3, com.apple.mediaservices.amskit.accounts.Cookie r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5);

    java.lang.Object getAccounts(kotlin.coroutines.Continuation<? super java.util.List<com.apple.mediaservices.amskit.accounts.MediaAccount>> r1);

    /* JADX INFO: renamed from: getCookieForAccount-4PLdz1A, reason: not valid java name */
    java.lang.Object mo200getCookieForAccount4PLdz1A(long r1, kotlin.coroutines.Continuation<? super java.util.List<com.apple.mediaservices.amskit.accounts.Cookie>> r3);

    java.lang.Object removeAccount(java.lang.String r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2);

    /* JADX INFO: renamed from: removeAllCookieForAccount-4PLdz1A, reason: not valid java name */
    java.lang.Object mo201removeAllCookieForAccount4PLdz1A(long r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r3);

    /* JADX INFO: renamed from: removeCookieForAccount-E0BElUM, reason: not valid java name */
    java.lang.Object mo202removeCookieForAccountE0BElUM(long r1, java.lang.String r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4);

    java.lang.Object saveNewAccount(com.apple.mediaservices.amskit.accounts.MediaAccount r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2);

    java.lang.Object updateAccount(java.lang.String r1, com.apple.mediaservices.amskit.accounts.AccountIdentity r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4);
}
