package com.apple.mediaservices.amskit.accounts;

import com.apple.android.music.library3.C12947Q0;
import com.apple.mediaservices.amskit.Subject;
import com.apple.mediaservices.amskit.bindings.accounts.AccountChangedSubjectImpl;
import com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p355Qj.InterfaceC4864g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;", "Lcom/apple/mediaservices/amskit/Subject;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "<init>", "()V", "data", "", "notify", "(Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;)V", "LQj/g;", "observe", "()LQj/g;", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;", "accountChangedSubjectImpl", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;", "getAccountChangedSubjectImpl$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;", "AccountChangedEvent", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountChangedSubject implements Subject<AccountChangedEvent> {
    private final AccountChangedSubjectImpl accountChangedSubjectImpl = new AccountChangedSubjectImpl();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\r\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "", "accountIdentifier", "", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentifier;", "accountChangedMetadata", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;)V", "getAccountIdentifier", "()Ljava/lang/String;", "getAccountChangedMetadata", "()Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class AccountChangedEvent {
        private final AccountChangedMetadata accountChangedMetadata;
        private final String accountIdentifier;

        public AccountChangedEvent(String accountIdentifier, AccountChangedMetadata accountChangedMetadata) {
            C19981l.m26525g(accountIdentifier, "accountIdentifier");
            C19981l.m26525g(accountChangedMetadata, "accountChangedMetadata");
            this.accountIdentifier = accountIdentifier;
            this.accountChangedMetadata = accountChangedMetadata;
        }

        public static /* synthetic */ AccountChangedEvent copy$default(AccountChangedEvent accountChangedEvent, String str, AccountChangedMetadata accountChangedMetadata, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = accountChangedEvent.accountIdentifier;
            }
            if ((i10 & 2) != 0) {
                accountChangedMetadata = accountChangedEvent.accountChangedMetadata;
            }
            return accountChangedEvent.copy(str, accountChangedMetadata);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccountIdentifier() {
            return this.accountIdentifier;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AccountChangedMetadata getAccountChangedMetadata() {
            return this.accountChangedMetadata;
        }

        public final AccountChangedEvent copy(String accountIdentifier, AccountChangedMetadata accountChangedMetadata) {
            C19981l.m26525g(accountIdentifier, "accountIdentifier");
            C19981l.m26525g(accountChangedMetadata, "accountChangedMetadata");
            return new AccountChangedEvent(accountIdentifier, accountChangedMetadata);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccountChangedEvent)) {
                return false;
            }
            AccountChangedEvent accountChangedEvent = (AccountChangedEvent) other;
            return C19981l.m26521c(this.accountIdentifier, accountChangedEvent.accountIdentifier) && C19981l.m26521c(this.accountChangedMetadata, accountChangedEvent.accountChangedMetadata);
        }

        public final AccountChangedMetadata getAccountChangedMetadata() {
            return this.accountChangedMetadata;
        }

        public final String getAccountIdentifier() {
            return this.accountIdentifier;
        }

        public int hashCode() {
            return this.accountChangedMetadata.hashCode() + (this.accountIdentifier.hashCode() * 31);
        }

        public String toString() {
            return "AccountChangedEvent(accountIdentifier=" + this.accountIdentifier + ", accountChangedMetadata=" + this.accountChangedMetadata + ')';
        }
    }

    /* JADX INFO: renamed from: getAccountChangedSubjectImpl$AMSKit_fullRelease, reason: from getter */
    public final AccountChangedSubjectImpl getAccountChangedSubjectImpl() {
        return this.accountChangedSubjectImpl;
    }

    @Override // com.apple.mediaservices.amskit.Subject
    public InterfaceC4864g<AccountChangedEvent> observe() {
        return C12947Q0.m16678h(new AccountChangedSubject$observe$$inlined$observeAsFlow$1(null, this));
    }

    @Override // com.apple.mediaservices.amskit.Subject
    public void notify(AccountChangedEvent data) {
        C19981l.m26525g(data, "data");
        String accountIdentifier = data.getAccountIdentifier();
        AccountChangedMetadata accountChangedMetadata = data.getAccountChangedMetadata();
        AccountProviderImpl.AccountChangedMetadata accountChangedMetadata2 = new AccountProviderImpl.AccountChangedMetadata();
        accountChangedMetadata2.type(accountChangedMetadata.getType().ordinal());
        accountChangedMetadata2.identity(accountChangedMetadata.getIdentity().getNative());
        this.accountChangedSubjectImpl.notify(accountIdentifier, accountChangedMetadata2);
    }
}
