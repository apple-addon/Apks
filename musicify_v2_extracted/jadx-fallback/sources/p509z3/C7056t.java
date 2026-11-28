package p509z3;

/* JADX INFO: renamed from: z3.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7056t extends p509z3.G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f86975d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String f86976e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f86977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f86978c;

    static {
            int r0 = C3.d0.f1720a
            r0 = 1
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7056t.f86975d = r0
            r0 = 2
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7056t.f86976e = r0
            return
    }

    public C7056t() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f86977b = r0
            r1.f86978c = r0
            return
    }

    public C7056t(boolean r2) {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f86977b = r0
            r1.f86978c = r2
            return
    }

    @Override // p509z3.G
    public final boolean b() {
            r0 = this;
            boolean r0 = r0.f86977b
            return r0
    }

    @Override // p509z3.G
    public final android.os.Bundle c() {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = p509z3.G.f86478a
            r2 = 0
            r0.putInt(r1, r2)
            java.lang.String r1 = p509z3.C7056t.f86975d
            boolean r2 = r3.f86977b
            r0.putBoolean(r1, r2)
            java.lang.String r1 = p509z3.C7056t.f86976e
            boolean r3 = r3.f86978c
            r0.putBoolean(r1, r3)
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p509z3.C7056t
            if (r0 != 0) goto L5
            goto L15
        L5:
            z3.t r3 = (p509z3.C7056t) r3
            boolean r0 = r3.f86978c
            boolean r1 = r2.f86978c
            if (r1 != r0) goto L15
            boolean r2 = r2.f86977b
            boolean r3 = r3.f86977b
            if (r2 != r3) goto L15
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            boolean r0 = r1.f86977b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r1 = r1.f86978c
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }
}
