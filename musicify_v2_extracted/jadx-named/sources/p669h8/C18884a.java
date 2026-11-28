package p669h8;

/* JADX INFO: renamed from: h8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18884a {

    /* JADX INFO: renamed from: a */
    public final int f60642a;

    /* JADX INFO: renamed from: b */
    public final int f60643b;

    /* JADX INFO: renamed from: c */
    public final int f60644c;

    public C18884a(int i10, int i11, int i12) {
        this.f60642a = i11;
        this.f60643b = i10;
        this.f60644c = i12;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C18884a)) {
            return false;
        }
        C18884a c18884a = (C18884a) obj;
        return this.f60642a == c18884a.f60642a && this.f60643b == c18884a.f60643b && this.f60644c == c18884a.f60644c;
    }

    public final int hashCode() {
        return (this.f60644c * 31) + (this.f60643b * 31) + (this.f60642a * 31);
    }

    public final String toString() {
        return this.f60642a + "," + this.f60643b + "," + this.f60644c;
    }
}
