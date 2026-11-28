package Xg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Xg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f26384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f26385b;

    public a(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f26384a = r1
            if (r2 == 0) goto La
            r0.f26385b = r2
            return
        La:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null version"
            r0.<init>(r1)
            throw r0
    }

    @Override // Xg.d
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f26384a
            return r0
    }

    @Override // Xg.d
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f26385b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof Xg.d
            if (r0 == 0) goto L23
            Xg.d r3 = (Xg.d) r3
            java.lang.String r0 = r3.a()
            java.lang.String r1 = r2.f26384a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r2 = r2.f26385b
            java.lang.String r3 = r3.b()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L23
        L21:
            r2 = 1
            return r2
        L23:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f26384a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r2.f26385b
            int r2 = r2.hashCode()
            r2 = r2 ^ r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LibraryVersion{libraryName="
            r0.<init>(r1)
            java.lang.String r1 = r2.f26384a
            r0.append(r1)
            java.lang.String r1 = ", version="
            r0.append(r1)
            java.lang.String r2 = r2.f26385b
            java.lang.String r1 = "}"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
