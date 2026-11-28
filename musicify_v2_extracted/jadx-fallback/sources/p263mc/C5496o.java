package p263mc;

/* JADX INFO: renamed from: mc.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5496o implements p263mc.InterfaceC5482a, p263mc.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f65398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f65400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity f65401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f65403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f65404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.Integer f65405h;

    public C5496o(java.lang.String r1, java.lang.String r2, java.lang.String r3, com.apple.android.music.mediaapi.models.MediaEntity r4, boolean r5, boolean r6, java.lang.String r7, java.lang.Integer r8) {
            r0 = this;
            r0.<init>()
            r0.f65398a = r1
            r0.f65399b = r2
            r0.f65400c = r3
            r0.f65401d = r4
            r0.f65402e = r5
            r0.f65403f = r6
            r0.f65404g = r7
            r0.f65405h = r8
            return
    }

    @Override // p263mc.InterfaceC5482a
    public final com.apple.android.music.mediaapi.models.MediaEntity a() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f65401d
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p263mc.C5496o
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            mc.o r5 = (p263mc.C5496o) r5
            java.lang.String r1 = r5.f65398a
            java.lang.String r3 = r4.f65398a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f65399b
            java.lang.String r3 = r5.f65399b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f65400c
            java.lang.String r3 = r5.f65400c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r4.f65401d
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r5.f65401d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            boolean r1 = r4.f65402e
            boolean r3 = r5.f65402e
            if (r1 == r3) goto L3f
            return r2
        L3f:
            boolean r1 = r4.f65403f
            boolean r3 = r5.f65403f
            if (r1 == r3) goto L46
            return r2
        L46:
            java.lang.String r1 = r4.f65404g
            java.lang.String r3 = r5.f65404g
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L51
            return r2
        L51:
            java.lang.Integer r4 = r4.f65405h
            java.lang.Integer r5 = r5.f65405h
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L5c
            return r2
        L5c:
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final java.lang.String getArtworkUrl() {
            r0 = this;
            java.lang.String r0 = r0.f65400c
            return r0
    }

    @Override // p263mc.x
    public final java.lang.String getSubtitle() {
            r0 = this;
            java.lang.String r0 = r0.f65404g
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.f65399b
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f65398a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            java.lang.String r3 = r4.f65399b
            if (r3 != 0) goto L10
            r3 = r2
            goto L14
        L10:
            int r3 = r3.hashCode()
        L14:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f65400c
            if (r3 != 0) goto L1c
            r3 = r2
            goto L20
        L1c:
            int r3 = r3.hashCode()
        L20:
            int r0 = r0 + r3
            int r0 = r0 * r1
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r4.f65401d
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            int r3 = r3 * r1
            boolean r0 = r4.f65402e
            int r0 = F9.j.b(r3, r1, r0)
            boolean r3 = r4.f65403f
            int r0 = F9.j.b(r0, r1, r3)
            java.lang.String r3 = r4.f65404g
            if (r3 != 0) goto L3c
            r3 = r2
            goto L40
        L3c:
            int r3 = r3.hashCode()
        L40:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.Integer r4 = r4.f65405h
            if (r4 != 0) goto L47
            goto L4b
        L47:
            int r2 = r4.hashCode()
        L4b:
            int r0 = r0 + r2
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isActive() {
            r0 = this;
            boolean r0 = r0.f65402e
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isExplicit() {
            r0 = this;
            boolean r0 = r0.f65403f
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ChartsEntity(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f65398a
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f65399b
            r0.append(r1)
            java.lang.String r1 = ", artworkUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f65400c
            r0.append(r1)
            java.lang.String r1 = ", mediaEntity="
            r0.append(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f65401d
            r0.append(r1)
            java.lang.String r1 = ", isActive="
            r0.append(r1)
            boolean r1 = r2.f65402e
            r0.append(r1)
            java.lang.String r1 = ", isExplicit="
            r0.append(r1)
            boolean r1 = r2.f65403f
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f65404g
            r0.append(r1)
            java.lang.String r1 = ", index="
            r0.append(r1)
            java.lang.Integer r2 = r2.f65405h
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
