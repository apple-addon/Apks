package Z0;

import F9.h;
import O1.j;
import O1.m;
import V0.C2559z;
import V0.O;
import X0.e;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O f27498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f27499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27500h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f27501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f27502k;
    public C2559z l;

    public a(O o10, long j10) {
        int i10;
        int i11;
        this.f27498f = o10;
        this.f27499g = j10;
        this.f27500h = 1;
        if (((int) 0) < 0 || ((int) 0) < 0 || (i10 = (int) (j10 >> 32)) < 0 || (i11 = (int) (4294967295L & j10)) < 0 || i10 > o10.g() || i11 > o10.e()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f27501j = j10;
        this.f27502k = 1.0f;
    }

    @Override // Z0.c
    public final boolean a(float f10) {
        this.f27502k = f10;
        return true;
    }

    @Override // Z0.c
    public final boolean b(C2559z c2559z) {
        this.l = c2559z;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.c(this.f27498f, aVar.f27498f) && j.b(0L, 0L) && O1.l.b(this.f27499g, aVar.f27499g) && this.f27500h == aVar.f27500h;
    }

    @Override // Z0.c
    public final long h() {
        return m.c(this.f27501j);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27500h) + h.b(h.b(this.f27498f.hashCode() * 31, 31, 0L), 31, this.f27499g);
    }

    @Override // Z0.c
    public final void i(e eVar) {
        e.b1(eVar, this.f27498f, 0L, this.f27499g, 0L, (((long) Math.round(Float.intBitsToFloat((int) (eVar.c() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (eVar.c() & 4294967295L)))) & 4294967295L), this.f27502k, null, this.l, 0, this.f27500h, 328);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("BitmapPainter(image=");
        sb2.append(this.f27498f);
        sb2.append(", srcOffset=");
        sb2.append((Object) j.e(0L));
        sb2.append(", srcSize=");
        sb2.append((Object) O1.l.c(this.f27499g));
        sb2.append(", filterQuality=");
        int i10 = this.f27500h;
        if (i10 == 0) {
            str = "None";
        } else if (i10 == 1) {
            str = "Low";
        } else if (i10 == 2) {
            str = "Medium";
        } else {
            str = i10 == 3 ? "High" : "Unknown";
        }
        sb2.append((Object) str);
        sb2.append(')');
        return sb2.toString();
    }

    public a(O o10) {
        this(o10, (((long) o10.e()) & 4294967295L) | (((long) o10.g()) << 32));
    }
}
