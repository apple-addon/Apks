package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$cb$1", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;", "call", "", "accountIdentifier", "", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentifier;", "accountChangedMetadata", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 176)
public final class AccountProviderImplKt$observeAsFlow$1$cb$1 extends com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback {
    final /* synthetic */ Pj.t<com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent> $$this$callbackFlow;

    public AccountProviderImplKt$observeAsFlow$1$cb$1(Pj.t<? super com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent> r1) {
            r0 = this;
            r0.$$this$callbackFlow = r1
            r0.<init>()
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback
    public void call(java.lang.String r4, com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl.AccountChangedMetadata r5) {
            r3 = this;
            java.lang.String r0 = "accountIdentifier"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "accountChangedMetadata"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.type()
            if (r0 == 0) goto L34
            r1 = 1
            if (r0 == r1) goto L31
            r1 = 2
            if (r0 != r1) goto L19
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r0 = com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.Removed
            goto L36
        L19:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "unknown AccountChangedMetadata enum value of "
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L31:
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r0 = com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.Modified
            goto L36
        L34:
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r0 = com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.Added
        L36:
            com.apple.mediaservices.amskit.accounts.AccountIdentity r1 = new com.apple.mediaservices.amskit.accounts.AccountIdentity
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r5 = r5.identity()
            r1.<init>(r5)
            Pj.t<com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent> r3 = r3.$$this$callbackFlow
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent r5 = new com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r2 = new com.apple.mediaservices.amskit.accounts.AccountChangedMetadata
            r2.<init>(r0, r1)
            r5.<init>(r4, r2)
            Ij.b.i(r3, r5)
            return
    }
}
