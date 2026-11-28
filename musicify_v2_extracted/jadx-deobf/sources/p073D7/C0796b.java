package p073D7;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: D7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0796b {

    /* JADX INFO: renamed from: a */
    public final String f2680a;

    /* JADX INFO: renamed from: b */
    public final int f2681b;

    public C0796b(String str, int i10) {
        this.f2680a = str;
        this.f2681b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0796b)) {
            return false;
        }
        C0796b c0796b = (C0796b) obj;
        return C19981l.m26521c(this.f2680a, c0796b.f2680a) && this.f2681b == c0796b.f2681b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2681b) + (this.f2680a.hashCode() * 31);
    }

    public final String toString() {
        return "WorkRun(name=" + this.f2680a + ", ordinal=" + this.f2681b + ")";
    }
}
