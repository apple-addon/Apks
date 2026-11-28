package I3;

import R3.InterfaceC1871v;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1871v.b f7045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7053i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f7054j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f7055k;

    public e0(InterfaceC1871v.b bVar, long j10, long j11, long j12, long j13, long j14, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        boolean z15 = true;
        F3.m.n(!z14 || z12);
        F3.m.n(!z13 || z12);
        if (z11 && (z12 || z13 || z14)) {
            z15 = false;
        }
        F3.m.n(z15);
        this.f7045a = bVar;
        this.f7046b = j10;
        this.f7047c = j11;
        this.f7048d = j12;
        this.f7049e = j13;
        this.f7050f = j14;
        this.f7051g = z10;
        this.f7052h = z11;
        this.f7053i = z12;
        this.f7054j = z13;
        this.f7055k = z14;
    }

    public final e0 a(long j10) {
        if (j10 == this.f7048d) {
            return this;
        }
        return new e0(this.f7045a, this.f7046b, this.f7047c, j10, this.f7049e, this.f7050f, this.f7051g, this.f7052h, this.f7053i, this.f7054j, this.f7055k);
    }

    public final e0 b(long j10, long j11) {
        if (j10 == this.f7046b && j11 == this.f7047c) {
            return this;
        }
        return new e0(this.f7045a, j10, j11, this.f7048d, this.f7049e, this.f7050f, this.f7051g, this.f7052h, this.f7053i, this.f7054j, this.f7055k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e0.class == obj.getClass()) {
            e0 e0Var = (e0) obj;
            if (this.f7046b == e0Var.f7046b && this.f7048d == e0Var.f7048d && this.f7049e == e0Var.f7049e && this.f7050f == e0Var.f7050f && this.f7051g == e0Var.f7051g && this.f7052h == e0Var.f7052h && this.f7053i == e0Var.f7053i && this.f7054j == e0Var.f7054j && this.f7055k == e0Var.f7055k && Objects.equals(this.f7045a, e0Var.f7045a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((((this.f7045a.hashCode() + 527) * 31) + ((int) this.f7046b)) * 31) + ((int) this.f7048d)) * 31) + ((int) this.f7049e)) * 31) + ((int) this.f7050f)) * 31) + (this.f7051g ? 1 : 0)) * 31) + (this.f7052h ? 1 : 0)) * 31) + (this.f7053i ? 1 : 0)) * 31) + (this.f7054j ? 1 : 0)) * 31) + (this.f7055k ? 1 : 0);
    }
}
