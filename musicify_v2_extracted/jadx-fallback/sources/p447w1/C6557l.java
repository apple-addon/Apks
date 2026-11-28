package p447w1;

/* JADX INFO: renamed from: w1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C6557l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f80145a;

    public /* synthetic */ C6557l(int r1) {
            r0 = this;
            r0.<init>()
            r0.f80145a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p447w1.C6557l
            if (r0 != 0) goto L5
            goto Ld
        L5:
            w1.l r2 = (p447w1.C6557l) r2
            int r2 = r2.f80145a
            int r1 = r1.f80145a
            if (r1 == r2) goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f80145a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            int r1 = r1.f80145a
            if (r1 != 0) goto L7
            java.lang.String r1 = "Button"
            return r1
        L7:
            r0 = 1
            if (r1 != r0) goto Ld
            java.lang.String r1 = "Checkbox"
            return r1
        Ld:
            r0 = 2
            if (r1 != r0) goto L13
            java.lang.String r1 = "Switch"
            return r1
        L13:
            r0 = 3
            if (r1 != r0) goto L19
            java.lang.String r1 = "RadioButton"
            return r1
        L19:
            r0 = 4
            if (r1 != r0) goto L1f
            java.lang.String r1 = "Tab"
            return r1
        L1f:
            r0 = 5
            if (r1 != r0) goto L25
            java.lang.String r1 = "Image"
            return r1
        L25:
            r0 = 6
            if (r1 != r0) goto L2b
            java.lang.String r1 = "DropdownList"
            return r1
        L2b:
            r0 = 7
            if (r1 != r0) goto L31
            java.lang.String r1 = "Picker"
            return r1
        L31:
            r0 = 8
            if (r1 != r0) goto L38
            java.lang.String r1 = "Carousel"
            return r1
        L38:
            java.lang.String r1 = "Unknown"
            return r1
    }
}
