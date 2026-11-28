package com.apple.mediaservices.amskit.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;", "Lcom/apple/mediaservices/amskit/Subject;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "<init>", "()V", "data", "", "notify", "(Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;)V", "LQj/g;", "observe", "()LQj/g;", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;", "accountChangedSubjectImpl", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;", "getAccountChangedSubjectImpl$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;", "AccountChangedEvent", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountChangedSubject implements com.apple.mediaservices.amskit.Subject<com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent> {
    private final com.apple.mediaservices.amskit.bindings.accounts.AccountChangedSubjectImpl accountChangedSubjectImpl;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\r\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "", "accountIdentifier", "", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentifier;", "accountChangedMetadata", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;)V", "getAccountIdentifier", "()Ljava/lang/String;", "getAccountChangedMetadata", "()Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AccountChangedEvent {
        private final com.apple.mediaservices.amskit.accounts.AccountChangedMetadata accountChangedMetadata;
        private final java.lang.String accountIdentifier;

        public AccountChangedEvent(java.lang.String r2, com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r3) {
                r1 = this;
                java.lang.String r0 = "accountIdentifier"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "accountChangedMetadata"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.accountIdentifier = r2
                r1.accountChangedMetadata = r3
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent copy$default(com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent r0, java.lang.String r1, com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                java.lang.String r1 = r0.accountIdentifier
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r2 = r0.accountChangedMetadata
            Lc:
                com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent r0 = r0.copy(r1, r2)
                return r0
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.accountIdentifier
                return r0
        }

        public final com.apple.mediaservices.amskit.accounts.AccountChangedMetadata component2() {
                r0 = this;
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r0 = r0.accountChangedMetadata
                return r0
        }

        public final com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent copy(java.lang.String r1, com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r2) {
                r0 = this;
                java.lang.String r0 = "accountIdentifier"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "accountChangedMetadata"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent r0 = new com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent
                r0.<init>(r1, r2)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent r5 = (com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent) r5
                java.lang.String r1 = r4.accountIdentifier
                java.lang.String r3 = r5.accountIdentifier
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r4 = r4.accountChangedMetadata
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r5 = r5.accountChangedMetadata
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final com.apple.mediaservices.amskit.accounts.AccountChangedMetadata getAccountChangedMetadata() {
                r0 = this;
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r0 = r0.accountChangedMetadata
                return r0
        }

        public final java.lang.String getAccountIdentifier() {
                r0 = this;
                java.lang.String r0 = r0.accountIdentifier
                return r0
        }

        public int hashCode() {
                r1 = this;
                java.lang.String r0 = r1.accountIdentifier
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r1 = r1.accountChangedMetadata
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AccountChangedEvent(accountIdentifier="
                r0.<init>(r1)
                java.lang.String r1 = r2.accountIdentifier
                r0.append(r1)
                java.lang.String r1 = ", accountChangedMetadata="
                r0.append(r1)
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r2 = r2.accountChangedMetadata
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public AccountChangedSubject() {
            r1 = this;
            r1.<init>()
            com.apple.mediaservices.amskit.bindings.accounts.AccountChangedSubjectImpl r0 = new com.apple.mediaservices.amskit.bindings.accounts.AccountChangedSubjectImpl
            r0.<init>()
            r1.accountChangedSubjectImpl = r0
            return
    }

    public final com.apple.mediaservices.amskit.bindings.accounts.AccountChangedSubjectImpl getAccountChangedSubjectImpl$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.accounts.AccountChangedSubjectImpl r0 = r0.accountChangedSubjectImpl
            return r0
    }

    /* JADX INFO: renamed from: notify, reason: avoid collision after fix types in other method */
    public void notify2(com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent r4) {
            r3 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = r4.component1()
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r4 = r4.component2()
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl$AccountChangedMetadata r1 = new com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl$AccountChangedMetadata
            r1.<init>()
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r2 = r4.getType()
            int r2 = r2.ordinal()
            r1.type(r2)
            com.apple.mediaservices.amskit.accounts.AccountIdentity r4 = r4.getIdentity()
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r4 = r4.getNative$AMSKit_fullRelease()
            r1.identity(r4)
            com.apple.mediaservices.amskit.bindings.accounts.AccountChangedSubjectImpl r3 = r3.accountChangedSubjectImpl
            r3.notify(r0, r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.Subject
    public /* bridge */ /* synthetic */ void notify(com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent r1) {
            r0 = this;
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent r1 = (com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent) r1
            r0.notify2(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.Subject
    public Qj.InterfaceC1832g<com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent> observe() {
            r2 = this;
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1 r0 = new com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1
            r1 = 0
            r0.<init>(r1, r2)
            Qj.b r2 = com.apple.android.music.library3.Q0.h(r0)
            return r2
    }
}
