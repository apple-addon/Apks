package com.apple.mediaservices.amskit.bindings.accounts;

import Ij.b;
import Pj.t;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.accounts.AccountChangedMetadata;
import com.apple.mediaservices.amskit.accounts.AccountChangedSubject;
import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$cb$1", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;", "call", "", "accountIdentifier", "", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentifier;", "accountChangedMetadata", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = BR.hideTitle)
public final class AccountProviderImplKt$observeAsFlow$1$cb$1 extends AccountProviderObserverCallback {
    final /* synthetic */ t<AccountChangedSubject.AccountChangedEvent> $$this$callbackFlow;

    /* JADX WARN: Multi-variable type inference failed */
    public AccountProviderImplKt$observeAsFlow$1$cb$1(t<? super AccountChangedSubject.AccountChangedEvent> tVar) {
        this.$$this$callbackFlow = tVar;
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback
    public void call(String accountIdentifier, AccountProviderImpl.AccountChangedMetadata accountChangedMetadata) {
        AccountChangedMetadata.Type type;
        l.g(accountIdentifier, "accountIdentifier");
        l.g(accountChangedMetadata, "accountChangedMetadata");
        int iType = accountChangedMetadata.type();
        if (iType == 0) {
            type = AccountChangedMetadata.Type.Added;
        } else if (iType == 1) {
            type = AccountChangedMetadata.Type.Modified;
        } else {
            if (iType != 2) {
                throw new IllegalStateException(("unknown AccountChangedMetadata enum value of " + iType).toString());
            }
            type = AccountChangedMetadata.Type.Removed;
        }
        b.i(this.$$this$callbackFlow, new AccountChangedSubject.AccountChangedEvent(accountIdentifier, new AccountChangedMetadata(type, new AccountIdentity(accountChangedMetadata.identity()))));
    }
}
