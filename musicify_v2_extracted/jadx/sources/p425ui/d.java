package p425ui;

import P0.o;
import java.util.Iterator;
import p328pi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class d implements Iterable<Integer>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f76977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76978c;

    public d(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f76976a = i10;
        this.f76977b = o.k(i10, i11, i12);
        this.f76978c = i12;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (isEmpty() && ((d) obj).isEmpty()) {
            return true;
        }
        d dVar = (d) obj;
        return this.f76976a == dVar.f76976a && this.f76977b == dVar.f76977b && this.f76978c == dVar.f76978c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f76976a * 31) + this.f76977b) * 31) + this.f76978c;
    }

    public boolean isEmpty() {
        int i10 = this.f76978c;
        int i11 = this.f76977b;
        int i12 = this.f76976a;
        if (i10 > 0) {
            return i12 > i11;
        }
        return i12 < i11;
    }

    @Override // java.lang.Iterable
    public final Iterator<Integer> iterator() {
        return new e(this.f76976a, this.f76977b, this.f76978c);
    }

    public String toString() {
        StringBuilder sb2;
        int i10 = this.f76977b;
        int i11 = this.f76976a;
        int i12 = this.f76978c;
        if (i12 > 0) {
            sb2 = new StringBuilder();
            sb2.append(i11);
            sb2.append("..");
            sb2.append(i10);
            sb2.append(" step ");
        } else {
            sb2 = new StringBuilder();
            sb2.append(i11);
            sb2.append(" downTo ");
            sb2.append(i10);
            sb2.append(" step ");
            i12 = -i12;
        }
        sb2.append(i12);
        return sb2.toString();
    }
}
