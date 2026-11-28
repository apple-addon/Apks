package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3882a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.apple.android.music.player.C3882a f46318g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f46319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f46320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f46321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Long f46322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Long f46323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Long f46324f;

    static {
            com.apple.android.music.player.a r0 = new com.apple.android.music.player.a
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.player.C3882a.f46318g = r0
            return
    }

    public C3882a(java.lang.String r1, boolean r2, java.lang.String r3, java.lang.Long r4, java.lang.Long r5, java.lang.Long r6) {
            r0 = this;
            r0.<init>()
            r0.f46319a = r1
            r0.f46320b = r2
            r0.f46321c = r3
            r0.f46322d = r4
            r0.f46323e = r5
            r0.f46324f = r6
            return
    }

    public /* synthetic */ C3882a(boolean r8) {
            r7 = this;
            r1 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public static com.apple.android.music.player.C3882a a(com.apple.android.music.player.C3882a r7, java.lang.String r8, boolean r9, java.lang.String r10, java.lang.Long r11, java.lang.Long r12, java.lang.Long r13, int r14) {
            r0 = r14 & 1
            if (r0 == 0) goto L6
            java.lang.String r8 = r7.f46319a
        L6:
            r1 = r8
            r8 = r14 & 2
            if (r8 == 0) goto Ld
            boolean r9 = r7.f46320b
        Ld:
            r2 = r9
            r8 = r14 & 4
            if (r8 == 0) goto L14
            java.lang.String r10 = r7.f46321c
        L14:
            r3 = r10
            r8 = r14 & 8
            if (r8 == 0) goto L1b
            java.lang.Long r11 = r7.f46322d
        L1b:
            r4 = r11
            r8 = r14 & 16
            if (r8 == 0) goto L22
            java.lang.Long r12 = r7.f46323e
        L22:
            r5 = r12
            r8 = r14 & 32
            if (r8 == 0) goto L29
            java.lang.Long r13 = r7.f46324f
        L29:
            r6 = r13
            r7.getClass()
            com.apple.android.music.player.a r0 = new com.apple.android.music.player.a
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public final boolean b(long r3, java.lang.String r5) {
            r2 = this;
            boolean r0 = r2.f46320b
            if (r0 == 0) goto L23
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L17
            java.lang.Long r0 = r2.f46323e
            if (r0 != 0) goto Lf
            goto L17
        Lf:
            long r0 = r0.longValue()
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 == 0) goto L21
        L17:
            java.lang.String r2 = r2.f46319a
            if (r2 == 0) goto L23
            boolean r2 = kotlin.jvm.internal.l.c(r2, r5)
            if (r2 == 0) goto L23
        L21:
            r2 = 1
            return r2
        L23:
            r2 = 0
            return r2
    }

    public final boolean c(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            int r0 = r5.getContentType()
            r1 = 1
            if (r0 == r1) goto L16
            r2 = 36
            if (r0 == r2) goto L16
            r2 = 2
            if (r0 == r2) goto L16
            r2 = 42
            if (r0 == r2) goto L16
            r2 = 14
            if (r0 != r2) goto L2e
        L16:
            java.lang.String r0 = r5.getId()
            java.lang.Long r5 = r5.getPersistentId()
            if (r5 == 0) goto L25
            long r2 = r5.longValue()
            goto L27
        L25:
            r2 = 0
        L27:
            boolean r4 = r4.b(r2, r0)
            if (r4 == 0) goto L2e
            return r1
        L2e:
            r4 = 0
            return r4
    }

    public final boolean d(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.getContentType()
            r1 = 1
            if (r0 == r1) goto L1b
            r2 = 36
            if (r0 == r2) goto L1b
            r2 = 2
            if (r0 == r2) goto L1b
            r2 = 42
            if (r0 == r2) goto L1b
            r2 = 14
            if (r0 != r2) goto L2a
        L1b:
            java.lang.String r0 = r5.getId()
            long r2 = r5.getPersistentId()
            boolean r4 = r4.b(r2, r0)
            if (r4 == 0) goto L2a
            return r1
        L2a:
            r4 = 0
            return r4
    }

    public final boolean e(com.apple.android.music.player.C3882a r3) {
            r2 = this;
            java.lang.String r0 = "previous"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r2.f46320b
            boolean r1 = r3.f46320b
            if (r1 != 0) goto Ld
            if (r0 == 0) goto L24
        Ld:
            if (r1 != r0) goto L26
            java.lang.String r0 = r3.f46319a
            java.lang.String r1 = r2.f46319a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L26
            java.lang.Long r3 = r3.f46323e
            java.lang.Long r2 = r2.f46323e
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 != 0) goto L24
            goto L26
        L24:
            r2 = 0
            return r2
        L26:
            r2 = 1
            return r2
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.player.C3882a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.player.a r5 = (com.apple.android.music.player.C3882a) r5
            java.lang.String r1 = r5.f46319a
            java.lang.String r3 = r4.f46319a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.f46320b
            boolean r3 = r5.f46320b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            java.lang.String r1 = r4.f46321c
            java.lang.String r3 = r5.f46321c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            java.lang.Long r1 = r4.f46322d
            java.lang.Long r3 = r5.f46322d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L34
            return r2
        L34:
            java.lang.Long r1 = r4.f46323e
            java.lang.Long r3 = r5.f46323e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3f
            return r2
        L3f:
            java.lang.Long r4 = r4.f46324f
            java.lang.Long r5 = r5.f46324f
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L4a
            return r2
        L4a:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            java.lang.String r1 = r4.f46319a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 31
            int r1 = r1 * r2
            boolean r3 = r4.f46320b
            int r1 = F9.j.b(r1, r2, r3)
            java.lang.String r3 = r4.f46321c
            if (r3 != 0) goto L1a
            r3 = r0
            goto L1e
        L1a:
            int r3 = r3.hashCode()
        L1e:
            int r1 = r1 + r3
            int r1 = r1 * r2
            java.lang.Long r3 = r4.f46322d
            if (r3 != 0) goto L26
            r3 = r0
            goto L2a
        L26:
            int r3 = r3.hashCode()
        L2a:
            int r1 = r1 + r3
            int r1 = r1 * r2
            java.lang.Long r3 = r4.f46323e
            if (r3 != 0) goto L32
            r3 = r0
            goto L36
        L32:
            int r3 = r3.hashCode()
        L36:
            int r1 = r1 + r3
            int r1 = r1 * r2
            java.lang.Long r4 = r4.f46324f
            if (r4 != 0) goto L3d
            goto L41
        L3d:
            int r0 = r4.hashCode()
        L41:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ComposePlaybackState(trackId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f46319a
            r0.append(r1)
            java.lang.String r1 = ", isPlaying="
            r0.append(r1)
            boolean r1 = r2.f46320b
            r0.append(r1)
            java.lang.String r1 = ", containerStoreId="
            r0.append(r1)
            java.lang.String r1 = r2.f46321c
            r0.append(r1)
            java.lang.String r1 = ", containerPersistentId="
            r0.append(r1)
            java.lang.Long r1 = r2.f46322d
            r0.append(r1)
            java.lang.String r1 = ", trackPersistentId="
            r0.append(r1)
            java.lang.Long r1 = r2.f46323e
            r0.append(r1)
            java.lang.String r1 = ", playlistItemPersistentId="
            r0.append(r1)
            java.lang.Long r2 = r2.f46324f
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
