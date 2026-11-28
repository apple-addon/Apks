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

        public a getMediaErrorCode() {
            return a.values()[errorCode()];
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
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a BadHTTPStatus;
        public static final a DatabaseAPIMisuse;
        public static final a DatabaseBusy;
        public static final a DatabaseConstraintViolation;
        public static final a DatabaseCorruption;
        public static final a DatabaseCreateFunctionFailed;
        public static final a DatabaseCreateModuleFailed;
        public static final a DatabaseDataTooBig;
        public static final a DatabaseDatatypeMismatch;
        public static final a DatabaseDiskFull;
        public static final a DatabaseFilePermissionsDenied;
        public static final a DatabaseFilesystemError;
        public static final a DatabaseIOError;
        public static final a DatabaseInternalError;
        public static final a DatabaseLocked;
        public static final a DatabaseNotADatabase;
        public static final a DatabaseOperationAborted;
        public static final a DatabaseOperationInterrupted;
        public static final a DatabaseOutOfMemory;
        public static final a DatabaseParameterOutOfRange;
        public static final a DatabasePermissionDenied;
        public static final a DatabaseReadonly;
        public static final a DatabaseRowDoesNotExist;
        public static final a DatabaseSQLError;
        public static final a DatabaseSchemaChanged;
        public static final a DatabaseStatementNotAuthorized;
        public static final a DatabaseUnableToLock;
        public static final a DatabaseUnableToOpenFile;
        public static final a DatabaseUnknownError;
        public static final a DatabaseUnmigratable;
        public static final a DatabaseVersionTooNew;
        public static final a FileNotFound;
        public static final a FileUnrecognizedFormat;
        public static final a HTTPRequestFailure;
        public static final a NoError;
        public static final a Timeout;
        public static final a Unknown;

        static {
            a aVar = new a("NoError", 0);
            NoError = aVar;
            a aVar2 = new a("Unknown", 1);
            Unknown = aVar2;
            a aVar3 = new a("FileNotFound", 2);
            FileNotFound = aVar3;
            a aVar4 = new a("FileUnrecognizedFormat", 3);
            FileUnrecognizedFormat = aVar4;
            a aVar5 = new a("Timeout", 4);
            Timeout = aVar5;
            a aVar6 = new a("BadHTTPStatus", 5);
            BadHTTPStatus = aVar6;
            a aVar7 = new a("HTTPRequestFailure", 6);
            HTTPRequestFailure = aVar7;
            a aVar8 = new a("DatabaseFilePermissionsDenied", 7);
            DatabaseFilePermissionsDenied = aVar8;
            a aVar9 = new a("DatabaseSQLError", 8);
            DatabaseSQLError = aVar9;
            a aVar10 = new a("DatabaseInternalError", 9);
            DatabaseInternalError = aVar10;
            a aVar11 = new a("DatabasePermissionDenied", 10);
            DatabasePermissionDenied = aVar11;
            a aVar12 = new a("DatabaseOperationAborted", 11);
            DatabaseOperationAborted = aVar12;
            a aVar13 = new a("DatabaseBusy", 12);
            DatabaseBusy = aVar13;
            a aVar14 = new a("DatabaseLocked", 13);
            DatabaseLocked = aVar14;
            a aVar15 = new a("DatabaseOutOfMemory", 14);
            DatabaseOutOfMemory = aVar15;
            a aVar16 = new a("DatabaseReadonly", 15);
            DatabaseReadonly = aVar16;
            a aVar17 = new a("DatabaseOperationInterrupted", 16);
            DatabaseOperationInterrupted = aVar17;
            a aVar18 = new a("DatabaseIOError", 17);
            DatabaseIOError = aVar18;
            a aVar19 = new a("DatabaseCorruption", 18);
            DatabaseCorruption = aVar19;
            a aVar20 = new a("DatabaseFilesystemError", 19);
            DatabaseFilesystemError = aVar20;
            a aVar21 = new a("DatabaseDiskFull", 20);
            DatabaseDiskFull = aVar21;
            a aVar22 = new a("DatabaseUnableToOpenFile", 21);
            DatabaseUnableToOpenFile = aVar22;
            a aVar23 = new a("DatabaseUnableToLock", 22);
            DatabaseUnableToLock = aVar23;
            a aVar24 = new a("DatabaseSchemaChanged", 23);
            DatabaseSchemaChanged = aVar24;
            a aVar25 = new a("DatabaseDataTooBig", 24);
            DatabaseDataTooBig = aVar25;
            a aVar26 = new a("DatabaseConstraintViolation", 25);
            DatabaseConstraintViolation = aVar26;
            a aVar27 = new a("DatabaseDatatypeMismatch", 26);
            DatabaseDatatypeMismatch = aVar27;
            a aVar28 = new a("DatabaseAPIMisuse", 27);
            DatabaseAPIMisuse = aVar28;
            a aVar29 = new a("DatabaseStatementNotAuthorized", 28);
            DatabaseStatementNotAuthorized = aVar29;
            a aVar30 = new a("DatabaseParameterOutOfRange", 29);
            DatabaseParameterOutOfRange = aVar30;
            a aVar31 = new a("DatabaseNotADatabase", 30);
            DatabaseNotADatabase = aVar31;
            a aVar32 = new a("DatabaseCreateFunctionFailed", 31);
            DatabaseCreateFunctionFailed = aVar32;
            a aVar33 = new a("DatabaseCreateModuleFailed", 32);
            DatabaseCreateModuleFailed = aVar33;
            a aVar34 = new a("DatabaseRowDoesNotExist", 33);
            DatabaseRowDoesNotExist = aVar34;
            a aVar35 = new a("DatabaseVersionTooNew", 34);
            DatabaseVersionTooNew = aVar35;
            a aVar36 = new a("DatabaseUnmigratable", 35);
            DatabaseUnmigratable = aVar36;
            a aVar37 = new a("DatabaseUnknownError", 36);
            DatabaseUnknownError = aVar37;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, aVar18, aVar19, aVar20, aVar21, aVar22, aVar23, aVar24, aVar25, aVar26, aVar27, aVar28, aVar29, aVar30, aVar31, aVar32, aVar33, aVar34, aVar35, aVar36, aVar37};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }
}
