package com.apple.mediaservices.amskit.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 -2\u00020\u0001:\u0002.-B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0082@¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0012\u0010\u0011J&\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0097@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00162\u0006\u0010\u0013\u001a\u00020\nH\u0097@¢\u0006\u0004\b\u001f\u0010\u0011J \u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0097@¢\u0006\u0004\b \u0010\u001dJ \u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00162\u0006\u0010\"\u001a\u00020!H\u0097@¢\u0006\u0004\b#\u0010$J\u001c\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0016H\u0097@¢\u0006\u0004\b%\u0010\fJ\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\u0006\u0010\u0013\u001a\u00020\nH\u0097@¢\u0006\u0004\b&\u0010\u0011J&\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0097@¢\u0006\u0004\b'\u0010\u0019R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "Lcom/apple/mediaservices/amskit/Subject;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "accountChangedSubject", "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "storage", "<init>", "(Lcom/apple/mediaservices/amskit/Subject;Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;)V", "", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getStoredAccounts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrInsertLocalAccount", "modifiedAccount", "", "updateLocalAccountStorefront", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOtherAccountsActiveState", "mediaAccount", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;", "option", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;", "updateAccountInternal", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "clientIdentifier", "getActiveMediaAccount", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "getCookieProvider", "getLocalMediaAccount", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "identity", "getMediaAccount", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMediaAccounts", "removeAccount", "saveAccount", "Lcom/apple/mediaservices/amskit/Subject;", "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "LZj/a;", "mutex", "LZj/a;", "Companion", "UpdateType", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BasicAccountProvider implements com.apple.mediaservices.amskit.accounts.IAccountProvider {
    public static final com.apple.mediaservices.amskit.accounts.BasicAccountProvider.Companion Companion = null;
    private final com.apple.mediaservices.amskit.Subject<com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent> accountChangedSubject;
    private final Zj.a mutex;
    private final com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage storage;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/AccountProviderOverride;", "storage", "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "accountChangedSubject", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.AccountProviderOverride make$default(com.apple.mediaservices.amskit.accounts.BasicAccountProvider.Companion r0, com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r1, com.apple.mediaservices.amskit.accounts.AccountChangedSubject r2, int r3, java.lang.Object r4) {
                r3 = r3 & 2
                if (r3 == 0) goto L9
                com.apple.mediaservices.amskit.accounts.AccountChangedSubject r2 = new com.apple.mediaservices.amskit.accounts.AccountChangedSubject
                r2.<init>()
            L9:
                com.apple.mediaservices.amskit.AccountProviderOverride r0 = r0.make(r1, r2)
                return r0
        }

        public final com.apple.mediaservices.amskit.AccountProviderOverride make(com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r2, com.apple.mediaservices.amskit.accounts.AccountChangedSubject r3) {
                r1 = this;
                java.lang.String r1 = "storage"
                kotlin.jvm.internal.l.g(r2, r1)
                java.lang.String r1 = "accountChangedSubject"
                kotlin.jvm.internal.l.g(r3, r1)
                com.apple.mediaservices.amskit.AccountProviderOverride r1 = new com.apple.mediaservices.amskit.AccountProviderOverride
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider
                r0.<init>(r3, r2)
                r1.<init>(r0, r3)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;", "", "<init>", "(Ljava/lang/String;I)V", "NewAccountSaved", "ExistingAccountUpdated", "NoChanges", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum UpdateType extends java.lang.Enum<com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType ExistingAccountUpdated = null;
        public static final com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType NewAccountSaved = null;
        public static final com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType NoChanges = null;

        private static final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType[] $values() {
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r0 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.NewAccountSaved
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.ExistingAccountUpdated
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r2 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.NoChanges
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType[] r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType
                java.lang.String r1 = "NewAccountSaved"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.NewAccountSaved = r0
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType
                java.lang.String r1 = "ExistingAccountUpdated"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.ExistingAccountUpdated = r0
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType
                java.lang.String r1 = "NoChanges"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.NoChanges = r0
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType[] r0 = $values()
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.$ENTRIES = r0
                return
        }

        private UpdateType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType> r0 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r1 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType[] values() {
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType[] r0 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType[] r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

        static {
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType[] r0 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r2 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.NewAccountSaved     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r3 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.ExistingAccountUpdated     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r3 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.NoChanges     // Catch: java.lang.NoSuchFieldError -> L22
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r4 = 3
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider.WhenMappings.$EnumSwitchMapping$0 = r0
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption[] r0 = com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption r3 = com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.Update     // Catch: java.lang.NoSuchFieldError -> L33
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption r1 = com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.Create     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider.WhenMappings.$EnumSwitchMapping$1 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getActiveMediaAccount$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {430, 55}, m = "getActiveMediaAccount$suspendImpl")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProvider this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProvider.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.getActiveMediaAccount$suspendImpl(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getCookieProvider$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {430}, m = "getCookieProvider$suspendImpl")
    public static final class C42071 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProvider this$0;

        public C42071(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42071> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.getCookieProvider$suspendImpl(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getLocalMediaAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {430, 73}, m = "getLocalMediaAccount$suspendImpl")
    public static final class C42081 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProvider this$0;

        public C42081(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42081> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.getLocalMediaAccount$suspendImpl(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getMediaAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {430, 80}, m = "getMediaAccount$suspendImpl")
    public static final class C42091 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProvider this$0;

        public C42091(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42091> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.getMediaAccount$suspendImpl(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getMediaAccounts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {430, 95}, m = "getMediaAccounts$suspendImpl")
    public static final class C42101 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProvider this$0;

        public C42101(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42101> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = r1.this$0
                java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.getMediaAccounts$suspendImpl(r2, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getOrInsertLocalAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {37, 45}, m = "getOrInsertLocalAccount")
    public static final class C42111 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProvider this$0;

        public C42111(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42111> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = r1.this$0
                java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.access$getOrInsertLocalAccount(r2, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getStoredAccounts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {29}, m = "getStoredAccounts")
    public static final class C42121 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProvider this$0;

        public C42121(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42121> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = r1.this$0
                java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.access$getStoredAccounts(r2, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$removeAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {430, 104, 118, 119}, m = "removeAccount$suspendImpl")
    public static final class C42131 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProvider this$0;

        public C42131(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42131> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.removeAccount$suspendImpl(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$saveAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {151}, m = "saveAccount$suspendImpl")
    public static final class C42141 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProvider this$0;

        public C42141(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42141> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.saveAccount$suspendImpl(r2, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateAccountInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {430, 232, 251, 292, 306, 307}, m = "updateAccountInternal")
    public static final class C42151 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProvider this$0;

        public C42151(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42151> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.access$updateAccountInternal(r2, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateLocalAccountStorefront$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {173, 190}, m = "updateLocalAccountStorefront")
    public static final class C42161 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProvider this$0;

        public C42161(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42161> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.access$updateLocalAccountStorefront(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateOtherAccountsActiveState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {199, 212}, m = "updateOtherAccountsActiveState")
    public static final class C42171 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.BasicAccountProvider this$0;

        public C42171(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42171> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.access$updateOtherAccountsActiveState(r2, r0, r1)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$Companion r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider.Companion = r0
            return
    }

    public BasicAccountProvider(com.apple.mediaservices.amskit.Subject<com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent> r2, com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r3) {
            r1 = this;
            java.lang.String r0 = "accountChangedSubject"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "storage"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.accountChangedSubject = r2
            r1.storage = r3
            Zj.c r2 = Zj.d.a()
            r1.mutex = r2
            return
    }

    public static final /* synthetic */ java.lang.Object access$getOrInsertLocalAccount(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.getOrInsertLocalAccount(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getStoredAccounts(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.getStoredAccounts(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$updateAccountInternal(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r0, com.apple.mediaservices.amskit.accounts.MediaAccount r1, com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.updateAccountInternal(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$updateLocalAccountStorefront(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r0, com.apple.mediaservices.amskit.accounts.MediaAccount r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.updateLocalAccountStorefront(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$updateOtherAccountsActiveState(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r0, com.apple.mediaservices.amskit.accounts.MediaAccount r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.updateOtherAccountsActiveState(r1, r2)
            return r0
    }

    public static java.lang.Object getActiveMediaAccount$suspendImpl(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r7, java.lang.String r8, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r9) {
            boolean r0 = r9 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProvider.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getActiveMediaAccount$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getActiveMediaAccount$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getActiveMediaAccount$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L50
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r7 = r0.L$1
            Zj.a r7 = (Zj.a) r7
            java.lang.Object r8 = r0.L$0
            java.lang.String r8 = (java.lang.String) r8
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L33
            goto L76
        L33:
            r8 = move-exception
            goto Laf
        L36:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3e:
            java.lang.Object r7 = r0.L$2
            Zj.a r7 = (Zj.a) r7
            java.lang.Object r8 = r0.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r2 = r0.L$0
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider) r2
            p020ai.r.b(r9)
            r9 = r7
            r7 = r2
            goto L64
        L50:
            p020ai.r.b(r9)
            Zj.a r9 = r7.mutex
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r4
            java.lang.Object r2 = r9.a(r0)
            if (r2 != r1) goto L64
            goto L72
        L64:
            r0.L$0 = r8     // Catch: java.lang.Throwable -> Lb1
            r0.L$1 = r9     // Catch: java.lang.Throwable -> Lb1
            r0.L$2 = r5     // Catch: java.lang.Throwable -> Lb1
            r0.label = r3     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r7 = r7.getStoredAccounts(r0)     // Catch: java.lang.Throwable -> Lb1
            if (r7 != r1) goto L73
        L72:
            return r1
        L73:
            r6 = r9
            r9 = r7
            r7 = r6
        L76:
            java.lang.Iterable r9 = (java.lang.Iterable) r9     // Catch: java.lang.Throwable -> L33
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L33
        L7c:
            boolean r0 = r9.hasNext()     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L96
            java.lang.Object r0 = r9.next()     // Catch: java.lang.Throwable -> L33
            r1 = r0
            com.apple.mediaservices.amskit.accounts.MediaAccount r1 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r1     // Catch: java.lang.Throwable -> L33
            boolean r2 = r1.getIsActive(r8)     // Catch: java.lang.Throwable -> L33
            if (r2 == 0) goto L7c
            boolean r1 = r1.getIsLocal()     // Catch: java.lang.Throwable -> L33
            if (r1 != 0) goto L7c
            goto L97
        L96:
            r0 = r5
        L97:
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r0     // Catch: java.lang.Throwable -> L33
            if (r0 != 0) goto La5
            com.apple.mediaservices.amskit.bindings.Expected$Companion r8 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L33
            com.apple.mediaservices.amskit.bindings.Expected r8 = r8.success(r5)     // Catch: java.lang.Throwable -> L33
            r7.b(r5)
            return r8
        La5:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r8 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L33
            com.apple.mediaservices.amskit.bindings.Expected r8 = r8.success(r0)     // Catch: java.lang.Throwable -> L33
            r7.b(r5)
            return r8
        Laf:
            r9 = r7
            goto Lb3
        Lb1:
            r7 = move-exception
            r8 = r7
        Lb3:
            r9.b(r5)
            throw r8
    }

    public static java.lang.Object getCookieProvider$suspendImpl(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r8, com.apple.mediaservices.amskit.accounts.MediaAccount r9, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.ICookieProvider>> r10) {
            boolean r0 = r10 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42071
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getCookieProvider$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42071) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getCookieProvider$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getCookieProvider$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r8 = r0.L$2
            Zj.a r8 = (Zj.a) r8
            java.lang.Object r9 = r0.L$1
            com.apple.mediaservices.amskit.accounts.MediaAccount r9 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r9
            java.lang.Object r0 = r0.L$0
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider) r0
            p020ai.r.b(r10)
            r10 = r8
            r8 = r0
            goto L51
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3d:
            p020ai.r.b(r10)
            Zj.a r10 = r8.mutex
            r0.L$0 = r8
            r0.L$1 = r9
            r0.L$2 = r10
            r0.label = r3
            java.lang.Object r0 = r10.a(r0)
            if (r0 != r1) goto L51
            return r1
        L51:
            r1 = 0
            com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider r2 = new com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider     // Catch: java.lang.Throwable -> L6e
            Zj.a r3 = r8.mutex     // Catch: java.lang.Throwable -> L6e
            com.apple.mediaservices.amskit.accounts.AccountIdentity r9 = r9.getIdentity()     // Catch: java.lang.Throwable -> L6e
            long r4 = r9.m198getDsidsVKNKU()     // Catch: java.lang.Throwable -> L6e
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r6 = r8.storage     // Catch: java.lang.Throwable -> L6e
            r7 = 0
            r2.<init>(r3, r4, r6, r7)     // Catch: java.lang.Throwable -> L6e
            com.apple.mediaservices.amskit.bindings.Expected$Companion r8 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L6e
            com.apple.mediaservices.amskit.bindings.Expected r8 = r8.success(r2)     // Catch: java.lang.Throwable -> L6e
            r10.b(r1)
            return r8
        L6e:
            r0 = move-exception
            r8 = r0
            r10.b(r1)
            throw r8
    }

    public static java.lang.Object getLocalMediaAccount$suspendImpl(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r6, java.lang.String r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r8) {
            boolean r7 = r8 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42081
            if (r7 == 0) goto L13
            r7 = r8
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getLocalMediaAccount$1 r7 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42081) r7
            int r0 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r7.label = r0
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getLocalMediaAccount$1 r7 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getLocalMediaAccount$1
            r7.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r7.result
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L47
            if (r1 == r3) goto L39
            if (r1 != r2) goto L31
            java.lang.Object r6 = r7.L$0
            Zj.a r6 = (Zj.a) r6
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L2f
            goto L69
        L2f:
            r7 = move-exception
            goto L75
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            java.lang.Object r6 = r7.L$1
            Zj.a r6 = (Zj.a) r6
            java.lang.Object r1 = r7.L$0
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider r1 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider) r1
            p020ai.r.b(r8)
            r8 = r6
            r6 = r1
            goto L59
        L47:
            p020ai.r.b(r8)
            Zj.a r8 = r6.mutex
            r7.L$0 = r6
            r7.L$1 = r8
            r7.label = r3
            java.lang.Object r1 = r8.a(r7)
            if (r1 != r0) goto L59
            goto L65
        L59:
            r7.L$0 = r8     // Catch: java.lang.Throwable -> L77
            r7.L$1 = r4     // Catch: java.lang.Throwable -> L77
            r7.label = r2     // Catch: java.lang.Throwable -> L77
            java.lang.Object r6 = r6.getOrInsertLocalAccount(r7)     // Catch: java.lang.Throwable -> L77
            if (r6 != r0) goto L66
        L65:
            return r0
        L66:
            r5 = r8
            r8 = r6
            r6 = r5
        L69:
            com.apple.mediaservices.amskit.accounts.MediaAccount r8 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r8     // Catch: java.lang.Throwable -> L2f
            com.apple.mediaservices.amskit.bindings.Expected$Companion r7 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L2f
            com.apple.mediaservices.amskit.bindings.Expected r7 = r7.success(r8)     // Catch: java.lang.Throwable -> L2f
            r6.b(r4)
            return r7
        L75:
            r8 = r6
            goto L79
        L77:
            r6 = move-exception
            r7 = r6
        L79:
            r8.b(r4)
            throw r7
    }

    public static java.lang.Object getMediaAccount$suspendImpl(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r7, com.apple.mediaservices.amskit.accounts.AccountIdentity r8, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r9) {
            boolean r0 = r9 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42091
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getMediaAccount$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42091) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getMediaAccount$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getMediaAccount$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L50
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r7 = r0.L$1
            Zj.a r7 = (Zj.a) r7
            java.lang.Object r8 = r0.L$0
            com.apple.mediaservices.amskit.accounts.AccountIdentity r8 = (com.apple.mediaservices.amskit.accounts.AccountIdentity) r8
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L33
            goto L76
        L33:
            r8 = move-exception
            goto La6
        L36:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3e:
            java.lang.Object r7 = r0.L$2
            Zj.a r7 = (Zj.a) r7
            java.lang.Object r8 = r0.L$1
            com.apple.mediaservices.amskit.accounts.AccountIdentity r8 = (com.apple.mediaservices.amskit.accounts.AccountIdentity) r8
            java.lang.Object r2 = r0.L$0
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider) r2
            p020ai.r.b(r9)
            r9 = r7
            r7 = r2
            goto L64
        L50:
            p020ai.r.b(r9)
            Zj.a r9 = r7.mutex
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r4
            java.lang.Object r2 = r9.a(r0)
            if (r2 != r1) goto L64
            goto L72
        L64:
            r0.L$0 = r8     // Catch: java.lang.Throwable -> La8
            r0.L$1 = r9     // Catch: java.lang.Throwable -> La8
            r0.L$2 = r5     // Catch: java.lang.Throwable -> La8
            r0.label = r3     // Catch: java.lang.Throwable -> La8
            java.lang.Object r7 = r7.getStoredAccounts(r0)     // Catch: java.lang.Throwable -> La8
            if (r7 != r1) goto L73
        L72:
            return r1
        L73:
            r6 = r9
            r9 = r7
            r7 = r6
        L76:
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Throwable -> L33
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L33
        L7c:
            boolean r0 = r9.hasNext()     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L90
            java.lang.Object r0 = r9.next()     // Catch: java.lang.Throwable -> L33
            r1 = r0
            com.apple.mediaservices.amskit.accounts.MediaAccount r1 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r1     // Catch: java.lang.Throwable -> L33
            boolean r1 = r1.equals(r8)     // Catch: java.lang.Throwable -> L33
            if (r1 == 0) goto L7c
            goto L91
        L90:
            r0 = r5
        L91:
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r0     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L9c
            com.apple.mediaservices.amskit.bindings.Expected$Companion r8 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L33
            com.apple.mediaservices.amskit.bindings.Expected r8 = r8.success(r0)     // Catch: java.lang.Throwable -> L33
            goto La2
        L9c:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r8 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L33
            com.apple.mediaservices.amskit.bindings.Expected r8 = r8.success(r5)     // Catch: java.lang.Throwable -> L33
        La2:
            r7.b(r5)
            return r8
        La6:
            r9 = r7
            goto Laa
        La8:
            r7 = move-exception
            r8 = r7
        Laa:
            r9.b(r5)
            throw r8
    }

    public static java.lang.Object getMediaAccounts$suspendImpl(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<java.util.List<com.apple.mediaservices.amskit.accounts.MediaAccount>>> r8) {
            boolean r0 = r8 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42101
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getMediaAccounts$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42101) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getMediaAccounts$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getMediaAccounts$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L47
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r7 = r0.L$0
            Zj.a r7 = (Zj.a) r7
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L2f
            goto L69
        L2f:
            r8 = move-exception
            goto L95
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            java.lang.Object r7 = r0.L$1
            Zj.a r7 = (Zj.a) r7
            java.lang.Object r2 = r0.L$0
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider) r2
            p020ai.r.b(r8)
            r8 = r7
            r7 = r2
            goto L59
        L47:
            p020ai.r.b(r8)
            Zj.a r8 = r7.mutex
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r2 = r8.a(r0)
            if (r2 != r1) goto L59
            goto L65
        L59:
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L99
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L99
            r0.label = r3     // Catch: java.lang.Throwable -> L99
            java.lang.Object r7 = r7.getStoredAccounts(r0)     // Catch: java.lang.Throwable -> L99
            if (r7 != r1) goto L66
        L65:
            return r1
        L66:
            r6 = r8
            r8 = r7
            r7 = r6
        L69:
            java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L2f
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2f
            r0.<init>()     // Catch: java.lang.Throwable -> L2f
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L2f
        L74:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Throwable -> L2f
            if (r1 == 0) goto L8b
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Throwable -> L2f
            r2 = r1
            com.apple.mediaservices.amskit.accounts.MediaAccount r2 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r2     // Catch: java.lang.Throwable -> L2f
            boolean r2 = r2.getIsLocal()     // Catch: java.lang.Throwable -> L2f
            if (r2 != 0) goto L74
            r0.add(r1)     // Catch: java.lang.Throwable -> L2f
            goto L74
        L8b:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r8 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L2f
            com.apple.mediaservices.amskit.bindings.Expected r8 = r8.success(r0)     // Catch: java.lang.Throwable -> L2f
            r7.b(r5)
            return r8
        L95:
            r6 = r8
            r8 = r7
            r7 = r6
            goto L9a
        L99:
            r7 = move-exception
        L9a:
            r8.b(r5)
            throw r7
    }

    private final java.lang.Object getOrInsertLocalAccount(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.MediaAccount> r8) {
            r7 = this;
            boolean r0 = r8 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42111
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getOrInsertLocalAccount$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42111) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getOrInsertLocalAccount$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getOrInsertLocalAccount$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r7 = r0.L$1
            com.apple.mediaservices.amskit.accounts.MediaAccount r7 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r7
            java.lang.Object r0 = r0.L$0
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r0
            p020ai.r.b(r8)
            goto La2
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            p020ai.r.b(r8)
            goto L4b
        L3f:
            p020ai.r.b(r8)
            r0.label = r4
            java.lang.Object r8 = r7.getStoredAccounts(r0)
            if (r8 != r1) goto L4b
            goto L9f
        L4b:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L51:
            boolean r2 = r8.hasNext()
            r5 = 0
            if (r2 == 0) goto L66
            java.lang.Object r2 = r8.next()
            r6 = r2
            com.apple.mediaservices.amskit.accounts.MediaAccount r6 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r6
            boolean r6 = r6.getIsLocal()
            if (r6 == 0) goto L51
            goto L67
        L66:
            r2 = r5
        L67:
            com.apple.mediaservices.amskit.accounts.MediaAccount r2 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r2
            if (r2 != 0) goto La6
            com.apple.mediaservices.amskit.accounts.MediaAccount r8 = new com.apple.mediaservices.amskit.accounts.MediaAccount
            com.apple.mediaservices.amskit.accounts.AccountIdentity$Companion r2 = com.apple.mediaservices.amskit.accounts.AccountIdentity.Companion
            com.apple.mediaservices.amskit.accounts.AccountIdentity r2 = r2.local()
            r8.<init>(r2, r5, r3, r5)
            java.util.List r2 = com.apple.mediaservices.amskit.AndroidBundleInfo.getKnownClientIds()
            java.util.Iterator r2 = r2.iterator()
        L7e:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L91
            java.lang.Object r5 = r2.next()
            java.lang.String r5 = (java.lang.String) r5
            kotlin.jvm.internal.l.d(r5)
            r8.setIsLocal(r4, r5)
            goto L7e
        L91:
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r7 = r7.storage
            r0.L$0 = r8
            r0.L$1 = r8
            r0.label = r3
            java.lang.Object r7 = r7.saveNewAccount(r8, r0)
            if (r7 != r1) goto La0
        L9f:
            return r1
        La0:
            r7 = r8
            r0 = r7
        La2:
            r7.clearChanges()
            return r0
        La6:
            return r2
    }

    private final java.lang.Object getStoredAccounts(kotlin.coroutines.Continuation<? super java.util.List<com.apple.mediaservices.amskit.accounts.MediaAccount>> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42121
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getStoredAccounts$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42121) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getStoredAccounts$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getStoredAccounts$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r4 = r4.storage
            r0.label = r3
            java.lang.Object r5 = r4.getAccounts(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r4 = r5.iterator()
        L43:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L53
            java.lang.Object r0 = r4.next()
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r0
            r0.clearChanges()
            goto L43
        L53:
            return r5
    }

    public static java.lang.Object removeAccount$suspendImpl(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r20, com.apple.mediaservices.amskit.accounts.MediaAccount r21, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r22) {
            r0 = r20
            r1 = r22
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42131
            if (r2 == 0) goto L17
            r2 = r1
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$removeAccount$1 r2 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42131) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$removeAccount$1 r2 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$removeAccount$1
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.result
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            r9 = 0
            if (r4 == 0) goto L87
            if (r4 == r8) goto L75
            if (r4 == r7) goto L64
            if (r4 == r6) goto L4e
            if (r4 != r5) goto L46
            java.lang.Object r0 = r2.L$2
            r3 = r0
            Zj.a r3 = (Zj.a) r3
            java.lang.Object r0 = r2.L$1
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r0
            java.lang.Object r2 = r2.L$0
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider r2 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider) r2
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L43
            goto L132
        L43:
            r0 = move-exception
            goto L159
        L46:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4e:
            java.lang.Object r0 = r2.L$2
            r4 = r0
            Zj.a r4 = (Zj.a) r4
            java.lang.Object r0 = r2.L$1
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r0
            java.lang.Object r6 = r2.L$0
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider r6 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider) r6
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L60
            goto L117
        L60:
            r0 = move-exception
            r3 = r4
            goto L159
        L64:
            java.lang.Object r0 = r2.L$2
            r4 = r0
            Zj.a r4 = (Zj.a) r4
            java.lang.Object r0 = r2.L$1
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r0
            java.lang.Object r7 = r2.L$0
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider r7 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider) r7
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L60
            goto Lb5
        L75:
            java.lang.Object r0 = r2.L$2
            Zj.a r0 = (Zj.a) r0
            java.lang.Object r4 = r2.L$1
            com.apple.mediaservices.amskit.accounts.MediaAccount r4 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r4
            java.lang.Object r8 = r2.L$0
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider r8 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider) r8
            p020ai.r.b(r1)
            r1 = r0
            r0 = r8
            goto L9e
        L87:
            p020ai.r.b(r1)
            Zj.a r1 = r0.mutex
            r2.L$0 = r0
            r4 = r21
            r2.L$1 = r4
            r2.L$2 = r1
            r2.label = r8
            java.lang.Object r8 = r1.a(r2)
            if (r8 != r3) goto L9e
            goto L12f
        L9e:
            r2.L$0 = r0     // Catch: java.lang.Throwable -> L157
            r2.L$1 = r4     // Catch: java.lang.Throwable -> L157
            r2.L$2 = r1     // Catch: java.lang.Throwable -> L157
            r2.label = r7     // Catch: java.lang.Throwable -> L157
            java.lang.Object r7 = r0.getStoredAccounts(r2)     // Catch: java.lang.Throwable -> L157
            if (r7 != r3) goto Lae
            goto L12f
        Lae:
            r19 = r7
            r7 = r0
            r0 = r4
            r4 = r1
            r1 = r19
        Lb5:
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L60
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L60
        Lbb:
            boolean r8 = r1.hasNext()     // Catch: java.lang.Throwable -> L60
            if (r8 == 0) goto Lcf
            java.lang.Object r8 = r1.next()     // Catch: java.lang.Throwable -> L60
            r10 = r8
            com.apple.mediaservices.amskit.accounts.MediaAccount r10 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r10     // Catch: java.lang.Throwable -> L60
            boolean r10 = kotlin.jvm.internal.l.c(r10, r0)     // Catch: java.lang.Throwable -> L60
            if (r10 == 0) goto Lbb
            goto Ld0
        Lcf:
            r8 = r9
        Ld0:
            com.apple.mediaservices.amskit.accounts.MediaAccount r8 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r8     // Catch: java.lang.Throwable -> L60
            if (r8 != 0) goto L101
            com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L60
            com.apple.mediaservices.amskit.AMSException r10 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> L60
            com.apple.mediaservices.amskit.AMSException$ErrorCode r11 = com.apple.mediaservices.amskit.AMSException.ErrorCode.notFound     // Catch: java.lang.Throwable -> L60
            com.apple.mediaservices.amskit.AMSException$Category r12 = com.apple.mediaservices.amskit.AMSException.Category.Generic     // Catch: java.lang.Throwable -> L60
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L60
            r2.<init>()     // Catch: java.lang.Throwable -> L60
            java.lang.String r3 = "Attempting to delete a non-existent account. account = "
            r2.append(r3)     // Catch: java.lang.Throwable -> L60
            r2.append(r0)     // Catch: java.lang.Throwable -> L60
            java.lang.String r13 = r2.toString()     // Catch: java.lang.Throwable -> L60
            java.lang.String r14 = ""
            r15 = 0
            r16 = 0
            r17 = 48
            r18 = 0
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> L60
            com.apple.mediaservices.amskit.bindings.Expected r0 = r1.failure(r10)     // Catch: java.lang.Throwable -> L60
            r4.b(r9)
            return r0
        L101:
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r1 = r7.storage     // Catch: java.lang.Throwable -> L60
            java.lang.String r8 = r8.getIdentifier()     // Catch: java.lang.Throwable -> L60
            r2.L$0 = r7     // Catch: java.lang.Throwable -> L60
            r2.L$1 = r0     // Catch: java.lang.Throwable -> L60
            r2.L$2 = r4     // Catch: java.lang.Throwable -> L60
            r2.label = r6     // Catch: java.lang.Throwable -> L60
            java.lang.Object r1 = r1.removeAccount(r8, r2)     // Catch: java.lang.Throwable -> L60
            if (r1 != r3) goto L116
            goto L12f
        L116:
            r6 = r7
        L117:
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r1 = r6.storage     // Catch: java.lang.Throwable -> L60
            com.apple.mediaservices.amskit.accounts.AccountIdentity r7 = r0.getIdentity()     // Catch: java.lang.Throwable -> L60
            long r7 = r7.m198getDsidsVKNKU()     // Catch: java.lang.Throwable -> L60
            r2.L$0 = r6     // Catch: java.lang.Throwable -> L60
            r2.L$1 = r0     // Catch: java.lang.Throwable -> L60
            r2.L$2 = r4     // Catch: java.lang.Throwable -> L60
            r2.label = r5     // Catch: java.lang.Throwable -> L60
            java.lang.Object r1 = r1.mo201removeAllCookieForAccount4PLdz1A(r7, r2)     // Catch: java.lang.Throwable -> L60
            if (r1 != r3) goto L130
        L12f:
            return r3
        L130:
            r3 = r4
            r2 = r6
        L132:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L43
            r3.b(r9)
            com.apple.mediaservices.amskit.Subject<com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent> r2 = r2.accountChangedSubject
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent r3 = new com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent
            java.lang.String r4 = r0.getIdentifier()
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r5 = new com.apple.mediaservices.amskit.accounts.AccountChangedMetadata
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r6 = com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.Removed
            com.apple.mediaservices.amskit.accounts.AccountIdentity r0 = r0.getIdentity()
            r5.<init>(r6, r0)
            r3.<init>(r4, r5)
            r2.notify(r3)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.success(r1)
            return r0
        L157:
            r0 = move-exception
            r3 = r1
        L159:
            r3.b(r9)
            throw r0
    }

    public static java.lang.Object saveAccount$suspendImpl(com.apple.mediaservices.amskit.accounts.BasicAccountProvider r9, com.apple.mediaservices.amskit.accounts.MediaAccount r10, com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption r11, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r12) {
            boolean r0 = r12 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42141
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$saveAccount$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42141) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$saveAccount$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$saveAccount$1
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r9 = r0.L$1
            r10 = r9
            com.apple.mediaservices.amskit.accounts.MediaAccount r10 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r10
            java.lang.Object r9 = r0.L$0
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider r9 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider) r9
            p020ai.r.b(r12)
            goto L70
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            p020ai.r.b(r12)
            boolean r12 = r10.getIsLocal()
            if (r12 == 0) goto L63
            java.util.List r12 = r10.getActiveClients()
            boolean r12 = r12.isEmpty()
            if (r12 != 0) goto L63
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidAccountState
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Accounts
            r7 = 56
            r8 = 0
            java.lang.String r3 = "Account save failed, the account is a local account but it is an active state"
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
            return r9
        L63:
            r0.L$0 = r9
            r0.L$1 = r10
            r0.label = r3
            java.lang.Object r12 = r9.updateAccountInternal(r10, r11, r0)
            if (r12 != r1) goto L70
            return r1
        L70:
            com.apple.mediaservices.amskit.bindings.Expected r12 = (com.apple.mediaservices.amskit.bindings.Expected) r12
            boolean r11 = r12 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r11 == 0) goto Lc2
            com.apple.mediaservices.amskit.bindings.Expected$Success r12 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r12
            java.lang.Object r11 = r12.getValue()
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r11 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType) r11
            int[] r12 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.WhenMappings.$EnumSwitchMapping$0
            int r11 = r11.ordinal()
            r11 = r12[r11]
            if (r11 == r3) goto La0
            r12 = 2
            if (r11 == r12) goto L9d
            r9 = 3
            if (r11 != r9) goto L97
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            kotlin.Unit r10 = kotlin.Unit.f62964a
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.success(r10)
            return r9
        L97:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
        L9d:
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r11 = com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.Modified
            goto La2
        La0:
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r11 = com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.Added
        La2:
            com.apple.mediaservices.amskit.Subject<com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent> r9 = r9.accountChangedSubject
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent r12 = new com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent
            java.lang.String r0 = r10.getIdentifier()
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r1 = new com.apple.mediaservices.amskit.accounts.AccountChangedMetadata
            com.apple.mediaservices.amskit.accounts.AccountIdentity r10 = r10.getIdentity()
            r1.<init>(r11, r10)
            r12.<init>(r0, r1)
            r9.notify(r12)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            kotlin.Unit r10 = kotlin.Unit.f62964a
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.success(r10)
            return r9
        Lc2:
            boolean r9 = r12 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r9 == 0) goto Ld3
            com.apple.mediaservices.amskit.bindings.Expected$Failure r12 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r12
            com.apple.mediaservices.amskit.AMSException r9 = r12.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r10 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r9 = r10.failure(r9)
            return r9
        Ld3:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
    }

    private final java.lang.Object updateAccountInternal(com.apple.mediaservices.amskit.accounts.MediaAccount r22, com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption r23, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType>> r24) {
            r21 = this;
            r0 = r21
            r1 = r24
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42151
            if (r2 == 0) goto L17
            r2 = r1
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateAccountInternal$1 r2 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42151) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateAccountInternal$1 r2 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateAccountInternal$1
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.result
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 2
            r6 = 1
            r7 = 0
            switch(r4) {
                case 0: goto L96;
                case 1: goto L84;
                case 2: goto L74;
                case 3: goto L67;
                case 4: goto L56;
                case 5: goto L40;
                case 6: goto L30;
                default: goto L28;
            }
        L28:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L30:
            java.lang.Object r0 = r2.L$1
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType) r0
            java.lang.Object r2 = r2.L$0
            Zj.a r2 = (Zj.a) r2
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L3d
            goto L258
        L3d:
            r0 = move-exception
            goto L268
        L40:
            java.lang.Object r4 = r2.L$2
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r4 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType) r4
            java.lang.Object r5 = r2.L$1
            Zj.a r5 = (Zj.a) r5
            java.lang.Object r6 = r2.L$0
            com.apple.mediaservices.amskit.accounts.MediaAccount r6 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r6
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L53
            r1 = r4
            r4 = r5
            goto L246
        L53:
            r0 = move-exception
            goto L267
        L56:
            java.lang.Object r4 = r2.L$1
            Zj.a r4 = (Zj.a) r4
            java.lang.Object r5 = r2.L$0
            com.apple.mediaservices.amskit.accounts.MediaAccount r5 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r5
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L63
            goto L232
        L63:
            r0 = move-exception
            r2 = r4
            goto L268
        L67:
            java.lang.Object r4 = r2.L$1
            Zj.a r4 = (Zj.a) r4
            java.lang.Object r5 = r2.L$0
            com.apple.mediaservices.amskit.accounts.MediaAccount r5 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r5
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L63
            goto L108
        L74:
            java.lang.Object r4 = r2.L$2
            Zj.a r4 = (Zj.a) r4
            java.lang.Object r8 = r2.L$1
            com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption r8 = (com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption) r8
            java.lang.Object r9 = r2.L$0
            com.apple.mediaservices.amskit.accounts.MediaAccount r9 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r9
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L63
            goto Lc5
        L84:
            java.lang.Object r4 = r2.L$2
            Zj.a r4 = (Zj.a) r4
            java.lang.Object r8 = r2.L$1
            com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption r8 = (com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption) r8
            java.lang.Object r9 = r2.L$0
            com.apple.mediaservices.amskit.accounts.MediaAccount r9 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r9
            p020ai.r.b(r1)
            r1 = r4
            r4 = r9
            goto Laf
        L96:
            p020ai.r.b(r1)
            Zj.a r1 = r0.mutex
            r4 = r22
            r2.L$0 = r4
            r8 = r23
            r2.L$1 = r8
            r2.L$2 = r1
            r2.label = r6
            java.lang.Object r9 = r1.a(r2)
            if (r9 != r3) goto Laf
            goto L255
        Laf:
            r2.L$0 = r4     // Catch: java.lang.Throwable -> L265
            r2.L$1 = r8     // Catch: java.lang.Throwable -> L265
            r2.L$2 = r1     // Catch: java.lang.Throwable -> L265
            r2.label = r5     // Catch: java.lang.Throwable -> L265
            java.lang.Object r9 = r0.getStoredAccounts(r2)     // Catch: java.lang.Throwable -> L265
            if (r9 != r3) goto Lbf
            goto L255
        Lbf:
            r20 = r4
            r4 = r1
            r1 = r9
            r9 = r20
        Lc5:
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L63
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L63
        Lcb:
            boolean r10 = r1.hasNext()     // Catch: java.lang.Throwable -> L63
            if (r10 == 0) goto Ldf
            java.lang.Object r10 = r1.next()     // Catch: java.lang.Throwable -> L63
            r11 = r10
            com.apple.mediaservices.amskit.accounts.MediaAccount r11 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r11     // Catch: java.lang.Throwable -> L63
            boolean r11 = kotlin.jvm.internal.l.c(r11, r9)     // Catch: java.lang.Throwable -> L63
            if (r11 == 0) goto Lcb
            goto Le0
        Ldf:
            r10 = r7
        Le0:
            com.apple.mediaservices.amskit.accounts.MediaAccount r10 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r10     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r9.takeModifiedProperties()     // Catch: java.lang.Throwable -> L63
            if (r10 != 0) goto L12f
            int[] r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.WhenMappings.$EnumSwitchMapping$1     // Catch: java.lang.Throwable -> L63
            int r8 = r8.ordinal()     // Catch: java.lang.Throwable -> L63
            r1 = r1[r8]     // Catch: java.lang.Throwable -> L63
            if (r1 == r6) goto L113
            if (r1 != r5) goto L10d
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r1 = r0.storage     // Catch: java.lang.Throwable -> L63
            r2.L$0 = r9     // Catch: java.lang.Throwable -> L63
            r2.L$1 = r4     // Catch: java.lang.Throwable -> L63
            r2.L$2 = r7     // Catch: java.lang.Throwable -> L63
            r5 = 3
            r2.label = r5     // Catch: java.lang.Throwable -> L63
            java.lang.Object r1 = r1.saveNewAccount(r9, r2)     // Catch: java.lang.Throwable -> L63
            if (r1 != r3) goto L107
            goto L255
        L107:
            r5 = r9
        L108:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.NewAccountSaved     // Catch: java.lang.Throwable -> L63
        L10a:
            r6 = r5
            goto L236
        L10d:
            ai.n r0 = new ai.n     // Catch: java.lang.Throwable -> L63
            r0.<init>()     // Catch: java.lang.Throwable -> L63
            throw r0     // Catch: java.lang.Throwable -> L63
        L113:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.AMSException r8 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.AMSException$ErrorCode r9 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mismatchAccount     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.AMSException$Category r10 = com.apple.mediaservices.amskit.AMSException.Category.Accounts     // Catch: java.lang.Throwable -> L63
            java.lang.String r11 = "Failed to update account because the account doesn't exist"
            r13 = 0
            r14 = 0
            r15 = 56
            r16 = 0
            r12 = 0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r8)     // Catch: java.lang.Throwable -> L63
            r4.b(r7)
            return r0
        L12f:
            java.lang.String r5 = r9.getIdentifier()     // Catch: java.lang.Throwable -> L63
            java.lang.String r6 = r10.getIdentifier()     // Catch: java.lang.Throwable -> L63
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)     // Catch: java.lang.Throwable -> L63
            if (r5 != 0) goto L18f
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.AMSException r11 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.AMSException$ErrorCode r12 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mismatchAccountIdentifier     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.AMSException$Category r13 = com.apple.mediaservices.amskit.AMSException.Category.Accounts     // Catch: java.lang.Throwable -> L63
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r1.<init>()     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = "Account save failed, the account identifier appears to have changed. expected "
            r1.append(r2)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = r10.getIdentifier()     // Catch: java.lang.Throwable -> L63
            r1.append(r2)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = " for identity "
            r1.append(r2)     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.accounts.AccountIdentity r2 = r10.getIdentity()     // Catch: java.lang.Throwable -> L63
            r1.append(r2)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = " but found "
            r1.append(r2)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = r9.getIdentifier()     // Catch: java.lang.Throwable -> L63
            r1.append(r2)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = " with identity "
            r1.append(r2)     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.accounts.AccountIdentity r2 = r9.getIdentity()     // Catch: java.lang.Throwable -> L63
            r1.append(r2)     // Catch: java.lang.Throwable -> L63
            java.lang.String r14 = r1.toString()     // Catch: java.lang.Throwable -> L63
            r16 = 0
            r17 = 0
            r18 = 56
            r19 = 0
            r15 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r11)     // Catch: java.lang.Throwable -> L63
            goto L1dc
        L18f:
            com.apple.mediaservices.amskit.accounts.AccountIdentity r5 = r9.getIdentity()     // Catch: java.lang.Throwable -> L63
            long r5 = r5.m198getDsidsVKNKU()     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.accounts.AccountIdentity r8 = r10.getIdentity()     // Catch: java.lang.Throwable -> L63
            long r11 = r8.m198getDsidsVKNKU()     // Catch: java.lang.Throwable -> L63
            int r5 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r5 == 0) goto L1e0
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.AMSException r11 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.AMSException$ErrorCode r12 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mismatchAccountDSID     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.AMSException$Category r13 = com.apple.mediaservices.amskit.AMSException.Category.Accounts     // Catch: java.lang.Throwable -> L63
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r1.<init>()     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = "Account save failed, the account DSID appears to have changed. expected "
            r1.append(r2)     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.accounts.AccountIdentity r2 = r10.getIdentity()     // Catch: java.lang.Throwable -> L63
            r1.append(r2)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = " but found identity "
            r1.append(r2)     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.accounts.AccountIdentity r2 = r10.getIdentity()     // Catch: java.lang.Throwable -> L63
            r1.append(r2)     // Catch: java.lang.Throwable -> L63
            java.lang.String r14 = r1.toString()     // Catch: java.lang.Throwable -> L63
            r16 = 0
            r17 = 0
            r18 = 56
            r19 = 0
            r15 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r11)     // Catch: java.lang.Throwable -> L63
        L1dc:
            r4.b(r7)
            return r0
        L1e0:
            boolean r5 = r1.isEmpty()     // Catch: java.lang.Throwable -> L63
            if (r5 == 0) goto L217
            com.apple.mediaservices.amskit.accounts.AccountIdentity r5 = r9.getIdentity()     // Catch: java.lang.Throwable -> L63
            java.lang.String r5 = r5.getUsername()     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.accounts.AccountIdentity r6 = r10.getIdentity()     // Catch: java.lang.Throwable -> L63
            java.lang.String r6 = r6.getUsername()     // Catch: java.lang.Throwable -> L63
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)     // Catch: java.lang.Throwable -> L63
            if (r5 == 0) goto L217
            com.apple.mediaservices.amskit.accounts.AccountIdentity r5 = r9.getIdentity()     // Catch: java.lang.Throwable -> L63
            java.lang.String r5 = r5.getAltDSID()     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.accounts.AccountIdentity r6 = r10.getIdentity()     // Catch: java.lang.Throwable -> L63
            java.lang.String r6 = r6.getAltDSID()     // Catch: java.lang.Throwable -> L63
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)     // Catch: java.lang.Throwable -> L63
            if (r5 != 0) goto L213
            goto L217
        L213:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.NoChanges     // Catch: java.lang.Throwable -> L63
            r6 = r9
            goto L236
        L217:
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r5 = r0.storage     // Catch: java.lang.Throwable -> L63
            java.lang.String r6 = r9.getIdentifier()     // Catch: java.lang.Throwable -> L63
            com.apple.mediaservices.amskit.accounts.AccountIdentity r8 = r9.getIdentity()     // Catch: java.lang.Throwable -> L63
            r2.L$0 = r9     // Catch: java.lang.Throwable -> L63
            r2.L$1 = r4     // Catch: java.lang.Throwable -> L63
            r2.L$2 = r7     // Catch: java.lang.Throwable -> L63
            r10 = 4
            r2.label = r10     // Catch: java.lang.Throwable -> L63
            java.lang.Object r1 = r5.updateAccount(r6, r8, r1, r2)     // Catch: java.lang.Throwable -> L63
            if (r1 != r3) goto L231
            goto L255
        L231:
            r5 = r9
        L232:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType r1 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.UpdateType.ExistingAccountUpdated     // Catch: java.lang.Throwable -> L63
            goto L10a
        L236:
            r2.L$0 = r6     // Catch: java.lang.Throwable -> L63
            r2.L$1 = r4     // Catch: java.lang.Throwable -> L63
            r2.L$2 = r1     // Catch: java.lang.Throwable -> L63
            r5 = 5
            r2.label = r5     // Catch: java.lang.Throwable -> L63
            java.lang.Object r5 = r0.updateLocalAccountStorefront(r6, r2)     // Catch: java.lang.Throwable -> L63
            if (r5 != r3) goto L246
            goto L255
        L246:
            r2.L$0 = r4     // Catch: java.lang.Throwable -> L262
            r2.L$1 = r1     // Catch: java.lang.Throwable -> L262
            r2.L$2 = r7     // Catch: java.lang.Throwable -> L262
            r5 = 6
            r2.label = r5     // Catch: java.lang.Throwable -> L262
            java.lang.Object r0 = r0.updateOtherAccountsActiveState(r6, r2)     // Catch: java.lang.Throwable -> L262
            if (r0 != r3) goto L256
        L255:
            return r3
        L256:
            r0 = r1
            r2 = r4
        L258:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L3d
            com.apple.mediaservices.amskit.bindings.Expected r0 = r1.success(r0)     // Catch: java.lang.Throwable -> L3d
            r2.b(r7)
            return r0
        L262:
            r0 = move-exception
            r5 = r4
            goto L267
        L265:
            r0 = move-exception
            r5 = r1
        L267:
            r2 = r5
        L268:
            r2.b(r7)
            throw r0
    }

    private final java.lang.Object updateLocalAccountStorefront(com.apple.mediaservices.amskit.accounts.MediaAccount r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            boolean r0 = r8 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42161
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateLocalAccountStorefront$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42161) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateLocalAccountStorefront$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateLocalAccountStorefront$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r8)
            goto L91
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r7 = r0.L$0
            com.apple.mediaservices.amskit.accounts.MediaAccount r7 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r7
            p020ai.r.b(r8)
            goto L48
        L3a:
            p020ai.r.b(r8)
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r6.getOrInsertLocalAccount(r0)
            if (r8 != r1) goto L48
            goto L90
        L48:
            com.apple.mediaservices.amskit.accounts.MediaAccount r8 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r8
            java.util.List r2 = r7.getActiveClients()
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L57
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L57:
            java.util.Iterator r2 = r2.iterator()
        L5b:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L71
            java.lang.Object r4 = r2.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = r7.getStorefront(r4)
            if (r5 == 0) goto L5b
            r8.setStorefront(r5, r4)
            goto L5b
        L71:
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r7 = r8.takeModifiedProperties()
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L94
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r6 = r6.storage
            java.lang.String r2 = r8.getIdentifier()
            com.apple.mediaservices.amskit.accounts.AccountIdentity r8 = r8.getIdentity()
            r4 = 0
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r6.updateAccount(r2, r8, r7, r0)
            if (r6 != r1) goto L91
        L90:
            return r1
        L91:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L94:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    private final java.lang.Object updateOtherAccountsActiveState(com.apple.mediaservices.amskit.accounts.MediaAccount r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            r11 = this;
            boolean r0 = r13 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42171
            if (r0 == 0) goto L13
            r0 = r13
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateOtherAccountsActiveState$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42171) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateOtherAccountsActiveState$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateOtherAccountsActiveState$1
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L57
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r12 = r0.L$3
            java.util.Iterator r12 = (java.util.Iterator) r12
            java.lang.Object r2 = r0.L$2
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r5 = r0.L$1
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.L$0
            com.apple.mediaservices.amskit.accounts.MediaAccount r6 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r6
            p020ai.r.b(r13)
        L39:
            r13 = r5
            goto L8c
        L3b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L43:
            java.lang.Object r12 = r0.L$2
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r2 = r0.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r5 = r0.L$0
            com.apple.mediaservices.amskit.accounts.MediaAccount r5 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r5
            p020ai.r.b(r13)
            r10 = r2
            r2 = r12
            r12 = r5
            r5 = r10
            goto L83
        L57:
            p020ai.r.b(r13)
            java.util.List r13 = r12.getActiveClients()
            java.util.Iterator r13 = r13.iterator()
        L62:
            boolean r2 = r13.hasNext()
            if (r2 == 0) goto Lcf
            java.lang.Object r2 = r13.next()
            java.lang.String r2 = (java.lang.String) r2
            r0.L$0 = r12
            r0.L$1 = r13
            r0.L$2 = r2
            r5 = 0
            r0.L$3 = r5
            r0.label = r4
            java.lang.Object r5 = r11.getStoredAccounts(r0)
            if (r5 != r1) goto L80
            goto Lcc
        L80:
            r10 = r5
            r5 = r13
            r13 = r10
        L83:
            java.util.List r13 = (java.util.List) r13
            java.util.Iterator r13 = r13.iterator()
            r6 = r12
            r12 = r13
            goto L39
        L8c:
            boolean r5 = r12.hasNext()
            if (r5 == 0) goto Lcd
            java.lang.Object r5 = r12.next()
            com.apple.mediaservices.amskit.accounts.MediaAccount r5 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r5
            boolean r7 = kotlin.jvm.internal.l.c(r5, r6)
            if (r7 == 0) goto L9f
            goto L8c
        L9f:
            boolean r7 = r5.getIsActive(r2)
            if (r7 != 0) goto La6
            goto L8c
        La6:
            r7 = 0
            com.apple.mediaservices.amskit.bindings.Expected r7 = r5.setIsActive(r7, r2)
            r7.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r7 = r5.takeModifiedProperties()
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r8 = r11.storage
            java.lang.String r9 = r5.getIdentifier()
            com.apple.mediaservices.amskit.accounts.AccountIdentity r5 = r5.getIdentity()
            r0.L$0 = r6
            r0.L$1 = r13
            r0.L$2 = r2
            r0.L$3 = r12
            r0.label = r3
            java.lang.Object r5 = r8.updateAccount(r9, r5, r7, r0)
            if (r5 != r1) goto L8c
        Lcc:
            return r1
        Lcd:
            r12 = r6
            goto L62
        Lcf:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public java.lang.Object getActiveMediaAccount(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r2) {
            r0 = this;
            java.lang.Object r0 = getActiveMediaAccount$suspendImpl(r0, r1, r2)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public java.lang.Object getCookieProvider(com.apple.mediaservices.amskit.accounts.MediaAccount r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.ICookieProvider>> r2) {
            r0 = this;
            java.lang.Object r0 = getCookieProvider$suspendImpl(r0, r1, r2)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public java.lang.Object getLocalMediaAccount(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r2) {
            r0 = this;
            java.lang.Object r0 = getLocalMediaAccount$suspendImpl(r0, r1, r2)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public java.lang.Object getMediaAccount(com.apple.mediaservices.amskit.accounts.AccountIdentity r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r2) {
            r0 = this;
            java.lang.Object r0 = getMediaAccount$suspendImpl(r0, r1, r2)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public java.lang.Object getMediaAccounts(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<java.util.List<com.apple.mediaservices.amskit.accounts.MediaAccount>>> r1) {
            r0 = this;
            java.lang.Object r0 = getMediaAccounts$suspendImpl(r0, r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public java.lang.Object removeAccount(com.apple.mediaservices.amskit.accounts.MediaAccount r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2) {
            r0 = this;
            java.lang.Object r0 = removeAccount$suspendImpl(r0, r1, r2)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public java.lang.Object saveAccount(com.apple.mediaservices.amskit.accounts.MediaAccount r1, com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r3) {
            r0 = this;
            java.lang.Object r0 = saveAccount$suspendImpl(r0, r1, r2, r3)
            return r0
    }
}
