package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.apple.android.music.concerts.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.Error> f42875a;

        public a(java.util.List<com.apple.android.music.mediaapi.models.Error> r1) {
                r0 = this;
                r0.<init>()
                r0.f42875a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.concerts.c.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.concerts.c$a r4 = (com.apple.android.music.concerts.c.a) r4
                java.util.List<com.apple.android.music.mediaapi.models.Error> r3 = r3.f42875a
                java.util.List<com.apple.android.music.mediaapi.models.Error> r4 = r4.f42875a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f42875a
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
                java.util.List<com.apple.android.music.mediaapi.models.Error> r2 = r2.f42875a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.apple.android.music.concerts.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f42876a;

        public b(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f42876a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.concerts.c.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.concerts.c$b r4 = (com.apple.android.music.concerts.c.b) r4
                java.lang.String r3 = r3.f42876a
                java.lang.String r4 = r4.f42876a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.f42876a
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
                java.lang.String r2 = r2.f42876a
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0512c implements com.apple.android.music.concerts.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.mediaapi.models.MediaEntity f42877a;

        public C0512c(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                r0 = this;
                r0.<init>()
                r0.f42877a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.concerts.c.C0512c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.concerts.c$c r4 = (com.apple.android.music.concerts.c.C0512c) r4
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f42877a
                com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.f42877a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f42877a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Success(artist="
                r0.<init>(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f42877a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }
}
