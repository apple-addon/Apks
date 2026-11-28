package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface l {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.apple.android.music.concerts.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.Error> f42878a;

        public a(java.util.List<com.apple.android.music.mediaapi.models.Error> r1) {
                r0 = this;
                r0.<init>()
                r0.f42878a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.concerts.l.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.concerts.l$a r4 = (com.apple.android.music.concerts.l.a) r4
                java.util.List<com.apple.android.music.mediaapi.models.Error> r3 = r3.f42878a
                java.util.List<com.apple.android.music.mediaapi.models.Error> r4 = r4.f42878a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f42878a
                if (r0 != 0) goto L6
                r0 = 0
                return r0
            L6:
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Error(errors="
                r0.<init>(r1)
                java.util.List<com.apple.android.music.mediaapi.models.Error> r2 = r2.f42878a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.apple.android.music.concerts.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f42879a;

        public b(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f42879a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.concerts.l.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.concerts.l$b r4 = (com.apple.android.music.concerts.l.b) r4
                java.lang.String r3 = r3.f42879a
                java.lang.String r4 = r4.f42879a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.f42879a
                if (r0 != 0) goto L6
                r0 = 0
                return r0
            L6:
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Loading(artistId="
                r0.<init>(r1)
                java.lang.String r2 = r2.f42879a
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.apple.android.music.concerts.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f42880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.time.LocalDateTime f42881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.time.LocalDateTime f42882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.time.ZoneId f42883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final com.apple.android.music.mediaapi.models.MediaEntity f42884e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final com.apple.android.music.mediaapi.models.MediaEntity f42885f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final com.apple.android.music.mediaapi.models.MediaEntity f42886g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final com.apple.android.music.mediaapi.models.MediaEntity f42887h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.Ticket> f42888i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final com.apple.android.music.mediaapi.models.DataProvider f42889j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final java.lang.String f42890k;
        public final java.lang.String l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final java.util.ArrayList f42891m;

        public c(java.lang.String r1, java.time.LocalDateTime r2, java.time.LocalDateTime r3, java.time.ZoneId r4, com.apple.android.music.mediaapi.models.MediaEntity r5, com.apple.android.music.mediaapi.models.MediaEntity r6, com.apple.android.music.mediaapi.models.MediaEntity r7, com.apple.android.music.mediaapi.models.MediaEntity r8, java.util.List r9, com.apple.android.music.mediaapi.models.DataProvider r10, java.lang.String r11, java.lang.String r12, java.util.ArrayList r13) {
                r0 = this;
                r0.<init>()
                r0.f42880a = r1
                r0.f42881b = r2
                r0.f42882c = r3
                r0.f42883d = r4
                r0.f42884e = r5
                r0.f42885f = r6
                r0.f42886g = r7
                r0.f42887h = r8
                r0.f42888i = r9
                r0.f42889j = r10
                r0.f42890k = r11
                r0.l = r12
                r0.f42891m = r13
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L4
                goto L9f
            L4:
                boolean r0 = r3 instanceof com.apple.android.music.concerts.l.c
                if (r0 != 0) goto La
                goto L9d
            La:
                com.apple.android.music.concerts.l$c r3 = (com.apple.android.music.concerts.l.c) r3
                java.lang.String r0 = r3.f42880a
                java.lang.String r1 = r2.f42880a
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 != 0) goto L18
                goto L9d
            L18:
                java.time.LocalDateTime r0 = r2.f42881b
                java.time.LocalDateTime r1 = r3.f42881b
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L24
                goto L9d
            L24:
                java.time.LocalDateTime r0 = r2.f42882c
                java.time.LocalDateTime r1 = r3.f42882c
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L30
                goto L9d
            L30:
                java.time.ZoneId r0 = r2.f42883d
                java.time.ZoneId r1 = r3.f42883d
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L3b
                goto L9d
            L3b:
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.f42884e
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f42884e
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L46
                goto L9d
            L46:
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.f42885f
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f42885f
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L51
                goto L9d
            L51:
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.f42886g
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f42886g
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L5c
                goto L9d
            L5c:
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.f42887h
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f42887h
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L67
                goto L9d
            L67:
                java.util.List<com.apple.android.music.mediaapi.models.Ticket> r0 = r2.f42888i
                java.util.List<com.apple.android.music.mediaapi.models.Ticket> r1 = r3.f42888i
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L72
                goto L9d
            L72:
                com.apple.android.music.mediaapi.models.DataProvider r0 = r2.f42889j
                com.apple.android.music.mediaapi.models.DataProvider r1 = r3.f42889j
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L7d
                goto L9d
            L7d:
                java.lang.String r0 = r2.f42890k
                java.lang.String r1 = r3.f42890k
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L88
                goto L9d
            L88:
                java.lang.String r0 = r2.l
                java.lang.String r1 = r3.l
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L93
                goto L9d
            L93:
                java.util.ArrayList r2 = r2.f42891m
                java.util.ArrayList r3 = r3.f42891m
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto L9f
            L9d:
                r2 = 0
                return r2
            L9f:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                r0 = 0
                java.lang.String r1 = r3.f42880a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                int r1 = r1 * 31
                java.time.LocalDateTime r2 = r3.f42881b
                int r2 = r2.hashCode()
                int r2 = r2 + r1
                int r2 = r2 * 31
                java.time.LocalDateTime r1 = r3.f42882c
                int r1 = r1.hashCode()
                int r1 = r1 + r2
                int r1 = r1 * 31
                java.time.ZoneId r2 = r3.f42883d
                int r2 = r2.hashCode()
                int r2 = r2 + r1
                int r2 = r2 * 31
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f42884e
                int r1 = r1.hashCode()
                int r1 = r1 + r2
                int r1 = r1 * 31
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r3.f42885f
                int r2 = r2.hashCode()
                int r2 = r2 + r1
                int r2 = r2 * 31
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f42886g
                if (r1 != 0) goto L40
                r1 = r0
                goto L44
            L40:
                int r1 = r1.hashCode()
            L44:
                int r2 = r2 + r1
                int r2 = r2 * 31
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f42887h
                if (r1 != 0) goto L4d
                r1 = r0
                goto L51
            L4d:
                int r1 = r1.hashCode()
            L51:
                int r2 = r2 + r1
                int r2 = r2 * 31
                java.util.List<com.apple.android.music.mediaapi.models.Ticket> r1 = r3.f42888i
                if (r1 != 0) goto L5a
                r1 = r0
                goto L5e
            L5a:
                int r1 = r1.hashCode()
            L5e:
                int r2 = r2 + r1
                int r2 = r2 * 31
                com.apple.android.music.mediaapi.models.DataProvider r1 = r3.f42889j
                if (r1 != 0) goto L67
                r1 = r0
                goto L6b
            L67:
                int r1 = r1.hashCode()
            L6b:
                int r2 = r2 + r1
                int r2 = r2 * 31
                java.lang.String r1 = r3.f42890k
                if (r1 != 0) goto L74
                r1 = r0
                goto L78
            L74:
                int r1 = r1.hashCode()
            L78:
                int r2 = r2 + r1
                int r2 = r2 * 31
                java.lang.String r1 = r3.l
                if (r1 != 0) goto L80
                goto L84
            L80:
                int r0 = r1.hashCode()
            L84:
                int r2 = r2 + r0
                int r2 = r2 * 31
                java.util.ArrayList r3 = r3.f42891m
                int r3 = r3.hashCode()
                int r3 = r3 + r2
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Success(concertTitle="
                r0.<init>(r1)
                java.lang.String r1 = r2.f42880a
                r0.append(r1)
                java.lang.String r1 = ", startLocalDateTime="
                r0.append(r1)
                java.time.LocalDateTime r1 = r2.f42881b
                r0.append(r1)
                java.lang.String r1 = ", endLocalDateTime="
                r0.append(r1)
                java.time.LocalDateTime r1 = r2.f42882c
                r0.append(r1)
                java.lang.String r1 = ", zoneId="
                r0.append(r1)
                java.time.ZoneId r1 = r2.f42883d
                r0.append(r1)
                java.lang.String r1 = ", artist="
                r0.append(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f42884e
                r0.append(r1)
                java.lang.String r1 = ", venue="
                r0.append(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f42885f
                r0.append(r1)
                java.lang.String r1 = ", artistStation="
                r0.append(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f42886g
                r0.append(r1)
                java.lang.String r1 = ", setList="
                r0.append(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f42887h
                r0.append(r1)
                java.lang.String r1 = ", tickets="
                r0.append(r1)
                java.util.List<com.apple.android.music.mediaapi.models.Ticket> r1 = r2.f42888i
                r0.append(r1)
                java.lang.String r1 = ", vendor="
                r0.append(r1)
                com.apple.android.music.mediaapi.models.DataProvider r1 = r2.f42889j
                r0.append(r1)
                java.lang.String r1 = ", concertId="
                r0.append(r1)
                java.lang.String r1 = r2.f42890k
                r0.append(r1)
                java.lang.String r1 = ", shareUrl="
                r0.append(r1)
                java.lang.String r1 = r2.l
                r0.append(r1)
                java.lang.String r1 = ", sortedViews="
                r0.append(r1)
                java.util.ArrayList r2 = r2.f42891m
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }
}
