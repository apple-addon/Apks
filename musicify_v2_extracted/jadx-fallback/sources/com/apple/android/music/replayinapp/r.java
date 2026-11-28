package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface r {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.apple.android.music.replayinapp.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.Error> f48545a;

        public a(java.util.List<com.apple.android.music.mediaapi.models.Error> r1) {
                r0 = this;
                r0.<init>()
                r0.f48545a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.replayinapp.r.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.replayinapp.r$a r4 = (com.apple.android.music.replayinapp.r.a) r4
                java.util.List<com.apple.android.music.mediaapi.models.Error> r3 = r3.f48545a
                java.util.List<com.apple.android.music.mediaapi.models.Error> r4 = r4.f48545a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f48545a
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
                java.util.List<com.apple.android.music.mediaapi.models.Error> r2 = r2.f48545a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.apple.android.music.replayinapp.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.replayinapp.r.b f48546a = null;

        static {
                com.apple.android.music.replayinapp.r$b r0 = new com.apple.android.music.replayinapp.r$b
                r0.<init>()
                com.apple.android.music.replayinapp.r.b.f48546a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.android.music.replayinapp.r.b
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = -1347070165(0xffffffffafb5572b, float:-3.2985645E-10)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Loading"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.apple.android.music.replayinapp.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<p456wa.B0> f48547a;

        public c(java.util.List<? extends p456wa.B0> r2) {
                r1 = this;
                java.lang.String r0 = "tabs"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f48547a = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.replayinapp.r.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.replayinapp.r$c r4 = (com.apple.android.music.replayinapp.r.c) r4
                java.util.List<wa.B0> r3 = r3.f48547a
                java.util.List<wa.B0> r4 = r4.f48547a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<wa.B0> r0 = r0.f48547a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Success(tabs="
                r0.<init>(r1)
                java.util.List<wa.B0> r2 = r2.f48547a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }
}
