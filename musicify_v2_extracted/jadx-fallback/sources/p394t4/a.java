package p394t4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Z3.J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f75871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f75872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f75873c;

    public a(int r1, long r2, int r4) {
            r0 = this;
            r0.<init>()
            r0.f75871a = r1
            r0.f75872b = r2
            r0.f75873c = r4
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AtomSizeTooSmall{type="
            r0.<init>(r1)
            int r1 = r3.f75871a
            java.lang.String r1 = C3.d0.b0(r1)
            r0.append(r1)
            java.lang.String r1 = ", size="
            r0.append(r1)
            long r1 = r3.f75872b
            r0.append(r1)
            java.lang.String r1 = ", minHeaderSize="
            r0.append(r1)
            int r3 = r3.f75873c
            java.lang.String r1 = "}"
            java.lang.String r3 = G8.m.b(r3, r1, r0)
            return r3
    }
}
