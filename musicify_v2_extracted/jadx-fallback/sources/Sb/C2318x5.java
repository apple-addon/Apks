package Sb;

/* JADX INFO: renamed from: Sb.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2318x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20562b;

    public C2318x5(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f20561a = r1
            r0.f20562b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L19
        L3:
            boolean r0 = r3 instanceof Sb.C2318x5
            if (r0 != 0) goto L8
            goto L17
        L8:
            Sb.x5 r3 = (Sb.C2318x5) r3
            int r0 = r3.f20561a
            int r1 = r2.f20561a
            if (r1 == r0) goto L11
            goto L17
        L11:
            int r2 = r2.f20562b
            int r3 = r3.f20562b
            if (r2 == r3) goto L19
        L17:
            r2 = 0
            return r2
        L19:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f20561a
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r1.f20562b
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "StateIcon(iconRes="
            r0.<init>(r1)
            int r1 = r2.f20561a
            r0.append(r1)
            java.lang.String r1 = ", descriptionRes="
            r0.append(r1)
            int r2 = r2.f20562b
            java.lang.String r1 = ")"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
