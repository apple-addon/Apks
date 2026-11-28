package com.apple.android.music.listennow;

import kotlin.jvm.internal.C19981l;
import p710j8.C19328B;

/* JADX INFO: renamed from: com.apple.android.music.listennow.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13181b {

    /* JADX INFO: renamed from: a */
    public final boolean f46450a;

    /* JADX INFO: renamed from: b */
    public final C19328B f46451b;

    public C13181b(boolean z10, C19328B c19328b) {
        this.f46450a = z10;
        this.f46451b = c19328b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13181b)) {
            return false;
        }
        C13181b c13181b = (C13181b) obj;
        return this.f46450a == c13181b.f46450a && C19981l.m26521c(this.f46451b, c13181b.f46451b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f46450a) * 31;
        C19328B c19328b = this.f46451b;
        return iHashCode + (c19328b == null ? 0 : c19328b.hashCode());
    }

    public final String toString() {
        return "ListenNowConfig(isMotionEnabled=" + this.f46450a + ", concertLocation=" + this.f46451b + ")";
    }
}
