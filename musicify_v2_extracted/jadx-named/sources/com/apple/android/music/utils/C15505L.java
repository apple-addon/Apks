package com.apple.android.music.utils;

import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.utils.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15505L implements InterfaceC15530V {

    /* JADX INFO: renamed from: a */
    public final AuthenticateRequest.Type f52527a;

    public C15505L(AuthenticateRequest.Type idMSAuthType) {
        C19981l.m26525g(idMSAuthType, "idMSAuthType");
        this.f52527a = idMSAuthType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C15505L) && this.f52527a == ((C15505L) obj).f52527a;
    }

    public final int hashCode() {
        return this.f52527a.hashCode();
    }

    public final String toString() {
        return "Show(idMSAuthType=" + this.f52527a + ")";
    }
}
