package com.apple.mediaservices.amskit.purchase.commerceapi;

import com.apple.android.music.mediaapi.models.Recommendation;
import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002+*B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J@\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010\u0018¨\u0006,"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;", "", "", "errorKey", "message", Recommendation.DisplayDecoration.EXPLANATION, "okButtonString", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getErrorKey", "getMessage", "getExplanation", "getOkButtonString", "Companion", "$serializer", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class ErrorDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String errorKey;
    private final String explanation;
    private final String message;
    private final String okButtonString;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;", "serializer", "()Lbk/c;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<ErrorDialog> serializer() {
            return ErrorDialog$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public ErrorDialog() {
        this((String) null, (String) null, (String) null, (String) null, 15, (C19976g) null);
    }

    public static /* synthetic */ ErrorDialog copy$default(ErrorDialog errorDialog, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = errorDialog.errorKey;
        }
        if ((i10 & 2) != 0) {
            str2 = errorDialog.message;
        }
        if ((i10 & 4) != 0) {
            str3 = errorDialog.explanation;
        }
        if ((i10 & 8) != 0) {
            str4 = errorDialog.okButtonString;
        }
        return errorDialog.copy(str, str2, str3, str4);
    }

    public static final /* synthetic */ void write$Self$AMSKit_fullRelease(ErrorDialog self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.errorKey != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.errorKey);
        }
        if (output.mo24452u0(serialDesc) || self.message != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.message);
        }
        if (output.mo24452u0(serialDesc) || self.explanation != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.explanation);
        }
        if (!output.mo24452u0(serialDesc) && self.okButtonString == null) {
            return;
        }
        output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.okButtonString);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrorKey() {
        return this.errorKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExplanation() {
        return this.explanation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOkButtonString() {
        return this.okButtonString;
    }

    public final ErrorDialog copy(String errorKey, String message, String explanation, String okButtonString) {
        return new ErrorDialog(errorKey, message, explanation, okButtonString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorDialog)) {
            return false;
        }
        ErrorDialog errorDialog = (ErrorDialog) other;
        return C19981l.m26521c(this.errorKey, errorDialog.errorKey) && C19981l.m26521c(this.message, errorDialog.message) && C19981l.m26521c(this.explanation, errorDialog.explanation) && C19981l.m26521c(this.okButtonString, errorDialog.okButtonString);
    }

    public final String getErrorKey() {
        return this.errorKey;
    }

    public final String getExplanation() {
        return this.explanation;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getOkButtonString() {
        return this.okButtonString;
    }

    public int hashCode() {
        String str = this.errorKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.explanation;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.okButtonString;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ErrorDialog(errorKey=");
        sb2.append(this.errorKey);
        sb2.append(", message=");
        sb2.append(this.message);
        sb2.append(", explanation=");
        sb2.append(this.explanation);
        sb2.append(", okButtonString=");
        return C1787a.m3020f(sb2, this.okButtonString, ')');
    }

    public /* synthetic */ ErrorDialog(int i10, String str, String str2, String str3, String str4, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.errorKey = null;
        } else {
            this.errorKey = str;
        }
        if ((i10 & 2) == 0) {
            this.message = null;
        } else {
            this.message = str2;
        }
        if ((i10 & 4) == 0) {
            this.explanation = null;
        } else {
            this.explanation = str3;
        }
        if ((i10 & 8) == 0) {
            this.okButtonString = null;
        } else {
            this.okButtonString = str4;
        }
    }

    public ErrorDialog(String str, String str2, String str3, String str4) {
        this.errorKey = str;
        this.message = str2;
        this.explanation = str3;
        this.okButtonString = str4;
    }

    public /* synthetic */ ErrorDialog(String str, String str2, String str3, String str4, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }
}
