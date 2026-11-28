package p394t4;

import C3.d0;
import G8.m;
import Z3.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f75871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f75872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f75873c;

    public a(int i10, long j10, int i11) {
        this.f75871a = i10;
        this.f75872b = j10;
        this.f75873c = i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AtomSizeTooSmall{type=");
        sb2.append(d0.b0(this.f75871a));
        sb2.append(", size=");
        sb2.append(this.f75872b);
        sb2.append(", minHeaderSize=");
        return m.b(this.f75873c, "}", sb2);
    }
}
