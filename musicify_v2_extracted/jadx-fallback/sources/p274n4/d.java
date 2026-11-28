package p274n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p274n4.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f65692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f65693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String[] f65694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p274n4.h[] f65695f;

    public d(java.lang.String r2, boolean r3, boolean r4, java.lang.String[] r5, p274n4.h[] r6) {
            r1 = this;
            java.lang.String r0 = "CTOC"
            r1.<init>(r0)
            r1.f65691b = r2
            r1.f65692c = r3
            r1.f65693d = r4
            r1.f65694e = r5
            r1.f65695f = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L3d
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<n4.d> r3 = p274n4.d.class
            if (r3 == r2) goto L10
            goto L3d
        L10:
            n4.d r5 = (p274n4.d) r5
            boolean r2 = r4.f65692c
            boolean r3 = r5.f65692c
            if (r2 != r3) goto L3d
            boolean r2 = r4.f65693d
            boolean r3 = r5.f65693d
            if (r2 != r3) goto L3d
            java.lang.String r2 = r4.f65691b
            java.lang.String r3 = r5.f65691b
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L3d
            java.lang.String[] r2 = r4.f65694e
            java.lang.String[] r3 = r5.f65694e
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 == 0) goto L3d
            n4.h[] r4 = r4.f65695f
            n4.h[] r5 = r5.f65695f
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L3d
            return r0
        L3d:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            r0 = 527(0x20f, float:7.38E-43)
            boolean r1 = r2.f65692c
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.f65693d
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r2 = r2.f65691b
            if (r2 == 0) goto L15
            int r2 = r2.hashCode()
            goto L16
        L15:
            r2 = 0
        L16:
            int r0 = r0 + r2
            return r0
    }
}
