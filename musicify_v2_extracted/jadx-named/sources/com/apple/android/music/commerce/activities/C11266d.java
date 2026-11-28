package com.apple.android.music.commerce.activities;

import android.content.Intent;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.commerce.activities.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11266d {

    /* JADX INFO: renamed from: a */
    public final int f41168a;

    /* JADX INFO: renamed from: b */
    public final Intent f41169b;

    public C11266d(int i10, Intent intent) {
        this.f41168a = i10;
        this.f41169b = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11266d)) {
            return false;
        }
        C11266d c11266d = (C11266d) obj;
        return this.f41168a == c11266d.f41168a && C19981l.m26521c(this.f41169b, c11266d.f41169b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f41168a) * 31;
        Intent intent = this.f41169b;
        return iHashCode + (intent == null ? 0 : intent.hashCode());
    }

    public final String toString() {
        return "SonosAuthResult(resultCode=" + this.f41168a + ", data=" + this.f41169b + ")";
    }
}
