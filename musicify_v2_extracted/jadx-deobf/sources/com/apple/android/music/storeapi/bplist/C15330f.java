package com.apple.android.music.storeapi.bplist;

/* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15330f {

    /* JADX INFO: renamed from: a */
    public final int f51939a;

    public C15330f(int i10) {
        this.f51939a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C15330f.class == obj.getClass() && this.f51939a == ((C15330f) obj).f51939a;
    }

    public final int hashCode() {
        return this.f51939a;
    }

    public final String toString() {
        int i10 = this.f51939a;
        if (i10 == 0) {
            return "null";
        }
        return "REF " + i10;
    }
}
