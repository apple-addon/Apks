package com.apple.android.mediaservices.javanative.common;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"Error.h"}, link = {"mediaplatform"})
public class MediaPlatformError {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"mediaplatform::ErrorCondition"})
    public class ErrorCondition extends Pointer {
        public ErrorCondition() {
        }

        @Cast({"mediaplatform::ErrorCode"})
        public native int errorCode();

        public EnumC10528a getMediaErrorCode() {
            return EnumC10528a.values()[errorCode()];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<mediaplatform::ErrorCondition>"})
    public class ErrorConditionPtr extends Pointer {
        public ErrorConditionPtr() {
        }

        public native ErrorCondition get();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.mediaservices.javanative.common.MediaPlatformError$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC10528a {
        private static final /* synthetic */ EnumC10528a[] $VALUES;
        public static final EnumC10528a BadHTTPStatus;
        public static final EnumC10528a DatabaseAPIMisuse;
        public static final EnumC10528a DatabaseBusy;
        public static final EnumC10528a DatabaseConstraintViolation;
        public static final EnumC10528a DatabaseCorruption;
        public static final EnumC10528a DatabaseCreateFunctionFailed;
        public static final EnumC10528a DatabaseCreateModuleFailed;
        public static final EnumC10528a DatabaseDataTooBig;
        public static final EnumC10528a DatabaseDatatypeMismatch;
        public static final EnumC10528a DatabaseDiskFull;
        public static final EnumC10528a DatabaseFilePermissionsDenied;
        public static final EnumC10528a DatabaseFilesystemError;
        public static final EnumC10528a DatabaseIOError;
        public static final EnumC10528a DatabaseInternalError;
        public static final EnumC10528a DatabaseLocked;
        public static final EnumC10528a DatabaseNotADatabase;
        public static final EnumC10528a DatabaseOperationAborted;
        public static final EnumC10528a DatabaseOperationInterrupted;
        public static final EnumC10528a DatabaseOutOfMemory;
        public static final EnumC10528a DatabaseParameterOutOfRange;
        public static final EnumC10528a DatabasePermissionDenied;
        public static final EnumC10528a DatabaseReadonly;
        public static final EnumC10528a DatabaseRowDoesNotExist;
        public static final EnumC10528a DatabaseSQLError;
        public static final EnumC10528a DatabaseSchemaChanged;
        public static final EnumC10528a DatabaseStatementNotAuthorized;
        public static final EnumC10528a DatabaseUnableToLock;
        public static final EnumC10528a DatabaseUnableToOpenFile;
        public static final EnumC10528a DatabaseUnknownError;
        public static final EnumC10528a DatabaseUnmigratable;
        public static final EnumC10528a DatabaseVersionTooNew;
        public static final EnumC10528a FileNotFound;
        public static final EnumC10528a FileUnrecognizedFormat;
        public static final EnumC10528a HTTPRequestFailure;
        public static final EnumC10528a NoError;
        public static final EnumC10528a Timeout;
        public static final EnumC10528a Unknown;

        static {
            EnumC10528a enumC10528a = new EnumC10528a("NoError", 0);
            NoError = enumC10528a;
            EnumC10528a enumC10528a2 = new EnumC10528a("Unknown", 1);
            Unknown = enumC10528a2;
            EnumC10528a enumC10528a3 = new EnumC10528a("FileNotFound", 2);
            FileNotFound = enumC10528a3;
            EnumC10528a enumC10528a4 = new EnumC10528a("FileUnrecognizedFormat", 3);
            FileUnrecognizedFormat = enumC10528a4;
            EnumC10528a enumC10528a5 = new EnumC10528a("Timeout", 4);
            Timeout = enumC10528a5;
            EnumC10528a enumC10528a6 = new EnumC10528a("BadHTTPStatus", 5);
            BadHTTPStatus = enumC10528a6;
            EnumC10528a enumC10528a7 = new EnumC10528a("HTTPRequestFailure", 6);
            HTTPRequestFailure = enumC10528a7;
            EnumC10528a enumC10528a8 = new EnumC10528a("DatabaseFilePermissionsDenied", 7);
            DatabaseFilePermissionsDenied = enumC10528a8;
            EnumC10528a enumC10528a9 = new EnumC10528a("DatabaseSQLError", 8);
            DatabaseSQLError = enumC10528a9;
            EnumC10528a enumC10528a10 = new EnumC10528a("DatabaseInternalError", 9);
            DatabaseInternalError = enumC10528a10;
            EnumC10528a enumC10528a11 = new EnumC10528a("DatabasePermissionDenied", 10);
            DatabasePermissionDenied = enumC10528a11;
            EnumC10528a enumC10528a12 = new EnumC10528a("DatabaseOperationAborted", 11);
            DatabaseOperationAborted = enumC10528a12;
            EnumC10528a enumC10528a13 = new EnumC10528a("DatabaseBusy", 12);
            DatabaseBusy = enumC10528a13;
            EnumC10528a enumC10528a14 = new EnumC10528a("DatabaseLocked", 13);
            DatabaseLocked = enumC10528a14;
            EnumC10528a enumC10528a15 = new EnumC10528a("DatabaseOutOfMemory", 14);
            DatabaseOutOfMemory = enumC10528a15;
            EnumC10528a enumC10528a16 = new EnumC10528a("DatabaseReadonly", 15);
            DatabaseReadonly = enumC10528a16;
            EnumC10528a enumC10528a17 = new EnumC10528a("DatabaseOperationInterrupted", 16);
            DatabaseOperationInterrupted = enumC10528a17;
            EnumC10528a enumC10528a18 = new EnumC10528a("DatabaseIOError", 17);
            DatabaseIOError = enumC10528a18;
            EnumC10528a enumC10528a19 = new EnumC10528a("DatabaseCorruption", 18);
            DatabaseCorruption = enumC10528a19;
            EnumC10528a enumC10528a20 = new EnumC10528a("DatabaseFilesystemError", 19);
            DatabaseFilesystemError = enumC10528a20;
            EnumC10528a enumC10528a21 = new EnumC10528a("DatabaseDiskFull", 20);
            DatabaseDiskFull = enumC10528a21;
            EnumC10528a enumC10528a22 = new EnumC10528a("DatabaseUnableToOpenFile", 21);
            DatabaseUnableToOpenFile = enumC10528a22;
            EnumC10528a enumC10528a23 = new EnumC10528a("DatabaseUnableToLock", 22);
            DatabaseUnableToLock = enumC10528a23;
            EnumC10528a enumC10528a24 = new EnumC10528a("DatabaseSchemaChanged", 23);
            DatabaseSchemaChanged = enumC10528a24;
            EnumC10528a enumC10528a25 = new EnumC10528a("DatabaseDataTooBig", 24);
            DatabaseDataTooBig = enumC10528a25;
            EnumC10528a enumC10528a26 = new EnumC10528a("DatabaseConstraintViolation", 25);
            DatabaseConstraintViolation = enumC10528a26;
            EnumC10528a enumC10528a27 = new EnumC10528a("DatabaseDatatypeMismatch", 26);
            DatabaseDatatypeMismatch = enumC10528a27;
            EnumC10528a enumC10528a28 = new EnumC10528a("DatabaseAPIMisuse", 27);
            DatabaseAPIMisuse = enumC10528a28;
            EnumC10528a enumC10528a29 = new EnumC10528a("DatabaseStatementNotAuthorized", 28);
            DatabaseStatementNotAuthorized = enumC10528a29;
            EnumC10528a enumC10528a30 = new EnumC10528a("DatabaseParameterOutOfRange", 29);
            DatabaseParameterOutOfRange = enumC10528a30;
            EnumC10528a enumC10528a31 = new EnumC10528a("DatabaseNotADatabase", 30);
            DatabaseNotADatabase = enumC10528a31;
            EnumC10528a enumC10528a32 = new EnumC10528a("DatabaseCreateFunctionFailed", 31);
            DatabaseCreateFunctionFailed = enumC10528a32;
            EnumC10528a enumC10528a33 = new EnumC10528a("DatabaseCreateModuleFailed", 32);
            DatabaseCreateModuleFailed = enumC10528a33;
            EnumC10528a enumC10528a34 = new EnumC10528a("DatabaseRowDoesNotExist", 33);
            DatabaseRowDoesNotExist = enumC10528a34;
            EnumC10528a enumC10528a35 = new EnumC10528a("DatabaseVersionTooNew", 34);
            DatabaseVersionTooNew = enumC10528a35;
            EnumC10528a enumC10528a36 = new EnumC10528a("DatabaseUnmigratable", 35);
            DatabaseUnmigratable = enumC10528a36;
            EnumC10528a enumC10528a37 = new EnumC10528a("DatabaseUnknownError", 36);
            DatabaseUnknownError = enumC10528a37;
            $VALUES = new EnumC10528a[]{enumC10528a, enumC10528a2, enumC10528a3, enumC10528a4, enumC10528a5, enumC10528a6, enumC10528a7, enumC10528a8, enumC10528a9, enumC10528a10, enumC10528a11, enumC10528a12, enumC10528a13, enumC10528a14, enumC10528a15, enumC10528a16, enumC10528a17, enumC10528a18, enumC10528a19, enumC10528a20, enumC10528a21, enumC10528a22, enumC10528a23, enumC10528a24, enumC10528a25, enumC10528a26, enumC10528a27, enumC10528a28, enumC10528a29, enumC10528a30, enumC10528a31, enumC10528a32, enumC10528a33, enumC10528a34, enumC10528a35, enumC10528a36, enumC10528a37};
        }

        public EnumC10528a() {
            throw null;
        }

        public static EnumC10528a valueOf(String str) {
            return (EnumC10528a) Enum.valueOf(EnumC10528a.class, str);
        }

        public static EnumC10528a[] values() {
            return (EnumC10528a[]) $VALUES.clone();
        }
    }
}
