package p501yg;

import java.util.Arrays;

/* JADX INFO: renamed from: yg.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6927g extends F.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f85483b;

    public C6927g(String str, byte[] bArr) {
        this.f85482a = str;
        this.f85483b = bArr;
    }

    @Override // yg.F.d.a
    public final byte[] a() {
        return this.f85483b;
    }

    @Override // yg.F.d.a
    public final String b() {
        return this.f85482a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.d.a)) {
            return false;
        }
        F.d.a aVar = (F.d.a) obj;
        if (this.f85482a.equals(aVar.b())) {
            return Arrays.equals(this.f85483b, aVar instanceof C6927g ? ((C6927g) aVar).f85483b : aVar.a());
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f85483b) ^ ((this.f85482a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "File{filename=" + this.f85482a + ", contents=" + Arrays.toString(this.f85483b) + "}";
    }
}
