package Ij;

import Gj.w;
import java.io.Serializable;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Comparable<a>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7829c = new a(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7831b;

    public a(long j10, long j11) {
        this.f7830a = j10;
        this.f7831b = j11;
    }

    private final Object writeReplace() {
        return new c(this.f7830a, this.f7831b);
    }

    @Override // java.lang.Comparable
    public final int compareTo(a aVar) {
        a other = aVar;
        l.g(other, "other");
        long j10 = this.f7830a;
        long j11 = other.f7830a;
        return j10 != j11 ? Long.compareUnsigned(j10, j11) : Long.compareUnsigned(this.f7831b, other.f7831b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f7830a == aVar.f7830a && this.f7831b == aVar.f7831b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7830a ^ this.f7831b);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        b.f(this.f7830a, bArr, 0, 0, 4);
        bArr[8] = 45;
        b.f(this.f7830a, bArr, 9, 4, 6);
        bArr[13] = 45;
        b.f(this.f7830a, bArr, 14, 6, 8);
        bArr[18] = 45;
        b.f(this.f7831b, bArr, 19, 0, 2);
        bArr[23] = 45;
        b.f(this.f7831b, bArr, 24, 2, 8);
        return w.w(bArr);
    }
}
