package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface s {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.apple.android.music.replayinapp.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.Error> f48548a;

        public a(java.util.List<com.apple.android.music.mediaapi.models.Error> r1) {
                r0 = this;
                r0.<init>()
                r0.f48548a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.replayinapp.s.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.replayinapp.s$a r4 = (com.apple.android.music.replayinapp.s.a) r4
                java.util.List<com.apple.android.music.mediaapi.models.Error> r3 = r3.f48548a
                java.util.List<com.apple.android.music.mediaapi.models.Error> r4 = r4.f48548a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f48548a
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
                java.util.List<com.apple.android.music.mediaapi.models.Error> r2 = r2.f48548a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.apple.android.music.replayinapp.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.replayinapp.s.b f48549a = null;

        static {
                com.apple.android.music.replayinapp.s$b r0 = new com.apple.android.music.replayinapp.s$b
                r0.<init>()
                com.apple.android.music.replayinapp.s.b.f48549a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.android.music.replayinapp.s.b
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = -1112440339(0xffffffffbdb181ed, float:-0.086673595)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Loading"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.apple.android.music.replayinapp.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.replayinapp.s.c f48550a = null;

        static {
                com.apple.android.music.replayinapp.s$c r0 = new com.apple.android.music.replayinapp.s$c
                r0.<init>()
                com.apple.android.music.replayinapp.s.c.f48550a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.android.music.replayinapp.s.c
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = -313867399(0xffffffffed4ac379, float:-3.9220177E27)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "ShowUpsell"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements com.apple.android.music.replayinapp.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f48551a;

        public d(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2) {
                r1 = this;
                java.lang.String r0 = "years"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f48551a = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.replayinapp.s.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.replayinapp.s$d r4 = (com.apple.android.music.replayinapp.s.d) r4
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r3.f48551a
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r4 = r4.f48551a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.f48551a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Success(years="
                r0.<init>(r1)
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r2.f48551a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }
}
