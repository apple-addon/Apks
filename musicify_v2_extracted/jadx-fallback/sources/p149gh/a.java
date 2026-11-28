package p149gh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p149gh.a f58853g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f58854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f58855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p149gh.b f58856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f58857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f58858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f58859f;

    static {
            gh.a r0 = new gh.a
            r1 = 4201(0x1069, float:5.887E-42)
            r2 = 4096(0x1000, float:5.74E-42)
            r3 = 1
            r0.<init>(r1, r2, r3)
            gh.a r0 = new gh.a
            r1 = 1033(0x409, float:1.448E-42)
            r2 = 1024(0x400, float:1.435E-42)
            r0.<init>(r1, r2, r3)
            gh.a r0 = new gh.a
            r1 = 67
            r2 = 64
            r0.<init>(r1, r2, r3)
            gh.a r0 = new gh.a
            r1 = 19
            r2 = 16
            r0.<init>(r1, r2, r3)
            gh.a r0 = new gh.a
            r1 = 285(0x11d, float:4.0E-43)
            r2 = 256(0x100, float:3.59E-43)
            r4 = 0
            r0.<init>(r1, r2, r4)
            p149gh.a.f58853g = r0
            gh.a r0 = new gh.a
            r1 = 301(0x12d, float:4.22E-43)
            r0.<init>(r1, r2, r3)
            return
    }

    public a(int r5, int r6, int r7) {
            r4 = this;
            r4.<init>()
            r4.f58858e = r5
            r4.f58857d = r6
            r4.f58859f = r7
            int[] r7 = new int[r6]
            r4.f58854a = r7
            int[] r7 = new int[r6]
            r4.f58855b = r7
            r7 = 1
            r0 = 0
            r2 = r7
            r1 = r0
        L15:
            if (r1 >= r6) goto L26
            int[] r3 = r4.f58854a
            r3[r1] = r2
            int r2 = r2 * 2
            if (r2 < r6) goto L23
            r2 = r2 ^ r5
            int r3 = r6 + (-1)
            r2 = r2 & r3
        L23:
            int r1 = r1 + 1
            goto L15
        L26:
            r5 = r0
        L27:
            int r1 = r6 + (-1)
            if (r5 >= r1) goto L36
            int[] r1 = r4.f58855b
            int[] r2 = r4.f58854a
            r2 = r2[r5]
            r1[r2] = r5
            int r5 = r5 + 1
            goto L27
        L36:
            gh.b r5 = new gh.b
            int[] r6 = new int[]{r0}
            r5.<init>(r4, r6)
            r4.f58856c = r5
            return
    }

    public final int a(int r2, int r3) {
            r1 = this;
            if (r2 == 0) goto L16
            if (r3 != 0) goto L5
            goto L16
        L5:
            int[] r0 = r1.f58855b
            r2 = r0[r2]
            r3 = r0[r3]
            int r2 = r2 + r3
            int r3 = r1.f58857d
            int r3 = r3 + (-1)
            int r2 = r2 % r3
            int[] r1 = r1.f58854a
            r1 = r1[r2]
            return r1
        L16:
            r1 = 0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GF(0x"
            r0.<init>(r1)
            int r1 = r2.f58858e
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            r1 = 44
            r0.append(r1)
            int r2 = r2.f58857d
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
