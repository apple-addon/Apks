package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends Gd.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Gd.h f5367a;

    public i(Gd.h r1) {
            r0 = this;
            r0.<init>()
            r0.f5367a = r1
            return
    }

    @Override // Gd.s
    public final Gd.r a() {
            r0 = this;
            Gd.h r0 = r0.f5367a
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L3
            goto L13
        L3:
            boolean r0 = r2 instanceof Gd.s
            if (r0 == 0) goto L1e
            Gd.s r2 = (Gd.s) r2
            Gd.h r1 = r1.f5367a
            if (r1 != 0) goto L15
            Gd.r r1 = r2.a()
            if (r1 != 0) goto L1e
        L13:
            r1 = 1
            return r1
        L15:
            Gd.r r2 = r2.a()
            boolean r1 = r1.equals(r2)
            return r1
        L1e:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r1 = this;
            Gd.h r1 = r1.f5367a
            if (r1 != 0) goto L6
            r1 = 0
            goto La
        L6:
            int r1 = r1.hashCode()
        La:
            r0 = 1000003(0xf4243, float:1.401303E-39)
            r1 = r1 ^ r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ExternalPrivacyContext{prequest="
            r0.<init>(r1)
            Gd.h r2 = r2.f5367a
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
