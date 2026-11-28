package p200j8;

import J3.B;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f60239b;

    public A(String str, String str2) {
        this.f60238a = str;
        this.f60239b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a10 = (A) obj;
        return l.c(this.f60238a, a10.f60238a) && l.c(this.f60239b, a10.f60239b);
    }

    public final int hashCode() {
        return this.f60239b.hashCode() + (this.f60238a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GenreOption(genreId=");
        sb2.append(this.f60238a);
        sb2.append(", displayName=");
        return B.a(sb2, this.f60239b, ")");
    }
}
