package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ErrorType;", "", "errorString", "", "<init>", "(Ljava/lang/String;)V", "getErrorString", "()Ljava/lang/String;", "GuaranteedTask", "DefaultError", "CustomErrorType", "Lcom/apple/mediaservices/amskit/bindings/ErrorType$CustomErrorType;", "Lcom/apple/mediaservices/amskit/bindings/ErrorType$DefaultError;", "Lcom/apple/mediaservices/amskit/bindings/ErrorType$GuaranteedTask;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
abstract class ErrorType {
    private final java.lang.String errorString;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ErrorType$CustomErrorType;", "Lcom/apple/mediaservices/amskit/bindings/ErrorType;", "cppErrorType", "", "<init>", "(Ljava/lang/String;)V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CustomErrorType extends com.apple.mediaservices.amskit.bindings.ErrorType {
        public CustomErrorType(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "cppErrorType"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 0
                r1.<init>(r2, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ErrorType$DefaultError;", "Lcom/apple/mediaservices/amskit/bindings/ErrorType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultError extends com.apple.mediaservices.amskit.bindings.ErrorType {
        public static final com.apple.mediaservices.amskit.bindings.ErrorType.DefaultError INSTANCE = null;

        static {
                com.apple.mediaservices.amskit.bindings.ErrorType$DefaultError r0 = new com.apple.mediaservices.amskit.bindings.ErrorType$DefaultError
                r0.<init>()
                com.apple.mediaservices.amskit.bindings.ErrorType.DefaultError.INSTANCE = r0
                return
        }

        private DefaultError() {
                r2 = this;
                java.lang.String r0 = "AMSCore::Error"
                r1 = 0
                r2.<init>(r0, r1)
                return
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.mediaservices.amskit.bindings.ErrorType.DefaultError
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public int hashCode() {
                r0 = this;
                r0 = -470668159(0xffffffffe3f22c81, float:-8.934638E21)
                return r0
        }

        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "DefaultError"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ErrorType$GuaranteedTask;", "Lcom/apple/mediaservices/amskit/bindings/ErrorType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class GuaranteedTask extends com.apple.mediaservices.amskit.bindings.ErrorType {
        public static final com.apple.mediaservices.amskit.bindings.ErrorType.GuaranteedTask INSTANCE = null;

        static {
                com.apple.mediaservices.amskit.bindings.ErrorType$GuaranteedTask r0 = new com.apple.mediaservices.amskit.bindings.ErrorType$GuaranteedTask
                r0.<init>()
                com.apple.mediaservices.amskit.bindings.ErrorType.GuaranteedTask.INSTANCE = r0
                return
        }

        private GuaranteedTask() {
                r2 = this;
                java.lang.String r0 = "void"
                r1 = 0
                r2.<init>(r0, r1)
                return
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.mediaservices.amskit.bindings.ErrorType.GuaranteedTask
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public int hashCode() {
                r0 = this;
                r0 = -1825757125(0xffffffff932d283b, float:-2.1855505E-27)
                return r0
        }

        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "GuaranteedTask"
                return r0
        }
    }

    private ErrorType(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.errorString = r1
            return
    }

    public /* synthetic */ ErrorType(java.lang.String r1, kotlin.jvm.internal.C5263g r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public final java.lang.String getErrorString() {
            r0 = this;
            java.lang.String r0 = r0.errorString
            return r0
    }
}
