package com.apple.android.music.storeapi.stores;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u00012\u00020\u0002:\u0002()B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\fH\u0016J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\fH\u0016J\u000f\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010 \u001a\u00020\u0012H\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016J\b\u0010!\u001a\u00020\u000fH\u0016J\b\u0010\"\u001a\u00020\u0006H\u0016J\u0010\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006H\u0017J\u0010\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006H\u0016J\b\u0010&\u001a\u00020\u0006H\u0016J\b\u0010'\u001a\u00020\u0006H\u0016R\u0018\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\r¨\u0006*"}, d2 = {"Lcom/apple/android/music/storeapi/stores/AccountStore;", "Lcom/apple/android/music/storeapi/stores/BaseStore;", "Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "store", "Lcom/apple/android/music/storeapi/stores/AccountStore$AccountTable;", "signedOutDsid", "", "Ljava/lang/Long;", "existsJsonPreferenceFile", "", "loadJsonPreferenceFile", "saveJsonPreferenceFile", "", "clearJsonPreferenceFile", "runMigration", "accounts", "", "Lcom/apple/android/music/storeapi/model/Account;", "account", "dsid", "addAccount", "setSignedOutDsid", "()Ljava/lang/Long;", "removeAccount", "activeAccount", "markActive", "clearActive", "isLoggedIn", "userEmail", "userName", "storeFrontId", "userInitials", "userFirstName", "userLastName", "Errors", "AccountTable", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountStore extends com.apple.android.music.storeapi.stores.BaseStore implements com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface {
    private final java.lang.String TAG;
    private java.lang.Long signedOutDsid;
    private com.apple.android.music.storeapi.stores.AccountStore.AccountTable store;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/apple/android/music/storeapi/stores/AccountStore$AccountTable;", "", "<init>", "()V", "accounts", "Ljava/util/ArrayList;", "Lcom/apple/android/music/storeapi/model/Account;", "Lkotlin/collections/ArrayList;", "getAccounts", "()Ljava/util/ArrayList;", "setAccounts", "(Ljava/util/ArrayList;)V", "activeAccount", "", "getActiveAccount", "()Ljava/lang/Integer;", "setActiveAccount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AccountTable {
        private java.util.ArrayList<com.apple.android.music.storeapi.model.Account> accounts;
        private java.lang.Integer activeAccount;

        public AccountTable() {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.accounts = r0
                return
        }

        public final java.util.ArrayList<com.apple.android.music.storeapi.model.Account> getAccounts() {
                r0 = this;
                java.util.ArrayList<com.apple.android.music.storeapi.model.Account> r0 = r0.accounts
                return r0
        }

        public final java.lang.Integer getActiveAccount() {
                r0 = this;
                java.lang.Integer r0 = r0.activeAccount
                return r0
        }

        public final void setAccounts(java.util.ArrayList<com.apple.android.music.storeapi.model.Account> r2) {
                r1 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.accounts = r2
                return
        }

        public final void setActiveAccount(java.lang.Integer r1) {
                r0 = this;
                r0.activeAccount = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/storeapi/stores/AccountStore$Errors;", "", "<init>", "(Ljava/lang/String;I)V", "FileNotFound", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Errors extends java.lang.Enum<com.apple.android.music.storeapi.stores.AccountStore.Errors> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.storeapi.stores.AccountStore.Errors[] $VALUES = null;
        public static final com.apple.android.music.storeapi.stores.AccountStore.Errors FileNotFound = null;

        private static final /* synthetic */ com.apple.android.music.storeapi.stores.AccountStore.Errors[] $values() {
                com.apple.android.music.storeapi.stores.AccountStore$Errors r0 = com.apple.android.music.storeapi.stores.AccountStore.Errors.FileNotFound
                com.apple.android.music.storeapi.stores.AccountStore$Errors[] r0 = new com.apple.android.music.storeapi.stores.AccountStore.Errors[]{r0}
                return r0
        }

        static {
                com.apple.android.music.storeapi.stores.AccountStore$Errors r0 = new com.apple.android.music.storeapi.stores.AccountStore$Errors
                java.lang.String r1 = "FileNotFound"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.stores.AccountStore.Errors.FileNotFound = r0
                com.apple.android.music.storeapi.stores.AccountStore$Errors[] r0 = $values()
                com.apple.android.music.storeapi.stores.AccountStore.Errors.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.storeapi.stores.AccountStore.Errors.$ENTRIES = r0
                return
        }

        private Errors(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.storeapi.stores.AccountStore.Errors> getEntries() {
                hi.a r0 = com.apple.android.music.storeapi.stores.AccountStore.Errors.$ENTRIES
                return r0
        }

        public static com.apple.android.music.storeapi.stores.AccountStore.Errors valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.storeapi.stores.AccountStore$Errors> r0 = com.apple.android.music.storeapi.stores.AccountStore.Errors.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.storeapi.stores.AccountStore$Errors r1 = (com.apple.android.music.storeapi.stores.AccountStore.Errors) r1
                return r1
        }

        public static com.apple.android.music.storeapi.stores.AccountStore.Errors[] values() {
                com.apple.android.music.storeapi.stores.AccountStore$Errors[] r0 = com.apple.android.music.storeapi.stores.AccountStore.Errors.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.storeapi.stores.AccountStore$Errors[] r0 = (com.apple.android.music.storeapi.stores.AccountStore.Errors[]) r0
                return r0
        }
    }

    public AccountStore() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "AccountStore"
            r1.TAG = r0
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r0 = new com.apple.android.music.storeapi.stores.AccountStore$AccountTable
            r0.<init>()
            r1.store = r0
            r1.constructStore()
            return
    }

    public static /* synthetic */ boolean a(com.apple.android.music.storeapi.model.Account r0, com.apple.android.music.storeapi.model.Account r1) {
            boolean r0 = addAccount$lambda$8$lambda$6(r0, r1)
            return r0
    }

    private static final boolean addAccount$lambda$8$lambda$6(com.apple.android.music.storeapi.model.Account r2, com.apple.android.music.storeapi.model.Account r3) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r3, r0)
            long r0 = r3.getDsid()
            long r2 = r2.getDsid()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L13
            r2 = 1
            return r2
        L13:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized com.apple.android.music.storeapi.model.Account account(long r5) {
            r4 = this;
            monitor-enter(r4)
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r0 = r4.store     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.util.ArrayList r0 = r0.getAccounts()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
        Lb:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            if (r1 == 0) goto L25
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            r2 = r1
            com.apple.android.music.storeapi.model.Account r2 = (com.apple.android.music.storeapi.model.Account) r2     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            long r2 = r2.getDsid()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto Lb
            goto L26
        L21:
            r5 = move-exception
            goto L3c
        L23:
            r5 = move-exception
            goto L2a
        L25:
            r1 = 0
        L26:
            com.apple.android.music.storeapi.model.Account r1 = (com.apple.android.music.storeapi.model.Account) r1     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            monitor-exit(r4)
            return r1
        L2a:
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r6 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> L21
            java.lang.String r0 = r5.getLocalizedMessage()     // Catch: java.lang.Throwable -> L21
            java.lang.String r1 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.Throwable -> L21
            r6.<init>(r0, r5)     // Catch: java.lang.Throwable -> L21
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r6)     // Catch: java.lang.Throwable -> L21
            throw r5     // Catch: java.lang.Throwable -> L21
        L3c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L21
            throw r5
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized java.util.List<com.apple.android.music.storeapi.model.Account> accounts() {
            r4 = this;
            monitor-enter(r4)
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r0 = r4.store     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> Lb
            java.util.ArrayList r0 = r0.getAccounts()     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> Lb
            monitor-exit(r4)
            return r0
        L9:
            r0 = move-exception
            goto L1e
        Lb:
            r0 = move-exception
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r1 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> L9
            java.lang.String r2 = r0.getLocalizedMessage()     // Catch: java.lang.Throwable -> L9
            java.lang.String r3 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.Throwable -> L9
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L9
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r1)     // Catch: java.lang.Throwable -> L9
            throw r0     // Catch: java.lang.Throwable -> L9
        L1e:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L9
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized com.apple.android.music.storeapi.model.Account activeAccount() {
            r4 = this;
            monitor-enter(r4)
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r0 = r4.store     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            java.lang.Integer r0 = r0.getActiveAccount()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            if (r0 == 0) goto L1e
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r1 = r4.store     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            java.util.ArrayList r1 = r1.getAccounts()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            java.lang.Object r0 = p042bi.v.e0(r0, r1)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            com.apple.android.music.storeapi.model.Account r0 = (com.apple.android.music.storeapi.model.Account) r0     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            goto L1f
        L1a:
            r0 = move-exception
            goto L33
        L1c:
            r0 = move-exception
            goto L21
        L1e:
            r0 = 0
        L1f:
            monitor-exit(r4)
            return r0
        L21:
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r1 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> L1a
            java.lang.String r2 = r0.getLocalizedMessage()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.Throwable -> L1a
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L1a
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r1)     // Catch: java.lang.Throwable -> L1a
            throw r0     // Catch: java.lang.Throwable -> L1a
        L33:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1a
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized void addAccount(com.apple.android.music.storeapi.model.Account r4) {
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "account"
            kotlin.jvm.internal.l.g(r4, r0)     // Catch: java.lang.Throwable -> L42
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r0 = r3.store     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.util.ArrayList r0 = r0.getAccounts()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            I.E0 r1 = new I.E0     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r2 = 7
            r1.<init>(r4, r2)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            p042bi.s.K(r0, r1)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r4.toString()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r0 = r3.store     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.util.ArrayList r0 = r0.getAccounts()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r0.add(r4)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r4 = r3.store     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.util.ArrayList r0 = r4.getAccounts()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r1 = 0
        L2c:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            if (r2 == 0) goto L46
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            com.apple.android.music.storeapi.model.Account r2 = (com.apple.android.music.storeapi.model.Account) r2     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            boolean r2 = r2.getActive()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            if (r2 == 0) goto L3f
            goto L47
        L3f:
            int r1 = r1 + 1
            goto L2c
        L42:
            r4 = move-exception
            goto L6a
        L44:
            r4 = move-exception
            goto L58
        L46:
            r1 = -1
        L47:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r4.setActiveAccount(r0)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r4 = 0
            r3.signedOutDsid = r4     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r3.save()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            monitor-exit(r3)
            return
        L58:
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r0 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r4.getLocalizedMessage()     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.Throwable -> L42
            r0.<init>(r1, r4)     // Catch: java.lang.Throwable -> L42
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r0)     // Catch: java.lang.Throwable -> L42
            throw r4     // Catch: java.lang.Throwable -> L42
        L6a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L42
            throw r4
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized void clearActive() {
            r4 = this;
            monitor-enter(r4)
            com.apple.android.music.storeapi.model.Account r0 = r4.activeAccount()     // Catch: java.lang.Throwable -> Lc java.lang.Exception -> Le
            if (r0 == 0) goto L10
            r1 = 0
            r0.setActive(r1)     // Catch: java.lang.Throwable -> Lc java.lang.Exception -> Le
            goto L10
        Lc:
            r0 = move-exception
            goto L2f
        Le:
            r0 = move-exception
            goto L1d
        L10:
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r0 = r4.store     // Catch: java.lang.Throwable -> Lc java.lang.Exception -> Le
            r1 = 0
            r0.setActiveAccount(r1)     // Catch: java.lang.Throwable -> Lc java.lang.Exception -> Le
            r4.save()     // Catch: java.lang.Throwable -> Lc java.lang.Exception -> Le
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc java.lang.Exception -> Le
            monitor-exit(r4)
            return
        L1d:
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r1 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = r0.getLocalizedMessage()     // Catch: java.lang.Throwable -> Lc
            java.lang.String r3 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.Throwable -> Lc
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> Lc
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r1)     // Catch: java.lang.Throwable -> Lc
            throw r0     // Catch: java.lang.Throwable -> Lc
        L2f:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void clearJsonPreferenceFile() {
            r3 = this;
            lb.a r3 = Oc.c.h()
            java.io.File r3 = r3.i()
            java.io.File r0 = new java.io.File
            java.lang.Class<com.apple.android.music.storeapi.stores.AccountStore$AccountTable> r1 = com.apple.android.music.storeapi.stores.AccountStore.AccountTable.class
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            java.lang.String r1 = r1.i()
            if (r1 != 0) goto L1a
            java.lang.String r1 = "unknown"
        L1a:
            java.lang.String r2 = ".json"
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r3, r1)
            java.lang.Class<com.apple.android.music.storeapi.stores.AccountStore$AccountTable> r3 = com.apple.android.music.storeapi.stores.AccountStore.AccountTable.class
            monitor-enter(r3)
            r0.delete()     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r3)
            return
        L2b:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized long dsid() {
            r4 = this;
            monitor-enter(r4)
            com.apple.android.music.storeapi.model.Account r0 = r4.activeAccount()     // Catch: java.lang.Throwable -> Lc java.lang.Exception -> Le
            if (r0 == 0) goto L10
            long r0 = r0.getDsid()     // Catch: java.lang.Throwable -> Lc java.lang.Exception -> Le
            goto L12
        Lc:
            r0 = move-exception
            goto L26
        Le:
            r0 = move-exception
            goto L14
        L10:
            r0 = 0
        L12:
            monitor-exit(r4)
            return r0
        L14:
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r1 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = r0.getLocalizedMessage()     // Catch: java.lang.Throwable -> Lc
            java.lang.String r3 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.Throwable -> Lc
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> Lc
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r1)     // Catch: java.lang.Throwable -> Lc
            throw r0     // Catch: java.lang.Throwable -> Lc
        L26:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public boolean existsJsonPreferenceFile() {
            r3 = this;
            lb.a r3 = Oc.c.h()
            java.io.File r3 = r3.i()
            java.io.File r0 = new java.io.File
            java.lang.Class<com.apple.android.music.storeapi.stores.AccountStore$AccountTable> r1 = com.apple.android.music.storeapi.stores.AccountStore.AccountTable.class
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            java.lang.String r1 = r1.i()
            if (r1 != 0) goto L1a
            java.lang.String r1 = "unknown"
        L1a:
            java.lang.String r2 = ".json"
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r3, r1)
            jb.n r3 = p203jb.n.f61073a
            r3.getClass()
            r0.getAbsolutePath()
            java.lang.Class<com.apple.android.music.storeapi.stores.AccountStore$AccountTable> r3 = com.apple.android.music.storeapi.stores.AccountStore.AccountTable.class
            monitor-enter(r3)
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L34
            monitor-exit(r3)
            return r0
        L34:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized boolean isLoggedIn() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.dsid()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L12
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            monitor-exit(r4)
            return r0
        L10:
            r0 = move-exception
            goto L25
        L12:
            r0 = move-exception
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r1 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> L10
            java.lang.String r2 = r0.getLocalizedMessage()     // Catch: java.lang.Throwable -> L10
            java.lang.String r3 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.Throwable -> L10
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L10
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r1)     // Catch: java.lang.Throwable -> L10
            throw r0     // Catch: java.lang.Throwable -> L10
        L25:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L10
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public boolean loadJsonPreferenceFile() {
            r9 = this;
            java.lang.String r0 = "Content: "
            java.lang.Class<com.apple.android.music.storeapi.stores.AccountStore$AccountTable> r1 = com.apple.android.music.storeapi.stores.AccountStore.AccountTable.class
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]
            java.lang.reflect.Constructor r1 = r1.getDeclaredConstructor(r3)
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Object r1 = r1.newInstance(r3)
            lb.a r3 = Oc.c.h()
            java.io.File r3 = r3.i()
            java.io.File r4 = new java.io.File
            java.lang.Class<com.apple.android.music.storeapi.stores.AccountStore$AccountTable> r5 = com.apple.android.music.storeapi.stores.AccountStore.AccountTable.class
            kotlin.jvm.internal.H r6 = kotlin.jvm.internal.G.f62970a
            vi.d r5 = r6.b(r5)
            java.lang.String r5 = r5.i()
            if (r5 != 0) goto L2b
            java.lang.String r5 = "unknown"
        L2b:
            java.lang.String r6 = ".json"
            java.lang.String r5 = r5.concat(r6)
            r4.<init>(r3, r5)
            jb.n r3 = p203jb.n.f61073a
            r3.getClass()
            r4.getAbsolutePath()
            java.lang.Class<com.apple.android.music.storeapi.stores.AccountStore$AccountTable> r3 = com.apple.android.music.storeapi.stores.AccountStore.AccountTable.class
            monitor-enter(r3)
            boolean r5 = r4.exists()     // Catch: java.lang.Throwable -> L4b
            r6 = 1
            if (r5 != 0) goto L4d
            r4.getAbsolutePath()     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r3)
            goto L72
        L4b:
            r9 = move-exception
            goto Lae
        L4d:
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> La0
            java.lang.String r7 = "UTF_8"
            kotlin.jvm.internal.l.f(r5, r7)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> La0
            java.lang.String r5 = li.d.j(r4, r5)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> La0
            int r7 = r5.length()     // Catch: java.lang.Throwable -> L4b
            if (r7 != 0) goto L63
            r4.getAbsolutePath()     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r3)
            goto L72
        L63:
            com.google.gson.Gson r7 = p203jb.n.c()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L7a
            java.lang.Class<com.apple.android.music.storeapi.stores.AccountStore$AccountTable> r8 = com.apple.android.music.storeapi.stores.AccountStore.AccountTable.class
            java.lang.Object r0 = r7.fromJson(r5, r8)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L7a
            if (r0 != 0) goto L70
            goto L71
        L70:
            r1 = r0
        L71:
            monitor-exit(r3)
        L72:
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r1 = (com.apple.android.music.storeapi.stores.AccountStore.AccountTable) r1
            if (r1 == 0) goto L79
            r9.store = r1
            return r6
        L79:
            return r2
        L7a:
            r9 = move-exception
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L4b
            java.lang.String r2 = "Failed to parse JSON"
            r1.getClass()     // Catch: java.lang.Throwable -> L4b
            p203jb.n.d(r2, r9, r4, r6, r5)     // Catch: java.lang.Throwable -> L4b
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L4b
            java.lang.String r0 = r0.concat(r5)     // Catch: java.lang.Throwable -> L4b
            r1.<init>(r0, r9)     // Catch: java.lang.Throwable -> L4b
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Throwable -> L4b
            r0.recordException(r1)     // Catch: java.lang.Throwable -> L4b
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Throwable -> L4b
            r0.sendUnsentReports()     // Catch: java.lang.Throwable -> L4b
            E.a.e(r4)     // Catch: java.lang.Throwable -> L4b
            throw r9     // Catch: java.lang.Throwable -> L4b
        La0:
            r9 = move-exception
            jb.n r0 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = "Failed to read preferences file"
            r2 = 24
            p203jb.n.e(r0, r1, r9, r4, r2)     // Catch: java.lang.Throwable -> L4b
            E.a.e(r4)     // Catch: java.lang.Throwable -> L4b
            throw r9     // Catch: java.lang.Throwable -> L4b
        Lae:
            monitor-exit(r3)
            throw r9
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized void markActive(com.apple.android.music.storeapi.model.Account r8) {
            r7 = this;
            r0 = 1
            monitor-enter(r7)
            java.lang.String r1 = "account"
            kotlin.jvm.internal.l.g(r8, r1)     // Catch: java.lang.Throwable -> L2d
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r1 = r7.store     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.util.ArrayList r1 = r1.getAccounts()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            r2 = 0
        L12:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r3 == 0) goto L31
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            com.apple.android.music.storeapi.model.Account r3 = (com.apple.android.music.storeapi.model.Account) r3     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            long r3 = r3.getDsid()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            long r5 = r8.getDsid()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L2b
            goto L32
        L2b:
            int r2 = r2 + r0
            goto L12
        L2d:
            r8 = move-exception
            goto L65
        L2f:
            r8 = move-exception
            goto L53
        L31:
            r2 = -1
        L32:
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r8 = r7.store     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.util.ArrayList r8 = r8.getAccounts()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.lang.Object r8 = p042bi.v.e0(r2, r8)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            com.apple.android.music.storeapi.model.Account r8 = (com.apple.android.music.storeapi.model.Account) r8     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r8 == 0) goto L4f
            r8.setActive(r0)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r8 = r7.store     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            r8.setActiveAccount(r0)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            r7.save()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
        L4f:
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            monitor-exit(r7)
            return
        L53:
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r0 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = r8.getLocalizedMessage()     // Catch: java.lang.Throwable -> L2d
            java.lang.String r2 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.Throwable -> L2d
            r0.<init>(r1, r8)     // Catch: java.lang.Throwable -> L2d
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r0)     // Catch: java.lang.Throwable -> L2d
            throw r8     // Catch: java.lang.Throwable -> L2d
        L65:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L2d
            throw r8
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized void removeAccount(com.apple.android.music.storeapi.model.Account r4) {
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "account"
            kotlin.jvm.internal.l.g(r4, r0)     // Catch: java.lang.Throwable -> L1f
            r4.toString()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r0 = r3.store     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
            java.util.ArrayList r0 = r0.getAccounts()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
            r0.remove(r4)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
            boolean r4 = r4.getActive()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
            if (r4 == 0) goto L23
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r4 = r3.store     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
            r0 = 0
            r4.setActiveAccount(r0)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
            goto L23
        L1f:
            r4 = move-exception
            goto L3c
        L21:
            r4 = move-exception
            goto L2a
        L23:
            r3.save()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
            monitor-exit(r3)
            return
        L2a:
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r0 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> L1f
            java.lang.String r1 = r4.getLocalizedMessage()     // Catch: java.lang.Throwable -> L1f
            java.lang.String r2 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.Throwable -> L1f
            r0.<init>(r1, r4)     // Catch: java.lang.Throwable -> L1f
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r0)     // Catch: java.lang.Throwable -> L1f
            throw r4     // Catch: java.lang.Throwable -> L1f
        L3c:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1f
            throw r4
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void runMigration() {
            r3 = this;
            com.apple.android.music.storeapi.stores.migrators.AccountStoreMigrator r0 = new com.apple.android.music.storeapi.stores.migrators.AccountStoreMigrator
            r0.<init>()
            java.util.ArrayList r0 = r0.convert()
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r1 = r3.store     // Catch: java.lang.Exception -> L36
            r1.setAccounts(r0)     // Catch: java.lang.Exception -> L36
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r3 = r3.store     // Catch: java.lang.Exception -> L36
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> L36
            r1 = 0
        L15:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Exception -> L36
            if (r2 == 0) goto L2b
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Exception -> L36
            com.apple.android.music.storeapi.model.Account r2 = (com.apple.android.music.storeapi.model.Account) r2     // Catch: java.lang.Exception -> L36
            boolean r2 = r2.getActive()     // Catch: java.lang.Exception -> L36
            if (r2 == 0) goto L28
            goto L2c
        L28:
            int r1 = r1 + 1
            goto L15
        L2b:
            r1 = -1
        L2c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> L36
            r3.setActiveAccount(r0)     // Catch: java.lang.Exception -> L36
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L36
            return
        L36:
            r3 = move-exception
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r0 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException
            java.lang.String r1 = r3.getLocalizedMessage()
            java.lang.String r2 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.<init>(r1, r3)
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r0)
            throw r3
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void saveJsonPreferenceFile() {
            r7 = this;
            com.apple.android.music.storeapi.stores.AccountStore$AccountTable r7 = r7.store
            lb.a r0 = Oc.c.h()
            java.io.File r0 = r0.i()
            java.lang.Class<com.apple.android.music.storeapi.stores.AccountStore$AccountTable> r1 = com.apple.android.music.storeapi.stores.AccountStore.AccountTable.class
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            java.lang.String r1 = r1.i()
            if (r1 != 0) goto L1a
            java.lang.String r1 = "unknown"
        L1a:
            java.lang.String r2 = ".json"
            java.lang.String r1 = r1.concat(r2)
            java.io.File r2 = new java.io.File
            r2.<init>(r0, r1)
            java.io.File r3 = new java.io.File
            java.lang.String r4 = ".tmp"
            java.lang.String r4 = A.c.d(r1, r4)
            r3.<init>(r0, r4)
            java.io.File r4 = new java.io.File
            java.lang.String r5 = ".bak"
            java.lang.String r1 = A.c.d(r1, r5)
            r4.<init>(r0, r1)
            jb.n r0 = p203jb.n.f61073a
            r0.getClass()
            r2.getAbsolutePath()
            java.lang.Class<com.apple.android.music.storeapi.stores.AccountStore$AccountTable> r0 = com.apple.android.music.storeapi.stores.AccountStore.AccountTable.class
            monitor-enter(r0)
            com.google.gson.Gson r1 = p203jb.n.c()     // Catch: java.lang.Throwable -> Laf
            java.lang.Class<com.apple.android.music.storeapi.stores.AccountStore$AccountTable> r5 = com.apple.android.music.storeapi.stores.AccountStore.AccountTable.class
            java.lang.String r7 = r1.toJson(r7, r5)     // Catch: java.lang.Throwable -> Laf
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> Lb8
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> Lb8
            kotlin.jvm.internal.l.d(r7)     // Catch: java.lang.Throwable -> Lb1
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r6 = "UTF_8"
            kotlin.jvm.internal.l.f(r5, r6)     // Catch: java.lang.Throwable -> Lb1
            byte[] r7 = r7.getBytes(r5)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r5 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r7, r5)     // Catch: java.lang.Throwable -> Lb1
            r1.write(r7)     // Catch: java.lang.Throwable -> Lb1
            java.io.FileDescriptor r7 = r1.getFD()     // Catch: java.lang.Throwable -> Lb1
            r7.sync()     // Catch: java.lang.Throwable -> Lb1
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lb1
            r1.close()     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> Lb8
            boolean r7 = r2.exists()     // Catch: java.lang.Throwable -> L87
            if (r7 == 0) goto L89
            p203jb.n.b(r2, r4)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> L87
            goto L89
        L81:
            jb.n r7 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L87
            r7.getClass()     // Catch: java.lang.Throwable -> L87
            goto L89
        L87:
            r7 = move-exception
            goto Lc6
        L89:
            jb.n r7 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L92
            r7.getClass()     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L92
            p203jb.n.a(r3, r2)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L92
            goto L9f
        L92:
            r7 = move-exception
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L87
            java.lang.String r2 = "Atomic move failed"
            r4 = 16
            p203jb.n.e(r1, r2, r7, r3, r4)     // Catch: java.lang.Throwable -> L87
            E.a.e(r3)     // Catch: java.lang.Throwable -> L87
        L9f:
            jb.n r7 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> Laf
            r7.getClass()     // Catch: java.lang.Throwable -> Laf
            java.nio.file.Path r7 = r3.toPath()     // Catch: java.lang.Throwable -> Laf
            java.nio.file.Files.deleteIfExists(r7)     // Catch: java.lang.Throwable -> Laf
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Laf
            monitor-exit(r0)
            return
        Laf:
            r7 = move-exception
            goto Ld3
        Lb1:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> Lb3
        Lb3:
            r2 = move-exception
            Bd.c.g(r1, r7)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> Lb8
            throw r2     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> Lb8
        Lb8:
            r7 = move-exception
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L87
            java.lang.String r2 = "Failed to write temp file"
            r4 = 24
            p203jb.n.e(r1, r2, r7, r3, r4)     // Catch: java.lang.Throwable -> L87
            E.a.e(r3)     // Catch: java.lang.Throwable -> L87
            throw r7     // Catch: java.lang.Throwable -> L87
        Lc6:
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> Laf
            r1.getClass()     // Catch: java.lang.Throwable -> Laf
            java.nio.file.Path r1 = r3.toPath()     // Catch: java.lang.Throwable -> Laf
            java.nio.file.Files.deleteIfExists(r1)     // Catch: java.lang.Throwable -> Laf
            throw r7     // Catch: java.lang.Throwable -> Laf
        Ld3:
            monitor-exit(r0)
            throw r7
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public void setSignedOutDsid(long r2) {
            r1 = this;
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L9
            r1.signedOutDsid = r2     // Catch: java.lang.Exception -> L9
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L9
            return
        L9:
            r1 = move-exception
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r2 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException
            java.lang.String r3 = r1.getLocalizedMessage()
            java.lang.String r0 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            r2.<init>(r3, r1)
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r2)
            throw r1
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public boolean shouldSwapNameOrder() {
            r0 = this;
            boolean r0 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.DefaultImpls.shouldSwapNameOrder(r0)
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public boolean shouldSwapNameOrder(java.lang.String r1) {
            r0 = this;
            boolean r0 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.DefaultImpls.shouldSwapNameOrder(r0, r1)
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public java.lang.Long signedOutDsid() {
            r3 = this;
            java.lang.Long r3 = r3.signedOutDsid     // Catch: java.lang.Exception -> L3
            return r3
        L3:
            r3 = move-exception
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r0 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException
            java.lang.String r1 = r3.getLocalizedMessage()
            java.lang.String r2 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.<init>(r1, r3)
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r0)
            throw r3
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized java.lang.String userEmail() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.storeapi.model.Account r0 = r1.activeAccount()     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L10
            java.lang.String r0 = r0.getId()     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L12
            goto L10
        Le:
            r0 = move-exception
            goto L14
        L10:
            java.lang.String r0 = ""
        L12:
            monitor-exit(r1)
            return r0
        L14:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized java.lang.String userFirstName() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.storeapi.model.Account r0 = r1.activeAccount()     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L10
            java.lang.String r0 = r0.getFirstName()     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L12
            goto L10
        Le:
            r0 = move-exception
            goto L14
        L10:
            java.lang.String r0 = ""
        L12:
            monitor-exit(r1)
            return r0
        L14:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized java.lang.String userInitials(java.lang.String r6) {
            r5 = this;
            monitor-enter(r5)
            java.lang.String r0 = "storeFrontId"
            kotlin.jvm.internal.l.g(r6, r0)     // Catch: java.lang.Throwable -> L25
            com.apple.android.music.storeapi.model.Account r0 = r5.activeAccount()     // Catch: java.lang.Throwable -> L25
            boolean r6 = r5.shouldSwapNameOrder(r6)     // Catch: java.lang.Throwable -> L25
            r1 = 0
            r2 = 1
            r3 = 0
            if (r6 == 0) goto L49
            if (r0 == 0) goto L27
            java.lang.String r6 = r0.getLastName()     // Catch: java.lang.Throwable -> L25
            if (r6 == 0) goto L27
            java.lang.String r6 = r6.substring(r3, r2)     // Catch: java.lang.Throwable -> L25
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.l.f(r6, r4)     // Catch: java.lang.Throwable -> L25
            goto L28
        L25:
            r6 = move-exception
            goto L7e
        L27:
            r6 = r1
        L28:
            if (r0 == 0) goto L39
            java.lang.String r0 = r0.getFirstName()     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L39
            java.lang.String r1 = r0.substring(r3, r2)     // Catch: java.lang.Throwable -> L25
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.l.f(r1, r0)     // Catch: java.lang.Throwable -> L25
        L39:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L25
            r0.<init>()     // Catch: java.lang.Throwable -> L25
            r0.append(r6)     // Catch: java.lang.Throwable -> L25
            r0.append(r1)     // Catch: java.lang.Throwable -> L25
            java.lang.String r6 = r0.toString()     // Catch: java.lang.Throwable -> L25
            goto L7c
        L49:
            if (r0 == 0) goto L5b
            java.lang.String r6 = r0.getFirstName()     // Catch: java.lang.Throwable -> L25
            if (r6 == 0) goto L5b
            java.lang.String r6 = r6.substring(r3, r2)     // Catch: java.lang.Throwable -> L25
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.l.f(r6, r4)     // Catch: java.lang.Throwable -> L25
            goto L5c
        L5b:
            r6 = r1
        L5c:
            if (r0 == 0) goto L6d
            java.lang.String r0 = r0.getLastName()     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L6d
            java.lang.String r1 = r0.substring(r3, r2)     // Catch: java.lang.Throwable -> L25
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.l.f(r1, r0)     // Catch: java.lang.Throwable -> L25
        L6d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L25
            r0.<init>()     // Catch: java.lang.Throwable -> L25
            r0.append(r6)     // Catch: java.lang.Throwable -> L25
            r0.append(r1)     // Catch: java.lang.Throwable -> L25
            java.lang.String r6 = r0.toString()     // Catch: java.lang.Throwable -> L25
        L7c:
            monitor-exit(r5)
            return r6
        L7e:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L25
            throw r6
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized java.lang.String userLastName() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.storeapi.model.Account r0 = r1.activeAccount()     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L10
            java.lang.String r0 = r0.getLastName()     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L12
            goto L10
        Le:
            r0 = move-exception
            goto L14
        L10:
            java.lang.String r0 = ""
        L12:
            monitor-exit(r1)
            return r0
        L14:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized java.lang.String userName(java.lang.String r3) {
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = "storeFrontId"
            kotlin.jvm.internal.l.g(r3, r0)     // Catch: java.lang.Throwable -> L18
            com.apple.android.music.storeapi.model.Account r0 = r2.activeAccount()     // Catch: java.lang.Throwable -> L18
            boolean r3 = r2.shouldSwapNameOrder(r3)     // Catch: java.lang.Throwable -> L18
            r1 = 0
            if (r3 == 0) goto L31
            if (r0 == 0) goto L1a
            java.lang.String r3 = r0.getLastName()     // Catch: java.lang.Throwable -> L18
            goto L1b
        L18:
            r3 = move-exception
            goto L55
        L1a:
            r3 = r1
        L1b:
            if (r0 == 0) goto L21
            java.lang.String r1 = r0.getFirstName()     // Catch: java.lang.Throwable -> L18
        L21:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L18
            r0.<init>()     // Catch: java.lang.Throwable -> L18
            r0.append(r3)     // Catch: java.lang.Throwable -> L18
            r0.append(r1)     // Catch: java.lang.Throwable -> L18
            java.lang.String r3 = r0.toString()     // Catch: java.lang.Throwable -> L18
            goto L53
        L31:
            if (r0 == 0) goto L38
            java.lang.String r3 = r0.getFirstName()     // Catch: java.lang.Throwable -> L18
            goto L39
        L38:
            r3 = r1
        L39:
            if (r0 == 0) goto L3f
            java.lang.String r1 = r0.getLastName()     // Catch: java.lang.Throwable -> L18
        L3f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L18
            r0.<init>()     // Catch: java.lang.Throwable -> L18
            r0.append(r3)     // Catch: java.lang.Throwable -> L18
            java.lang.String r3 = " "
            r0.append(r3)     // Catch: java.lang.Throwable -> L18
            r0.append(r1)     // Catch: java.lang.Throwable -> L18
            java.lang.String r3 = r0.toString()     // Catch: java.lang.Throwable -> L18
        L53:
            monitor-exit(r2)
            return r3
        L55:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            throw r3
    }
}
