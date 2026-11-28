package com.apple.android.mediaservices.javanative.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"Error.h"}, link = {"mediaplatform"})
public class MediaPlatformError {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"mediaplatform::ErrorCondition"})
    public class ErrorCondition extends org.bytedeco.javacpp.Pointer {
        final /* synthetic */ com.apple.android.mediaservices.javanative.common.MediaPlatformError this$0;

        public ErrorCondition(com.apple.android.mediaservices.javanative.common.MediaPlatformError r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Cast({"mediaplatform::ErrorCode"})
        public native int errorCode();

        public com.apple.android.mediaservices.javanative.common.MediaPlatformError.a getMediaErrorCode() {
                r1 = this;
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a[] r0 = com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.values()
                int r1 = r1.errorCode()
                r1 = r0[r1]
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<mediaplatform::ErrorCondition>"})
    public class ErrorConditionPtr extends org.bytedeco.javacpp.Pointer {
        final /* synthetic */ com.apple.android.mediaservices.javanative.common.MediaPlatformError this$0;

        public ErrorConditionPtr(com.apple.android.mediaservices.javanative.common.MediaPlatformError r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public native com.apple.android.mediaservices.javanative.common.MediaPlatformError.ErrorCondition get();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.mediaservices.javanative.common.MediaPlatformError.a> {
        private static final /* synthetic */ com.apple.android.mediaservices.javanative.common.MediaPlatformError.a[] $VALUES = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a BadHTTPStatus = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseAPIMisuse = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseBusy = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseConstraintViolation = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseCorruption = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseCreateFunctionFailed = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseCreateModuleFailed = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseDataTooBig = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseDatatypeMismatch = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseDiskFull = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseFilePermissionsDenied = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseFilesystemError = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseIOError = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseInternalError = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseLocked = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseNotADatabase = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseOperationAborted = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseOperationInterrupted = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseOutOfMemory = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseParameterOutOfRange = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabasePermissionDenied = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseReadonly = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseRowDoesNotExist = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseSQLError = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseSchemaChanged = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseStatementNotAuthorized = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseUnableToLock = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseUnableToOpenFile = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseUnknownError = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseUnmigratable = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a DatabaseVersionTooNew = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a FileNotFound = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a FileUnrecognizedFormat = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a HTTPRequestFailure = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a NoError = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a Timeout = null;
        public static final com.apple.android.mediaservices.javanative.common.MediaPlatformError.a Unknown = null;

        static {
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r1 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r0 = "NoError"
                r2 = 0
                r1.<init>(r0, r2)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.NoError = r1
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r2 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r0 = "Unknown"
                r3 = 1
                r2.<init>(r0, r3)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.Unknown = r2
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r3 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r0 = "FileNotFound"
                r4 = 2
                r3.<init>(r0, r4)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.FileNotFound = r3
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r4 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r0 = "FileUnrecognizedFormat"
                r5 = 3
                r4.<init>(r0, r5)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.FileUnrecognizedFormat = r4
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r5 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r0 = "Timeout"
                r6 = 4
                r5.<init>(r0, r6)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.Timeout = r5
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r6 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r0 = "BadHTTPStatus"
                r7 = 5
                r6.<init>(r0, r7)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.BadHTTPStatus = r6
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r7 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r0 = "HTTPRequestFailure"
                r8 = 6
                r7.<init>(r0, r8)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.HTTPRequestFailure = r7
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r8 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r0 = "DatabaseFilePermissionsDenied"
                r9 = 7
                r8.<init>(r0, r9)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseFilePermissionsDenied = r8
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r9 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r0 = "DatabaseSQLError"
                r10 = 8
                r9.<init>(r0, r10)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseSQLError = r9
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r10 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r0 = "DatabaseInternalError"
                r11 = 9
                r10.<init>(r0, r11)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseInternalError = r10
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r11 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r0 = "DatabasePermissionDenied"
                r12 = 10
                r11.<init>(r0, r12)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabasePermissionDenied = r11
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r12 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r0 = "DatabaseOperationAborted"
                r13 = 11
                r12.<init>(r0, r13)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseOperationAborted = r12
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r13 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r0 = "DatabaseBusy"
                r14 = 12
                r13.<init>(r0, r14)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseBusy = r13
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r14 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r0 = "DatabaseLocked"
                r15 = 13
                r14.<init>(r0, r15)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseLocked = r14
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r15 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r0 = "DatabaseOutOfMemory"
                r16 = r1
                r1 = 14
                r15.<init>(r0, r1)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseOutOfMemory = r15
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r0 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r1 = "DatabaseReadonly"
                r17 = r2
                r2 = 15
                r0.<init>(r1, r2)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseReadonly = r0
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r1 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseOperationInterrupted"
                r18 = r0
                r0 = 16
                r1.<init>(r2, r0)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseOperationInterrupted = r1
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r0 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseIOError"
                r19 = r1
                r1 = 17
                r0.<init>(r2, r1)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseIOError = r0
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r1 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseCorruption"
                r20 = r0
                r0 = 18
                r1.<init>(r2, r0)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseCorruption = r1
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r0 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseFilesystemError"
                r21 = r1
                r1 = 19
                r0.<init>(r2, r1)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseFilesystemError = r0
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r1 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseDiskFull"
                r22 = r0
                r0 = 20
                r1.<init>(r2, r0)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseDiskFull = r1
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r0 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseUnableToOpenFile"
                r23 = r1
                r1 = 21
                r0.<init>(r2, r1)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseUnableToOpenFile = r0
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r1 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseUnableToLock"
                r24 = r0
                r0 = 22
                r1.<init>(r2, r0)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseUnableToLock = r1
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r0 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseSchemaChanged"
                r25 = r1
                r1 = 23
                r0.<init>(r2, r1)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseSchemaChanged = r0
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r1 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseDataTooBig"
                r26 = r0
                r0 = 24
                r1.<init>(r2, r0)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseDataTooBig = r1
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r0 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseConstraintViolation"
                r27 = r1
                r1 = 25
                r0.<init>(r2, r1)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseConstraintViolation = r0
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r1 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseDatatypeMismatch"
                r28 = r0
                r0 = 26
                r1.<init>(r2, r0)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseDatatypeMismatch = r1
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r0 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseAPIMisuse"
                r29 = r1
                r1 = 27
                r0.<init>(r2, r1)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseAPIMisuse = r0
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r1 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseStatementNotAuthorized"
                r30 = r0
                r0 = 28
                r1.<init>(r2, r0)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseStatementNotAuthorized = r1
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r0 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseParameterOutOfRange"
                r31 = r1
                r1 = 29
                r0.<init>(r2, r1)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseParameterOutOfRange = r0
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r1 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseNotADatabase"
                r32 = r0
                r0 = 30
                r1.<init>(r2, r0)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseNotADatabase = r1
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r0 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseCreateFunctionFailed"
                r33 = r1
                r1 = 31
                r0.<init>(r2, r1)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseCreateFunctionFailed = r0
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r1 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseCreateModuleFailed"
                r34 = r0
                r0 = 32
                r1.<init>(r2, r0)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseCreateModuleFailed = r1
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r0 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseRowDoesNotExist"
                r35 = r1
                r1 = 33
                r0.<init>(r2, r1)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseRowDoesNotExist = r0
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r1 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseVersionTooNew"
                r36 = r0
                r0 = 34
                r1.<init>(r2, r0)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseVersionTooNew = r1
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r0 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseUnmigratable"
                r37 = r1
                r1 = 35
                r0.<init>(r2, r1)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseUnmigratable = r0
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r1 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError$a
                java.lang.String r2 = "DatabaseUnknownError"
                r38 = r0
                r0 = 36
                r1.<init>(r2, r0)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.DatabaseUnknownError = r1
                r2 = r17
                r17 = r19
                r19 = r21
                r21 = r23
                r23 = r25
                r25 = r27
                r27 = r29
                r29 = r31
                r31 = r33
                r33 = r35
                r35 = r37
                r37 = r1
                r1 = r16
                r16 = r18
                r18 = r20
                r20 = r22
                r22 = r24
                r24 = r26
                r26 = r28
                r28 = r30
                r30 = r32
                r32 = r34
                r34 = r36
                r36 = r38
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a[] r0 = new com.apple.android.mediaservices.javanative.common.MediaPlatformError.a[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37}
                com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.mediaservices.javanative.common.MediaPlatformError.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.mediaservices.javanative.common.MediaPlatformError$a> r0 = com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a r1 = (com.apple.android.mediaservices.javanative.common.MediaPlatformError.a) r1
                return r1
        }

        public static com.apple.android.mediaservices.javanative.common.MediaPlatformError.a[] values() {
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a[] r0 = com.apple.android.mediaservices.javanative.common.MediaPlatformError.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.mediaservices.javanative.common.MediaPlatformError$a[] r0 = (com.apple.android.mediaservices.javanative.common.MediaPlatformError.a[]) r0
                return r0
        }
    }

    public MediaPlatformError() {
            r0 = this;
            r0.<init>()
            return
    }
}
