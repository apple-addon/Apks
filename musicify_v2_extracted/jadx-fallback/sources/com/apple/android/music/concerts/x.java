package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface x {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.apple.android.music.concerts.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.Error> f42892a;

        public a(java.util.List<com.apple.android.music.mediaapi.models.Error> r1) {
                r0 = this;
                r0.<init>()
                r0.f42892a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.concerts.x.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.concerts.x$a r4 = (com.apple.android.music.concerts.x.a) r4
                java.util.List<com.apple.android.music.mediaapi.models.Error> r3 = r3.f42892a
                java.util.List<com.apple.android.music.mediaapi.models.Error> r4 = r4.f42892a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f42892a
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
                java.util.List<com.apple.android.music.mediaapi.models.Error> r2 = r2.f42892a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.apple.android.music.concerts.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.concerts.x.b f42893a = null;

        static {
                com.apple.android.music.concerts.x$b r0 = new com.apple.android.music.concerts.x$b
                r0.<init>()
                com.apple.android.music.concerts.x.b.f42893a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.android.music.concerts.x.b
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 471978793(0x1c21d329, float:5.354335E-22)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Loading"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.apple.android.music.concerts.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f42894a;

        public c(java.util.ArrayList r1) {
                r0 = this;
                r0.<init>()
                r0.f42894a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L3
                goto L16
            L3:
                boolean r0 = r2 instanceof com.apple.android.music.concerts.x.c
                if (r0 != 0) goto L8
                goto L14
            L8:
                com.apple.android.music.concerts.x$c r2 = (com.apple.android.music.concerts.x.c) r2
                java.util.ArrayList r1 = r1.f42894a
                java.util.ArrayList r2 = r2.f42894a
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L16
            L14:
                r1 = 0
                return r1
            L16:
                r1 = 1
                return r1
        }

        public final int hashCode() {
                r0 = this;
                java.util.ArrayList r0 = r0.f42894a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Success(containers="
                r0.<init>(r1)
                java.util.ArrayList r2 = r2.f42894a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }
}
