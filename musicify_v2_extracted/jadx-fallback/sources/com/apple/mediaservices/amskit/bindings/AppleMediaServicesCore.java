package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class AppleMediaServicesCore extends com.apple.mediaservices.amskit.bindings.NativeLibraryConfig {
    public static final java.lang.String AMSKIT_PACKAGE_ROOT = "com/apple/mediaservices/amskit";
    public static final int AMS_COMPILE_TIME_LOG_LEVEL = 0;
    public static final int AMS_LOG_LEVEL_DEBUG = 1;
    public static final int AMS_LOG_LEVEL_ERROR = 4;
    public static final int AMS_LOG_LEVEL_FATAL = 5;
    public static final int AMS_LOG_LEVEL_INFO = 2;
    public static final int AMS_LOG_LEVEL_NONE = 6;
    public static final int AMS_LOG_LEVEL_VERBOSE = 0;
    public static final int AMS_LOG_LEVEL_WARNING = 3;
    public static final byte BiometricRatchetStateChanged = 7;
    public static final byte ExternalClient = 6;
    public static final byte OSUpdate = 3;
    public static final byte PasscodeRemoved = 4;
    public static final byte PostSignIn = 5;
    public static final byte PushTokenChange = 2;
    public static final byte Scheduled = 1;
    public static final byte Unknown = 0;
    public static final byte attemptApp = 1;
    public static final byte backgroundUpdate = 0;
    public static final byte buy = 1;
    public static final byte bypassUniversalLink = 3;
    public static final byte center = 2;
    public static final int connect = 0;
    public static final byte coverVertical = 0;
    public static final byte crossDissolve = 1;
    public static final int defaultPlatformBackground = 0;
    public static final int del = 1;
    public static final byte download = 2;
    public static final byte formSheet = 0;
    public static final byte fullScreen = 1;
    public static final int get = 2;
    public static final int head = 3;
    public static final byte inApp = 3;
    public static final byte json = 1;
    public static final byte justified = 4;
    public static final byte left = 1;
    public static final byte natural = 0;
    public static final int options = 4;
    public static final int patch = 5;
    public static final byte percent = 2;
    public static final byte plist = 3;
    public static final int post = 6;
    public static final int put = 7;
    public static final byte raw = 0;
    public static final byte right = 3;
    public static final int secondarySystemBackground = 5;
    public static final int secondarySystemGroupedBackground = 6;
    public static final byte standard = 0;
    public static final int systemBackground = 1;
    public static final int systemBlue = 2;
    public static final int systemClear = 3;
    public static final int systemGroupedBackground = 4;
    public static final int tertiarySystemBackground = 7;
    public static final int tertiarySystemGroupedBackground = 8;
    public static final int trace = 8;
    public static final byte universalLink = 2;
    public static final byte update = 4;
    public static final byte utf8String = 4;
    public static final byte volumeStoreDownload = 5;

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum AccountSaveOption extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption Create = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption Update = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption.Update
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption.Create
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption[]{r0, r1}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption
                java.lang.String r1 = "Update"
                r2 = 0
                r3 = 1
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption.Update = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption
                java.lang.String r1 = "Create"
                r2 = 2
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption.Create = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption.$VALUES = r0
                return
        }

        private AccountSaveOption(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private AccountSaveOption(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                byte r4 = r3.value
                byte r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum AccountsErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode acceptPrivacyFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode accountRemoveFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode authenticationFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode commerceAuthenticationFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode fetchAccountImageFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode invalidAccountState = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode logoutFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode mismatchAccount = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode mismatchAccountDSID = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode mismatchAccountIdentifier = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode noAccount = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode saveAccountFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode underlyingAppleError = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode unsupportedRegion = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.noAccount
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.authenticationFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.saveAccountFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.fetchAccountImageFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.underlyingAppleError
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r5 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.acceptPrivacyFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r6 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.mismatchAccount
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r7 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.unsupportedRegion
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r8 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.mismatchAccountIdentifier
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r9 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.invalidAccountState
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r10 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.mismatchAccountDSID
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r11 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.commerceAuthenticationFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r12 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.logoutFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r13 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.accountRemoveFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode
                r1 = 0
                r2 = 100
                java.lang.String r3 = "noAccount"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.noAccount = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode
                r1 = 1
                r2 = 101(0x65, float:1.42E-43)
                java.lang.String r3 = "authenticationFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.authenticationFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode
                r1 = 2
                r2 = 102(0x66, float:1.43E-43)
                java.lang.String r3 = "saveAccountFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.saveAccountFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode
                r1 = 3
                r2 = 103(0x67, float:1.44E-43)
                java.lang.String r3 = "fetchAccountImageFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.fetchAccountImageFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode
                r1 = 4
                r2 = 104(0x68, float:1.46E-43)
                java.lang.String r3 = "underlyingAppleError"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.underlyingAppleError = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode
                r1 = 5
                r2 = 108(0x6c, float:1.51E-43)
                java.lang.String r3 = "acceptPrivacyFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.acceptPrivacyFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode
                r1 = 6
                r2 = 106(0x6a, float:1.49E-43)
                java.lang.String r3 = "mismatchAccount"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.mismatchAccount = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode
                r1 = 7
                r2 = 107(0x6b, float:1.5E-43)
                java.lang.String r3 = "unsupportedRegion"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.unsupportedRegion = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode
                r1 = 8
                r2 = 109(0x6d, float:1.53E-43)
                java.lang.String r3 = "mismatchAccountIdentifier"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.mismatchAccountIdentifier = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode
                r1 = 9
                r2 = 110(0x6e, float:1.54E-43)
                java.lang.String r3 = "invalidAccountState"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.invalidAccountState = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode
                r1 = 10
                r2 = 111(0x6f, float:1.56E-43)
                java.lang.String r3 = "mismatchAccountDSID"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.mismatchAccountDSID = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode
                r1 = 11
                r2 = 112(0x70, float:1.57E-43)
                java.lang.String r3 = "commerceAuthenticationFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.commerceAuthenticationFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode
                r1 = 12
                r2 = 113(0x71, float:1.58E-43)
                java.lang.String r3 = "logoutFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.logoutFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode
                r1 = 13
                r2 = 114(0x72, float:1.6E-43)
                java.lang.String r3 = "accountRemoveFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.accountRemoveFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.$VALUES = r0
                return
        }

        private AccountsErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private AccountsErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum AgeAssuranceErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode checkAgeMismatchFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode externalAgeSignalsProviderFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode getAgeSignalsFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode getAppleAgeSignalsFailed = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode.checkAgeMismatchFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode.getAgeSignalsFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode.getAppleAgeSignalsFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode.externalAgeSignalsProviderFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode
                r1 = 0
                r2 = 1700(0x6a4, float:2.382E-42)
                java.lang.String r3 = "checkAgeMismatchFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode.checkAgeMismatchFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode
                r1 = 1
                r2 = 1701(0x6a5, float:2.384E-42)
                java.lang.String r3 = "getAgeSignalsFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode.getAgeSignalsFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode
                r1 = 2
                r2 = 1702(0x6a6, float:2.385E-42)
                java.lang.String r3 = "getAppleAgeSignalsFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode.getAppleAgeSignalsFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode
                r1 = 3
                r2 = 1703(0x6a7, float:2.386E-42)
                java.lang.String r3 = "externalAgeSignalsProviderFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode.externalAgeSignalsProviderFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode.$VALUES = r0
                return
        }

        private AgeAssuranceErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private AgeAssuranceErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeAssuranceErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeAssuranceErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::GetAgeSignalsTask")
    public static final enum AgeCategory extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory adult = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory child = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory teen = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory.child
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory.teen
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory.adult
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory
                java.lang.String r1 = "child"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory.child = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory
                java.lang.String r1 = "teen"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory.teen = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory
                java.lang.String r1 = "adult"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory.adult = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory.$VALUES = r0
                return
        }

        private AgeCategory(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private AgeCategory(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeCategory intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                byte r4 = r3.value
                byte r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeCategory r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum AgeGroupContentPolicyMediaType extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType Video = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeGroupContentPolicyMediaType r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType.Video
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeGroupContentPolicyMediaType[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType[]{r0}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeGroupContentPolicyMediaType r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeGroupContentPolicyMediaType
                java.lang.String r1 = "Video"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType.Video = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeGroupContentPolicyMediaType[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType.$VALUES = r0
                return
        }

        private AgeGroupContentPolicyMediaType(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private AgeGroupContentPolicyMediaType(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeGroupContentPolicyMediaType> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeGroupContentPolicyMediaType r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeGroupContentPolicyMediaType[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeGroupContentPolicyMediaType[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AgeGroupContentPolicyMediaType intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeGroupContentPolicyMediaType[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                byte r4 = r3.value
                byte r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AgeGroupContentPolicyMediaType r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum AppleErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode wrappedNsError = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AppleErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode.wrappedNsError
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AppleErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode[]{r0}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AppleErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AppleErrorCode
                r1 = 0
                r2 = 1100(0x44c, float:1.541E-42)
                java.lang.String r3 = "wrappedNsError"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode.wrappedNsError = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AppleErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode.$VALUES = r0
                return
        }

        private AppleErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private AppleErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AppleErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AppleErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AppleErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AppleErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AppleErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AppleErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum BagErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode createBagSnapshotFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode invalidValue = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode keyValueTypeMismatch = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode loadFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode storefrontMissing = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode valueMissing = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.invalidValue
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.keyValueTypeMismatch
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.loadFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.valueMissing
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.createBagSnapshotFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode r5 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.storefrontMissing
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode[]{r0, r1, r2, r3, r4, r5}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode
                r1 = 0
                r2 = 200(0xc8, float:2.8E-43)
                java.lang.String r3 = "invalidValue"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.invalidValue = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode
                r1 = 1
                r2 = 202(0xca, float:2.83E-43)
                java.lang.String r3 = "keyValueTypeMismatch"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.keyValueTypeMismatch = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode
                r1 = 2
                r2 = 203(0xcb, float:2.84E-43)
                java.lang.String r3 = "loadFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.loadFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode
                r1 = 3
                r2 = 204(0xcc, float:2.86E-43)
                java.lang.String r3 = "valueMissing"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.valueMissing = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode
                r1 = 4
                r2 = 205(0xcd, float:2.87E-43)
                java.lang.String r3 = "createBagSnapshotFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.createBagSnapshotFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode
                r1 = 5
                r2 = 206(0xce, float:2.89E-43)
                java.lang.String r3 = "storefrontMissing"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.storefrontMissing = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.$VALUES = r0
                return
        }

        private BagErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private BagErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum ChannelLinkErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode accountMissing = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode channelLinkFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode channelLinkInvalidBody = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode channelLinkParamsMissing = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode channelLinkServerError = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode inlineAuthenticationFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode productCodeMissing = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.channelLinkFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.channelLinkParamsMissing
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.productCodeMissing
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.inlineAuthenticationFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.accountMissing
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r5 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.channelLinkInvalidBody
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r6 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.channelLinkServerError
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode[]{r0, r1, r2, r3, r4, r5, r6}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode
                r1 = 0
                r2 = 1400(0x578, float:1.962E-42)
                java.lang.String r3 = "channelLinkFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.channelLinkFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode
                r1 = 1
                r2 = 1401(0x579, float:1.963E-42)
                java.lang.String r3 = "channelLinkParamsMissing"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.channelLinkParamsMissing = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode
                r1 = 2
                r2 = 1402(0x57a, float:1.965E-42)
                java.lang.String r3 = "productCodeMissing"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.productCodeMissing = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode
                r1 = 3
                r2 = 1403(0x57b, float:1.966E-42)
                java.lang.String r3 = "inlineAuthenticationFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.inlineAuthenticationFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode
                r1 = 4
                r2 = 1404(0x57c, float:1.967E-42)
                java.lang.String r3 = "accountMissing"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.accountMissing = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode
                r1 = 5
                r2 = 1405(0x57d, float:1.969E-42)
                java.lang.String r3 = "channelLinkInvalidBody"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.channelLinkInvalidBody = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode
                r1 = 6
                r2 = 1406(0x57e, float:1.97E-42)
                java.lang.String r3 = "channelLinkServerError"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.channelLinkServerError = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.$VALUES = r0
                return
        }

        private ChannelLinkErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private ChannelLinkErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ChannelLinkErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ChannelLinkErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum CompressionErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode bufferTooSmall = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode unknown = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode.bufferTooSmall
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode.unknown
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode[]{r0, r1}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode
                r1 = 0
                r2 = 800(0x320, float:1.121E-42)
                java.lang.String r3 = "bufferTooSmall"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode.bufferTooSmall = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode
                r1 = 1
                r2 = 899(0x383, float:1.26E-42)
                java.lang.String r3 = "unknown"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode.unknown = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode.$VALUES = r0
                return
        }

        private CompressionErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private CompressionErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum DataErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode dataTypeMismatch = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode databaseError = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode getValueFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode saveValueFailed = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode.saveValueFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode.getValueFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode.dataTypeMismatch
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode.databaseError
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode
                r1 = 0
                r2 = 900(0x384, float:1.261E-42)
                java.lang.String r3 = "saveValueFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode.saveValueFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode
                r1 = 1
                r2 = 901(0x385, float:1.263E-42)
                java.lang.String r3 = "getValueFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode.getValueFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode
                r1 = 2
                r2 = 902(0x386, float:1.264E-42)
                java.lang.String r3 = "dataTypeMismatch"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode.dataTypeMismatch = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode
                r1 = 3
                r2 = 903(0x387, float:1.265E-42)
                java.lang.String r3 = "databaseError"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode.databaseError = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode.$VALUES = r0
                return
        }

        private DataErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private DataErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum DialogErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode dialogActionNotFound = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode dialogInterrupt = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode noDefaultAction = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode noUrlProvider = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode unknown = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode.noUrlProvider
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode.noDefaultAction
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode.dialogInterrupt
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode.dialogActionNotFound
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode.unknown
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode
                r1 = 0
                r2 = 700(0x2bc, float:9.81E-43)
                java.lang.String r3 = "noUrlProvider"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode.noUrlProvider = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode
                r1 = 1
                r2 = 701(0x2bd, float:9.82E-43)
                java.lang.String r3 = "noDefaultAction"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode.noDefaultAction = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode
                r1 = 2
                r2 = 702(0x2be, float:9.84E-43)
                java.lang.String r3 = "dialogInterrupt"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode.dialogInterrupt = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode
                r1 = 3
                r2 = 703(0x2bf, float:9.85E-43)
                java.lang.String r3 = "dialogActionNotFound"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode.dialogActionNotFound = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode
                r1 = 4
                r2 = 799(0x31f, float:1.12E-42)
                java.lang.String r3 = "unknown"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode.unknown = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode.$VALUES = r0
                return
        }

        private DialogErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private DialogErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static final enum EncodeOptions extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions EncodeTimeAsEpochSeconds = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions None = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$EncodeOptions r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions.None
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$EncodeOptions r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions.EncodeTimeAsEpochSeconds
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$EncodeOptions[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions[]{r0, r1}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$EncodeOptions r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$EncodeOptions
                java.lang.String r1 = "None"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions.None = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$EncodeOptions r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$EncodeOptions
                java.lang.String r1 = "EncodeTimeAsEpochSeconds"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions.EncodeTimeAsEpochSeconds = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$EncodeOptions[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions.$VALUES = r0
                return
        }

        private EncodeOptions(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private EncodeOptions(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$EncodeOptions> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$EncodeOptions r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$EncodeOptions[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$EncodeOptions[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$EncodeOptions[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                byte r4 = r3.value
                byte r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$EncodeOptions r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::IdMS")
    public static final enum Environment extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment Production = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment QA1 = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment QA2 = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment.Production
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment.QA1
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment.QA2
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment
                java.lang.String r1 = "Production"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment.Production = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment
                java.lang.String r1 = "QA1"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment.QA1 = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment
                java.lang.String r1 = "QA2"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment.QA2 = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment.$VALUES = r0
                return
        }

        private Environment(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private Environment(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                byte r4 = r3.value
                byte r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum ErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode busy = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode cancelled = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode exists = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode failedToGetDeviceId = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode fileSystemError = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode inconsistentState = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode invalidArgument = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode invalidType = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode ioError = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode noBag = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode noProvider = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode notFound = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode notSupported = null;

        /* JADX INFO: renamed from: ok, reason: collision with root package name */
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode f51802ok = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode outOfMemory = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode patternMatchingFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode permissionDenied = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode playServicesUnavailable = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode timeout = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode unknown = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode userCancelled = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode valueMissing = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.f51802ok
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.unknown
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.cancelled
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.inconsistentState
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r5 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.invalidArgument
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r6 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.invalidType
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r7 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.noBag
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r8 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.noProvider
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r9 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.notFound
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r10 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.notSupported
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r11 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.timeout
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r12 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.userCancelled
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r13 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.failedToGetDeviceId
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r14 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.valueMissing
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r15 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.outOfMemory
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r16 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.busy
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r17 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.exists
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r18 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.ioError
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r19 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.patternMatchingFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r20 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.permissionDenied
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r21 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.fileSystemError
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r22 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.playServicesUnavailable
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "ok"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.f51802ok = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                r1 = 999(0x3e7, float:1.4E-42)
                java.lang.String r2 = "unknown"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.unknown = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "cancelled"
                r2 = 2
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.cancelled = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "inconsistentState"
                r3 = 3
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.inconsistentState = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "invalidArgument"
                r2 = 4
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.invalidArgument = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "invalidType"
                r3 = 5
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.invalidType = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "noBag"
                r2 = 6
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.noBag = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "noProvider"
                r3 = 7
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.noProvider = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "notFound"
                r2 = 8
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.notFound = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "notSupported"
                r3 = 9
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.notSupported = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "timeout"
                r2 = 10
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.timeout = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "userCancelled"
                r3 = 11
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.userCancelled = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "failedToGetDeviceId"
                r2 = 12
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.failedToGetDeviceId = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "valueMissing"
                r3 = 13
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.valueMissing = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "outOfMemory"
                r2 = 14
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.outOfMemory = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "busy"
                r3 = 15
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.busy = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "exists"
                r2 = 16
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.exists = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "ioError"
                r3 = 17
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.ioError = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "patternMatchingFailed"
                r2 = 18
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.patternMatchingFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "permissionDenied"
                r3 = 19
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.permissionDenied = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "fileSystemError"
                r2 = 20
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.fileSystemError = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode
                java.lang.String r1 = "playServicesUnavailable"
                r3 = 21
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.playServicesUnavailable = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.$VALUES = r0
                return
        }

        private ErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private ErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum FairPlayErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode ADISynchronizeFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode anisetteDeviceSupportInfo = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode anisetteGetGUID = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode anisetteNotSupported = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode anisetteOTPRequest = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode anisetteProvisioning = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode anisetteProvisioningEnd = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode anisetteProvisioningErase = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode anisetteProvisioningStart = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode anisetteSyncMachineFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedFPDIAttrInit = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedFPDIAttrSetAttestationMode = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedFPDIAttrSetContextStashingPolicy = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedFPDIConfigParse = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedFPDICreate = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedFPDIDestroyAllContexts = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedFPDIInit = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedFPDIInitNetworkError = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedFPDILoad = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedFPDISetup = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedFPDISetupNetworkError = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedFPDISign = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedImportKeyBag = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedKeyBagInit = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedKeyBagNotSupported = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode failedKeyBagSyncData = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode getHWInfoFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode mescalExchangeFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode mescalFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode mescalFetchCertificateFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode mescalInitFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode mescalPrepareExchangeFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode mescalResetFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode mescalSessionFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode mescalSignFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode mescalSignPayloadFailed = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalInitFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalPrepareExchangeFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalExchangeFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalSignFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r5 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r6 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.getHWInfoFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r7 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalFetchCertificateFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r8 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalResetFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r9 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalSignPayloadFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r10 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalSessionFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r11 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteNotSupported
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r12 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.ADISynchronizeFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r13 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteSyncMachineFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r14 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteProvisioningErase
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r15 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteProvisioningEnd
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r16 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteDeviceSupportInfo
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r17 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteOTPRequest
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r18 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteProvisioningStart
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r19 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteGetGUID
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r20 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteProvisioning
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r21 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedImportKeyBag
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r22 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedKeyBagSyncData
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r23 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedKeyBagInit
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r24 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedKeyBagNotSupported
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r25 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDIAttrInit
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r26 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDIAttrSetAttestationMode
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r27 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDIAttrSetContextStashingPolicy
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r28 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDICreate
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r29 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDIInit
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r30 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDISetup
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r31 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDISign
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r32 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDIDestroyAllContexts
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r33 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDIConfigParse
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r34 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDIInitNetworkError
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r35 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDISetupNetworkError
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r36 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDILoad
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 0
                r2 = 600(0x258, float:8.41E-43)
                java.lang.String r3 = "mescalInitFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalInitFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 1
                r2 = 601(0x259, float:8.42E-43)
                java.lang.String r3 = "mescalPrepareExchangeFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalPrepareExchangeFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 2
                r2 = 602(0x25a, float:8.44E-43)
                java.lang.String r3 = "mescalExchangeFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalExchangeFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 3
                r2 = 603(0x25b, float:8.45E-43)
                java.lang.String r3 = "mescalSignFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalSignFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 4
                r2 = 604(0x25c, float:8.46E-43)
                java.lang.String r3 = "mescalFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 5
                r2 = 605(0x25d, float:8.48E-43)
                java.lang.String r3 = "getHWInfoFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.getHWInfoFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 6
                r2 = 606(0x25e, float:8.49E-43)
                java.lang.String r3 = "mescalFetchCertificateFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalFetchCertificateFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 7
                r2 = 607(0x25f, float:8.5E-43)
                java.lang.String r3 = "mescalResetFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalResetFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 8
                r2 = 608(0x260, float:8.52E-43)
                java.lang.String r3 = "mescalSignPayloadFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalSignPayloadFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 9
                r2 = 609(0x261, float:8.53E-43)
                java.lang.String r3 = "mescalSessionFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.mescalSessionFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 10
                r2 = 650(0x28a, float:9.11E-43)
                java.lang.String r3 = "anisetteNotSupported"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteNotSupported = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 11
                r2 = 651(0x28b, float:9.12E-43)
                java.lang.String r3 = "ADISynchronizeFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.ADISynchronizeFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 12
                r2 = 652(0x28c, float:9.14E-43)
                java.lang.String r3 = "anisetteSyncMachineFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteSyncMachineFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 13
                r2 = 653(0x28d, float:9.15E-43)
                java.lang.String r3 = "anisetteProvisioningErase"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteProvisioningErase = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 14
                r2 = 654(0x28e, float:9.16E-43)
                java.lang.String r3 = "anisetteProvisioningEnd"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteProvisioningEnd = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 15
                r2 = 655(0x28f, float:9.18E-43)
                java.lang.String r3 = "anisetteDeviceSupportInfo"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteDeviceSupportInfo = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 16
                r2 = 656(0x290, float:9.19E-43)
                java.lang.String r3 = "anisetteOTPRequest"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteOTPRequest = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 17
                r2 = 657(0x291, float:9.2E-43)
                java.lang.String r3 = "anisetteProvisioningStart"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteProvisioningStart = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 18
                r2 = 658(0x292, float:9.22E-43)
                java.lang.String r3 = "anisetteGetGUID"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteGetGUID = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 19
                r2 = 659(0x293, float:9.23E-43)
                java.lang.String r3 = "anisetteProvisioning"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.anisetteProvisioning = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 20
                r2 = 660(0x294, float:9.25E-43)
                java.lang.String r3 = "failedImportKeyBag"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedImportKeyBag = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 21
                r2 = 661(0x295, float:9.26E-43)
                java.lang.String r3 = "failedKeyBagSyncData"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedKeyBagSyncData = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 22
                r2 = 662(0x296, float:9.28E-43)
                java.lang.String r3 = "failedKeyBagInit"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedKeyBagInit = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 23
                r2 = 663(0x297, float:9.29E-43)
                java.lang.String r3 = "failedKeyBagNotSupported"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedKeyBagNotSupported = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 24
                r2 = 670(0x29e, float:9.39E-43)
                java.lang.String r3 = "failedFPDIAttrInit"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDIAttrInit = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 25
                r2 = 671(0x29f, float:9.4E-43)
                java.lang.String r3 = "failedFPDIAttrSetAttestationMode"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDIAttrSetAttestationMode = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 26
                r2 = 672(0x2a0, float:9.42E-43)
                java.lang.String r3 = "failedFPDIAttrSetContextStashingPolicy"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDIAttrSetContextStashingPolicy = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 27
                r2 = 673(0x2a1, float:9.43E-43)
                java.lang.String r3 = "failedFPDICreate"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDICreate = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 28
                r2 = 674(0x2a2, float:9.44E-43)
                java.lang.String r3 = "failedFPDIInit"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDIInit = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 29
                r2 = 675(0x2a3, float:9.46E-43)
                java.lang.String r3 = "failedFPDISetup"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDISetup = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 30
                r2 = 676(0x2a4, float:9.47E-43)
                java.lang.String r3 = "failedFPDISign"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDISign = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 31
                r2 = 677(0x2a5, float:9.49E-43)
                java.lang.String r3 = "failedFPDIDestroyAllContexts"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDIDestroyAllContexts = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 32
                r2 = 678(0x2a6, float:9.5E-43)
                java.lang.String r3 = "failedFPDIConfigParse"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDIConfigParse = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 33
                r2 = 679(0x2a7, float:9.51E-43)
                java.lang.String r3 = "failedFPDIInitNetworkError"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDIInitNetworkError = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 34
                r2 = 680(0x2a8, float:9.53E-43)
                java.lang.String r3 = "failedFPDISetupNetworkError"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDISetupNetworkError = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode
                r1 = 35
                r2 = 681(0x2a9, float:9.54E-43)
                java.lang.String r3 = "failedFPDILoad"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.failedFPDILoad = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.$VALUES = r0
                return
        }

        private FairPlayErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private FairPlayErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum ICloudErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode authenticationFailed = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ICloudErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode.authenticationFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ICloudErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode[]{r0}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ICloudErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ICloudErrorCode
                r1 = 0
                r2 = 1600(0x640, float:2.242E-42)
                java.lang.String r3 = "authenticationFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode.authenticationFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ICloudErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode.$VALUES = r0
                return
        }

        private ICloudErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private ICloudErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ICloudErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ICloudErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ICloudErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ICloudErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ICloudErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ICloudErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ICloudErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum IdMSErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode backfillTokensFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode backoffInfoMalformed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode backoffInfoMissing = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode bootstrapFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode canCreateProfileFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode configFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode configValueMissing = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode fetchUserInfoFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode heartBeatFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode idmsAccountCKLoginFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode idmsAccountLoginFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode idmsResponseError = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode idmsServiceError = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode idmsUpgradeFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode m2Mismatch = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode missingPETToken = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode missingTokenHeaders = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode secondaryAuthFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode signOutFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode srpCompleteFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode srpCompleteParseFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode srpInitFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode srpInitParseFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode srpSPDDecodeFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode upgradeTokenFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode valueMissing = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.configFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.srpInitFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.srpCompleteFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.m2Mismatch
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r5 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.idmsResponseError
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r6 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.idmsAccountLoginFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r7 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.fetchUserInfoFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r8 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.heartBeatFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r9 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.idmsUpgradeFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r10 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.secondaryAuthFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r11 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.configValueMissing
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r12 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.idmsAccountCKLoginFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r13 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.canCreateProfileFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r14 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.idmsServiceError
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r15 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.backoffInfoMissing
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r16 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.backoffInfoMalformed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r17 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.bootstrapFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r18 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.upgradeTokenFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r19 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.backfillTokensFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r20 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.missingPETToken
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r21 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.srpCompleteParseFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r22 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.srpInitParseFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r23 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.srpSPDDecodeFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r24 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.valueMissing
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r25 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.missingTokenHeaders
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r26 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.signOutFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 0
                r2 = 1200(0x4b0, float:1.682E-42)
                java.lang.String r3 = "configFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.configFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 1
                r2 = 1201(0x4b1, float:1.683E-42)
                java.lang.String r3 = "srpInitFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.srpInitFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 2
                r2 = 1202(0x4b2, float:1.684E-42)
                java.lang.String r3 = "srpCompleteFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.srpCompleteFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 3
                r2 = 1203(0x4b3, float:1.686E-42)
                java.lang.String r3 = "m2Mismatch"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.m2Mismatch = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 4
                r2 = 1204(0x4b4, float:1.687E-42)
                java.lang.String r3 = "idmsResponseError"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.idmsResponseError = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 5
                r2 = 1205(0x4b5, float:1.689E-42)
                java.lang.String r3 = "idmsAccountLoginFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.idmsAccountLoginFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 6
                r2 = 1206(0x4b6, float:1.69E-42)
                java.lang.String r3 = "fetchUserInfoFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.fetchUserInfoFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 7
                r2 = 1207(0x4b7, float:1.691E-42)
                java.lang.String r3 = "heartBeatFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.heartBeatFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 8
                r2 = 1208(0x4b8, float:1.693E-42)
                java.lang.String r3 = "idmsUpgradeFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.idmsUpgradeFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 9
                r2 = 1209(0x4b9, float:1.694E-42)
                java.lang.String r3 = "secondaryAuthFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.secondaryAuthFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 10
                r2 = 1210(0x4ba, float:1.696E-42)
                java.lang.String r3 = "configValueMissing"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.configValueMissing = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 11
                r2 = 1211(0x4bb, float:1.697E-42)
                java.lang.String r3 = "idmsAccountCKLoginFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.idmsAccountCKLoginFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 12
                r2 = 1212(0x4bc, float:1.698E-42)
                java.lang.String r3 = "canCreateProfileFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.canCreateProfileFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 13
                r2 = 1213(0x4bd, float:1.7E-42)
                java.lang.String r3 = "idmsServiceError"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.idmsServiceError = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 14
                r2 = 1214(0x4be, float:1.701E-42)
                java.lang.String r3 = "backoffInfoMissing"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.backoffInfoMissing = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 15
                r2 = 1215(0x4bf, float:1.703E-42)
                java.lang.String r3 = "backoffInfoMalformed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.backoffInfoMalformed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 16
                r2 = 1216(0x4c0, float:1.704E-42)
                java.lang.String r3 = "bootstrapFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.bootstrapFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 17
                r2 = 1217(0x4c1, float:1.705E-42)
                java.lang.String r3 = "upgradeTokenFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.upgradeTokenFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 18
                r2 = 1218(0x4c2, float:1.707E-42)
                java.lang.String r3 = "backfillTokensFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.backfillTokensFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 19
                r2 = 1219(0x4c3, float:1.708E-42)
                java.lang.String r3 = "missingPETToken"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.missingPETToken = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 20
                r2 = 1220(0x4c4, float:1.71E-42)
                java.lang.String r3 = "srpCompleteParseFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.srpCompleteParseFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 21
                r2 = 1221(0x4c5, float:1.711E-42)
                java.lang.String r3 = "srpInitParseFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.srpInitParseFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 22
                r2 = 1222(0x4c6, float:1.712E-42)
                java.lang.String r3 = "srpSPDDecodeFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.srpSPDDecodeFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 23
                r2 = 1223(0x4c7, float:1.714E-42)
                java.lang.String r3 = "valueMissing"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.valueMissing = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 24
                r2 = 1224(0x4c8, float:1.715E-42)
                java.lang.String r3 = "missingTokenHeaders"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.missingTokenHeaders = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode
                r1 = 25
                r2 = 1225(0x4c9, float:1.717E-42)
                java.lang.String r3 = "signOutFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.signOutFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.$VALUES = r0
                return
        }

        private IdMSErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private IdMSErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum JNIErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode androidErrnoException = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniCallBooleanMethodFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniCallLongMethodFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniCallObjectMethodFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniCallVoidMethodFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniError = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniFindClassFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniFindObjectFieldFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniFindStaticObjectFieldFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniFindStaticObjectFieldNullableFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniGetFieldIdFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniGetIntFieldFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniGetLongFieldFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniGetMethodIdFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniGetObjectClass = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniGetObjectFieldFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniGetObjectFieldNullableFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniGetStaticFieldFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniGetStaticMethodID = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniGetStaticObjectFieldFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniGetStringArrayFieldFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniNewObjectFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode jniStaticObjectMethodFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode makeMediaTokenFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode unknownExceptionType = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniError
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.makeMediaTokenFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.unknownExceptionType
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.androidErrnoException
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r5 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniCallObjectMethodFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r6 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniCallVoidMethodFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r7 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniCallBooleanMethodFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r8 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniCallLongMethodFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r9 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniStaticObjectMethodFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r10 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniFindClassFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r11 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetFieldIdFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r12 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetStaticFieldFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r13 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetLongFieldFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r14 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetIntFieldFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r15 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniFindObjectFieldFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r16 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniFindStaticObjectFieldFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r17 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniFindStaticObjectFieldNullableFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r18 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetObjectFieldFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r19 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetStaticObjectFieldFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r20 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetObjectFieldNullableFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r21 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetMethodIdFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r22 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetObjectClass
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r23 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetStaticMethodID
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r24 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniNewObjectFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r25 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetStringArrayFieldFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 0
                r2 = 500(0x1f4, float:7.0E-43)
                java.lang.String r3 = "jniError"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniError = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 1
                r2 = 501(0x1f5, float:7.02E-43)
                java.lang.String r3 = "makeMediaTokenFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.makeMediaTokenFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 2
                r2 = 502(0x1f6, float:7.03E-43)
                java.lang.String r3 = "unknownExceptionType"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.unknownExceptionType = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 3
                r2 = 503(0x1f7, float:7.05E-43)
                java.lang.String r3 = "androidErrnoException"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.androidErrnoException = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 4
                r2 = 554(0x22a, float:7.76E-43)
                java.lang.String r3 = "jniCallObjectMethodFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniCallObjectMethodFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 5
                r2 = 555(0x22b, float:7.78E-43)
                java.lang.String r3 = "jniCallVoidMethodFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniCallVoidMethodFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 6
                r2 = 556(0x22c, float:7.79E-43)
                java.lang.String r3 = "jniCallBooleanMethodFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniCallBooleanMethodFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 7
                r2 = 557(0x22d, float:7.8E-43)
                java.lang.String r3 = "jniCallLongMethodFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniCallLongMethodFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 8
                r2 = 558(0x22e, float:7.82E-43)
                java.lang.String r3 = "jniStaticObjectMethodFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniStaticObjectMethodFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 9
                r2 = 559(0x22f, float:7.83E-43)
                java.lang.String r3 = "jniFindClassFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniFindClassFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 10
                r2 = 560(0x230, float:7.85E-43)
                java.lang.String r3 = "jniGetFieldIdFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetFieldIdFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 11
                r2 = 561(0x231, float:7.86E-43)
                java.lang.String r3 = "jniGetStaticFieldFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetStaticFieldFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 12
                r2 = 562(0x232, float:7.88E-43)
                java.lang.String r3 = "jniGetLongFieldFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetLongFieldFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 13
                r2 = 563(0x233, float:7.89E-43)
                java.lang.String r3 = "jniGetIntFieldFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetIntFieldFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 14
                r2 = 564(0x234, float:7.9E-43)
                java.lang.String r3 = "jniFindObjectFieldFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniFindObjectFieldFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 15
                r2 = 565(0x235, float:7.92E-43)
                java.lang.String r3 = "jniFindStaticObjectFieldFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniFindStaticObjectFieldFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 16
                r2 = 566(0x236, float:7.93E-43)
                java.lang.String r3 = "jniFindStaticObjectFieldNullableFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniFindStaticObjectFieldNullableFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 17
                r2 = 567(0x237, float:7.95E-43)
                java.lang.String r3 = "jniGetObjectFieldFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetObjectFieldFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 18
                r2 = 568(0x238, float:7.96E-43)
                java.lang.String r3 = "jniGetStaticObjectFieldFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetStaticObjectFieldFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 19
                r2 = 569(0x239, float:7.97E-43)
                java.lang.String r3 = "jniGetObjectFieldNullableFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetObjectFieldNullableFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 20
                r2 = 570(0x23a, float:7.99E-43)
                java.lang.String r3 = "jniGetMethodIdFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetMethodIdFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 21
                r2 = 571(0x23b, float:8.0E-43)
                java.lang.String r3 = "jniGetObjectClass"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetObjectClass = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 22
                r2 = 572(0x23c, float:8.02E-43)
                java.lang.String r3 = "jniGetStaticMethodID"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetStaticMethodID = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 23
                r2 = 573(0x23d, float:8.03E-43)
                java.lang.String r3 = "jniNewObjectFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniNewObjectFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode
                r1 = 24
                r2 = 574(0x23e, float:8.04E-43)
                java.lang.String r3 = "jniGetStringArrayFieldFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniGetStringArrayFieldFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.$VALUES = r0
                return
        }

        private JNIErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private JNIErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log")
    public static final enum Level extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level debug = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level error = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level fatal = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level info = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level verbose = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level warn = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.verbose
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.debug
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.info
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.warn
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.error
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r5 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.fatal
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level[]{r0, r1, r2, r3, r4, r5}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level
                java.lang.String r1 = "verbose"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.verbose = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level
                java.lang.String r1 = "debug"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.debug = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level
                java.lang.String r1 = "info"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.info = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level
                java.lang.String r1 = "warn"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.warn = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level
                java.lang.String r1 = "error"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.error = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level
                java.lang.String r1 = "fatal"
                r2 = 5
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.fatal = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.$VALUES = r0
                return
        }

        private Level(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private Level(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Level intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                byte r4 = r3.value
                byte r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Level r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum MediaAPIErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode mediaBuildURLFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode mediaResourceNotFound = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode mediaTokenExpired = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode mediaTokenFetchFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode mediaTokenInvalid = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode mediaTokenLoadFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode mediaTokenRequestThrottled = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode mediaTokenSaveFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode mediaTokenServiceDisabled = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode noStorefront = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode parseTokenFailed = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaTokenServiceDisabled
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaTokenExpired
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaTokenRequestThrottled
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaTokenInvalid
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaBuildURLFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r5 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaResourceNotFound
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r6 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaTokenLoadFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r7 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaTokenSaveFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r8 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.noStorefront
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r9 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.parseTokenFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r10 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaTokenFetchFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode
                r1 = 0
                r2 = 400(0x190, float:5.6E-43)
                java.lang.String r3 = "mediaTokenServiceDisabled"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaTokenServiceDisabled = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode
                r1 = 1
                r2 = 401(0x191, float:5.62E-43)
                java.lang.String r3 = "mediaTokenExpired"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaTokenExpired = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode
                r1 = 2
                r2 = 402(0x192, float:5.63E-43)
                java.lang.String r3 = "mediaTokenRequestThrottled"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaTokenRequestThrottled = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode
                r1 = 3
                r2 = 403(0x193, float:5.65E-43)
                java.lang.String r3 = "mediaTokenInvalid"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaTokenInvalid = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode
                r1 = 4
                r2 = 404(0x194, float:5.66E-43)
                java.lang.String r3 = "mediaBuildURLFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaBuildURLFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode
                r1 = 5
                r2 = 405(0x195, float:5.68E-43)
                java.lang.String r3 = "mediaResourceNotFound"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaResourceNotFound = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode
                r1 = 6
                r2 = 406(0x196, float:5.69E-43)
                java.lang.String r3 = "mediaTokenLoadFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaTokenLoadFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode
                r1 = 7
                r2 = 407(0x197, float:5.7E-43)
                java.lang.String r3 = "mediaTokenSaveFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaTokenSaveFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode
                r1 = 8
                r2 = 408(0x198, float:5.72E-43)
                java.lang.String r3 = "noStorefront"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.noStorefront = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode
                r1 = 9
                r2 = 409(0x199, float:5.73E-43)
                java.lang.String r3 = "parseTokenFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.parseTokenFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode
                r1 = 10
                r2 = 410(0x19a, float:5.75E-43)
                java.lang.String r3 = "mediaTokenFetchFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.mediaTokenFetchFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.$VALUES = r0
                return
        }

        private MediaAPIErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private MediaAPIErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::AcceptPrivacyTask")
    public static final enum MergeResult extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult bothMissing = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult localMissing = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult remoteMissing = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult same = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult.same
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult.localMissing
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult.remoteMissing
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult.bothMissing
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult
                java.lang.String r1 = "same"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult.same = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult
                java.lang.String r1 = "localMissing"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult.localMissing = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult r1 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult
                java.lang.String r2 = "remoteMissing"
                r3 = 2
                r1.<init>(r2, r3, r3)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult.remoteMissing = r1
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult r2 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult
                int r0 = r0.value
                int r1 = r1.value
                r0 = r0 | r1
                java.lang.String r1 = "bothMissing"
                r3 = 3
                r2.<init>(r1, r3, r0)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult.bothMissing = r2
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult.$VALUES = r0
                return
        }

        private MergeResult(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private MergeResult(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum MetricsErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode enqueueEventFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode invalidMetricsIdentifier = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode metricsDbError = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode.enqueueEventFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode.metricsDbError
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode.invalidMetricsIdentifier
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode
                r1 = 0
                r2 = 1000(0x3e8, float:1.401E-42)
                java.lang.String r3 = "enqueueEventFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode.enqueueEventFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode
                r1 = 1
                r2 = 1001(0x3e9, float:1.403E-42)
                java.lang.String r3 = "metricsDbError"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode.metricsDbError = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode
                r1 = 2
                r2 = 1002(0x3ea, float:1.404E-42)
                java.lang.String r3 = "invalidMetricsIdentifier"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode.invalidMetricsIdentifier = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode.$VALUES = r0
                return
        }

        private MetricsErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private MetricsErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum MetricsLogLevel extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel debug = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel error = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel info = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel.debug
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel.error
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel.info
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel
                java.lang.String r1 = "debug"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel.debug = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel
                java.lang.String r1 = "error"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel.error = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel
                java.lang.String r1 = "info"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel.info = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel.$VALUES = r0
                return
        }

        private MetricsLogLevel(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private MetricsLogLevel(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsLogLevel intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                byte r4 = r3.value
                byte r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsLogLevel r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum NetworkErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode bodyNotObjectType = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode failedToConnect = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode financeError = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode invalidBody = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode invalidRequest = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode invalidResponse = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode maxRetryCount = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode missingRedirectHeaderValue = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode missingSignedActionField = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode missingSignedActionHeaders = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode networkInitFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode notTrusted = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode tryAgainLater = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode unknownContentType = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.invalidRequest
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.invalidResponse
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.unknownContentType
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.bodyNotObjectType
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.financeError
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r5 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.maxRetryCount
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r6 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.notTrusted
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r7 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.failedToConnect
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r8 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.invalidBody
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r9 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.missingSignedActionHeaders
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r10 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.missingSignedActionField
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r11 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.missingRedirectHeaderValue
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r12 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.networkInitFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r13 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.tryAgainLater
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode
                r1 = 0
                r2 = 300(0x12c, float:4.2E-43)
                java.lang.String r3 = "invalidRequest"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.invalidRequest = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode
                r1 = 1
                r2 = 301(0x12d, float:4.22E-43)
                java.lang.String r3 = "invalidResponse"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.invalidResponse = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode
                r1 = 2
                r2 = 302(0x12e, float:4.23E-43)
                java.lang.String r3 = "unknownContentType"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.unknownContentType = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode
                r1 = 3
                r2 = 303(0x12f, float:4.25E-43)
                java.lang.String r3 = "bodyNotObjectType"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.bodyNotObjectType = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode
                r1 = 4
                r2 = 305(0x131, float:4.27E-43)
                java.lang.String r3 = "financeError"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.financeError = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode
                r1 = 5
                r2 = 306(0x132, float:4.29E-43)
                java.lang.String r3 = "maxRetryCount"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.maxRetryCount = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode
                r1 = 6
                r2 = 309(0x135, float:4.33E-43)
                java.lang.String r3 = "notTrusted"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.notTrusted = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode
                r1 = 7
                r2 = 310(0x136, float:4.34E-43)
                java.lang.String r3 = "failedToConnect"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.failedToConnect = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode
                r1 = 8
                r2 = 311(0x137, float:4.36E-43)
                java.lang.String r3 = "invalidBody"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.invalidBody = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode
                r1 = 9
                r2 = 312(0x138, float:4.37E-43)
                java.lang.String r3 = "missingSignedActionHeaders"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.missingSignedActionHeaders = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode
                r1 = 10
                r2 = 313(0x139, float:4.39E-43)
                java.lang.String r3 = "missingSignedActionField"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.missingSignedActionField = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode
                r1 = 11
                r2 = 314(0x13a, float:4.4E-43)
                java.lang.String r3 = "missingRedirectHeaderValue"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.missingRedirectHeaderValue = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode
                r1 = 12
                r2 = 315(0x13b, float:4.41E-43)
                java.lang.String r3 = "networkInitFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.networkInitFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode
                r1 = 13
                r2 = 316(0x13c, float:4.43E-43)
                java.lang.String r3 = "tryAgainLater"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.tryAgainLater = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.$VALUES = r0
                return
        }

        private NetworkErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private NetworkErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum PurchaseErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode purchaseFailed = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$PurchaseErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode.purchaseFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$PurchaseErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode[]{r0}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$PurchaseErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$PurchaseErrorCode
                r1 = 0
                r2 = 1300(0x514, float:1.822E-42)
                java.lang.String r3 = "purchaseFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode.purchaseFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$PurchaseErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode.$VALUES = r0
                return
        }

        private PurchaseErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private PurchaseErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$PurchaseErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$PurchaseErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$PurchaseErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$PurchaseErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.PurchaseErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$PurchaseErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$PurchaseErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum RatingsInfoMediaType extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType All = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType Apps = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType Books = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType Music = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType Podcasts = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType Video = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType.All
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType.Apps
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType.Books
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType.Music
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType.Podcasts
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType r5 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType.Video
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType[]{r0, r1, r2, r3, r4, r5}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType
                java.lang.String r1 = "All"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType.All = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType
                java.lang.String r1 = "Apps"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType.Apps = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType
                java.lang.String r1 = "Books"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType.Books = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType
                java.lang.String r1 = "Music"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType.Music = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType
                java.lang.String r1 = "Podcasts"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType.Podcasts = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType
                java.lang.String r1 = "Video"
                r2 = 5
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType.Video = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType.$VALUES = r0
                return
        }

        private RatingsInfoMediaType(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private RatingsInfoMediaType(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsInfoMediaType intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                byte r4 = r3.value
                byte r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsInfoMediaType r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum RatingsUseCase extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase None = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase ScreenTime = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsUseCase r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase.None
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsUseCase r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase.ScreenTime
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsUseCase[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase[]{r0, r1}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsUseCase r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsUseCase
                java.lang.String r1 = "None"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase.None = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsUseCase r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsUseCase
                java.lang.String r1 = "ScreenTime"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase.ScreenTime = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsUseCase[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase.$VALUES = r0
                return
        }

        private RatingsUseCase(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private RatingsUseCase(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsUseCase> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsUseCase r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsUseCase[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsUseCase[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.RatingsUseCase intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsUseCase[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                byte r4 = r3.value
                byte r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$RatingsUseCase r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::AcceptPrivacyTask")
    public static final enum Status extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status acceptedCurrent = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status acceptedPrevious = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status none = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status rejected = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.none
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.acceptedCurrent
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.acceptedPrevious
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.rejected
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status
                java.lang.String r1 = "none"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.none = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status
                java.lang.String r1 = "acceptedCurrent"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.acceptedCurrent = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status
                java.lang.String r1 = "acceptedPrevious"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.acceptedPrevious = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status
                java.lang.String r1 = "rejected"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.rejected = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.$VALUES = r0
                return
        }

        private Status(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private Status(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::URLPatternMatcher")
    public static final enum Type extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type dynamic = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type web = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type webLegacy = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type.dynamic
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type.web
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type.webLegacy
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type
                java.lang.String r1 = "dynamic"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type.dynamic = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type
                java.lang.String r1 = "web"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type.web = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type
                java.lang.String r1 = "webLegacy"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type.webLegacy = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type.$VALUES = r0
                return
        }

        private Type(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private Type(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                byte r4 = r3.value
                byte r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum UserInterfaceStyle extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle dark = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle light = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle unspecified = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle.unspecified
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle.light
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle.dark
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle
                java.lang.String r1 = "unspecified"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle.unspecified = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle
                java.lang.String r1 = "light"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle.light = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle
                java.lang.String r1 = "dark"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle.dark = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle.$VALUES = r0
                return
        }

        private UserInterfaceStyle(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private UserInterfaceStyle(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.UserInterfaceStyle intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                byte r4 = r3.value
                byte r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$UserInterfaceStyle r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum ViewAnimation extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation none = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation pop = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation push = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation.none
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation.push
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation.pop
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation
                java.lang.String r1 = "none"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation.none = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation
                java.lang.String r1 = "push"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation.push = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation
                java.lang.String r1 = "pop"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation.pop = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation.$VALUES = r0
                return
        }

        private ViewAnimation(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private ViewAnimation(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                byte r4 = r3.value
                byte r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum ViewRectEdges extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges all = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges bottom = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges left = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges none = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges right = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges top = null;
        public final byte value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.none
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.top
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.left
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.bottom
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.right
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r5 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.all
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges[]{r0, r1, r2, r3, r4, r5}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges
                java.lang.String r1 = "none"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.none = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges
                java.lang.String r1 = "top"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.top = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r1 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges
                java.lang.String r2 = "left"
                r3 = 2
                r1.<init>(r2, r3, r3)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.left = r1
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r2 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges
                java.lang.String r3 = "bottom"
                r4 = 3
                r5 = 4
                r2.<init>(r3, r4, r5)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.bottom = r2
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r3 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges
                java.lang.String r4 = "right"
                r6 = 8
                r3.<init>(r4, r5, r6)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.right = r3
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r4 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges
                byte r0 = r0.value
                byte r1 = r1.value
                r0 = r0 | r1
                byte r1 = r2.value
                r0 = r0 | r1
                byte r1 = r3.value
                r0 = r0 | r1
                byte r0 = (byte) r0
                java.lang.String r1 = "all"
                r2 = 5
                r4.<init>(r1, r2, r0)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.all = r4
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.$VALUES = r0
                return
        }

        private ViewRectEdges(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private ViewRectEdges(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges r3) {
                r0 = this;
                r0.<init>(r1, r2)
                byte r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                byte r4 = r3.value
                byte r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final enum WebContainerErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode> {
        private static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode dialogActionParseFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode failedToGetAccountFromContext = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode failedToGetAccountFromDSID = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode failedToGetJSAccount = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode featureNotSupported = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode fetchMetricsIdentifierActionInvalidArgument = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode fetchMetricsIdentifierActionMissingProvider = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode fetchMetricsIdentifierActionParseFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode fetchMetricsIdentifierActionRunFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode includeAuthKitTokensNotSupported = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode includeiCloudTokensNotSupported = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode invalidPageModel = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode mescalNotSupported = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode metricsActionFailedToEnqueueMetrics = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode networkActionExecuteFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode networkActionInvalidHeader = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode networkActionInvalidMethod = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode networkActionInvalidUrl = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode networkActionParseFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode networkActionParseResultFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode networkActionRunFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode requiresCellularAccessNotSupported = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode resolveFailed = null;
        public static final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode usePrimaryKeychainNotSupported = null;
        public final int value;

        private static /* synthetic */ com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode[] $values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.usePrimaryKeychainNotSupported
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.includeAuthKitTokensNotSupported
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.includeiCloudTokensNotSupported
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r4 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.requiresCellularAccessNotSupported
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r5 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.mescalNotSupported
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r6 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.failedToGetJSAccount
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r7 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.failedToGetAccountFromDSID
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r8 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.failedToGetAccountFromContext
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r9 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.featureNotSupported
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r10 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.networkActionParseFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r11 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.networkActionRunFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r12 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.networkActionInvalidHeader
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r13 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.networkActionInvalidMethod
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r14 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.networkActionInvalidUrl
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r15 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.networkActionExecuteFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r16 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.networkActionParseResultFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r17 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.metricsActionFailedToEnqueueMetrics
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r18 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.invalidPageModel
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r19 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.fetchMetricsIdentifierActionParseFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r20 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.fetchMetricsIdentifierActionRunFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r21 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.fetchMetricsIdentifierActionInvalidArgument
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r22 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.fetchMetricsIdentifierActionMissingProvider
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r23 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.dialogActionParseFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r24 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.resolveFailed
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode[] r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 0
                r2 = 1500(0x5dc, float:2.102E-42)
                java.lang.String r3 = "usePrimaryKeychainNotSupported"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.usePrimaryKeychainNotSupported = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 1
                r2 = 1501(0x5dd, float:2.103E-42)
                java.lang.String r3 = "includeAuthKitTokensNotSupported"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.includeAuthKitTokensNotSupported = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 2
                r2 = 1502(0x5de, float:2.105E-42)
                java.lang.String r3 = "includeiCloudTokensNotSupported"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.includeiCloudTokensNotSupported = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 3
                r2 = 1503(0x5df, float:2.106E-42)
                java.lang.String r3 = "requiresCellularAccessNotSupported"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.requiresCellularAccessNotSupported = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 4
                r2 = 1504(0x5e0, float:2.108E-42)
                java.lang.String r3 = "mescalNotSupported"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.mescalNotSupported = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 5
                r2 = 1505(0x5e1, float:2.109E-42)
                java.lang.String r3 = "failedToGetJSAccount"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.failedToGetJSAccount = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 6
                r2 = 1506(0x5e2, float:2.11E-42)
                java.lang.String r3 = "failedToGetAccountFromDSID"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.failedToGetAccountFromDSID = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 7
                r2 = 1507(0x5e3, float:2.112E-42)
                java.lang.String r3 = "failedToGetAccountFromContext"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.failedToGetAccountFromContext = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 8
                r2 = 1508(0x5e4, float:2.113E-42)
                java.lang.String r3 = "featureNotSupported"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.featureNotSupported = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 9
                r2 = 1510(0x5e6, float:2.116E-42)
                java.lang.String r3 = "networkActionParseFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.networkActionParseFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 10
                r2 = 1511(0x5e7, float:2.117E-42)
                java.lang.String r3 = "networkActionRunFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.networkActionRunFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 11
                r2 = 1512(0x5e8, float:2.119E-42)
                java.lang.String r3 = "networkActionInvalidHeader"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.networkActionInvalidHeader = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 12
                r2 = 1513(0x5e9, float:2.12E-42)
                java.lang.String r3 = "networkActionInvalidMethod"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.networkActionInvalidMethod = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 13
                r2 = 1514(0x5ea, float:2.122E-42)
                java.lang.String r3 = "networkActionInvalidUrl"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.networkActionInvalidUrl = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 14
                r2 = 1515(0x5eb, float:2.123E-42)
                java.lang.String r3 = "networkActionExecuteFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.networkActionExecuteFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 15
                r2 = 1516(0x5ec, float:2.124E-42)
                java.lang.String r3 = "networkActionParseResultFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.networkActionParseResultFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 16
                r2 = 1517(0x5ed, float:2.126E-42)
                java.lang.String r3 = "metricsActionFailedToEnqueueMetrics"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.metricsActionFailedToEnqueueMetrics = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 17
                r2 = 1518(0x5ee, float:2.127E-42)
                java.lang.String r3 = "invalidPageModel"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.invalidPageModel = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 18
                r2 = 1519(0x5ef, float:2.129E-42)
                java.lang.String r3 = "fetchMetricsIdentifierActionParseFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.fetchMetricsIdentifierActionParseFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 19
                r2 = 1520(0x5f0, float:2.13E-42)
                java.lang.String r3 = "fetchMetricsIdentifierActionRunFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.fetchMetricsIdentifierActionRunFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 20
                r2 = 1521(0x5f1, float:2.131E-42)
                java.lang.String r3 = "fetchMetricsIdentifierActionInvalidArgument"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.fetchMetricsIdentifierActionInvalidArgument = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 21
                r2 = 1522(0x5f2, float:2.133E-42)
                java.lang.String r3 = "fetchMetricsIdentifierActionMissingProvider"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.fetchMetricsIdentifierActionMissingProvider = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 22
                r2 = 1523(0x5f3, float:2.134E-42)
                java.lang.String r3 = "dialogActionParseFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.dialogActionParseFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = new com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode
                r1 = 23
                r2 = 1524(0x5f4, float:2.136E-42)
                java.lang.String r3 = "resolveFailed"
                r0.<init>(r3, r1, r2)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.resolveFailed = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.$VALUES = r0
                return
        }

        private WebContainerErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        private WebContainerErrorCode(java.lang.String r1, int r2, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r3.value
                r0.value = r1
                return
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode> r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r1 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode[] values() {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode[] r0 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode[]) r0
                return r0
        }

        public com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WebContainerErrorCode intern() {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L14
                r3 = r0[r2]
                int r4 = r3.value
                int r5 = r6.value
                if (r4 != r5) goto L11
                return r3
            L11:
                int r2 = r2 + 1
                goto L6
            L14:
                return r6
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$WebContainerErrorCode r0 = r0.intern()
                java.lang.String r0 = r0.name()
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public AppleMediaServicesCore() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer Accept();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer AcceptLanguage();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSEvents")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::WebJSEvent*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView AccessibilityChange();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSEvents")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::WebJSEvent*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView AccountChange();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSAccountParameters")
    @org.bytedeco.javacpp.annotation.Const
    public static native org.bytedeco.javacpp.BytePointer AccountFlags();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String AccountFlagsURL();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String AccountFlowURLPatterns();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String AccountImageTTL();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String AccountImageURL();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView Accounts();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSAccountParameters")
    @org.bytedeco.javacpp.annotation.Const
    public static native org.bytedeco.javacpp.BytePointer Active();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView AgeAssurance();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String AgeGroupContentPolicyVideoURLKey();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String AgeSignalResolutionEnabled();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer AltDSID();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native org.bytedeco.javacpp.BytePointer AndroidErrnoCode();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String AnisetteAMDDomains();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String AnisetteAMDFinishProvisioning();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String AnisetteAMDMachineSyncURL();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String AnisetteMDDomains();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String AnisetteMDFinishProvisioning();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String AnisetteMDMachineSyncURL();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer AppContext();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String AppleAgeData();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String AppleAgeSignal();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer AppleTimingApp();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer ApsRelayDidFallback();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Attributes();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String AuthenticateBasicURL();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer Authorization();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BackgroundUpdateProduct();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Badge();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView Bag();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BatchMarketingItemsMediaAPIHost();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BootstrapUpgradeToken();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Buy();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSEvents")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::WebJSEvent*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView BuyConfirmed();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView BuyParams();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BuyProduct();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BuyProductOverrideAddOn();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BuyProductOverrideAppSalableBundle();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BuyProductOverrideApplication();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BuyProductOverrideBooklet();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BuyProductOverridePiece();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BuyProductOverridePlayList();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BuyProductOverridePublication();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BuyProductOverridePublicationChapter();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BuyProductOverrideSeasonPass();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BuyProductOverrideSoftware();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BuyProductOverrideSong();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String BuyProductOverrideVideo();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer CacheControl();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer CachePolicy();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView CallToActionLabel();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView CampaignAttribution();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String CampaignEndpointV2();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView CampaignIdentifier();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String CampaignIgnoreMarketingQueryParam();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String CampaignOnDeviceCleanupDisabled();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String CampaignQueryParamsGatingServerCall();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String CampaignQueryParamsToBeIgnored();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String CampaignQueryParamsToBeRemoved();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView CarrierLink();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView ChannelLink();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer ClientApplication();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer ClientCorrelationKey();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String CommerceBuyURLs();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::CommerceUIURLsKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String CommerceUIURLPatterns();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String CommerceUIURLs();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer ContentEncoding();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer ContentType();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Contents();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer Cookie();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String CountryCode();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSAccountParameters")
    @org.bytedeco.javacpp.annotation.Const
    public static native org.bytedeco.javacpp.BytePointer Credits();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native org.bytedeco.javacpp.BytePointer CryptoErrorCode();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer DSID();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView Data();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::MetricsProperty")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String DeResFields();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView Default();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::MetricsProperty")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String DeniedEvents();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::MetricsProperty")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String DeniedFields();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Details();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView Dialog();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSEvents")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::WebJSEvent*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView DidAppear();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSEvents")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::WebJSEvent*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView DidDisappear();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::MetricsProperty")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String Disabled();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView DisclaimerText();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Display();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String DownloadProduct();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsLoggingSubsystems")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.StdString
    public static native java.lang.String DynamicUI();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::CommerceUIURLsKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String DynamicURLPatterns();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsLoggingSubsystems")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.StdString
    public static native java.lang.String Engagement();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native org.bytedeco.javacpp.BytePointer EngagementPresented();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native org.bytedeco.javacpp.BytePointer ErrorDescription();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native org.bytedeco.javacpp.BytePointer ErrorFailureReason();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native org.bytedeco.javacpp.BytePointer ErrorStatusCode();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native org.bytedeco.javacpp.BytePointer ErrorURL();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer Etag();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer Expires();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String ExternalAppIntegrityHeaders();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String ExternalAppIntegrityPaths();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsLoggingSubsystems")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.StdString
    public static native java.lang.String FPDI();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView FairPlay();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::MetricsProperty::DeResFieldProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String FieldName();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native org.bytedeco.javacpp.BytePointer FinanceErrorCode();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native org.bytedeco.javacpp.BytePointer FinanceErrorFailureType();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSAccountParameters")
    @org.bytedeco.javacpp.annotation.Const
    public static native org.bytedeco.javacpp.BytePointer FirstName();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer GSTokenIdentifier();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String GUIDHeaderRegexes();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String GUIDRegexes();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String GUIDSchemes();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::ContentEncodings")
    public static native org.bytedeco.javacpp.BytePointer Gzip();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView HAR();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native org.bytedeco.javacpp.BytePointer HTTPResponseBody();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer HeaderDate();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView ITFE();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSAccountParameters")
    @org.bytedeco.javacpp.annotation.Const
    public static native org.bytedeco.javacpp.BytePointer IdMSServerProvidedData();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native org.bytedeco.javacpp.BytePointer IdMSServerResponseMessage();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native org.bytedeco.javacpp.BytePointer IdMSServerResponseStatusCode();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Identifier();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String InAppBuy();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView InAppPurchaseOfferName();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Info();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView IsActiveSubscription();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView IsDefault();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView IsFamily();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView IsRecommended();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer IssuingProcess();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::ContentTypes")
    public static native org.bytedeco.javacpp.BytePointer Json();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Kind();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String LanguageTag();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSAccountParameters")
    @org.bytedeco.javacpp.annotation.Const
    public static native org.bytedeco.javacpp.BytePointer LastName();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Link();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView LinkParams();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView LinkURL();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer Location();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String LogOut();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::AllowedAuthTypeHeaderValues")
    public static native org.bytedeco.javacpp.BytePointer Loud();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer MMeDeviceID();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::MetricsProperty::DeResFieldProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String Magnitude();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSAccountParameters")
    @org.bytedeco.javacpp.annotation.Const
    public static native org.bytedeco.javacpp.BytePointer ManagedAppleID();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::CommerceUIURLsKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MappedURLs();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView MarketingArtwork();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MarketingItemMediaAPIPath();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MarketingItemMediaAPIRealmMappings();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView MediaAPI();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSEvents")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::WebJSEvent*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView MediaQueryResultsChange();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MescalSignSAPRequests();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MescalSignSAPSetUp();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MescalSignSAPSetUpCertificate();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MescalSignedActions();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String Metrics();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MetricsAutoDecorateConfigAccountSpecificField();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MetricsAutoDecorateConfigDeviceSpecificField();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MetricsAutoDecorateConfigFieldName();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MetricsAutoDecorateConfigRotationInterval();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MetricsAutoDecorateConfigs();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MetricsAutoDecorateTopics();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"ActionType"})
    public static native java.lang.String MetricsEventKeysActionType();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"Anonymous"})
    public static native java.lang.String MetricsEventKeysAnonymous();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"BaseVersion"})
    public static native java.lang.String MetricsEventKeysBaseVersion();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"BundleIdentifier"})
    public static native java.lang.String MetricsEventKeysBundleIdentifier();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"BundleVersion"})
    public static native java.lang.String MetricsEventKeysBundleVersion();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"CanaryIdentifier"})
    public static native java.lang.String MetricsEventKeysCanaryIdentifier();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"ClientBuildType"})
    public static native java.lang.String MetricsEventKeysClientBuildType();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"ClientIdentifier"})
    public static native java.lang.String MetricsEventKeysClientIdentifier();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"EngagementMetrics"})
    public static native java.lang.String MetricsEventKeysEngagementMetrics();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"HardwareBrand"})
    public static native java.lang.String MetricsEventKeysHardwareBrand();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"HardwareFamily"})
    public static native java.lang.String MetricsEventKeysHardwareFamily();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"HardwareModel"})
    public static native java.lang.String MetricsEventKeysHardwareModel();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"Identifier"})
    public static native java.lang.String MetricsEventKeysIdentifier();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"OperatingSystemBuildNumber"})
    public static native java.lang.String MetricsEventKeysOperatingSystemBuildNumber();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"OperatingSystemName"})
    public static native java.lang.String MetricsEventKeysOperatingSystemName();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"PageContext"})
    public static native java.lang.String MetricsEventKeysPageContext();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"PageDetails"})
    public static native java.lang.String MetricsEventKeysPageDetails();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"PageIdentifier"})
    public static native java.lang.String MetricsEventKeysPageIdentifier();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"PageType"})
    public static native java.lang.String MetricsEventKeysPageType();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"PageUrl"})
    public static native java.lang.String MetricsEventKeysPageUrl();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"Platform"})
    public static native java.lang.String MetricsEventKeysPlatform();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"PlatformVersion"})
    public static native java.lang.String MetricsEventKeysPlatformVersion();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"StorefrontHeader"})
    public static native java.lang.String MetricsEventKeysStorefrontHeader();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"TargetIdentifier"})
    public static native java.lang.String MetricsEventKeysTargetIdentifier();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"TargetType"})
    public static native java.lang.String MetricsEventKeysTargetType();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"TimePoint"})
    public static native java.lang.String MetricsEventKeysTimePoint();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"TimezoneOffset"})
    public static native java.lang.String MetricsEventKeysTimezoneOffset();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"Topic"})
    public static native java.lang.String MetricsEventKeysTopic();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"Type"})
    public static native java.lang.String MetricsEventKeysType();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.Name({"Version"})
    public static native java.lang.String MetricsEventKeysVersion();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MetricsPerformanceCachedResponseSamplingRate();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MetricsPerformanceLoadURLTopic();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MetricsPerformanceSamplingRate();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MetricsPerformanceSessionDuration();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::MetricsProperty")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MetricsURL();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String MetricsUnregister();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView Network();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSEvents")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::WebJSEvent*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView OTPReceived();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView OfferName();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Offers();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MetricsEventKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String OperatingSystemBuildVersion();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::ContentTypes")
    public static native org.bytedeco.javacpp.BytePointer Percent();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Placement();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::ContentTypes")
    public static native org.bytedeco.javacpp.BytePointer Plist();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::MetricsProperty")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String PostFrequency();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView PriceDifferenceForDisplay();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView PriceForDisplay();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView Privacy();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String PrivacyAcknowledgementURL();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView ProductCode();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView Purchase();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView Push();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView Ratings();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String RatingsProviderAppsAllURLKey();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String RatingsProviderAppsURLKey();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String RatingsProviderBooksAllURLKey();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String RatingsProviderBooksURLKey();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String RatingsProviderMediaAllURLKey();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String RatingsProviderMediaURLKey();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String RatingsProviderMusicAllURLKey();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String RatingsProviderMusicURLKey();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String RatingsProviderPodcastsAllURLKey();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String RatingsProviderPodcastsURLKey();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String RatingsProviderVideoAllURLKey();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String RatingsProviderVideoURLKey();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Relationships();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer RequestStorefront();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer RequestingProcess();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView ReviewGating();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String ReviewGatingEnabled();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String ReviewGatingGatingGroups();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String ReviewGatingGatingGroupsBundleIds();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String ReviewGatingGatingGroupsMinPromptInterval();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String ReviewGatingPromptInterval();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String ReviewGatingSessionCount();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String ReviewGatingSessionInterval();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSEvents")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::WebJSEvent*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView RouteResolve();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSEvents")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::WebJSEvent*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView SafariCallback();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSEvents")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::WebJSEvent*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView SafeAreaInsetsDidChange();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::MetricsProperty")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String SamplingDuration();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::MetricsProperty")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String SamplingPercentage();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView Scheduling();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String SecondaryDeviceCreate();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String SecondaryDeviceStatus();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::MetricsProperty")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String SendDisabled();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native org.bytedeco.javacpp.BytePointer ServerErrorCode();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView ServiceTitle();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView ServiceType();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView ServiceTypes();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String ServiceTypesUsingGetUpsellAPI();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer SetCookie();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer SetStorefront();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::MetricsProperty::DeResFieldProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String SignificantDigits();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::AllowedAuthTypeHeaderValues")
    public static native org.bytedeco.javacpp.BytePointer Silent();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer Storefront();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String StorefrontSuffix();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSEvents")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::WebJSEvent*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView SubscriptionChanged();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Subsystem();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Subtitle();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView SuccessAction();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSEvents")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::WebJSEvent*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView TelephonyChange();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Template();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView TemplateParameters();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer Timestamp();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer TimezoneOffset();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Title();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String TokenBackoffInterval();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String TokenBackoffMax();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String TokenRefreshPercentage();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String TokenRefreshTime();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String TokenServiceEnabled();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::MetricsUnregisterProperty")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String Topic();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String TrustedDomains();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView Type();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::ContentTypes")
    public static native org.bytedeco.javacpp.BytePointer UTF8String();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String UpdateProduct();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer UserAgent();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSAccountParameters")
    @org.bytedeco.javacpp.annotation.Const
    public static native org.bytedeco.javacpp.BytePointer Username();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItemActionProperties")
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.mediaservices.amskit.bindings.StringView ValueProposition();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebJSEvents")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::WebJSEvent*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView VideoAuthorizationDenied();

    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::ViewIndex"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native long ViewIndexNotFound();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String VolumeStoreDownloadProduct();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer WT();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String WebAccountSummary();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String WebAuth();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log::Categories")
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::Log::Category*"})
    public static native com.apple.mediaservices.amskit.bindings.StringView WebContainer();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::BagKeys::CommerceUIURLsKeys")
    @org.bytedeco.javacpp.annotation.Const
    public static native java.lang.String WebURLPatterns();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleAMD();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleAMDAction();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleAMDData();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleAMDM();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleActionSignature();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleAllowAuthTypes();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleAlternateId();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleApplicationSite();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleAuthServices();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleClientAppVerification();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleDSID();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleFPDISignature();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleGSToken();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleHBToken();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleIAppProvidedContext();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleIAppleID();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleICK();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleICKGen();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleIClientBundleId();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleIDDeviceUdid();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleIMD();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleIMDData();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleIMDM();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleIMDRInfo();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleIProxiedBundleId();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleIStableId();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleIdMSInternal();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleIdentityToken();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleIgnoreAccountConversion();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleInvokeAuth();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleJETT();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleMD();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleMDAction();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleMDData();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleMDM();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleOriginalURL();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XApplePEToken();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleRedirectURL();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleSBackoff();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleSBackoffServerInfo();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleSetCookie();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleSetUserCookie();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleUserAgent();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XAppleVersionNumber();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XCache();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XGuid();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XMMeClientInfo();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XMmeDeviceId();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::ContentTypes")
    public static native org.bytedeco.javacpp.BytePointer XPlist();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XToken();

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer XXDC();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::IdMS")
    @org.bytedeco.javacpp.annotation.SharedPtr
    public static native com.apple.mediaservices.amskit.bindings.IdMSBagService createEmptyIdMSBagService(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::IdMS")
    @org.bytedeco.javacpp.annotation.SharedPtr
    public static native com.apple.mediaservices.amskit.bindings.IdMSBagService createEmptyIdMSBagService(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IdMS::Environment"}) byte r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::IdMS")
    @org.bytedeco.javacpp.annotation.SharedPtr
    public static native com.apple.mediaservices.amskit.bindings.IdMSBagService createFakeIdMSBagService(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringStringMap r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::IdMS")
    @org.bytedeco.javacpp.annotation.SharedPtr
    public static native com.apple.mediaservices.amskit.bindings.IdMSBagService createFakeIdMSBagService(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringStringMap r1, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IdMS::Environment"}) byte r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::IdMS")
    @org.bytedeco.javacpp.annotation.SharedPtr
    public static native com.apple.mediaservices.amskit.bindings.IdMSBagService createIdMSBagService(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::IdMS")
    @org.bytedeco.javacpp.annotation.SharedPtr
    public static native com.apple.mediaservices.amskit.bindings.IdMSBagService createIdMSBagService(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IdMS::Environment"}) byte r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::IdMS")
    public static native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig defaultUrlMetricsConfig();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native com.apple.mediaservices.amskit.bindings.DataBuffer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native com.apple.mediaservices.amskit.bindings.DataBuffer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::JsonData::EncodeOptions"}) byte r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native com.apple.mediaservices.amskit.bindings.DataBuffer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native com.apple.mediaservices.amskit.bindings.DataBuffer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::JsonData::EncodeOptions"}) byte r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native com.apple.mediaservices.amskit.bindings.DataBuffer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native com.apple.mediaservices.amskit.bindings.DataBuffer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r0, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::JsonData::EncodeOptions"}) byte r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native org.bytedeco.javacpp.Pointer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::AgeGroupContentPolicyMediaType"}) byte r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native org.bytedeco.javacpp.Pointer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.AMSURL r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native org.bytedeco.javacpp.Pointer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicy r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native org.bytedeco.javacpp.Pointer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.ContentRating r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native org.bytedeco.javacpp.Pointer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Error r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native org.bytedeco.javacpp.Pointer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Options r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native org.bytedeco.javacpp.Pointer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.HTTPRequest r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native org.bytedeco.javacpp.Pointer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.HTTPResponse r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native org.bytedeco.javacpp.Pointer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.IdMSStaticBag r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native org.bytedeco.javacpp.Pointer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.RatingSystem r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native org.bytedeco.javacpp.Pointer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.RatingsStorefront r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native org.bytedeco.javacpp.Pointer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.WebClientContext r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native org.bytedeco.javacpp.Pointer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native org.bytedeco.javacpp.Pointer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native org.bytedeco.javacpp.Pointer encode(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r1);

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Name({"operator =="})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native boolean equals(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.AccountChangedMetadata r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.AccountChangedMetadata r1);

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Name({"operator =="})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native boolean equals(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Error r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Error r1);

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::JsonData::EncodeOptions"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::JsonData")
    public static native byte getEncodeOptions(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0);

    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    public static native org.bytedeco.javacpp.BytePointer getHTTPParameterAction();

    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    public static native org.bytedeco.javacpp.BytePointer getHTTPParameterAppleAccount();

    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    public static native org.bytedeco.javacpp.BytePointer getHTTPParameterCacheBuster();

    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    public static native org.bytedeco.javacpp.BytePointer getHTTPParameterCreateSession();

    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    public static native org.bytedeco.javacpp.BytePointer getHTTPParameterDSID();

    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    public static native org.bytedeco.javacpp.BytePointer getHTTPParameterDeviceGUID();

    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    public static native org.bytedeco.javacpp.BytePointer getHTTPParameterPassword();

    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    public static native org.bytedeco.javacpp.BytePointer getHTTPParameterRememberMyPassword();

    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    public static native org.bytedeco.javacpp.BytePointer getHTTPParameterURL();

    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    public static native org.bytedeco.javacpp.BytePointer getHTTPParameterUsername();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.SharedPtr
    public static native com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor getIHandlerAsFinanceHandler(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.network.IHandlerAdaptor r0);

    @org.bytedeco.javacpp.annotation.Cast({"const char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HTTPHeaders")
    public static native org.bytedeco.javacpp.BytePointer iCloudDSID();

    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native void logCurrentException();

    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native void makeAnisetteV3Provider(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"make"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::WebActions::Buy")
    public static native com.apple.mediaservices.amskit.bindings.ExpectedIWebAction makeBuyAction(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::WebClientContext>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.WebClientContext r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native com.apple.mediaservices.amskit.bindings.ExpectedIFairPlayDeviceIdentityProvider makeDlopenNativeFairPlayDeviceIdentityProvider(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native com.apple.mediaservices.amskit.bindings.ExpectedIFairPlayDeviceIdentityProvider makeDlopenNativeFairPlayDeviceIdentityProvider(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::URLPatternMatcher")
    public static native com.apple.mediaservices.amskit.bindings.ExpectedAMSURL map(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r0, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.IBag r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.ExpectedEnumAdapter
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::URLPatternMatcher")
    public static native com.apple.mediaservices.amskit.bindings.ExpectedByte match(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r0, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.IBag r1);

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Name({"operator !="})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native boolean notEquals(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Error r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Error r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"parseBuyParams"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::PurchaseTask")
    public static native com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl parseBuyParams(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::IdMSBackfillAuthenticationTask")
    public static native com.apple.mediaservices.amskit.bindings.AuthenticateResultTask perform(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IdMSBagService r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::CredentialsAuthenticateTask")
    public static native com.apple.mediaservices.amskit.bindings.AuthenticateResultTask perform(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::ChannelLinkTask")
    public static native com.apple.mediaservices.amskit.bindings.ChannelLinkResultTask perform(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::HandleDialogResultTask")
    public static native com.apple.mediaservices.amskit.bindings.UnitTask perform(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DialogResult r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::IdMS::HeartbeatTask")
    public static native com.apple.mediaservices.amskit.bindings.UnitTask perform(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IdMSBagService r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IdMS::HeartbeatTask::LivenessReason"}) byte r3);

    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<>")
    @org.bytedeco.javacpp.annotation.Name({"perform"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::CheckAgeMismatchTask")
    public static native com.apple.mediaservices.amskit.bindings.UnitTask performCheckAgeMismatchTask(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr("AMSCore::ExecuteHTTPRequestTask::IHandler") @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::ExecuteHTTPRequestTask::IHandler>"}) @org.bytedeco.javacpp.annotation.ByPtr com.apple.mediaservices.amskit.network.IHandlerAdaptor r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional r4);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"perform"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::GetAgeSignalsTask")
    public static native com.apple.mediaservices.amskit.bindings.AgeSignalsOptionalTask performGetAgeSignalsTask(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional r3);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native com.apple.mediaservices.amskit.bindings.HTTPResponseTask performICloudAuthentication(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IdMSBagService r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native com.apple.mediaservices.amskit.bindings.HTTPResponseTask performICloudAuthentication(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IdMSBagService r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r2, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r3);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"perform"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::PurchaseTask")
    public static native com.apple.mediaservices.amskit.bindings.PurchaseTaskResultTask performPurchaseTask(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::IdMS::HeartbeatTask")
    public static native com.apple.mediaservices.amskit.bindings.TimePointTask performScheduled(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IdMSBagService r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::IdMS::HeartbeatTask")
    public static native com.apple.mediaservices.amskit.bindings.TimePointTask performScheduled(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IdMSBagService r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r3, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "AMSCore::TimePoint(AMSCore::Clock::now())") com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r4);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::SignOutTask")
    public static native com.apple.mediaservices.amskit.bindings.UnitTask performSignOut(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IdMSBagService r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log")
    public static native org.bytedeco.javacpp.Pointer setRedaction(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log")
    public static native org.bytedeco.javacpp.Pointer setRedaction(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::IData")
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Name({"operator <<"})
    public static native org.bytedeco.javacpp.Pointer shiftLeft(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IData::Encoding"}) byte r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Name({"operator <<"})
    public static native org.bytedeco.javacpp.Pointer shiftLeft(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"AMSCore::INativeAnisetteProvider::AnisetteType"}) @org.bytedeco.javacpp.annotation.Const int r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Name({"operator <<"})
    public static native org.bytedeco.javacpp.Pointer shiftLeft(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicy r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::AcceptPrivacyTask")
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Name({"operator <<"})
    public static native org.bytedeco.javacpp.Pointer shiftLeft(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Name({"operator <<"})
    public static native org.bytedeco.javacpp.Pointer shiftLeft(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Name({"operator <<"})
    public static native org.bytedeco.javacpp.Pointer shiftLeft(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.BagService r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Name({"operator <<"})
    public static native org.bytedeco.javacpp.Pointer shiftLeft(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.ContentRating r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Name({"operator <<"})
    public static native org.bytedeco.javacpp.Pointer shiftLeft(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Name({"operator <<"})
    public static native org.bytedeco.javacpp.Pointer shiftLeft(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.MarketingItem r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Name({"operator <<"})
    public static native org.bytedeco.javacpp.Pointer shiftLeft(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.RatingSystem r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    @org.bytedeco.javacpp.annotation.Name({"operator <<"})
    public static native org.bytedeco.javacpp.Pointer shiftLeft(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.RatingsStorefront r1);

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log")
    public static native boolean shouldRedact();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log")
    public static native boolean shouldRedact(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r0);

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IHTTPMethod"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native int toHTTPMethod(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringView r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static native com.apple.mediaservices.amskit.bindings.StringView toString(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::Log::Level"}) byte r0);

    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    public static native org.bytedeco.javacpp.BytePointer toString(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IMescalProvider::MescalType"}) int r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    @org.bytedeco.javacpp.annotation.SharedPtr
    public static native com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor wrapFinanceRequestHandlerWithDefaultAuthContext(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AuthContext r2);
}
