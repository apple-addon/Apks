package p263mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class H implements p263mc.InterfaceC5482a, p263mc.x, p263mc.InterfaceC5503w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f65231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f65233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity f65234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f65236f;

    public H(java.lang.String r1, java.lang.String r2, java.lang.String r3, com.apple.android.music.mediaapi.models.MediaEntity r4, boolean r5, java.lang.String r6) {
            r0 = this;
            r0.<init>()
            r0.f65231a = r1
            r0.f65232b = r2
            r0.f65233c = r3
            r0.f65234d = r4
            r0.f65235e = r5
            r0.f65236f = r6
            return
    }

    @Override // p263mc.InterfaceC5482a
    public final com.apple.android.music.mediaapi.models.MediaEntity a() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f65234d
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L49
        L3:
            boolean r0 = r3 instanceof p263mc.H
            if (r0 != 0) goto L8
            goto L47
        L8:
            mc.H r3 = (p263mc.H) r3
            java.lang.String r0 = r3.f65231a
            java.lang.String r1 = r2.f65231a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L47
        L15:
            java.lang.String r0 = r2.f65232b
            java.lang.String r1 = r3.f65232b
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L20
            goto L47
        L20:
            java.lang.String r0 = r2.f65233c
            java.lang.String r1 = r3.f65233c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2b
            goto L47
        L2b:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.f65234d
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f65234d
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L36
            goto L47
        L36:
            boolean r0 = r2.f65235e
            boolean r1 = r3.f65235e
            if (r0 == r1) goto L3d
            goto L47
        L3d:
            java.lang.String r2 = r2.f65236f
            java.lang.String r3 = r3.f65236f
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L49
        L47:
            r2 = 0
            return r2
        L49:
            r2 = 1
            return r2
    }

    @Override // p263mc.InterfaceC5482a
    public final java.lang.String getArtworkUrl() {
            r0 = this;
            java.lang.String r0 = r0.f65233c
            return r0
    }

    @Override // p263mc.InterfaceC5503w
    public final java.lang.String getCaption() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p263mc.x
    public final java.lang.String getSubtitle() {
            r0 = this;
            java.lang.String r0 = r0.f65236f
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.f65232b
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f65231a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.f65232b
            int r0 = J3.C.a(r0, r1, r2)
            r2 = 0
            java.lang.String r3 = r4.f65233c
            if (r3 != 0) goto L16
            r3 = r2
            goto L1a
        L16:
            int r3 = r3.hashCode()
        L1a:
            int r0 = r0 + r3
            int r0 = r0 * r1
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r4.f65234d
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            int r3 = r3 * r1
            int r0 = F9.j.b(r3, r1, r2)
            boolean r3 = r4.f65235e
            int r0 = F9.j.b(r0, r1, r3)
            java.lang.String r4 = r4.f65236f
            if (r4 != 0) goto L33
            goto L37
        L33:
            int r2 = r4.hashCode()
        L37:
            int r0 = r0 + r2
            int r0 = r0 * r1
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isActive() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isExplicit() {
            r0 = this;
            boolean r0 = r0.f65235e
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RecentlyPlayedEntity(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f65231a
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f65232b
            r0.append(r1)
            java.lang.String r1 = ", artworkUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f65233c
            r0.append(r1)
            java.lang.String r1 = ", mediaEntity="
            r0.append(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f65234d
            r0.append(r1)
            java.lang.String r1 = ", isActive=false, isExplicit="
            r0.append(r1)
            boolean r1 = r2.f65235e
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r2 = r2.f65236f
            java.lang.String r1 = ", caption=null)"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
