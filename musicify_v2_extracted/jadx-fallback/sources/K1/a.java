package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9856a;

    public /* synthetic */ a(float r1) {
            r0 = this;
            r0.<init>()
            r0.f9856a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof K1.a
            if (r0 != 0) goto L5
            goto L11
        L5:
            K1.a r2 = (K1.a) r2
            float r2 = r2.f9856a
            float r1 = r1.f9856a
            int r1 = java.lang.Float.compare(r1, r2)
            if (r1 == 0) goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            float r0 = r0.f9856a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BaselineShift(multiplier="
            r0.<init>(r1)
            float r2 = r2.f9856a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
