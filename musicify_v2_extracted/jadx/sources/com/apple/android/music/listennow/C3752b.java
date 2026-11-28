package com.apple.android.music.listennow;

/* JADX INFO: renamed from: com.apple.android.music.listennow.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3752b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f45216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p200j8.B f45217b;

    public C3752b(boolean z10, p200j8.B b10) {
        this.f45216a = z10;
        this.f45217b = b10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3752b)) {
            return false;
        }
        C3752b c3752b = (C3752b) obj;
        return this.f45216a == c3752b.f45216a && kotlin.jvm.internal.l.c(this.f45217b, c3752b.f45217b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f45216a) * 31;
        p200j8.B b10 = this.f45217b;
        return iHashCode + (b10 == null ? 0 : b10.hashCode());
    }

    public final String toString() {
        return "ListenNowConfig(isMotionEnabled=" + this.f45216a + ", concertLocation=" + this.f45217b + ")";
    }
}
