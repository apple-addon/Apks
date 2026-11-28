package X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class p implements X2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f25530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f25531c;

    public p() {
            r2 = this;
            r0 = 3
            r1 = 0
            r2.<init>(r1, r0)
            return
    }

    public p(int r2, int r3) {
            r1 = this;
            r0 = r3 & 1
            if (r0 == 0) goto L7
            r2 = 2147483647(0x7fffffff, float:NaN)
        L7:
            r3 = r3 & 2
            if (r3 == 0) goto Ld
            r3 = 0
            goto Le
        Ld:
            r3 = 1
        Le:
            r1.<init>()
            r1.f25529a = r2
            r1.f25530b = r3
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f25531c = r2
            return
    }

    public final java.lang.String d() {
            r6 = this;
            java.util.ArrayList r0 = r6.f25531c
            r3 = 0
            r4 = 0
            java.lang.String r1 = ",\n"
            r2 = 0
            r5 = 62
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            java.lang.String r0 = "  "
            java.lang.String r6 = Gj.s.j(r6, r0)
            return r6
    }
}
