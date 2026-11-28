package p173i1;

/* JADX INFO: renamed from: i1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5048e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f59479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f59480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f59481c;

    public C5048e(long r1, long r3, long r5) {
            r0 = this;
            r0.<init>()
            r0.f59479a = r1
            r0.f59480b = r3
            r0.f59481c = r5
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HistoricalChange(uptimeMillis="
            r0.<init>(r1)
            long r1 = r3.f59479a
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            long r1 = r3.f59480b
            java.lang.String r3 = U0.c.h(r1)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
