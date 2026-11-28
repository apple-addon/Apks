package p263mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I implements p263mc.InterfaceC5482a, p263mc.x, p263mc.InterfaceC5503w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f65237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f65239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity f65240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f65242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f65243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f65244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f65245i;

    public I(java.lang.String r1, java.lang.String r2, java.lang.String r3, com.apple.android.music.mediaapi.models.MediaEntity r4, boolean r5, boolean r6, java.lang.String r7, java.lang.String r8, java.lang.String r9) {
            r0 = this;
            r0.<init>()
            r0.f65237a = r1
            r0.f65238b = r2
            r0.f65239c = r3
            r0.f65240d = r4
            r0.f65241e = r5
            r0.f65242f = r6
            r0.f65243g = r7
            r0.f65244h = r8
            r0.f65245i = r9
            return
    }

    @Override // p263mc.InterfaceC5482a
    public final com.apple.android.music.mediaapi.models.MediaEntity a() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f65240d
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p263mc.I
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            mc.I r5 = (p263mc.I) r5
            java.lang.String r1 = r5.f65237a
            java.lang.String r3 = r4.f65237a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f65238b
            java.lang.String r3 = r5.f65238b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f65239c
            java.lang.String r3 = r5.f65239c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r4.f65240d
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r5.f65240d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            boolean r1 = r4.f65241e
            boolean r3 = r5.f65241e
            if (r1 == r3) goto L3f
            return r2
        L3f:
            boolean r1 = r4.f65242f
            boolean r3 = r5.f65242f
            if (r1 == r3) goto L46
            return r2
        L46:
            java.lang.String r1 = r4.f65243g
            java.lang.String r3 = r5.f65243g
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L51
            return r2
        L51:
            java.lang.String r1 = r4.f65244h
            java.lang.String r3 = r5.f65244h
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L5c
            return r2
        L5c:
            java.lang.String r4 = r4.f65245i
            java.lang.String r5 = r5.f65245i
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L67
            return r2
        L67:
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final java.lang.String getArtworkUrl() {
            r0 = this;
            java.lang.String r0 = r0.f65239c
            return r0
    }

    @Override // p263mc.InterfaceC5503w
    public final java.lang.String getCaption() {
            r0 = this;
            java.lang.String r0 = r0.f65244h
            return r0
    }

    @Override // p263mc.x
    public final java.lang.String getSubtitle() {
            r0 = this;
            java.lang.String r0 = r0.f65243g
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.f65238b
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f65237a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            java.lang.String r3 = r4.f65238b
            if (r3 != 0) goto L10
            r3 = r2
            goto L14
        L10:
            int r3 = r3.hashCode()
        L14:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f65239c
            if (r3 != 0) goto L1c
            r3 = r2
            goto L20
        L1c:
            int r3 = r3.hashCode()
        L20:
            int r0 = r0 + r3
            int r0 = r0 * r1
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r4.f65240d
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            int r3 = r3 * r1
            boolean r0 = r4.f65241e
            int r0 = F9.j.b(r3, r1, r0)
            boolean r3 = r4.f65242f
            int r0 = F9.j.b(r0, r1, r3)
            java.lang.String r3 = r4.f65243g
            if (r3 != 0) goto L3c
            r3 = r2
            goto L40
        L3c:
            int r3 = r3.hashCode()
        L40:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f65244h
            if (r3 != 0) goto L48
            r3 = r2
            goto L4c
        L48:
            int r3 = r3.hashCode()
        L4c:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r4 = r4.f65245i
            if (r4 != 0) goto L53
            goto L57
        L53:
            int r2 = r4.hashCode()
        L57:
            int r0 = r0 + r2
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isActive() {
            r0 = this;
            boolean r0 = r0.f65241e
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isExplicit() {
            r0 = this;
            boolean r0 = r0.f65242f
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RecommendationsEntity(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f65237a
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f65238b
            r0.append(r1)
            java.lang.String r1 = ", artworkUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f65239c
            r0.append(r1)
            java.lang.String r1 = ", mediaEntity="
            r0.append(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f65240d
            r0.append(r1)
            java.lang.String r1 = ", isActive="
            r0.append(r1)
            boolean r1 = r2.f65241e
            r0.append(r1)
            java.lang.String r1 = ", isExplicit="
            r0.append(r1)
            boolean r1 = r2.f65242f
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f65243g
            r0.append(r1)
            java.lang.String r1 = ", caption="
            r0.append(r1)
            java.lang.String r1 = r2.f65244h
            r0.append(r1)
            java.lang.String r1 = ", catalogId="
            r0.append(r1)
            java.lang.String r2 = r2.f65245i
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
