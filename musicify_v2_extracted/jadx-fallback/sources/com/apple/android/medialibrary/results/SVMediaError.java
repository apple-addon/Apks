package com.apple.android.medialibrary.results;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SVMediaError {
    private com.apple.android.medialibrary.results.SVMediaError.a errorCode;
    private com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError nativeError;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.medialibrary.results.SVMediaError.a> {
        private static final /* synthetic */ com.apple.android.medialibrary.results.SVMediaError.a[] $VALUES = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a CloudServiceClientError = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a CloudServiceDSIDInvalid = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a CloudServiceDeferringPlaybackChangesError = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a CloudServiceEntityChangesError = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a CloudServiceHTTPRedirection = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a CloudServiceInvalidBag = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a CloudServiceInvalidLocalRevisionNumber = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a CloudServiceItemIDInvalid = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a CloudServiceMultipleDatabasesFoundError = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a CloudServiceNoPlaylistsFoundError = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a CloudServiceSagaAddComputerError = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a CloudServiceServerError = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a CloudServiceSessionAlreadyInitialized = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a CloudServiceSessionNotInitialized = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a DeviceOutOfMemory = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a FairPlayError = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a ImportCancelled = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a ImportFileError = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a ImportParsingFailure = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a ImportTrackNonexistent = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a InvalidEntity = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a InvalidEntityRevision = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a InvalidMLInstance = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a InvalidResources = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a InvalidState = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a NoError = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a NoInternetAccess = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a OutOfBounds = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a ParseError = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a Platform = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a SavingPlaylistBusy = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a Unimplemented = null;
        public static final com.apple.android.medialibrary.results.SVMediaError.a Unknown = null;
        int errorType;

        static {
                com.apple.android.medialibrary.results.SVMediaError$a r1 = new com.apple.android.medialibrary.results.SVMediaError$a
                java.lang.String r0 = "NoError"
                r2 = 0
                r1.<init>(r0, r2, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.NoError = r1
                com.apple.android.medialibrary.results.SVMediaError$a r2 = new com.apple.android.medialibrary.results.SVMediaError$a
                java.lang.String r0 = "Unknown"
                r3 = 1
                r2.<init>(r0, r3, r3)
                com.apple.android.medialibrary.results.SVMediaError.a.Unknown = r2
                com.apple.android.medialibrary.results.SVMediaError$a r3 = new com.apple.android.medialibrary.results.SVMediaError$a
                java.lang.String r0 = "Unimplemented"
                r4 = 2
                r3.<init>(r0, r4, r4)
                com.apple.android.medialibrary.results.SVMediaError.a.Unimplemented = r3
                com.apple.android.medialibrary.results.SVMediaError$a r4 = new com.apple.android.medialibrary.results.SVMediaError$a
                java.lang.String r0 = "Platform"
                r5 = 3
                r4.<init>(r0, r5, r5)
                com.apple.android.medialibrary.results.SVMediaError.a.Platform = r4
                com.apple.android.medialibrary.results.SVMediaError$a r5 = new com.apple.android.medialibrary.results.SVMediaError$a
                java.lang.String r0 = "ParseError"
                r6 = 4
                r5.<init>(r0, r6, r6)
                com.apple.android.medialibrary.results.SVMediaError.a.ParseError = r5
                com.apple.android.medialibrary.results.SVMediaError$a r6 = new com.apple.android.medialibrary.results.SVMediaError$a
                java.lang.String r0 = "FairPlayError"
                r7 = 5
                r6.<init>(r0, r7, r7)
                com.apple.android.medialibrary.results.SVMediaError.a.FairPlayError = r6
                com.apple.android.medialibrary.results.SVMediaError$a r7 = new com.apple.android.medialibrary.results.SVMediaError$a
                java.lang.String r0 = "OutOfBounds"
                r8 = 6
                r7.<init>(r0, r8, r8)
                com.apple.android.medialibrary.results.SVMediaError.a.OutOfBounds = r7
                com.apple.android.medialibrary.results.SVMediaError$a r8 = new com.apple.android.medialibrary.results.SVMediaError$a
                r0 = 100
                java.lang.String r9 = "ImportCancelled"
                r10 = 7
                r8.<init>(r9, r10, r0)
                com.apple.android.medialibrary.results.SVMediaError.a.ImportCancelled = r8
                com.apple.android.medialibrary.results.SVMediaError$a r9 = new com.apple.android.medialibrary.results.SVMediaError$a
                r0 = 101(0x65, float:1.42E-43)
                java.lang.String r10 = "ImportParsingFailure"
                r11 = 8
                r9.<init>(r10, r11, r0)
                com.apple.android.medialibrary.results.SVMediaError.a.ImportParsingFailure = r9
                com.apple.android.medialibrary.results.SVMediaError$a r10 = new com.apple.android.medialibrary.results.SVMediaError$a
                r0 = 102(0x66, float:1.43E-43)
                java.lang.String r11 = "ImportFileError"
                r12 = 9
                r10.<init>(r11, r12, r0)
                com.apple.android.medialibrary.results.SVMediaError.a.ImportFileError = r10
                com.apple.android.medialibrary.results.SVMediaError$a r11 = new com.apple.android.medialibrary.results.SVMediaError$a
                r0 = 103(0x67, float:1.44E-43)
                java.lang.String r12 = "ImportTrackNonexistent"
                r13 = 10
                r11.<init>(r12, r13, r0)
                com.apple.android.medialibrary.results.SVMediaError.a.ImportTrackNonexistent = r11
                com.apple.android.medialibrary.results.SVMediaError$a r12 = new com.apple.android.medialibrary.results.SVMediaError$a
                r0 = 200(0xc8, float:2.8E-43)
                java.lang.String r13 = "InvalidEntityRevision"
                r14 = 11
                r12.<init>(r13, r14, r0)
                com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntityRevision = r12
                com.apple.android.medialibrary.results.SVMediaError$a r13 = new com.apple.android.medialibrary.results.SVMediaError$a
                r0 = 201(0xc9, float:2.82E-43)
                java.lang.String r14 = "InvalidEntity"
                r15 = 12
                r13.<init>(r14, r15, r0)
                com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity = r13
                com.apple.android.medialibrary.results.SVMediaError$a r14 = new com.apple.android.medialibrary.results.SVMediaError$a
                r0 = 300(0x12c, float:4.2E-43)
                java.lang.String r15 = "CloudServiceClientError"
                r16 = r1
                r1 = 13
                r14.<init>(r15, r1, r0)
                com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceClientError = r14
                com.apple.android.medialibrary.results.SVMediaError$a r15 = new com.apple.android.medialibrary.results.SVMediaError$a
                r0 = 301(0x12d, float:4.22E-43)
                java.lang.String r1 = "CloudServiceServerError"
                r17 = r2
                r2 = 14
                r15.<init>(r1, r2, r0)
                com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceServerError = r15
                com.apple.android.medialibrary.results.SVMediaError$a r0 = new com.apple.android.medialibrary.results.SVMediaError$a
                r1 = 302(0x12e, float:4.23E-43)
                java.lang.String r2 = "CloudServiceHTTPRedirection"
                r18 = r3
                r3 = 15
                r0.<init>(r2, r3, r1)
                com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceHTTPRedirection = r0
                com.apple.android.medialibrary.results.SVMediaError$a r1 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 303(0x12f, float:4.25E-43)
                java.lang.String r3 = "CloudServiceDSIDInvalid"
                r19 = r0
                r0 = 16
                r1.<init>(r3, r0, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceDSIDInvalid = r1
                com.apple.android.medialibrary.results.SVMediaError$a r0 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 304(0x130, float:4.26E-43)
                java.lang.String r3 = "CloudServiceItemIDInvalid"
                r20 = r1
                r1 = 17
                r0.<init>(r3, r1, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceItemIDInvalid = r0
                com.apple.android.medialibrary.results.SVMediaError$a r1 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 305(0x131, float:4.27E-43)
                java.lang.String r3 = "CloudServiceSessionNotInitialized"
                r21 = r0
                r0 = 18
                r1.<init>(r3, r0, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceSessionNotInitialized = r1
                com.apple.android.medialibrary.results.SVMediaError$a r0 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 306(0x132, float:4.29E-43)
                java.lang.String r3 = "CloudServiceSessionAlreadyInitialized"
                r22 = r1
                r1 = 19
                r0.<init>(r3, r1, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceSessionAlreadyInitialized = r0
                com.apple.android.medialibrary.results.SVMediaError$a r1 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 307(0x133, float:4.3E-43)
                java.lang.String r3 = "CloudServiceMultipleDatabasesFoundError"
                r23 = r0
                r0 = 20
                r1.<init>(r3, r0, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceMultipleDatabasesFoundError = r1
                com.apple.android.medialibrary.results.SVMediaError$a r0 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 308(0x134, float:4.32E-43)
                java.lang.String r3 = "CloudServiceNoPlaylistsFoundError"
                r24 = r1
                r1 = 21
                r0.<init>(r3, r1, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceNoPlaylistsFoundError = r0
                com.apple.android.medialibrary.results.SVMediaError$a r1 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 309(0x135, float:4.33E-43)
                java.lang.String r3 = "CloudServiceSagaAddComputerError"
                r25 = r0
                r0 = 22
                r1.<init>(r3, r0, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceSagaAddComputerError = r1
                com.apple.android.medialibrary.results.SVMediaError$a r0 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 310(0x136, float:4.34E-43)
                java.lang.String r3 = "CloudServiceEntityChangesError"
                r26 = r1
                r1 = 23
                r0.<init>(r3, r1, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceEntityChangesError = r0
                com.apple.android.medialibrary.results.SVMediaError$a r1 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 311(0x137, float:4.36E-43)
                java.lang.String r3 = "CloudServiceDeferringPlaybackChangesError"
                r27 = r0
                r0 = 24
                r1.<init>(r3, r0, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceDeferringPlaybackChangesError = r1
                com.apple.android.medialibrary.results.SVMediaError$a r0 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 312(0x138, float:4.37E-43)
                java.lang.String r3 = "CloudServiceInvalidLocalRevisionNumber"
                r28 = r1
                r1 = 25
                r0.<init>(r3, r1, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceInvalidLocalRevisionNumber = r0
                com.apple.android.medialibrary.results.SVMediaError$a r1 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 313(0x139, float:4.39E-43)
                java.lang.String r3 = "CloudServiceInvalidBag"
                r29 = r0
                r0 = 26
                r1.<init>(r3, r0, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceInvalidBag = r1
                com.apple.android.medialibrary.results.SVMediaError$a r0 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 999(0x3e7, float:1.4E-42)
                java.lang.String r3 = "DeviceOutOfMemory"
                r30 = r1
                r1 = 27
                r0.<init>(r3, r1, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.DeviceOutOfMemory = r0
                com.apple.android.medialibrary.results.SVMediaError$a r1 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 1000(0x3e8, float:1.401E-42)
                java.lang.String r3 = "InvalidMLInstance"
                r31 = r0
                r0 = 28
                r1.<init>(r3, r0, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.InvalidMLInstance = r1
                com.apple.android.medialibrary.results.SVMediaError$a r0 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 1001(0x3e9, float:1.403E-42)
                java.lang.String r3 = "NoInternetAccess"
                r32 = r1
                r1 = 29
                r0.<init>(r3, r1, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.NoInternetAccess = r0
                com.apple.android.medialibrary.results.SVMediaError$a r1 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 1002(0x3ea, float:1.404E-42)
                java.lang.String r3 = "SavingPlaylistBusy"
                r33 = r0
                r0 = 30
                r1.<init>(r3, r0, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.SavingPlaylistBusy = r1
                com.apple.android.medialibrary.results.SVMediaError$a r0 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 1003(0x3eb, float:1.406E-42)
                java.lang.String r3 = "InvalidResources"
                r34 = r1
                r1 = 31
                r0.<init>(r3, r1, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.InvalidResources = r0
                com.apple.android.medialibrary.results.SVMediaError$a r1 = new com.apple.android.medialibrary.results.SVMediaError$a
                r2 = 1004(0x3ec, float:1.407E-42)
                java.lang.String r3 = "InvalidState"
                r35 = r0
                r0 = 32
                r1.<init>(r3, r0, r2)
                com.apple.android.medialibrary.results.SVMediaError.a.InvalidState = r1
                r2 = r17
                r3 = r18
                r17 = r20
                r18 = r21
                r20 = r23
                r21 = r24
                r23 = r26
                r24 = r27
                r26 = r29
                r27 = r30
                r29 = r32
                r30 = r33
                r32 = r35
                r33 = r1
                r1 = r16
                r16 = r19
                r19 = r22
                r22 = r25
                r25 = r28
                r28 = r31
                r31 = r34
                com.apple.android.medialibrary.results.SVMediaError$a[] r0 = new com.apple.android.medialibrary.results.SVMediaError.a[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33}
                com.apple.android.medialibrary.results.SVMediaError.a.$VALUES = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.errorType = r3
                return
        }

        public static com.apple.android.medialibrary.results.SVMediaError.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.medialibrary.results.SVMediaError$a> r0 = com.apple.android.medialibrary.results.SVMediaError.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.medialibrary.results.SVMediaError$a r1 = (com.apple.android.medialibrary.results.SVMediaError.a) r1
                return r1
        }

        public static com.apple.android.medialibrary.results.SVMediaError.a[] values() {
                com.apple.android.medialibrary.results.SVMediaError$a[] r0 = com.apple.android.medialibrary.results.SVMediaError.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.medialibrary.results.SVMediaError$a[] r0 = (com.apple.android.medialibrary.results.SVMediaError.a[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.errorType
                return r0
        }
    }

    public SVMediaError() {
            r1 = this;
            r1.<init>()
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.Unknown
            r1.errorCode = r0
            return
    }

    public SVMediaError(int r6) {
            r5 = this;
            r5.<init>()
            com.apple.android.medialibrary.results.SVMediaError$a[] r0 = com.apple.android.medialibrary.results.SVMediaError.a.values()
            int r1 = r0.length
            r2 = 0
        L9:
            if (r2 >= r1) goto L15
            r3 = r0[r2]
            int r4 = r3.errorType
            if (r4 != r6) goto L12
            goto L17
        L12:
            int r2 = r2 + 1
            goto L9
        L15:
            com.apple.android.medialibrary.results.SVMediaError$a r3 = com.apple.android.medialibrary.results.SVMediaError.a.Unknown
        L17:
            r5.errorCode = r3
            return
    }

    public SVMediaError(com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError r7) {
            r6 = this;
            r6.<init>()
            if (r7 == 0) goto L30
            int r0 = r7.errorCode()
            com.apple.android.medialibrary.results.SVMediaError$a[] r1 = com.apple.android.medialibrary.results.SVMediaError.a.values()
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L1b
            r4 = r1[r3]
            int r5 = r4.errorType
            if (r5 != r0) goto L18
            goto L1d
        L18:
            int r3 = r3 + 1
            goto Lf
        L1b:
            com.apple.android.medialibrary.results.SVMediaError$a r4 = com.apple.android.medialibrary.results.SVMediaError.a.Unknown
        L1d:
            r6.errorCode = r4
            r6.nativeError = r7
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.Platform
            if (r4 != r0) goto L2f
            com.apple.android.mediaservices.javanative.common.MediaPlatformError$ErrorCondition r7 = r7.platformErrorCondition()
            com.apple.android.medialibrary.results.SVMediaError$a r7 = r6.parserPlatformError(r7)
            r6.errorCode = r7
        L2f:
            return
        L30:
            com.apple.android.medialibrary.results.SVMediaError$a r7 = com.apple.android.medialibrary.results.SVMediaError.a.Unknown
            r6.errorCode = r7
            return
    }

    public SVMediaError(com.apple.android.medialibrary.results.SVMediaError.a r1) {
            r0 = this;
            r0.<init>()
            r0.errorCode = r1
            return
    }

    private com.apple.android.medialibrary.results.SVMediaError.a parserPlatformError(com.apple.android.mediaservices.javanative.common.MediaPlatformError.ErrorCondition r2) {
            r1 = this;
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.Platform
            if (r2 == 0) goto L1d
            com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r2 = r2.getMediaErrorCode()
            java.util.Objects.toString(r2)
            com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r0 = com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseDiskFull
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L1b
            com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r0 = com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseOutOfMemory
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L1d
        L1b:
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.DeviceOutOfMemory
        L1d:
            return r1
    }

    public com.apple.android.medialibrary.results.SVMediaError.a code() {
            r0 = this;
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r0.errorCode
            return r0
    }
}
