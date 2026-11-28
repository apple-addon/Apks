package p282nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final char[] f65884i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.ArrayList<char[]> f65886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f65887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f65888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public char[] f65889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f65890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.String f65891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char[] f65892h;

    static {
            r0 = 0
            char[] r0 = new char[r0]
            p282nd.h.f65884i = r0
            return
    }

    public final char[] a() {
            r2 = this;
            java.util.ArrayList<char[]> r0 = r2.f65886b
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f65886b = r0
        Lb:
            r0 = 1
            r2.f65887c = r0
            java.util.ArrayList<char[]> r0 = r2.f65886b
            char[] r1 = r2.f65889e
            r0.add(r1)
            char[] r0 = r2.f65889e
            int r0 = r0.length
            int r1 = r2.f65888d
            int r1 = r1 + r0
            r2.f65888d = r1
            r1 = 0
            r2.f65890f = r1
            int r1 = r0 >> 1
            int r0 = r0 + r1
            r1 = 1000(0x3e8, float:1.401E-42)
            if (r0 >= r1) goto L29
        L27:
            r0 = r1
            goto L2e
        L29:
            r1 = 262144(0x40000, float:3.67342E-40)
            if (r0 <= r1) goto L2e
            goto L27
        L2e:
            char[] r0 = new char[r0]
            r2.f65889e = r0
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.String r0 = r6.f65891g
            if (r0 != 0) goto L5a
            char[] r0 = r6.f65892h
            if (r0 == 0) goto L10
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r6.f65891g = r1
            goto L5a
        L10:
            int r0 = r6.f65885a
            java.lang.String r1 = ""
            if (r0 < 0) goto L19
            r6.f65891g = r1
            return r1
        L19:
            int r0 = r6.f65888d
            int r2 = r6.f65890f
            r3 = 0
            if (r0 != 0) goto L2d
            if (r2 != 0) goto L23
            goto L2a
        L23:
            java.lang.String r1 = new java.lang.String
            char[] r0 = r6.f65889e
            r1.<init>(r0, r3, r2)
        L2a:
            r6.f65891g = r1
            goto L5a
        L2d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + r2
            r1.<init>(r0)
            java.util.ArrayList<char[]> r0 = r6.f65886b
            if (r0 == 0) goto L4d
            int r0 = r0.size()
            r2 = r3
        L3c:
            if (r2 >= r0) goto L4d
            java.util.ArrayList<char[]> r4 = r6.f65886b
            java.lang.Object r4 = r4.get(r2)
            char[] r4 = (char[]) r4
            int r5 = r4.length
            r1.append(r4, r3, r5)
            int r2 = r2 + 1
            goto L3c
        L4d:
            char[] r0 = r6.f65889e
            int r2 = r6.f65890f
            r1.append(r0, r3, r2)
            java.lang.String r0 = r1.toString()
            r6.f65891g = r0
        L5a:
            java.lang.String r6 = r6.f65891g
            return r6
    }
}
