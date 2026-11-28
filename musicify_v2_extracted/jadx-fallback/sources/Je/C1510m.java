package Je;

/* JADX INFO: renamed from: Je.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1510m implements java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f9356a;

    public C1510m(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f9356a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Je.C1510m
            if (r0 == 0) goto Lf
            Je.m r2 = (Je.C1510m) r2
            java.lang.Object r1 = r1.f9356a
            java.lang.Object r2 = r2.f9356a
            boolean r1 = com.apple.android.music.library3.Q0.J(r1, r2)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Object r0 = r0.f9356a
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.Object r2 = r2.f9356a
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = "Suppliers.ofInstance("
            java.lang.String r1 = ")"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }
}
