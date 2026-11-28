package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.apple.android.music.replayinapp.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f48498a;

        public a(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "message"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f48498a = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.replayinapp.b.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.replayinapp.b$a r4 = (com.apple.android.music.replayinapp.b.a) r4
                java.lang.String r3 = r3.f48498a
                java.lang.String r4 = r4.f48498a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.f48498a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Empty(message="
                r0.<init>(r1)
                java.lang.String r2 = r2.f48498a
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0565b implements com.apple.android.music.replayinapp.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.Error> f48499a;

        public C0565b(java.util.List<com.apple.android.music.mediaapi.models.Error> r1) {
                r0 = this;
                r0.<init>()
                r0.f48499a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.replayinapp.b.C0565b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.replayinapp.b$b r4 = (com.apple.android.music.replayinapp.b.C0565b) r4
                java.util.List<com.apple.android.music.mediaapi.models.Error> r3 = r3.f48499a
                java.util.List<com.apple.android.music.mediaapi.models.Error> r4 = r4.f48499a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f48499a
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
                java.util.List<com.apple.android.music.mediaapi.models.Error> r2 = r2.f48499a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.apple.android.music.replayinapp.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.replayinapp.b.c f48500a = null;

        static {
                com.apple.android.music.replayinapp.b$c r0 = new com.apple.android.music.replayinapp.b$c
                r0.<init>()
                com.apple.android.music.replayinapp.b.c.f48500a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.android.music.replayinapp.b.c
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 1733137389(0x674d93ed, float:9.708139E23)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Loading"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements com.apple.android.music.replayinapp.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p456wa.B0 f48501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.apple.android.music.mediaapi.models.MediaEntity f48502b;

        public d(p456wa.B0 r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
                r1 = this;
                java.lang.String r0 = "selectedTab"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "mainContent"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f48501a = r2
                r1.f48502b = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.replayinapp.b.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.replayinapp.b$d r5 = (com.apple.android.music.replayinapp.b.d) r5
                wa.B0 r1 = r5.f48501a
                wa.B0 r3 = r4.f48501a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.f48502b
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.f48502b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                wa.B0 r0 = r1.f48501a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f48502b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Success(selectedTab="
                r0.<init>(r1)
                wa.B0 r1 = r2.f48501a
                r0.append(r1)
                java.lang.String r1 = ", mainContent="
                r0.append(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f48502b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }
}
