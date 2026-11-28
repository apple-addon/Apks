package p978yg;

import android.os.Build;
import p195J3.C2446B;

/* JADX INFO: renamed from: yg.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25401D extends AbstractC25404G.b {

    /* JADX INFO: renamed from: a */
    public final int f87170a;

    /* JADX INFO: renamed from: b */
    public final String f87171b;

    /* JADX INFO: renamed from: c */
    public final int f87172c;

    /* JADX INFO: renamed from: d */
    public final long f87173d;

    /* JADX INFO: renamed from: e */
    public final long f87174e;

    /* JADX INFO: renamed from: f */
    public final boolean f87175f;

    /* JADX INFO: renamed from: g */
    public final int f87176g;

    /* JADX INFO: renamed from: h */
    public final String f87177h;

    /* JADX INFO: renamed from: i */
    public final String f87178i;

    public C25401D(int i10, int i11, long j10, long j11, boolean z10, int i12) {
        String str = Build.MODEL;
        String str2 = Build.MANUFACTURER;
        String str3 = Build.PRODUCT;
        this.f87170a = i10;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f87171b = str;
        this.f87172c = i11;
        this.f87173d = j10;
        this.f87174e = j11;
        this.f87175f = z10;
        this.f87176g = i12;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f87177h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.f87178i = str3;
    }

    @Override // p978yg.AbstractC25404G.b
    /* JADX INFO: renamed from: a */
    public final int mo31424a() {
        return this.f87170a;
    }

    @Override // p978yg.AbstractC25404G.b
    /* JADX INFO: renamed from: b */
    public final int mo31425b() {
        return this.f87172c;
    }

    @Override // p978yg.AbstractC25404G.b
    /* JADX INFO: renamed from: c */
    public final long mo31426c() {
        return this.f87174e;
    }

    @Override // p978yg.AbstractC25404G.b
    /* JADX INFO: renamed from: d */
    public final boolean mo31427d() {
        return this.f87175f;
    }

    @Override // p978yg.AbstractC25404G.b
    /* JADX INFO: renamed from: e */
    public final String mo31428e() {
        return this.f87177h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25404G.b)) {
            return false;
        }
        AbstractC25404G.b bVar = (AbstractC25404G.b) obj;
        return this.f87170a == bVar.mo31424a() && this.f87171b.equals(bVar.mo31429f()) && this.f87172c == bVar.mo31425b() && this.f87173d == bVar.mo31432i() && this.f87174e == bVar.mo31426c() && this.f87175f == bVar.mo31427d() && this.f87176g == bVar.mo31431h() && this.f87177h.equals(bVar.mo31428e()) && this.f87178i.equals(bVar.mo31430g());
    }

    @Override // p978yg.AbstractC25404G.b
    /* JADX INFO: renamed from: f */
    public final String mo31429f() {
        return this.f87171b;
    }

    @Override // p978yg.AbstractC25404G.b
    /* JADX INFO: renamed from: g */
    public final String mo31430g() {
        return this.f87178i;
    }

    @Override // p978yg.AbstractC25404G.b
    /* JADX INFO: renamed from: h */
    public final int mo31431h() {
        return this.f87176g;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f87170a ^ 1000003) * 1000003) ^ this.f87171b.hashCode()) * 1000003) ^ this.f87172c) * 1000003;
        long j10 = this.f87173d;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f87174e;
        return this.f87178i.hashCode() ^ ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f87175f ? 1231 : 1237)) * 1000003) ^ this.f87176g) * 1000003) ^ this.f87177h.hashCode()) * 1000003);
    }

    @Override // p978yg.AbstractC25404G.b
    /* JADX INFO: renamed from: i */
    public final long mo31432i() {
        return this.f87173d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceData{arch=");
        sb2.append(this.f87170a);
        sb2.append(", model=");
        sb2.append(this.f87171b);
        sb2.append(", availableProcessors=");
        sb2.append(this.f87172c);
        sb2.append(", totalRam=");
        sb2.append(this.f87173d);
        sb2.append(", diskSpace=");
        sb2.append(this.f87174e);
        sb2.append(", isEmulator=");
        sb2.append(this.f87175f);
        sb2.append(", state=");
        sb2.append(this.f87176g);
        sb2.append(", manufacturer=");
        sb2.append(this.f87177h);
        sb2.append(", modelClass=");
        return C2446B.m3847a(sb2, this.f87178i, "}");
    }
}
