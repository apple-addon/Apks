package com.apple.android.music.navigation.deeplink;

import android.content.Intent;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13386D {

    /* JADX INFO: renamed from: a */
    public final int f46819a;

    /* JADX INFO: renamed from: b */
    public final Intent f46820b;

    public C13386D(int i10, Intent intent) {
        this.f46819a = i10;
        this.f46820b = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13386D)) {
            return false;
        }
        C13386D c13386d = (C13386D) obj;
        return this.f46819a == c13386d.f46819a && C19981l.m26521c(this.f46820b, c13386d.f46820b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f46819a) * 31;
        Intent intent = this.f46820b;
        return iHashCode + (intent == null ? 0 : intent.hashCode());
    }

    public final String toString() {
        return "SdkAuthResult(resultCode=" + this.f46819a + ", data=" + this.f46820b + ")";
    }
}
