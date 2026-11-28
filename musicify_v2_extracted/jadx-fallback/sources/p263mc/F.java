package p263mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F implements p263mc.InterfaceC5482a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f65214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f65216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity f65217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f65219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f65220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.Integer f65221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f65222i;

    public F(java.lang.String r1, java.lang.String r2, java.lang.String r3, com.apple.android.music.mediaapi.models.MediaEntity r4, boolean r5, boolean r6, java.lang.String r7, java.lang.Integer r8, java.lang.String r9) {
            r0 = this;
            r0.<init>()
            r0.f65214a = r1
            r0.f65215b = r2
            r0.f65216c = r3
            r0.f65217d = r4
            r0.f65218e = r5
            r0.f65219f = r6
            r0.f65220g = r7
            r0.f65221h = r8
            r0.f65222i = r9
            return
    }

    @Override // p263mc.InterfaceC5482a
    public final com.apple.android.music.mediaapi.models.MediaEntity a() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f65217d
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p263mc.F
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            mc.F r5 = (p263mc.F) r5
            java.lang.String r1 = r5.f65214a
            java.lang.String r3 = r4.f65214a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f65215b
            java.lang.String r3 = r5.f65215b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f65216c
            java.lang.String r3 = r5.f65216c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r4.f65217d
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r5.f65217d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            boolean r1 = r4.f65218e
            boolean r3 = r5.f65218e
            if (r1 == r3) goto L3f
            return r2
        L3f:
            boolean r1 = r4.f65219f
            boolean r3 = r5.f65219f
            if (r1 == r3) goto L46
            return r2
        L46:
            java.lang.String r1 = r4.f65220g
            java.lang.String r3 = r5.f65220g
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L51
            return r2
        L51:
            java.lang.Integer r1 = r4.f65221h
            java.lang.Integer r3 = r5.f65221h
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L5c
            return r2
        L5c:
            java.lang.String r4 = r4.f65222i
            java.lang.String r5 = r5.f65222i
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L67
            return r2
        L67:
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final java.lang.String getArtworkUrl() {
            r0 = this;
            java.lang.String r0 = r0.f65216c
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.f65215b
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f65214a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            java.lang.String r3 = r4.f65215b
            if (r3 != 0) goto L10
            r3 = r2
            goto L14
        L10:
            int r3 = r3.hashCode()
        L14:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f65216c
            if (r3 != 0) goto L1c
            r3 = r2
            goto L20
        L1c:
            int r3 = r3.hashCode()
        L20:
            int r0 = r0 + r3
            int r0 = r0 * r1
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r4.f65217d
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            int r3 = r3 * r1
            boolean r0 = r4.f65218e
            int r0 = F9.j.b(r3, r1, r0)
            boolean r3 = r4.f65219f
            int r0 = F9.j.b(r0, r1, r3)
            java.lang.String r3 = r4.f65220g
            if (r3 != 0) goto L3c
            r3 = r2
            goto L40
        L3c:
            int r3 = r3.hashCode()
        L40:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.Integer r3 = r4.f65221h
            if (r3 != 0) goto L48
            r3 = r2
            goto L4c
        L48:
            int r3 = r3.hashCode()
        L4c:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r4 = r4.f65222i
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
            boolean r0 = r0.f65218e
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isExplicit() {
            r0 = this;
            boolean r0 = r0.f65219f
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PinsEntity(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f65214a
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f65215b
            r0.append(r1)
            java.lang.String r1 = ", artworkUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f65216c
            r0.append(r1)
            java.lang.String r1 = ", mediaEntity="
            r0.append(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f65217d
            r0.append(r1)
            java.lang.String r1 = ", isActive="
            r0.append(r1)
            boolean r1 = r2.f65218e
            r0.append(r1)
            java.lang.String r1 = ", isExplicit="
            r0.append(r1)
            boolean r1 = r2.f65219f
            r0.append(r1)
            java.lang.String r1 = ", catalogId="
            r0.append(r1)
            java.lang.String r1 = r2.f65220g
            r0.append(r1)
            java.lang.String r1 = ", pinAction="
            r0.append(r1)
            java.lang.Integer r1 = r2.f65221h
            r0.append(r1)
            java.lang.String r1 = ", albumAdamId="
            r0.append(r1)
            java.lang.String r2 = r2.f65222i
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
