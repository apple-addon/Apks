package com.apple.android.music.commerce.billing.model;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Error$$serializer;
import ek.b;
import fk.J;
import fk.i0;
import fk.k0;
import fk.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\b\u0017\u0018\u0000 )2\u00020\u0001:\u0002*)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BI\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0002\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\"\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&¨\u0006+"}, d2 = {"Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "", "<init>", "()V", "", "seen0", "responseCode", "", "Lcom/apple/android/music/mediaapi/models/Error;", "errors", "", "error", "code", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;Lek/b;Ldk/e;)V", "Ljava/lang/Integer;", "getResponseCode", "()Ljava/lang/Integer;", "setResponseCode", "(Ljava/lang/Integer;)V", "[Lcom/apple/android/music/mediaapi/models/Error;", "getErrors", "()[Lcom/apple/android/music/mediaapi/models/Error;", "setErrors", "([Lcom/apple/android/music/mediaapi/models/Error;)V", "Ljava/lang/String;", "getError", "()Ljava/lang/String;", "setError", "(Ljava/lang/String;)V", "getCode", "setCode", "Companion", "$serializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public class ITunesAuthBaseResponse {
    private String code;
    private String error;
    private Error[] errors;
    private Integer responseCode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final c<Object>[] $childSerializers = {null, new i0(G.f62970a.b(Error.class), Error$$serializer.INSTANCE), null, null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<ITunesAuthBaseResponse> serializer() {
            return ITunesAuthBaseResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public ITunesAuthBaseResponse() {
    }

    public static final /* synthetic */ void write$Self(ITunesAuthBaseResponse self, b output, e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        if (output.u0(serialDesc) || self.responseCode != null) {
            output.Z(serialDesc, 0, J.f58272a, self.responseCode);
        }
        if (output.u0(serialDesc) || self.errors != null) {
            output.Z(serialDesc, 1, cVarArr[1], self.errors);
        }
        if (output.u0(serialDesc) || self.error != null) {
            output.Z(serialDesc, 2, o0.f58340a, self.error);
        }
        if (!output.u0(serialDesc) && self.code == null) {
            return;
        }
        output.Z(serialDesc, 3, o0.f58340a, self.code);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getError() {
        return this.error;
    }

    public final Error[] getErrors() {
        return this.errors;
    }

    public final Integer getResponseCode() {
        return this.responseCode;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setError(String str) {
        this.error = str;
    }

    public final void setErrors(Error[] errorArr) {
        this.errors = errorArr;
    }

    public final void setResponseCode(Integer num) {
        this.responseCode = num;
    }

    public /* synthetic */ ITunesAuthBaseResponse(int i10, Integer num, Error[] errorArr, String str, String str2, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.responseCode = null;
        } else {
            this.responseCode = num;
        }
        if ((i10 & 2) == 0) {
            this.errors = null;
        } else {
            this.errors = errorArr;
        }
        if ((i10 & 4) == 0) {
            this.error = null;
        } else {
            this.error = str;
        }
        if ((i10 & 8) == 0) {
            this.code = null;
        } else {
            this.code = str2;
        }
    }
}
