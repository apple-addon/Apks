package p282nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends nd.e.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p282nd.d f65869d = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f65870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f65871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f65872c;

    static {
            java.lang.String r0 = "line.separator"
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.Throwable -> L7
            goto L9
        L7:
            java.lang.String r0 = "\n"
        L9:
            nd.d r1 = new nd.d
            r1.<init>(r0)
            p282nd.d.f65869d = r1
            return
    }

    public d(java.lang.String r7) {
            r6 = this;
            r6.<init>()
            r0 = 2
            r6.f65871b = r0
            r1 = 32
            char[] r1 = new char[r1]
            r6.f65870a = r1
            r1 = 0
            r2 = r1
            r3 = r2
        Lf:
            r4 = 16
            if (r2 >= r4) goto L1e
            char[] r4 = r6.f65870a
            java.lang.String r5 = "  "
            r5.getChars(r1, r0, r4, r3)
            int r3 = r3 + r0
            int r2 = r2 + 1
            goto Lf
        L1e:
            r6.f65872c = r7
            return
    }

    public final void a(com.fasterxml.jackson.core.f r3, int r4) throws java.io.IOException {
            r2 = this;
            java.lang.String r0 = r2.f65872c
            r3.L(r0)
            if (r4 <= 0) goto L19
            int r0 = r2.f65871b
            int r4 = r4 * r0
        La:
            char[] r0 = r2.f65870a
            int r1 = r0.length
            if (r4 <= r1) goto L16
            int r1 = r0.length
            r3.c0(r0, r1)
            int r0 = r0.length
            int r4 = r4 - r0
            goto La
        L16:
            r3.c0(r0, r4)
        L19:
            return
    }
}
