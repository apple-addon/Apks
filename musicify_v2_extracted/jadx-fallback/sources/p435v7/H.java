package p435v7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f77446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f77447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f77448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f77449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f77450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f77451f;

    public H(float r1, float r2, float r3, float r4, float r5, float r6) {
            r0 = this;
            r0.<init>()
            r0.f77446a = r1
            r0.f77447b = r2
            r0.f77448c = r3
            r0.f77449d = r4
            r0.f77450e = r5
            r0.f77451f = r6
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L4d
        L3:
            boolean r0 = r3 instanceof p435v7.H
            if (r0 != 0) goto L8
            goto L4b
        L8:
            v7.H r3 = (p435v7.H) r3
            float r0 = r3.f77446a
            float r1 = r2.f77446a
            boolean r0 = O1.f.e(r1, r0)
            if (r0 != 0) goto L15
            goto L4b
        L15:
            float r0 = r2.f77447b
            float r1 = r3.f77447b
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L20
            goto L4b
        L20:
            float r0 = r2.f77448c
            float r1 = r3.f77448c
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L2b
            goto L4b
        L2b:
            float r0 = r2.f77449d
            float r1 = r3.f77449d
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L36
            goto L4b
        L36:
            float r0 = r2.f77450e
            float r1 = r3.f77450e
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L41
            goto L4b
        L41:
            float r2 = r2.f77451f
            float r3 = r3.f77451f
            boolean r2 = O1.f.e(r2, r3)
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
            float r0 = r3.f77446a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f77447b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f77448c
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f77449d
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f77450e
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f77451f
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r8 = this;
            float r0 = r8.f77446a
            java.lang.String r0 = O1.f.g(r0)
            float r1 = r8.f77447b
            java.lang.String r1 = O1.f.g(r1)
            float r2 = r8.f77448c
            java.lang.String r2 = O1.f.g(r2)
            float r3 = r8.f77449d
            java.lang.String r3 = O1.f.g(r3)
            float r4 = r8.f77450e
            java.lang.String r4 = O1.f.g(r4)
            float r8 = r8.f77451f
            java.lang.String r8 = O1.f.g(r8)
            java.lang.String r5 = "CollectionHeaderSpacingConfig(toolbar="
            java.lang.String r6 = ", topSpacing="
            java.lang.String r7 = ", titleSubtitle="
            java.lang.StringBuilder r0 = A6.m.b(r5, r0, r6, r1, r7)
            java.lang.String r1 = ", captionTop="
            java.lang.String r5 = ", notesTop="
            G4.A.c(r0, r2, r1, r3, r5)
            java.lang.String r1 = ", notesBottomExpanded="
            java.lang.String r2 = ")"
            java.lang.String r8 = I3.C1283d.e(r0, r4, r1, r8, r2)
            return r8
    }
}
