package com.apple.android.music.navigation.deeplink;

import android.content.Intent;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f45571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f45572b;

    public D(int i10, Intent intent) {
        this.f45571a = i10;
        this.f45572b = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d10 = (D) obj;
        return this.f45571a == d10.f45571a && kotlin.jvm.internal.l.c(this.f45572b, d10.f45572b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f45571a) * 31;
        Intent intent = this.f45572b;
        return iHashCode + (intent == null ? 0 : intent.hashCode());
    }

    public final String toString() {
        return "SdkAuthResult(resultCode=" + this.f45571a + ", data=" + this.f45572b + ")";
    }
}
