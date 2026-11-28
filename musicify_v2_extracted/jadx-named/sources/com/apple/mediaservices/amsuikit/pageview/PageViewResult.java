package com.apple.mediaservices.amsuikit.pageview;

import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p179I8.C2316a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "SMSVerified", "UpsellComplete", "Error", "DialogResult", "WebContainerResult", "UserCancelled", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$DialogResult;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$Error;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$SMSVerified;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UpsellComplete;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface PageViewResult {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$DialogResult;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "dialogResult", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "<init>", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;)V", "getDialogResult", "()Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class DialogResult implements PageViewResult {
        public static final int $stable = 8;
        private final com.apple.mediaservices.amskit.dialoghandling.DialogResult dialogResult;

        public DialogResult(com.apple.mediaservices.amskit.dialoghandling.DialogResult dialogResult) {
            C19981l.m26525g(dialogResult, "dialogResult");
            this.dialogResult = dialogResult;
        }

        public static /* synthetic */ DialogResult copy$default(DialogResult dialogResult, com.apple.mediaservices.amskit.dialoghandling.DialogResult dialogResult2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                dialogResult2 = dialogResult.dialogResult;
            }
            return dialogResult.copy(dialogResult2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.apple.mediaservices.amskit.dialoghandling.DialogResult getDialogResult() {
            return this.dialogResult;
        }

        public final DialogResult copy(com.apple.mediaservices.amskit.dialoghandling.DialogResult dialogResult) {
            C19981l.m26525g(dialogResult, "dialogResult");
            return new DialogResult(dialogResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DialogResult) && C19981l.m26521c(this.dialogResult, ((DialogResult) other).dialogResult);
        }

        public final com.apple.mediaservices.amskit.dialoghandling.DialogResult getDialogResult() {
            return this.dialogResult;
        }

        public int hashCode() {
            return this.dialogResult.hashCode();
        }

        public String toString() {
            return "DialogResult(dialogResult=" + this.dialogResult + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$Error;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "exception", "", "<init>", "(Ljava/lang/Throwable;)V", "getException", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Error implements PageViewResult {
        public static final int $stable = 8;
        private final Throwable exception;

        public Error(Throwable exception) {
            C19981l.m26525g(exception, "exception");
            this.exception = exception;
        }

        public static /* synthetic */ Error copy$default(Error error, Throwable th2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                th2 = error.exception;
            }
            return error.copy(th2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getException() {
            return this.exception;
        }

        public final Error copy(Throwable exception) {
            C19981l.m26525g(exception, "exception");
            return new Error(exception);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && C19981l.m26521c(this.exception, ((Error) other).exception);
        }

        public final Throwable getException() {
            return this.exception;
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        public String toString() {
            return "Error(exception=" + this.exception + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$SMSVerified;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class SMSVerified implements PageViewResult {
        public static final int $stable = 0;
        public static final SMSVerified INSTANCE = new SMSVerified();

        private SMSVerified() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SMSVerified);
        }

        public int hashCode() {
            return -2030992808;
        }

        public String toString() {
            return "SMSVerified";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UpsellComplete;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "wasSuccess", "", "<init>", "(Z)V", "getWasSuccess", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class UpsellComplete implements PageViewResult {
        public static final int $stable = 0;
        private final boolean wasSuccess;

        public UpsellComplete(boolean z10) {
            this.wasSuccess = z10;
        }

        public static /* synthetic */ UpsellComplete copy$default(UpsellComplete upsellComplete, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = upsellComplete.wasSuccess;
            }
            return upsellComplete.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getWasSuccess() {
            return this.wasSuccess;
        }

        public final UpsellComplete copy(boolean wasSuccess) {
            return new UpsellComplete(wasSuccess);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpsellComplete) && this.wasSuccess == ((UpsellComplete) other).wasSuccess;
        }

        public final boolean getWasSuccess() {
            return this.wasSuccess;
        }

        public int hashCode() {
            return Boolean.hashCode(this.wasSuccess);
        }

        public String toString() {
            return C2316a.m3648a(new StringBuilder("UpsellComplete(wasSuccess="), this.wasSuccess, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class UserCancelled implements PageViewResult {
        public static final int $stable = 0;
        public static final UserCancelled INSTANCE = new UserCancelled();

        private UserCancelled() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UserCancelled);
        }

        public int hashCode() {
            return 775730973;
        }

        public String toString() {
            return "UserCancelled";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "result", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/Expected;)V", "getResult", "()Lcom/apple/mediaservices/amskit/bindings/Expected;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class WebContainerResult implements PageViewResult {
        public static final int $stable = 8;
        private final Expected<AMSAnyMap> result;

        public WebContainerResult(Expected<AMSAnyMap> result) {
            C19981l.m26525g(result, "result");
            this.result = result;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ WebContainerResult copy$default(WebContainerResult webContainerResult, Expected expected, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                expected = webContainerResult.result;
            }
            return webContainerResult.copy(expected);
        }

        public final Expected<AMSAnyMap> component1() {
            return this.result;
        }

        public final WebContainerResult copy(Expected<AMSAnyMap> result) {
            C19981l.m26525g(result, "result");
            return new WebContainerResult(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WebContainerResult) && C19981l.m26521c(this.result, ((WebContainerResult) other).result);
        }

        public final Expected<AMSAnyMap> getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "WebContainerResult(result=" + this.result + ')';
        }
    }
}
