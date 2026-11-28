package Ta;

/* JADX INFO: renamed from: Ta.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2389n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f21350g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.util.List<O1.f> f21351h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final I.C1270w f21352i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final I.C1270w f21353j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.util.List<V0.C2558y> f21354k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f21356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f21357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f21358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V0.C2548n f21359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final V0.j0 f21360f;

    static {
            r0 = 60
            float r0 = (float) r0
            Ta.C2389n.f21350g = r0
            r0 = 4612248968380809216(0x4002000000000000, double:2.25)
            float r0 = (float) r0
            r1 = 1
            float r1 = (float) r1
            r2 = 21
            float r2 = (float) r2
            r3 = 56
            float r3 = (float) r3
            O1.f r4 = new O1.f
            r4.<init>(r0)
            O1.f r0 = new O1.f
            r0.<init>(r1)
            O1.f r1 = new O1.f
            r1.<init>(r2)
            O1.f r2 = new O1.f
            r2.<init>(r3)
            O1.f[] r0 = new O1.f[]{r4, r0, r1, r2}
            java.util.List r0 = p042bi.o.t(r0)
            Ta.C2389n.f21351h = r0
            I.w r0 = new I.w
            r1 = 1056964608(0x3f000000, float:0.5)
            r2 = 1036831949(0x3dcccccd, float:0.1)
            r3 = 1060320051(0x3f333333, float:0.7)
            r4 = 1061997773(0x3f4ccccd, float:0.8)
            r0.<init>(r1, r2, r3, r4)
            Ta.C2389n.f21352i = r0
            I.w r0 = new I.w
            r1 = 1038174126(0x3de147ae, float:0.11)
            r2 = 0
            r3 = 1050253722(0x3e99999a, float:0.3)
            r4 = 1059481190(0x3f266666, float:0.65)
            r0.<init>(r1, r2, r3, r4)
            Ta.C2389n.f21353j = r0
            long r0 = V0.C2558y.f23307e
            V0.y r2 = new V0.y
            r2.<init>(r0)
            V0.y r3 = new V0.y
            r3.<init>(r0)
            V0.y r4 = new V0.y
            r4.<init>(r0)
            V0.y[] r0 = new V0.C2558y[]{r2, r3, r4}
            java.util.List r0 = p042bi.o.t(r0)
            Ta.C2389n.f21354k = r0
            return
    }

    public C2389n(float r1, float r2, float r3, float r4, V0.C2548n r5, V0.j0 r6) {
            r0 = this;
            r0.<init>()
            r0.f21355a = r1
            r0.f21356b = r2
            r0.f21357c = r3
            r0.f21358d = r4
            r0.f21359e = r5
            r0.f21360f = r6
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L4d
        L3:
            boolean r0 = r3 instanceof Ta.C2389n
            if (r0 != 0) goto L8
            goto L4b
        L8:
            Ta.n r3 = (Ta.C2389n) r3
            float r0 = r3.f21355a
            float r1 = r2.f21355a
            int r0 = java.lang.Float.compare(r1, r0)
            if (r0 == 0) goto L15
            goto L4b
        L15:
            float r0 = r2.f21356b
            float r1 = r3.f21356b
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L20
            goto L4b
        L20:
            float r0 = r2.f21357c
            float r1 = r3.f21357c
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L2b
            goto L4b
        L2b:
            float r0 = r2.f21358d
            float r1 = r3.f21358d
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L36
            goto L4b
        L36:
            V0.n r0 = r2.f21359e
            V0.n r1 = r3.f21359e
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L41
            goto L4b
        L41:
            V0.j0 r2 = r2.f21360f
            V0.j0 r3 = r3.f21360f
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L4d
        L4b:
            r2 = 0
            return r2
        L4d:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f21355a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f21356b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f21357c
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f21358d
            int r0 = F9.g.b(r2, r0, r1)
            V0.n r2 = r3.f21359e
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            V0.j0 r3 = r3.f21360f
            int r3 = r3.hashCode()
            int r3 = r3 + r2
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GenerationBubbleParams(screenWidth="
            r0.<init>(r1)
            float r1 = r2.f21355a
            r0.append(r1)
            java.lang.String r1 = ", screenHeight="
            r0.append(r1)
            float r1 = r2.f21356b
            r0.append(r1)
            java.lang.String r1 = ", bubbleSize="
            r0.append(r1)
            float r1 = r2.f21357c
            r0.append(r1)
            java.lang.String r1 = ", yPosition="
            r0.append(r1)
            float r1 = r2.f21358d
            r0.append(r1)
            java.lang.String r1 = ", overlayBlur="
            r0.append(r1)
            V0.n r1 = r2.f21359e
            r0.append(r1)
            java.lang.String r1 = ", overlayBrush="
            r0.append(r1)
            V0.j0 r2 = r2.f21360f
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
