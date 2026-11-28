package com.apple.android.music.storeapi.bplist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f50568a;

    public f(int i10) {
        this.f50568a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && f.class == obj.getClass() && this.f50568a == ((f) obj).f50568a;
    }

    public final int hashCode() {
        return this.f50568a;
    }

    public final String toString() {
        int i10 = this.f50568a;
        if (i10 == 0) {
            return "null";
        }
        return "REF " + i10;
    }
}
