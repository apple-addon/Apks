package p029B7;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2448C;
import p195J3.C2501h;

/* JADX INFO: renamed from: B7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0261f {

    /* JADX INFO: renamed from: a */
    public final String f926a;

    /* JADX INFO: renamed from: b */
    public final String f927b;

    /* JADX INFO: renamed from: c */
    public final boolean f928c;

    /* JADX INFO: renamed from: d */
    public final boolean f929d;

    /* JADX INFO: renamed from: e */
    public final boolean f930e;

    public C0261f(String str, String str2, boolean z10, boolean z11, boolean z12) {
        this.f926a = str;
        this.f927b = str2;
        this.f928c = z10;
        this.f929d = z11;
        this.f930e = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0261f)) {
            return false;
        }
        C0261f c0261f = (C0261f) obj;
        return C19981l.m26521c(this.f926a, c0261f.f926a) && C19981l.m26521c(this.f927b, c0261f.f927b) && this.f928c == c0261f.f928c && this.f929d == c0261f.f929d && this.f930e == c0261f.f930e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f930e) + C1364j.m2296b(C1364j.m2296b(C2448C.m3853a(this.f926a.hashCode() * 31, 31, this.f927b), 31, this.f928c), 31, this.f929d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionMetadataUiState(title=");
        sb2.append(this.f926a);
        sb2.append(", subtitle=");
        sb2.append(this.f927b);
        sb2.append(", isFavorite=");
        sb2.append(this.f928c);
        sb2.append(", isExplicit=");
        sb2.append(this.f929d);
        sb2.append(", titleInImage=");
        return C2501h.m3991b(sb2, this.f930e, ")");
    }
}
