package p501yg;

import J3.B;
import android.os.Build;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends G.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f85275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f85277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f85278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f85279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f85280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f85281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f85282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f85283i;

    public D(int i10, int i11, long j10, long j11, boolean z10, int i12) {
        String str = Build.MODEL;
        String str2 = Build.MANUFACTURER;
        String str3 = Build.PRODUCT;
        this.f85275a = i10;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f85276b = str;
        this.f85277c = i11;
        this.f85278d = j10;
        this.f85279e = j11;
        this.f85280f = z10;
        this.f85281g = i12;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f85282h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.f85283i = str3;
    }

    @Override // yg.G.b
    public final int a() {
        return this.f85275a;
    }

    @Override // yg.G.b
    public final int b() {
        return this.f85277c;
    }

    @Override // yg.G.b
    public final long c() {
        return this.f85279e;
    }

    @Override // yg.G.b
    public final boolean d() {
        return this.f85280f;
    }

    @Override // yg.G.b
    public final String e() {
        return this.f85282h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof G.b)) {
            return false;
        }
        G.b bVar = (G.b) obj;
        return this.f85275a == bVar.a() && this.f85276b.equals(bVar.f()) && this.f85277c == bVar.b() && this.f85278d == bVar.i() && this.f85279e == bVar.c() && this.f85280f == bVar.d() && this.f85281g == bVar.h() && this.f85282h.equals(bVar.e()) && this.f85283i.equals(bVar.g());
    }

    @Override // yg.G.b
    public final String f() {
        return this.f85276b;
    }

    @Override // yg.G.b
    public final String g() {
        return this.f85283i;
    }

    @Override // yg.G.b
    public final int h() {
        return this.f85281g;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f85275a ^ 1000003) * 1000003) ^ this.f85276b.hashCode()) * 1000003) ^ this.f85277c) * 1000003;
        long j10 = this.f85278d;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f85279e;
        return this.f85283i.hashCode() ^ ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f85280f ? 1231 : 1237)) * 1000003) ^ this.f85281g) * 1000003) ^ this.f85282h.hashCode()) * 1000003);
    }

    @Override // yg.G.b
    public final long i() {
        return this.f85278d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceData{arch=");
        sb2.append(this.f85275a);
        sb2.append(", model=");
        sb2.append(this.f85276b);
        sb2.append(", availableProcessors=");
        sb2.append(this.f85277c);
        sb2.append(", totalRam=");
        sb2.append(this.f85278d);
        sb2.append(", diskSpace=");
        sb2.append(this.f85279e);
        sb2.append(", isEmulator=");
        sb2.append(this.f85280f);
        sb2.append(", state=");
        sb2.append(this.f85281g);
        sb2.append(", manufacturer=");
        sb2.append(this.f85282h);
        sb2.append(", modelClass=");
        return B.a(sb2, this.f85283i, "}");
    }
}
