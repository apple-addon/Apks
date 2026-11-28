package com.apple.android.music.storeapi.model.responses;

import com.apple.android.music.storeapi.model.ErrorCode;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/AuthenticationResponse;", "", "errorCode", "Lcom/apple/android/music/storeapi/model/ErrorCode;", "authData", "Lcom/apple/android/music/storeapi/model/responses/AuthData;", "<init>", "(Lcom/apple/android/music/storeapi/model/ErrorCode;Lcom/apple/android/music/storeapi/model/responses/AuthData;)V", "getErrorCode", "()Lcom/apple/android/music/storeapi/model/ErrorCode;", "getAuthData", "()Lcom/apple/android/music/storeapi/model/responses/AuthData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AuthenticationResponse {
    private final AuthData authData;
    private final ErrorCode errorCode;

    public AuthenticationResponse(ErrorCode errorCode, AuthData authData) {
        C19981l.m26525g(errorCode, "errorCode");
        C19981l.m26525g(authData, "authData");
        this.errorCode = errorCode;
        this.authData = authData;
    }

    public static /* synthetic */ AuthenticationResponse copy$default(AuthenticationResponse authenticationResponse, ErrorCode errorCode, AuthData authData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            errorCode = authenticationResponse.errorCode;
        }
        if ((i10 & 2) != 0) {
            authData = authenticationResponse.authData;
        }
        return authenticationResponse.copy(errorCode, authData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ErrorCode getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AuthData getAuthData() {
        return this.authData;
    }

    public final AuthenticationResponse copy(ErrorCode errorCode, AuthData authData) {
        C19981l.m26525g(errorCode, "errorCode");
        C19981l.m26525g(authData, "authData");
        return new AuthenticationResponse(errorCode, authData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthenticationResponse)) {
            return false;
        }
        AuthenticationResponse authenticationResponse = (AuthenticationResponse) other;
        return C19981l.m26521c(this.errorCode, authenticationResponse.errorCode) && C19981l.m26521c(this.authData, authenticationResponse.authData);
    }

    public final AuthData getAuthData() {
        return this.authData;
    }

    public final ErrorCode getErrorCode() {
        return this.errorCode;
    }

    public int hashCode() {
        return this.authData.hashCode() + (this.errorCode.hashCode() * 31);
    }

    public String toString() {
        return "AuthenticationResponse(errorCode=" + this.errorCode + ", authData=" + this.authData + ")";
    }
}
