package p456wa;

/* JADX INFO: renamed from: wa.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6666a implements p456wa.B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f82033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f82034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f82035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82036d;

    public C6666a(java.lang.String r2, java.lang.String r3, int r4) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "all-time"
            r1.f82033a = r0
            r1.f82034b = r2
            r1.f82035c = r3
            r1.f82036d = r4
            return
    }

    @Override // p456wa.B0
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f82035c
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L33
        L3:
            boolean r0 = r3 instanceof p456wa.C6666a
            if (r0 != 0) goto L8
            goto L31
        L8:
            wa.a r3 = (p456wa.C6666a) r3
            java.lang.String r0 = r3.f82033a
            java.lang.String r1 = r2.f82033a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L31
        L15:
            java.lang.String r0 = r2.f82034b
            java.lang.String r1 = r3.f82034b
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L20
            goto L31
        L20:
            java.lang.String r0 = r2.f82035c
            java.lang.String r1 = r3.f82035c
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2b
            goto L31
        L2b:
            int r2 = r2.f82036d
            int r3 = r3.f82036d
            if (r2 == r3) goto L33
        L31:
            r2 = 0
            return r2
        L33:
            r2 = 1
            return r2
    }

    @Override // p456wa.B0
    public final java.lang.String getDisplayName() {
            r0 = this;
            java.lang.String r0 = r0.f82034b
            return r0
    }

    @Override // p456wa.B0
    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f82033a
            return r0
    }

    @Override // p456wa.B0
    public final int getYear() {
            r0 = this;
            r0 = -1
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f82033a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            r2 = -1
            int r0 = I.W.a(r2, r0, r1)
            r2 = 0
            int r0 = F9.j.b(r0, r1, r2)
            java.lang.String r2 = r3.f82034b
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.f82035c
            int r0 = J3.C.a(r0, r1, r2)
            int r3 = r3.f82036d
            int r3 = java.lang.Integer.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AllTimeTab(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f82033a
            r0.append(r1)
            java.lang.String r1 = ", year=-1, isLatestYear=false, displayName="
            r0.append(r1)
            java.lang.String r1 = r2.f82034b
            r0.append(r1)
            java.lang.String r1 = ", contextDescription="
            r0.append(r1)
            java.lang.String r1 = r2.f82035c
            r0.append(r1)
            java.lang.String r1 = ", firstYearOfListening="
            r0.append(r1)
            int r2 = r2.f82036d
            java.lang.String r1 = ")"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
