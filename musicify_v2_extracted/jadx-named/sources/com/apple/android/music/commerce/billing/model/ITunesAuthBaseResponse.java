package com.apple.android.music.commerce.billing.model;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Error$$serializer;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18554i0;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\b\u0017\u0018\u0000 )2\u00020\u0001:\u0002*)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BI\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0002\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\"\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&¨\u0006+"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "", "<init>", "()V", "", "seen0", "responseCode", "", "Lcom/apple/android/music/mediaapi/models/Error;", "errors", "", "error", "code", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;Lek/b;Ldk/e;)V", "Ljava/lang/Integer;", "getResponseCode", "()Ljava/lang/Integer;", "setResponseCode", "(Ljava/lang/Integer;)V", "[Lcom/apple/android/music/mediaapi/models/Error;", "getErrors", "()[Lcom/apple/android/music/mediaapi/models/Error;", "setErrors", "([Lcom/apple/android/music/mediaapi/models/Error;)V", "Ljava/lang/String;", "getError", "()Ljava/lang/String;", "setError", "(Ljava/lang/String;)V", "getCode", "setCode", "Companion", "$serializer", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class ITunesAuthBaseResponse {
    private String code;
    private String error;
    private Error[] errors;
    private Integer responseCode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, new C18554i0(C19965G.f64588a.mo26494b(Error.class), Error$$serializer.INSTANCE), null, null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "serializer", "()Lbk/c;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<ITunesAuthBaseResponse> serializer() {
            return ITunesAuthBaseResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public ITunesAuthBaseResponse() {
    }

    public static final /* synthetic */ void write$Self(ITunesAuthBaseResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.responseCode != null) {
            output.mo3434Z(serialDesc, 0, C18521J.f59822a, self.responseCode);
        }
        if (output.mo24452u0(serialDesc) || self.errors != null) {
            output.mo3434Z(serialDesc, 1, interfaceC10091cArr[1], self.errors);
        }
        if (output.mo24452u0(serialDesc) || self.error != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.error);
        }
        if (!output.mo24452u0(serialDesc) && self.code == null) {
            return;
        }
        output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.code);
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

    public /* synthetic */ ITunesAuthBaseResponse(int i10, Integer num, Error[] errorArr, String str, String str2, C18558k0 c18558k0) {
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
