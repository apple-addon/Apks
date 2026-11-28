package com.apple.mediaservices.amsfacade;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0017\u001a\u00020\u0005H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ0\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, m26487d2 = {"Lcom/apple/mediaservices/amsfacade/ErrorCode;", "", "value", "Lcom/apple/mediaservices/amsfacade/Error;", "msg", "", "serverCode", "", "<init>", "(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;)V", "getValue", "()Lcom/apple/mediaservices/amsfacade/Error;", "getMsg", "()Ljava/lang/String;", "getServerCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "stack", "", "Ljava/lang/StackTraceElement;", "getStack", "()[Ljava/lang/StackTraceElement;", "[Ljava/lang/StackTraceElement;", "toString", "component1", "component2", "component3", "copy", "(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;)Lcom/apple/mediaservices/amsfacade/ErrorCode;", "equals", "", "other", "hashCode", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ErrorCode {
    public static final int $stable = 8;
    private final String msg;
    private final Integer serverCode;
    private final transient StackTraceElement[] stack;
    private final Error value;

    public ErrorCode() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ErrorCode copy$default(ErrorCode errorCode, Error error, String str, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            error = errorCode.value;
        }
        if ((i10 & 2) != 0) {
            str = errorCode.msg;
        }
        if ((i10 & 4) != 0) {
            num = errorCode.serverCode;
        }
        return errorCode.copy(error, str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Error getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getServerCode() {
        return this.serverCode;
    }

    public final ErrorCode copy(Error value, String msg, Integer serverCode) {
        C19981l.m26525g(value, "value");
        return new ErrorCode(value, msg, serverCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorCode)) {
            return false;
        }
        ErrorCode errorCode = (ErrorCode) other;
        return this.value == errorCode.value && C19981l.m26521c(this.msg, errorCode.msg) && C19981l.m26521c(this.serverCode, errorCode.serverCode);
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Integer getServerCode() {
        return this.serverCode;
    }

    public final StackTraceElement[] getStack() {
        return this.stack;
    }

    public final Error getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.value.hashCode() * 31;
        String str = this.msg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.serverCode;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return this.value + " [serverCode=" + this.serverCode + " serverMessage=\"" + this.msg + "\"]";
    }

    public ErrorCode(Error value, String str, Integer num) {
        C19981l.m26525g(value, "value");
        this.value = value;
        this.msg = str;
        this.serverCode = num;
        this.stack = null;
    }

    public /* synthetic */ ErrorCode(Error error, String str, Integer num, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? Error.DefaultFailure : error, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : num);
    }
}
