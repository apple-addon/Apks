package p446w0;

import F9.h;
import V0.C2558y;

/* JADX INFO: renamed from: w0.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6488r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f79685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f79686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f79687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f79688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f79689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f79690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f79691g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f79692h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f79693i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f79694j;

    public C6488r4(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        this.f79685a = j10;
        this.f79686b = j11;
        this.f79687c = j12;
        this.f79688d = j13;
        this.f79689e = j14;
        this.f79690f = j15;
        this.f79691g = j16;
        this.f79692h = j17;
        this.f79693i = j18;
        this.f79694j = j19;
    }

    public final long a(boolean z10, boolean z11) {
        if (z10) {
            return z11 ? this.f79686b : this.f79688d;
        }
        return z11 ? this.f79691g : this.f79693i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C6488r4)) {
            return false;
        }
        C6488r4 c6488r4 = (C6488r4) obj;
        return C2558y.c(this.f79685a, c6488r4.f79685a) && C2558y.c(this.f79686b, c6488r4.f79686b) && C2558y.c(this.f79687c, c6488r4.f79687c) && C2558y.c(this.f79688d, c6488r4.f79688d) && C2558y.c(this.f79689e, c6488r4.f79689e) && C2558y.c(this.f79690f, c6488r4.f79690f) && C2558y.c(this.f79691g, c6488r4.f79691g) && C2558y.c(this.f79692h, c6488r4.f79692h) && C2558y.c(this.f79693i, c6488r4.f79693i) && C2558y.c(this.f79694j, c6488r4.f79694j);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f79694j) + h.b(h.b(h.b(h.b(h.b(h.b(h.b(h.b(Long.hashCode(this.f79685a) * 31, 31, this.f79686b), 31, this.f79687c), 31, this.f79688d), 31, this.f79689e), 31, this.f79690f), 31, this.f79691g), 31, this.f79692h), 31, this.f79693i);
    }
}
