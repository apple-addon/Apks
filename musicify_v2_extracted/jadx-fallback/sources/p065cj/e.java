package p065cj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends p021aj.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p065cj.e f37353g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p065cj.e f37354h = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37355f;

    static {
            cj.e r0 = new cj.e
            r1 = 2
            r2 = 1
            r3 = 0
            int[] r4 = new int[]{r1, r2, r3}
            r0.<init>(r4, r3)
            p065cj.e.f37353g = r0
            int r4 = r0.f29133c
            int r0 = r0.f29132b
            if (r0 != r2) goto L22
            r5 = 9
            if (r4 != r5) goto L22
            cj.e r0 = new cj.e
            int[] r1 = new int[]{r1, r3, r3}
            r0.<init>(r1, r3)
            goto L2d
        L22:
            cj.e r1 = new cj.e
            int r4 = r4 + r2
            int[] r0 = new int[]{r0, r4, r3}
            r1.<init>(r0, r3)
            r0 = r1
        L2d:
            p065cj.e.f37354h = r0
            cj.e r0 = new cj.e
            int[] r1 = new int[r3]
            r0.<init>(r1, r3)
            return
    }

    public e(int[] r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "versionArray"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.length
            int[] r2 = java.util.Arrays.copyOf(r2, r0)
            r1.<init>(r2)
            r1.f37355f = r3
            return
    }

    public final boolean b(p065cj.e r7) {
            r6 = this;
            java.lang.String r0 = "metadataVersionFromLanguageVersion"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 2
            cj.e r1 = p065cj.e.f37353g
            r2 = 1
            int r3 = r6.f29132b
            int r4 = r6.f29133c
            if (r3 != r0) goto L1c
            if (r4 != 0) goto L1c
            int r0 = r1.f29132b
            if (r0 != r2) goto L1c
            r0 = 8
            int r5 = r1.f29133c
            if (r5 != r0) goto L1c
            return r2
        L1c:
            boolean r6 = r6.f37355f
            if (r6 == 0) goto L21
            goto L23
        L21:
            cj.e r1 = p065cj.e.f37354h
        L23:
            r1.getClass()
            int r6 = r7.f29132b
            int r0 = r1.f29132b
            if (r0 <= r6) goto L2d
            goto L36
        L2d:
            if (r0 >= r6) goto L30
            goto L37
        L30:
            int r6 = r1.f29133c
            int r0 = r7.f29133c
            if (r6 <= r0) goto L37
        L36:
            r7 = r1
        L37:
            r6 = 0
            if (r3 != r2) goto L3d
            if (r4 != 0) goto L3d
            goto L3f
        L3d:
            if (r3 != 0) goto L40
        L3f:
            return r6
        L40:
            int r0 = r7.f29132b
            if (r3 <= r0) goto L46
        L44:
            r6 = r2
            goto L4e
        L46:
            if (r3 >= r0) goto L49
            goto L4e
        L49:
            int r7 = r7.f29133c
            if (r4 <= r7) goto L4e
            goto L44
        L4e:
            r6 = r6 ^ r2
            return r6
    }
}
