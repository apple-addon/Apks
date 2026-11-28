package p190Ij;

import java.io.Serializable;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;

/* JADX INFO: renamed from: Ij.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2429a implements Comparable<C2429a>, Serializable {

    /* JADX INFO: renamed from: c */
    public static final C2429a f7918c = new C2429a(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f7919a;

    /* JADX INFO: renamed from: b */
    public final long f7920b;

    public C2429a(long j10, long j11) {
        this.f7919a = j10;
        this.f7920b = j11;
    }

    private final Object writeReplace() {
        return new C2431c(this.f7919a, this.f7920b);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C2429a c2429a) {
        C2429a other = c2429a;
        C19981l.m26525g(other, "other");
        long j10 = this.f7919a;
        long j11 = other.f7919a;
        return j10 != j11 ? Long.compareUnsigned(j10, j11) : Long.compareUnsigned(this.f7920b, other.f7920b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2429a)) {
            return false;
        }
        C2429a c2429a = (C2429a) obj;
        return this.f7919a == c2429a.f7919a && this.f7920b == c2429a.f7920b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7919a ^ this.f7920b);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        C2430b.m3832f(this.f7919a, bArr, 0, 0, 4);
        bArr[8] = 45;
        C2430b.m3832f(this.f7919a, bArr, 9, 4, 6);
        bArr[13] = 45;
        C2430b.m3832f(this.f7919a, bArr, 14, 6, 8);
        bArr[18] = 45;
        C2430b.m3832f(this.f7920b, bArr, 19, 0, 2);
        bArr[23] = 45;
        C2430b.m3832f(this.f7920b, bArr, 24, 2, 8);
        return C1732w.m2978w(bArr);
    }
}
