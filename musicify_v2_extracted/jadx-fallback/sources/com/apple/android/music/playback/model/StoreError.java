package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StoreError {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum ErrorCode extends java.lang.Enum<com.apple.android.music.playback.model.StoreError.ErrorCode> {
        private static final /* synthetic */ com.apple.android.music.playback.model.StoreError.ErrorCode[] $VALUES = null;
        public static final com.apple.android.music.playback.model.StoreError.ErrorCode Canceled = null;
        public static final com.apple.android.music.playback.model.StoreError.ErrorCode CreateAccount = null;
        public static final com.apple.android.music.playback.model.StoreError.ErrorCode FairPlayError = null;
        public static final com.apple.android.music.playback.model.StoreError.ErrorCode FairPlayGUIDError = null;
        public static final com.apple.android.music.playback.model.StoreError.ErrorCode FairPlayImportError = null;
        public static final com.apple.android.music.playback.model.StoreError.ErrorCode FairPlayUnexpectedSubscriptionStatusError = null;
        public static final com.apple.android.music.playback.model.StoreError.ErrorCode InvalidRequestContext = null;
        public static final com.apple.android.music.playback.model.StoreError.ErrorCode MediaPlatformError = null;
        public static final com.apple.android.music.playback.model.StoreError.ErrorCode MissingAccount = null;
        public static final com.apple.android.music.playback.model.StoreError.ErrorCode NoError = null;
        public static final com.apple.android.music.playback.model.StoreError.ErrorCode PlatformDenied = null;
        public static final com.apple.android.music.playback.model.StoreError.ErrorCode SimulatorDenied = null;
        public static final com.apple.android.music.playback.model.StoreError.ErrorCode URLBagKeyNotFound = null;
        public static final com.apple.android.music.playback.model.StoreError.ErrorCode Unknown = null;
        public static final com.apple.android.music.playback.model.StoreError.ErrorCode iTunesStoreError = null;
        int code;

        private static /* synthetic */ com.apple.android.music.playback.model.StoreError.ErrorCode[] $values() {
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = com.apple.android.music.playback.model.StoreError.ErrorCode.NoError
                com.apple.android.music.playback.model.StoreError$ErrorCode r1 = com.apple.android.music.playback.model.StoreError.ErrorCode.Unknown
                com.apple.android.music.playback.model.StoreError$ErrorCode r2 = com.apple.android.music.playback.model.StoreError.ErrorCode.Canceled
                com.apple.android.music.playback.model.StoreError$ErrorCode r3 = com.apple.android.music.playback.model.StoreError.ErrorCode.CreateAccount
                com.apple.android.music.playback.model.StoreError$ErrorCode r4 = com.apple.android.music.playback.model.StoreError.ErrorCode.InvalidRequestContext
                com.apple.android.music.playback.model.StoreError$ErrorCode r5 = com.apple.android.music.playback.model.StoreError.ErrorCode.MissingAccount
                com.apple.android.music.playback.model.StoreError$ErrorCode r6 = com.apple.android.music.playback.model.StoreError.ErrorCode.PlatformDenied
                com.apple.android.music.playback.model.StoreError$ErrorCode r7 = com.apple.android.music.playback.model.StoreError.ErrorCode.SimulatorDenied
                com.apple.android.music.playback.model.StoreError$ErrorCode r8 = com.apple.android.music.playback.model.StoreError.ErrorCode.URLBagKeyNotFound
                com.apple.android.music.playback.model.StoreError$ErrorCode r9 = com.apple.android.music.playback.model.StoreError.ErrorCode.MediaPlatformError
                com.apple.android.music.playback.model.StoreError$ErrorCode r10 = com.apple.android.music.playback.model.StoreError.ErrorCode.iTunesStoreError
                com.apple.android.music.playback.model.StoreError$ErrorCode r11 = com.apple.android.music.playback.model.StoreError.ErrorCode.FairPlayError
                com.apple.android.music.playback.model.StoreError$ErrorCode r12 = com.apple.android.music.playback.model.StoreError.ErrorCode.FairPlayGUIDError
                com.apple.android.music.playback.model.StoreError$ErrorCode r13 = com.apple.android.music.playback.model.StoreError.ErrorCode.FairPlayImportError
                com.apple.android.music.playback.model.StoreError$ErrorCode r14 = com.apple.android.music.playback.model.StoreError.ErrorCode.FairPlayUnexpectedSubscriptionStatusError
                com.apple.android.music.playback.model.StoreError$ErrorCode[] r0 = new com.apple.android.music.playback.model.StoreError.ErrorCode[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}
                return r0
        }

        static {
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = new com.apple.android.music.playback.model.StoreError$ErrorCode
                java.lang.String r1 = "NoError"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.model.StoreError.ErrorCode.NoError = r0
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = new com.apple.android.music.playback.model.StoreError$ErrorCode
                java.lang.String r1 = "Unknown"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.model.StoreError.ErrorCode.Unknown = r0
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = new com.apple.android.music.playback.model.StoreError$ErrorCode
                java.lang.String r1 = "Canceled"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.model.StoreError.ErrorCode.Canceled = r0
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = new com.apple.android.music.playback.model.StoreError$ErrorCode
                java.lang.String r1 = "CreateAccount"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.model.StoreError.ErrorCode.CreateAccount = r0
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = new com.apple.android.music.playback.model.StoreError$ErrorCode
                java.lang.String r1 = "InvalidRequestContext"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.model.StoreError.ErrorCode.InvalidRequestContext = r0
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = new com.apple.android.music.playback.model.StoreError$ErrorCode
                java.lang.String r1 = "MissingAccount"
                r2 = 5
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.model.StoreError.ErrorCode.MissingAccount = r0
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = new com.apple.android.music.playback.model.StoreError$ErrorCode
                java.lang.String r1 = "PlatformDenied"
                r2 = 6
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.model.StoreError.ErrorCode.PlatformDenied = r0
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = new com.apple.android.music.playback.model.StoreError$ErrorCode
                java.lang.String r1 = "SimulatorDenied"
                r2 = 7
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.model.StoreError.ErrorCode.SimulatorDenied = r0
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = new com.apple.android.music.playback.model.StoreError$ErrorCode
                java.lang.String r1 = "URLBagKeyNotFound"
                r2 = 8
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.model.StoreError.ErrorCode.URLBagKeyNotFound = r0
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = new com.apple.android.music.playback.model.StoreError$ErrorCode
                java.lang.String r1 = "MediaPlatformError"
                r2 = 9
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.model.StoreError.ErrorCode.MediaPlatformError = r0
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = new com.apple.android.music.playback.model.StoreError$ErrorCode
                java.lang.String r1 = "iTunesStoreError"
                r2 = 10
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.model.StoreError.ErrorCode.iTunesStoreError = r0
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = new com.apple.android.music.playback.model.StoreError$ErrorCode
                r1 = 11
                r2 = 100
                java.lang.String r3 = "FairPlayError"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.playback.model.StoreError.ErrorCode.FairPlayError = r0
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = new com.apple.android.music.playback.model.StoreError$ErrorCode
                r1 = 12
                r2 = 101(0x65, float:1.42E-43)
                java.lang.String r3 = "FairPlayGUIDError"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.playback.model.StoreError.ErrorCode.FairPlayGUIDError = r0
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = new com.apple.android.music.playback.model.StoreError$ErrorCode
                r1 = 13
                r2 = 102(0x66, float:1.43E-43)
                java.lang.String r3 = "FairPlayImportError"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.playback.model.StoreError.ErrorCode.FairPlayImportError = r0
                com.apple.android.music.playback.model.StoreError$ErrorCode r0 = new com.apple.android.music.playback.model.StoreError$ErrorCode
                r1 = 14
                r2 = 103(0x67, float:1.44E-43)
                java.lang.String r3 = "FairPlayUnexpectedSubscriptionStatusError"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.playback.model.StoreError.ErrorCode.FairPlayUnexpectedSubscriptionStatusError = r0
                com.apple.android.music.playback.model.StoreError$ErrorCode[] r0 = $values()
                com.apple.android.music.playback.model.StoreError.ErrorCode.$VALUES = r0
                return
        }

        private ErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.code = r3
                return
        }

        public static com.apple.android.music.playback.model.StoreError.ErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.playback.model.StoreError$ErrorCode> r0 = com.apple.android.music.playback.model.StoreError.ErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.playback.model.StoreError$ErrorCode r1 = (com.apple.android.music.playback.model.StoreError.ErrorCode) r1
                return r1
        }

        public static com.apple.android.music.playback.model.StoreError.ErrorCode[] values() {
                com.apple.android.music.playback.model.StoreError$ErrorCode[] r0 = com.apple.android.music.playback.model.StoreError.ErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.playback.model.StoreError$ErrorCode[] r0 = (com.apple.android.music.playback.model.StoreError.ErrorCode[]) r0
                return r0
        }

        public int code() {
                r0 = this;
                int r0 = r0.code
                return r0
        }
    }

    public StoreError() {
            r0 = this;
            r0.<init>()
            return
    }
}
