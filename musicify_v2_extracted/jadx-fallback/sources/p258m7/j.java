package p258m7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f65159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f65160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Integer f65162d;

    public j(float r1, boolean r2, int r3, java.lang.Integer r4) {
            r0 = this;
            r0.<init>()
            r0.f65159a = r1
            r0.f65160b = r2
            r0.f65161c = r3
            r0.f65162d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p258m7.j
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            m7.j r5 = (p258m7.j) r5
            float r1 = r5.f65159a
            float r3 = r4.f65159a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            boolean r1 = r4.f65160b
            boolean r3 = r5.f65160b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            int r1 = r4.f65161c
            int r3 = r5.f65161c
            if (r1 == r3) goto L25
            return r2
        L25:
            java.lang.Integer r4 = r4.f65162d
            java.lang.Integer r5 = r5.f65162d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L30
            return r2
        L30:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f65159a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f65160b
            int r0 = F9.j.b(r0, r1, r2)
            int r2 = r3.f65161c
            int r0 = I.W.a(r2, r0, r1)
            java.lang.Integer r3 = r3.f65162d
            if (r3 != 0) goto L1b
            r3 = 0
            goto L1f
        L1b:
            int r3 = r3.hashCode()
        L1f:
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SectionStyle(topPadding="
            r0.<init>(r1)
            float r1 = r2.f65159a
            r0.append(r1)
            java.lang.String r1 = ", shouldAddSpacer="
            r0.append(r1)
            boolean r1 = r2.f65160b
            r0.append(r1)
            java.lang.String r1 = ", backgroundColor="
            r0.append(r1)
            int r1 = r2.f65161c
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColorForText="
            r0.append(r1)
            java.lang.Integer r2 = r2.f65162d
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
