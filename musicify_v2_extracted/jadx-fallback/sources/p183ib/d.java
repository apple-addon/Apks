package p183ib;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f59764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V0.C2558y f59765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f59766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f59767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f59768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.Date f59769f;

    public d(java.lang.String r1, V0.C2558y r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.util.Date r6) {
            r0 = this;
            r0.<init>()
            r0.f59764a = r1
            r0.f59765b = r2
            r0.f59766c = r3
            r0.f59767d = r4
            r0.f59768e = r5
            r0.f59769f = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p183ib.d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            ib.d r5 = (p183ib.d) r5
            java.lang.String r1 = r5.f59764a
            java.lang.String r3 = r4.f59764a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            V0.y r1 = r4.f59765b
            V0.y r3 = r5.f59765b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f59766c
            java.lang.String r3 = r5.f59766c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.f59767d
            java.lang.String r3 = r5.f59767d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r4.f59768e
            java.lang.String r3 = r5.f59768e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.util.Date r4 = r4.f59769f
            java.util.Date r5 = r5.f59769f
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L4e
            return r2
        L4e:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            java.lang.String r1 = r4.f59764a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            V0.y r2 = r4.f59765b
            if (r2 != 0) goto L13
            r2 = r0
            goto L19
        L13:
            long r2 = r2.f23313a
            int r2 = java.lang.Long.hashCode(r2)
        L19:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r4.f59766c
            if (r2 != 0) goto L22
            r2 = r0
            goto L26
        L22:
            int r2 = r2.hashCode()
        L26:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r4.f59767d
            if (r2 != 0) goto L2f
            r2 = r0
            goto L33
        L2f:
            int r2 = r2.hashCode()
        L33:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r4.f59768e
            if (r2 != 0) goto L3c
            r2 = r0
            goto L40
        L3c:
            int r2 = r2.hashCode()
        L40:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.util.Date r4 = r4.f59769f
            if (r4 != 0) goto L48
            goto L4c
        L48:
            int r0 = r4.hashCode()
        L4c:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SongCreditsHeaderData(artworkUrl="
            r0.<init>(r1)
            java.lang.String r1 = r2.f59764a
            r0.append(r1)
            java.lang.String r1 = ", artworkBgColor="
            r0.append(r1)
            V0.y r1 = r2.f59765b
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f59766c
            r0.append(r1)
            java.lang.String r1 = ", artistName="
            r0.append(r1)
            java.lang.String r1 = r2.f59767d
            r0.append(r1)
            java.lang.String r1 = ", albumName="
            r0.append(r1)
            java.lang.String r1 = r2.f59768e
            r0.append(r1)
            java.lang.String r1 = ", releaseDate="
            r0.append(r1)
            java.util.Date r2 = r2.f59769f
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
