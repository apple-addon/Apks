package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "SMSVerified", "UpsellComplete", "Error", "DialogResult", "WebContainerResult", "UserCancelled", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$DialogResult;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$Error;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$SMSVerified;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UpsellComplete;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PageViewResult {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$DialogResult;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "dialogResult", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "<init>", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;)V", "getDialogResult", "()Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DialogResult implements com.apple.mediaservices.amsuikit.pageview.PageViewResult {
        public static final int $stable = 8;
        private final com.apple.mediaservices.amskit.dialoghandling.DialogResult dialogResult;

        public DialogResult(com.apple.mediaservices.amskit.dialoghandling.DialogResult r2) {
                r1 = this;
                java.lang.String r0 = "dialogResult"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.dialogResult = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewResult.DialogResult copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewResult.DialogResult r0, com.apple.mediaservices.amskit.dialoghandling.DialogResult r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.mediaservices.amskit.dialoghandling.DialogResult r1 = r0.dialogResult
            L6:
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$DialogResult r0 = r0.copy(r1)
                return r0
        }

        public final com.apple.mediaservices.amskit.dialoghandling.DialogResult component1() {
                r0 = this;
                com.apple.mediaservices.amskit.dialoghandling.DialogResult r0 = r0.dialogResult
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.PageViewResult.DialogResult copy(com.apple.mediaservices.amskit.dialoghandling.DialogResult r1) {
                r0 = this;
                java.lang.String r0 = "dialogResult"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$DialogResult r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewResult$DialogResult
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewResult.DialogResult
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$DialogResult r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewResult.DialogResult) r4
                com.apple.mediaservices.amskit.dialoghandling.DialogResult r3 = r3.dialogResult
                com.apple.mediaservices.amskit.dialoghandling.DialogResult r4 = r4.dialogResult
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final com.apple.mediaservices.amskit.dialoghandling.DialogResult getDialogResult() {
                r0 = this;
                com.apple.mediaservices.amskit.dialoghandling.DialogResult r0 = r0.dialogResult
                return r0
        }

        public int hashCode() {
                r0 = this;
                com.apple.mediaservices.amskit.dialoghandling.DialogResult r0 = r0.dialogResult
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DialogResult(dialogResult="
                r0.<init>(r1)
                com.apple.mediaservices.amskit.dialoghandling.DialogResult r2 = r2.dialogResult
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$Error;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "exception", "", "<init>", "(Ljava/lang/Throwable;)V", "getException", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Error implements com.apple.mediaservices.amsuikit.pageview.PageViewResult {
        public static final int $stable = 8;
        private final java.lang.Throwable exception;

        public Error(java.lang.Throwable r2) {
                r1 = this;
                java.lang.String r0 = "exception"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.exception = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewResult.Error copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewResult.Error r0, java.lang.Throwable r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                java.lang.Throwable r1 = r0.exception
            L6:
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$Error r0 = r0.copy(r1)
                return r0
        }

        public final java.lang.Throwable component1() {
                r0 = this;
                java.lang.Throwable r0 = r0.exception
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.PageViewResult.Error copy(java.lang.Throwable r1) {
                r0 = this;
                java.lang.String r0 = "exception"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$Error r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewResult$Error
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewResult.Error
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$Error r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewResult.Error) r4
                java.lang.Throwable r3 = r3.exception
                java.lang.Throwable r4 = r4.exception
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final java.lang.Throwable getException() {
                r0 = this;
                java.lang.Throwable r0 = r0.exception
                return r0
        }

        public int hashCode() {
                r0 = this;
                java.lang.Throwable r0 = r0.exception
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Error(exception="
                r0.<init>(r1)
                java.lang.Throwable r2 = r2.exception
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$SMSVerified;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SMSVerified implements com.apple.mediaservices.amsuikit.pageview.PageViewResult {
        public static final int $stable = 0;
        public static final com.apple.mediaservices.amsuikit.pageview.PageViewResult.SMSVerified INSTANCE = null;

        static {
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$SMSVerified r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewResult$SMSVerified
                r0.<init>()
                com.apple.mediaservices.amsuikit.pageview.PageViewResult.SMSVerified.INSTANCE = r0
                return
        }

        private SMSVerified() {
                r0 = this;
                r0.<init>()
                return
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewResult.SMSVerified
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public int hashCode() {
                r0 = this;
                r0 = -2030992808(0xffffffff86f18258, float:-9.084565E-35)
                return r0
        }

        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "SMSVerified"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UpsellComplete;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "wasSuccess", "", "<init>", "(Z)V", "getWasSuccess", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UpsellComplete implements com.apple.mediaservices.amsuikit.pageview.PageViewResult {
        public static final int $stable = 0;
        private final boolean wasSuccess;

        public UpsellComplete(boolean r1) {
                r0 = this;
                r0.<init>()
                r0.wasSuccess = r1
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewResult.UpsellComplete copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewResult.UpsellComplete r0, boolean r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                boolean r1 = r0.wasSuccess
            L6:
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$UpsellComplete r0 = r0.copy(r1)
                return r0
        }

        public final boolean component1() {
                r0 = this;
                boolean r0 = r0.wasSuccess
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.PageViewResult.UpsellComplete copy(boolean r1) {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$UpsellComplete r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewResult$UpsellComplete
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewResult.UpsellComplete
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$UpsellComplete r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewResult.UpsellComplete) r4
                boolean r3 = r3.wasSuccess
                boolean r4 = r4.wasSuccess
                if (r3 == r4) goto L13
                return r2
            L13:
                return r0
        }

        public final boolean getWasSuccess() {
                r0 = this;
                boolean r0 = r0.wasSuccess
                return r0
        }

        public int hashCode() {
                r0 = this;
                boolean r0 = r0.wasSuccess
                int r0 = java.lang.Boolean.hashCode(r0)
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "UpsellComplete(wasSuccess="
                r0.<init>(r1)
                boolean r2 = r2.wasSuccess
                r1 = 41
                java.lang.String r2 = I8.a.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UserCancelled implements com.apple.mediaservices.amsuikit.pageview.PageViewResult {
        public static final int $stable = 0;
        public static final com.apple.mediaservices.amsuikit.pageview.PageViewResult.UserCancelled INSTANCE = null;

        static {
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$UserCancelled r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewResult$UserCancelled
                r0.<init>()
                com.apple.mediaservices.amsuikit.pageview.PageViewResult.UserCancelled.INSTANCE = r0
                return
        }

        private UserCancelled() {
                r0 = this;
                r0.<init>()
                return
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewResult.UserCancelled
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public int hashCode() {
                r0 = this;
                r0 = 775730973(0x2e3cb71d, float:4.2908888E-11)
                return r0
        }

        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "UserCancelled"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "result", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/Expected;)V", "getResult", "()Lcom/apple/mediaservices/amskit/bindings/Expected;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class WebContainerResult implements com.apple.mediaservices.amsuikit.pageview.PageViewResult {
        public static final int $stable = 8;
        private final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> result;

        public WebContainerResult(com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> r2) {
                r1 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.result = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewResult.WebContainerResult copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewResult.WebContainerResult r0, com.apple.mediaservices.amskit.bindings.Expected r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> r1 = r0.result
            L6:
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$WebContainerResult r0 = r0.copy(r1)
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> component1() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> r0 = r0.result
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.PageViewResult.WebContainerResult copy(com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> r1) {
                r0 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$WebContainerResult r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewResult$WebContainerResult
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewResult.WebContainerResult
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$WebContainerResult r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewResult.WebContainerResult) r4
                com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> r3 = r3.result
                com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> r4 = r4.result
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> getResult() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> r0 = r0.result
                return r0
        }

        public int hashCode() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> r0 = r0.result
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "WebContainerResult(result="
                r0.<init>(r1)
                com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> r2 = r2.result
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }
}
