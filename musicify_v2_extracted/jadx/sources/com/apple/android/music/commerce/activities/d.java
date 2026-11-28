package com.apple.android.music.commerce.activities;

import android.content.Intent;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f39989b;

    public d(int i10, Intent intent) {
        this.f39988a = i10;
        this.f39989b = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f39988a == dVar.f39988a && kotlin.jvm.internal.l.c(this.f39989b, dVar.f39989b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f39988a) * 31;
        Intent intent = this.f39989b;
        return iHashCode + (intent == null ? 0 : intent.hashCode());
    }

    public final String toString() {
        return "SonosAuthResult(resultCode=" + this.f39988a + ", data=" + this.f39989b + ")";
    }
}
