package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class h implements java.lang.Comparable<G3.h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f4581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.io.File f4585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4586f;

    public h(java.lang.String r1, long r2, long r4, long r6, java.io.File r8) {
            r0 = this;
            r0.<init>()
            r0.f4581a = r1
            r0.f4582b = r2
            r0.f4583c = r4
            if (r8 == 0) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            r0.f4584d = r1
            r0.f4585e = r8
            r0.f4586f = r6
            return
    }

    public final int a(G3.h r3) {
            r2 = this;
            java.lang.String r0 = r3.f4581a
            java.lang.String r1 = r2.f4581a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L11
            java.lang.String r2 = r3.f4581a
            int r2 = r1.compareTo(r2)
            return r2
        L11:
            long r0 = r2.f4582b
            long r2 = r3.f4582b
            long r0 = r0 - r2
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L1e
            r2 = 0
            return r2
        L1e:
            if (r2 >= 0) goto L22
            r2 = -1
            return r2
        L22:
            r2 = 1
            return r2
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(G3.h r1) {
            r0 = this;
            G3.h r1 = (G3.h) r1
            int r0 = r0.a(r1)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            long r1 = r3.f4582b
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            long r1 = r3.f4583c
            java.lang.String r3 = "]"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
