package com.apple.android.medialibrary.javanative.medialibrary.editLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"Error.h"}, link = {"medialibrarycore"})
public class MediaErr {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"mlcore::MediaError"})
    public class MediaError extends org.bytedeco.javacpp.Pointer {
        final /* synthetic */ com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr this$0;

        public MediaError(com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Cast({"mlcore::MediaErrorCode"})
        public native int errorCode();

        public com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a getMediaErrorCode() {
                r5 = this;
                int r5 = r5.errorCode()
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a[] r0 = com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.values()
                int r1 = r0.length
                r2 = 0
            La:
                if (r2 >= r1) goto L18
                r3 = r0[r2]
                int r4 = com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.a(r3)
                if (r4 != r5) goto L15
                return r3
            L15:
                int r2 = r2 + 1
                goto La
            L18:
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r5 = com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.Unknown
                return r5
        }

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.mediaservices.javanative.common.MediaPlatformError.ErrorCondition platformErrorCondition();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a> {
        private static final /* synthetic */ com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a[] $VALUES = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a CloudServiceClientError = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a CloudServiceDSIDInvalid = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a CloudServiceHTTPRedirection = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a CloudServiceItemIDInvalid = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a CloudServiceMultipleDatabasesFoundError = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a CloudServiceNoPlaylistsFoundError = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a CloudServicePinsFull = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a CloudServiceSagaAddComputerError = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a CloudServiceServerError = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a CloudServiceSessionAlreadyInitialized = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a CloudServiceSessionNotInitialized = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a FairPlayError = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a ImportCancelled = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a ImportFileError = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a ImportParsingFailure = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a ImportTrackNonexistent = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a InvalidEntity = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a InvalidEntityRevision = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a NoError = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a OutOfBounds = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a ParseError = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a Platform = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a Unimplemented = null;
        public static final com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a Unknown = null;
        private final int errorType;

        static {
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r1 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                java.lang.String r0 = "NoError"
                r2 = 0
                r1.<init>(r0, r2, r2)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.NoError = r1
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r2 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                java.lang.String r0 = "Unknown"
                r3 = 1
                r2.<init>(r0, r3, r3)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.Unknown = r2
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r3 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                java.lang.String r0 = "Unimplemented"
                r4 = 2
                r3.<init>(r0, r4, r4)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.Unimplemented = r3
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r4 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                java.lang.String r0 = "Platform"
                r5 = 3
                r4.<init>(r0, r5, r5)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.Platform = r4
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r5 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                java.lang.String r0 = "ParseError"
                r6 = 4
                r5.<init>(r0, r6, r6)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.ParseError = r5
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r6 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                java.lang.String r0 = "FairPlayError"
                r7 = 5
                r6.<init>(r0, r7, r7)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.FairPlayError = r6
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r7 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                java.lang.String r0 = "OutOfBounds"
                r8 = 6
                r7.<init>(r0, r8, r8)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.OutOfBounds = r7
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r8 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r0 = 100
                java.lang.String r9 = "ImportCancelled"
                r10 = 7
                r8.<init>(r9, r10, r0)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.ImportCancelled = r8
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r9 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r0 = 101(0x65, float:1.42E-43)
                java.lang.String r10 = "ImportParsingFailure"
                r11 = 8
                r9.<init>(r10, r11, r0)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.ImportParsingFailure = r9
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r10 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r0 = 102(0x66, float:1.43E-43)
                java.lang.String r11 = "ImportFileError"
                r12 = 9
                r10.<init>(r11, r12, r0)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.ImportFileError = r10
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r11 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r0 = 103(0x67, float:1.44E-43)
                java.lang.String r12 = "ImportTrackNonexistent"
                r13 = 10
                r11.<init>(r12, r13, r0)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.ImportTrackNonexistent = r11
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r12 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r0 = 200(0xc8, float:2.8E-43)
                java.lang.String r13 = "InvalidEntityRevision"
                r14 = 11
                r12.<init>(r13, r14, r0)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.InvalidEntityRevision = r12
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r13 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r0 = 201(0xc9, float:2.82E-43)
                java.lang.String r14 = "InvalidEntity"
                r15 = 12
                r13.<init>(r14, r15, r0)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.InvalidEntity = r13
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r14 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r0 = 300(0x12c, float:4.2E-43)
                java.lang.String r15 = "CloudServiceClientError"
                r16 = r1
                r1 = 13
                r14.<init>(r15, r1, r0)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.CloudServiceClientError = r14
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r15 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r0 = 301(0x12d, float:4.22E-43)
                java.lang.String r1 = "CloudServiceServerError"
                r17 = r2
                r2 = 14
                r15.<init>(r1, r2, r0)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.CloudServiceServerError = r15
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r0 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r1 = 302(0x12e, float:4.23E-43)
                java.lang.String r2 = "CloudServiceHTTPRedirection"
                r18 = r3
                r3 = 15
                r0.<init>(r2, r3, r1)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.CloudServiceHTTPRedirection = r0
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r1 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r2 = 303(0x12f, float:4.25E-43)
                java.lang.String r3 = "CloudServiceDSIDInvalid"
                r19 = r0
                r0 = 16
                r1.<init>(r3, r0, r2)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.CloudServiceDSIDInvalid = r1
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r0 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r2 = 304(0x130, float:4.26E-43)
                java.lang.String r3 = "CloudServiceItemIDInvalid"
                r20 = r1
                r1 = 17
                r0.<init>(r3, r1, r2)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.CloudServiceItemIDInvalid = r0
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r1 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r2 = 305(0x131, float:4.27E-43)
                java.lang.String r3 = "CloudServiceSessionNotInitialized"
                r21 = r0
                r0 = 18
                r1.<init>(r3, r0, r2)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.CloudServiceSessionNotInitialized = r1
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r0 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r2 = 306(0x132, float:4.29E-43)
                java.lang.String r3 = "CloudServiceSessionAlreadyInitialized"
                r22 = r1
                r1 = 19
                r0.<init>(r3, r1, r2)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.CloudServiceSessionAlreadyInitialized = r0
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r1 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r2 = 307(0x133, float:4.3E-43)
                java.lang.String r3 = "CloudServiceMultipleDatabasesFoundError"
                r23 = r0
                r0 = 20
                r1.<init>(r3, r0, r2)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.CloudServiceMultipleDatabasesFoundError = r1
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r0 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r2 = 308(0x134, float:4.32E-43)
                java.lang.String r3 = "CloudServiceNoPlaylistsFoundError"
                r24 = r1
                r1 = 21
                r0.<init>(r3, r1, r2)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.CloudServiceNoPlaylistsFoundError = r0
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r1 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r2 = 309(0x135, float:4.33E-43)
                java.lang.String r3 = "CloudServiceSagaAddComputerError"
                r25 = r0
                r0 = 22
                r1.<init>(r3, r0, r2)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.CloudServiceSagaAddComputerError = r1
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r0 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a
                r2 = 961(0x3c1, float:1.347E-42)
                java.lang.String r3 = "CloudServicePinsFull"
                r26 = r1
                r1 = 23
                r0.<init>(r3, r1, r2)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.CloudServicePinsFull = r0
                r1 = r16
                r2 = r17
                r3 = r18
                r16 = r19
                r17 = r20
                r18 = r21
                r19 = r22
                r20 = r23
                r21 = r24
                r22 = r25
                r23 = r26
                r24 = r0
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a[] r0 = new com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24}
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.$VALUES = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.errorType = r3
                return
        }

        public static /* bridge */ /* synthetic */ int a(com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a r0) {
                int r0 = r0.errorType
                return r0
        }

        public static com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a> r0 = com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r1 = (com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a) r1
                return r1
        }

        public static com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a[] values() {
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a[] r0 = com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a[] r0 = (com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a[]) r0
                return r0
        }

        public final int e() {
                r0 = this;
                int r0 = r0.errorType
                return r0
        }
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public MediaErr() {
            r0 = this;
            r0.<init>()
            return
    }
}
