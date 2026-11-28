package p263mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E implements p263mc.InterfaceC5482a, p263mc.x, p263mc.InterfaceC5503w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f65208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f65210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity f65211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f65212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f65213f;

    public E(java.lang.String r1, java.lang.String r2, java.lang.String r3, com.apple.android.music.mediaapi.models.MediaEntity r4, java.lang.String r5, java.lang.String r6) {
            r0 = this;
            r0.<init>()
            r0.f65208a = r1
            r0.f65209b = r2
            r0.f65210c = r3
            r0.f65211d = r4
            r0.f65212e = r5
            r0.f65213f = r6
            return
    }

    @Override // p263mc.InterfaceC5482a
    public final com.apple.android.music.mediaapi.models.MediaEntity a() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f65211d
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L4d
        L3:
            boolean r0 = r3 instanceof p263mc.E
            if (r0 != 0) goto L8
            goto L4b
        L8:
            mc.E r3 = (p263mc.E) r3
            java.lang.String r0 = r3.f65208a
            java.lang.String r1 = r2.f65208a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L4b
        L15:
            java.lang.String r0 = r2.f65209b
            java.lang.String r1 = r3.f65209b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L4b
        L20:
            java.lang.String r0 = r2.f65210c
            java.lang.String r1 = r3.f65210c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2b
            goto L4b
        L2b:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.f65211d
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f65211d
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L36
            goto L4b
        L36:
            java.lang.String r0 = r2.f65212e
            java.lang.String r1 = r3.f65212e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L41
            goto L4b
        L41:
            java.lang.String r2 = r2.f65213f
            java.lang.String r3 = r3.f65213f
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L4d
        L4b:
            r2 = 0
            return r2
        L4d:
            r2 = 1
            return r2
    }

    @Override // p263mc.InterfaceC5482a
    public final java.lang.String getArtworkUrl() {
            r0 = this;
            java.lang.String r0 = r0.f65210c
            return r0
    }

    @Override // p263mc.InterfaceC5503w
    public final java.lang.String getCaption() {
            r0 = this;
            java.lang.String r0 = r0.f65213f
            return r0
    }

    @Override // p263mc.x
    public final java.lang.String getSubtitle() {
            r0 = this;
            java.lang.String r0 = r0.f65212e
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.f65209b
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f65208a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            java.lang.String r3 = r4.f65209b
            if (r3 != 0) goto L10
            r3 = r2
            goto L14
        L10:
            int r3 = r3.hashCode()
        L14:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f65210c
            if (r3 != 0) goto L1c
            r3 = r2
            goto L20
        L1c:
            int r3 = r3.hashCode()
        L20:
            int r0 = r0 + r3
            int r0 = r0 * r1
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r4.f65211d
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            int r3 = r3 * r1
            r0 = 1
            int r0 = F9.j.b(r3, r1, r0)
            int r0 = F9.j.b(r0, r1, r2)
            java.lang.String r3 = r4.f65212e
            if (r3 != 0) goto L39
            r3 = r2
            goto L3d
        L39:
            int r3 = r3.hashCode()
        L3d:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r4 = r4.f65213f
            if (r4 != 0) goto L44
            goto L48
        L44:
            int r2 = r4.hashCode()
        L48:
            int r0 = r0 + r2
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isActive() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isExplicit() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "NowPlayingSlotEntity(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f65208a
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f65209b
            r0.append(r1)
            java.lang.String r1 = ", artworkUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f65210c
            r0.append(r1)
            java.lang.String r1 = ", mediaEntity="
            r0.append(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f65211d
            r0.append(r1)
            java.lang.String r1 = ", isActive=true, isExplicit=false, subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f65212e
            r0.append(r1)
            java.lang.String r1 = ", caption="
            r0.append(r1)
            java.lang.String r2 = r2.f65213f
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
