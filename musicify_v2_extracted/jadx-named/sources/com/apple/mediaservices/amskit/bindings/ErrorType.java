package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ErrorType;", "", "errorString", "", "<init>", "(Ljava/lang/String;)V", "getErrorString", "()Ljava/lang/String;", "GuaranteedTask", "DefaultError", "CustomErrorType", "Lcom/apple/mediaservices/amskit/bindings/ErrorType$CustomErrorType;", "Lcom/apple/mediaservices/amskit/bindings/ErrorType$DefaultError;", "Lcom/apple/mediaservices/amskit/bindings/ErrorType$GuaranteedTask;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
abstract class ErrorType {
    private final String errorString;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ErrorType$CustomErrorType;", "Lcom/apple/mediaservices/amskit/bindings/ErrorType;", "cppErrorType", "", "<init>", "(Ljava/lang/String;)V", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class CustomErrorType extends ErrorType {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomErrorType(String cppErrorType) {
            super(cppErrorType, null);
            C19981l.m26525g(cppErrorType, "cppErrorType");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ErrorType$DefaultError;", "Lcom/apple/mediaservices/amskit/bindings/ErrorType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class DefaultError extends ErrorType {
        public static final DefaultError INSTANCE = new DefaultError();

        private DefaultError() {
            super("AMSCore::Error", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DefaultError);
        }

        public int hashCode() {
            return -470668159;
        }

        public String toString() {
            return "DefaultError";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ErrorType$GuaranteedTask;", "Lcom/apple/mediaservices/amskit/bindings/ErrorType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class GuaranteedTask extends ErrorType {
        public static final GuaranteedTask INSTANCE = new GuaranteedTask();

        private GuaranteedTask() {
            super("void", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof GuaranteedTask);
        }

        public int hashCode() {
            return -1825757125;
        }

        public String toString() {
            return "GuaranteedTask";
        }
    }

    public /* synthetic */ ErrorType(String str, C19976g c19976g) {
        this(str);
    }

    public final String getErrorString() {
        return this.errorString;
    }

    private ErrorType(String str) {
        this.errorString = str;
    }
}
