package com.apple.android.music.radio3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface g {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.apple.android.music.radio3.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.Error> f48328a;

        public a(java.util.List<com.apple.android.music.mediaapi.models.Error> r1) {
                r0 = this;
                r0.<init>()
                r0.f48328a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.radio3.g.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.radio3.g$a r4 = (com.apple.android.music.radio3.g.a) r4
                java.util.List<com.apple.android.music.mediaapi.models.Error> r3 = r3.f48328a
                java.util.List<com.apple.android.music.mediaapi.models.Error> r4 = r4.f48328a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f48328a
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
                java.util.List<com.apple.android.music.mediaapi.models.Error> r2 = r2.f48328a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.apple.android.music.radio3.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.radio3.g.b f48329a = null;

        static {
                com.apple.android.music.radio3.g$b r0 = new com.apple.android.music.radio3.g$b
                r0.<init>()
                com.apple.android.music.radio3.g.b.f48329a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.android.music.radio3.g.b
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 1559024061(0x5cecd1bd, float:5.3326963E17)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Loading"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.apple.android.music.radio3.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f48330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f48331b;

        public c(java.util.ArrayList r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f48330a = r2
                r0.f48331b = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L1d
            L3:
                boolean r0 = r3 instanceof com.apple.android.music.radio3.g.c
                if (r0 != 0) goto L8
                goto L1b
            L8:
                com.apple.android.music.radio3.g$c r3 = (com.apple.android.music.radio3.g.c) r3
                boolean r0 = r3.f48330a
                boolean r1 = r2.f48330a
                if (r1 == r0) goto L11
                goto L1b
            L11:
                java.util.ArrayList r2 = r2.f48331b
                java.util.ArrayList r3 = r3.f48331b
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto L1d
            L1b:
                r2 = 0
                return r2
            L1d:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r1 = this;
                boolean r0 = r1.f48330a
                int r0 = java.lang.Boolean.hashCode(r0)
                int r0 = r0 * 31
                java.util.ArrayList r1 = r1.f48331b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Success(hideUpsellBanner="
                r0.<init>(r1)
                boolean r1 = r2.f48330a
                r0.append(r1)
                java.lang.String r1 = ", entities="
                r0.append(r1)
                java.util.ArrayList r2 = r2.f48331b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }
}
