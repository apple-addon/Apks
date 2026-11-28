package com.apple.android.music.commerce.model;

import com.apple.android.music.mediaapi.models.Recommendation;
import ek.b;
import fk.k0;
import fk.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001e\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003BC\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/apple/android/music/commerce/model/ErrorDialog;", "", "<init>", "()V", "", "seen0", "", "errorKey", "message", Recommendation.DisplayDecoration.EXPLANATION, "okButtonString", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$StoreApi_musicRelease", "(Lcom/apple/android/music/commerce/model/ErrorDialog;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getErrorKey", "()Ljava/lang/String;", "getMessage", "getExplanation", "getOkButtonString", "Companion", "$serializer", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class ErrorDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String errorKey;
    private final String explanation;
    private final String message;
    private final String okButtonString;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/commerce/model/ErrorDialog$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/commerce/model/ErrorDialog;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<ErrorDialog> serializer() {
            return ErrorDialog$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public ErrorDialog() {
    }

    public static final /* synthetic */ void write$Self$StoreApi_musicRelease(ErrorDialog self, b output, e serialDesc) {
        if (output.u0(serialDesc) || self.errorKey != null) {
            output.Z(serialDesc, 0, o0.f58340a, self.errorKey);
        }
        if (output.u0(serialDesc) || self.message != null) {
            output.Z(serialDesc, 1, o0.f58340a, self.message);
        }
        if (output.u0(serialDesc) || self.explanation != null) {
            output.Z(serialDesc, 2, o0.f58340a, self.explanation);
        }
        if (!output.u0(serialDesc) && self.okButtonString == null) {
            return;
        }
        output.Z(serialDesc, 3, o0.f58340a, self.okButtonString);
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

    public /* synthetic */ ErrorDialog(int i10, String str, String str2, String str3, String str4, k0 k0Var) {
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
}
