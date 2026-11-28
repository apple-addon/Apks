package p902ui;

import java.util.Iterator;
import p315P0.C4569o;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: ui.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C23533d implements Iterable<Integer>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final int f78732a;

    /* JADX INFO: renamed from: b */
    public final int f78733b;

    /* JADX INFO: renamed from: c */
    public final int f78734c;

    public C23533d(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f78732a = i10;
        this.f78733b = C4569o.m6870k(i10, i11, i12);
        this.f78734c = i12;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C23533d)) {
            return false;
        }
        if (isEmpty() && ((C23533d) obj).isEmpty()) {
            return true;
        }
        C23533d c23533d = (C23533d) obj;
        return this.f78732a == c23533d.f78732a && this.f78733b == c23533d.f78733b && this.f78734c == c23533d.f78734c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f78732a * 31) + this.f78733b) * 31) + this.f78734c;
    }

    public boolean isEmpty() {
        int i10 = this.f78734c;
        int i11 = this.f78733b;
        int i12 = this.f78732a;
        if (i10 > 0) {
            return i12 > i11;
        }
        return i12 < i11;
    }

    @Override // java.lang.Iterable
    public final Iterator<Integer> iterator() {
        return new C23534e(this.f78732a, this.f78733b, this.f78734c);
    }

    public String toString() {
        StringBuilder sb2;
        int i10 = this.f78733b;
        int i11 = this.f78732a;
        int i12 = this.f78734c;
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
