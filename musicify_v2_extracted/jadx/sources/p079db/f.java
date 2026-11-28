package p079db;

import J3.B;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f56713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f56714b;

    public f(int i10, String str) {
        this.f56713a = i10;
        this.f56714b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f56713a == fVar.f56713a && l.c(this.f56714b, fVar.f56714b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f56713a) * 31;
        String str = this.f56714b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileWriteFailure(messageRes=");
        sb2.append(this.f56713a);
        sb2.append(", suggestedHandle=");
        return B.a(sb2, this.f56714b, ")");
    }
}
