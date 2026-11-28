package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J implements java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f40796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f40797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f40798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f40799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f40800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f40801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f40802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.io.Serializable f40803h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f40804j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f40805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f40806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f40807c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f40808d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f40809e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.lang.String f40810f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.lang.String f40811g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.io.Serializable f40812h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f40813i;

        public a() {
                r2 = this;
                r2.<init>()
                r0 = -1
                r2.f40805a = r0
                r0 = -1
                r2.f40809e = r0
                return
        }

        public final com.apple.android.music.common.actionsheet.J a() {
                r11 = this;
                com.apple.android.music.common.actionsheet.J r0 = new com.apple.android.music.common.actionsheet.J
                java.lang.String r1 = r11.f40806b
                long r2 = r11.f40805a
                boolean r4 = r11.f40807c
                boolean r5 = r11.f40808d
                int r6 = r11.f40809e
                java.lang.String r7 = r11.f40810f
                java.lang.String r8 = r11.f40811g
                java.io.Serializable r9 = r11.f40812h
                boolean r10 = r11.f40813i
                r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r10)
                return r0
        }
    }

    public J(java.lang.String r1, long r2, boolean r4, boolean r5, int r6, java.lang.String r7, java.lang.String r8, java.io.Serializable r9, boolean r10) {
            r0 = this;
            r0.<init>()
            r0.f40796a = r1
            r0.f40797b = r2
            r0.f40798c = r4
            r0.f40799d = r5
            r0.f40800e = r6
            r0.f40801f = r7
            r0.f40802g = r8
            r0.f40803h = r9
            r0.f40804j = r10
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof com.apple.android.music.common.actionsheet.J
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.common.actionsheet.J r8 = (com.apple.android.music.common.actionsheet.J) r8
            java.lang.String r1 = r8.f40796a
            java.lang.String r3 = r7.f40796a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.f40797b
            long r5 = r8.f40797b
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L20
            return r2
        L20:
            boolean r1 = r7.f40798c
            boolean r3 = r8.f40798c
            if (r1 == r3) goto L27
            return r2
        L27:
            boolean r1 = r7.f40799d
            boolean r3 = r8.f40799d
            if (r1 == r3) goto L2e
            return r2
        L2e:
            int r1 = r7.f40800e
            int r3 = r8.f40800e
            if (r1 == r3) goto L35
            return r2
        L35:
            java.lang.String r1 = r7.f40801f
            java.lang.String r3 = r8.f40801f
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L40
            return r2
        L40:
            java.lang.String r1 = r7.f40802g
            java.lang.String r3 = r8.f40802g
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4b
            return r2
        L4b:
            java.io.Serializable r1 = r7.f40803h
            java.io.Serializable r3 = r8.f40803h
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L56
            return r2
        L56:
            boolean r7 = r7.f40804j
            boolean r8 = r8.f40804j
            if (r7 == r8) goto L5d
            return r2
        L5d:
            return r0
    }

    public final int hashCode() {
            r5 = this;
            r0 = 0
            java.lang.String r1 = r5.f40796a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 31
            int r1 = r1 * r2
            long r3 = r5.f40797b
            int r1 = F9.h.b(r1, r2, r3)
            boolean r3 = r5.f40798c
            int r1 = F9.j.b(r1, r2, r3)
            boolean r3 = r5.f40799d
            int r1 = F9.j.b(r1, r2, r3)
            int r3 = r5.f40800e
            int r1 = I.W.a(r3, r1, r2)
            java.lang.String r3 = r5.f40801f
            if (r3 != 0) goto L2c
            r3 = r0
            goto L30
        L2c:
            int r3 = r3.hashCode()
        L30:
            int r1 = r1 + r3
            int r1 = r1 * r2
            java.lang.String r3 = r5.f40802g
            if (r3 != 0) goto L38
            r3 = r0
            goto L3c
        L38:
            int r3 = r3.hashCode()
        L3c:
            int r1 = r1 + r3
            int r1 = r1 * r2
            java.io.Serializable r3 = r5.f40803h
            if (r3 != 0) goto L43
            goto L47
        L43:
            int r0 = r3.hashCode()
        L47:
            int r1 = r1 + r0
            int r1 = r1 * r2
            boolean r5 = r5.f40804j
            int r5 = java.lang.Boolean.hashCode(r5)
            int r5 = r5 + r1
            return r5
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GenericActionSheetCmd(playlistItemOwnerId="
            r0.<init>(r1)
            java.lang.String r1 = r3.f40796a
            r0.append(r1)
            java.lang.String r1 = ", playlistItemOwnerPersistentId="
            r0.append(r1)
            long r1 = r3.f40797b
            r0.append(r1)
            java.lang.String r1 = ", isFavoritePlaylist="
            r0.append(r1)
            boolean r1 = r3.f40798c
            r0.append(r1)
            java.lang.String r1 = ", canRemoveItemsFromPlaylist="
            r0.append(r1)
            boolean r1 = r3.f40799d
            r0.append(r1)
            java.lang.String r1 = ", indexToRemove="
            r0.append(r1)
            int r1 = r3.f40800e
            r0.append(r1)
            java.lang.String r1 = ", targetId="
            r0.append(r1)
            java.lang.String r1 = r3.f40801f
            r0.append(r1)
            java.lang.String r1 = ", recommendationId="
            r0.append(r1)
            java.lang.String r1 = r3.f40802g
            r0.append(r1)
            java.lang.String r1 = ", radioUpcomingShows="
            r0.append(r1)
            java.io.Serializable r1 = r3.f40803h
            r0.append(r1)
            java.lang.String r1 = ", isSongCredits="
            r0.append(r1)
            boolean r3 = r3.f40804j
            r0.append(r3)
            java.lang.String r3 = ")"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
