package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f44336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f44337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f44339d;

    public G() {
        this(false, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g10 = (G) obj;
        return this.f44336a == g10.f44336a && this.f44337b == g10.f44337b && kotlin.jvm.internal.l.c(this.f44338c, g10.f44338c) && this.f44339d == g10.f44339d;
    }

    public final int hashCode() {
        int iB = F9.j.b(Boolean.hashCode(this.f44336a) * 31, 31, this.f44337b);
        String str = this.f44338c;
        return Integer.hashCode(this.f44339d) + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LibraryLoaderData(showLoader=");
        sb2.append(this.f44336a);
        sb2.append(", isIndeterminate=");
        sb2.append(this.f44337b);
        sb2.append(", loaderText=");
        sb2.append(this.f44338c);
        sb2.append(", loaderProgress=");
        return G8.m.b(this.f44339d, ")", sb2);
    }

    public G(int i10, String str, boolean z10, boolean z11) {
        this.f44336a = z10;
        this.f44337b = z11;
        this.f44338c = str;
        this.f44339d = i10;
    }

    public /* synthetic */ G(boolean z10, int i10) {
        this(0, null, (i10 & 1) != 0 ? false : z10, true);
    }
}
