package com.apple.android.music.utils;

import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class L implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AuthenticateRequest.Type f51147a;

    public L(AuthenticateRequest.Type idMSAuthType) {
        kotlin.jvm.internal.l.g(idMSAuthType, "idMSAuthType");
        this.f51147a = idMSAuthType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof L) && this.f51147a == ((L) obj).f51147a;
    }

    public final int hashCode() {
        return this.f51147a.hashCode();
    }

    public final String toString() {
        return "Show(idMSAuthType=" + this.f51147a + ")";
    }
}
