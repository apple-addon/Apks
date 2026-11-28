package com.apple.mediaservices.amskit.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u001bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\b\u001a\u00020\tH§@¢\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\r\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\b\u001a\u00020\tH§@¢\u0006\u0002\u0010\nJ\u001e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0011J\u001a\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00130\u0007H§@¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00072\u0006\u0010\r\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u000eJ&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00072\u0006\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0019H§@¢\u0006\u0002\u0010\u001aø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001cÀ\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "", "createMediaAccount", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "identity", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "getActiveMediaAccount", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "clientIdentifier", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCookieProvider", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "mediaAccount", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalMediaAccount", "getMediaAccount", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMediaAccounts", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAccount", "", "saveAccount", "option", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AccountSaveOption", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IAccountProvider {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;", "", "<init>", "(Ljava/lang/String;I)V", "Update", "Create", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum AccountSaveOption extends java.lang.Enum<com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption Create = null;
        public static final com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption Update = null;

        private static final /* synthetic */ com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption[] $values() {
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption r0 = com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.Update
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption r1 = com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.Create
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption[] r0 = new com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption[]{r0, r1}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption r0 = new com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption
                java.lang.String r1 = "Update"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.Update = r0
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption r0 = new com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption
                java.lang.String r1 = "Create"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.Create = r0
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption[] r0 = $values()
                com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.$ENTRIES = r0
                return
        }

        private AccountSaveOption(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption> r0 = com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption r1 = (com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption[] values() {
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption[] r0 = com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption[] r0 = (com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption[]) r0
                return r0
        }
    }

    static /* synthetic */ java.lang.Object saveAccount$default(com.apple.mediaservices.amskit.accounts.IAccountProvider r0, com.apple.mediaservices.amskit.accounts.MediaAccount r1, com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Ld
            r4 = r4 & 2
            if (r4 == 0) goto L8
            com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption r2 = com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.Update
        L8:
            java.lang.Object r0 = r0.saveAccount(r1, r2, r3)
            return r0
        Ld:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: saveAccount"
            r0.<init>(r1)
            throw r0
    }

    default com.apple.mediaservices.amskit.accounts.MediaAccount createMediaAccount(com.apple.mediaservices.amskit.accounts.AccountIdentity r3) {
            r2 = this;
            java.lang.String r2 = "identity"
            kotlin.jvm.internal.l.g(r3, r2)
            com.apple.mediaservices.amskit.accounts.MediaAccount r2 = new com.apple.mediaservices.amskit.accounts.MediaAccount
            r0 = 0
            r1 = 2
            r2.<init>(r3, r0, r1, r0)
            return r2
    }

    java.lang.Object getActiveMediaAccount(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r2);

    java.lang.Object getCookieProvider(com.apple.mediaservices.amskit.accounts.MediaAccount r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.ICookieProvider>> r2);

    java.lang.Object getLocalMediaAccount(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r2);

    java.lang.Object getMediaAccount(com.apple.mediaservices.amskit.accounts.AccountIdentity r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r2);

    java.lang.Object getMediaAccounts(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<java.util.List<com.apple.mediaservices.amskit.accounts.MediaAccount>>> r1);

    java.lang.Object removeAccount(com.apple.mediaservices.amskit.accounts.MediaAccount r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2);

    java.lang.Object saveAccount(com.apple.mediaservices.amskit.accounts.MediaAccount r1, com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r3);
}
