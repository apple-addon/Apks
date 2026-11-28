package p160h8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f59083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59084c;

    public a(int i10, int i11, int i12) {
        this.f59082a = i11;
        this.f59083b = i10;
        this.f59084c = i12;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f59082a == aVar.f59082a && this.f59083b == aVar.f59083b && this.f59084c == aVar.f59084c;
    }

    public final int hashCode() {
        return (this.f59084c * 31) + (this.f59083b * 31) + (this.f59082a * 31);
    }

    public final String toString() {
        return this.f59082a + "," + this.f59083b + "," + this.f59084c;
    }
}
