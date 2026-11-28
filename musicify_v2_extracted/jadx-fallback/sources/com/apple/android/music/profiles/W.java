package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class W {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.apple.android.music.profiles.W {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.Error> f47677a;

        public a() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public a(java.util.List<com.apple.android.music.mediaapi.models.Error> r1) {
                r0 = this;
                r0.<init>()
                r0.f47677a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.profiles.W.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.profiles.W$a r4 = (com.apple.android.music.profiles.W.a) r4
                java.util.List<com.apple.android.music.mediaapi.models.Error> r3 = r3.f47677a
                java.util.List<com.apple.android.music.mediaapi.models.Error> r4 = r4.f47677a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f47677a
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
                java.lang.String r1 = "GenericError(errors="
                r0.<init>(r1)
                java.util.List<com.apple.android.music.mediaapi.models.Error> r2 = r2.f47677a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.apple.android.music.profiles.W {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.profiles.W.b f47678a = null;

        static {
                com.apple.android.music.profiles.W$b r0 = new com.apple.android.music.profiles.W$b
                r0.<init>()
                com.apple.android.music.profiles.W.b.f47678a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.android.music.profiles.W.b
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 1854336222(0x6e86ecde, float:2.0878673E28)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Loading"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.apple.android.music.profiles.W {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.Error> f47679a;

        public c() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public c(java.util.List<com.apple.android.music.mediaapi.models.Error> r1) {
                r0 = this;
                r0.<init>()
                r0.f47679a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.profiles.W.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.profiles.W$c r4 = (com.apple.android.music.profiles.W.c) r4
                java.util.List<com.apple.android.music.mediaapi.models.Error> r3 = r3.f47679a
                java.util.List<com.apple.android.music.mediaapi.models.Error> r4 = r4.f47679a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f47679a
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
                java.lang.String r1 = "NetworkError(errors="
                r0.<init>(r1)
                java.util.List<com.apple.android.music.mediaapi.models.Error> r2 = r2.f47679a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends com.apple.android.music.profiles.W {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f47680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f47681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.apple.android.music.profiles.d0 f47682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.profiles.o0> f47683d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final com.apple.android.music.mediaapi.models.MediaEntity f47684e;

        public d(java.lang.String r2, java.lang.String r3, com.apple.android.music.profiles.d0 r4, java.util.List<com.apple.android.music.profiles.o0> r5, com.apple.android.music.mediaapi.models.MediaEntity r6) {
                r1 = this;
                java.lang.String r0 = "headerData"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "shelves"
                kotlin.jvm.internal.l.g(r5, r0)
                r1.<init>()
                r1.f47680a = r2
                r1.f47681b = r3
                r1.f47682c = r4
                r1.f47683d = r5
                r1.f47684e = r6
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.profiles.W.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.profiles.W$d r5 = (com.apple.android.music.profiles.W.d) r5
                java.lang.String r1 = r5.f47680a
                java.lang.String r3 = r4.f47680a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f47681b
                java.lang.String r3 = r5.f47681b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                com.apple.android.music.profiles.d0 r1 = r4.f47682c
                com.apple.android.music.profiles.d0 r3 = r5.f47682c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.util.List<com.apple.android.music.profiles.o0> r1 = r4.f47683d
                java.util.List<com.apple.android.music.profiles.o0> r3 = r5.f47683d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L38
                return r2
            L38:
                com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.f47684e
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.f47684e
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L43
                return r2
            L43:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                r0 = 0
                java.lang.String r1 = r4.f47680a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                r2 = 31
                int r1 = r1 * r2
                java.lang.String r3 = r4.f47681b
                if (r3 != 0) goto L13
                goto L17
            L13:
                int r0 = r3.hashCode()
            L17:
                int r1 = r1 + r0
                int r1 = r1 * r2
                com.apple.android.music.profiles.d0 r0 = r4.f47682c
                int r0 = r0.hashCode()
                int r0 = r0 + r1
                int r0 = r0 * r2
                java.util.List<com.apple.android.music.profiles.o0> r1 = r4.f47683d
                int r0 = F9.i.d(r0, r2, r1)
                com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.f47684e
                int r4 = r4.hashCode()
                int r4 = r4 + r0
                return r4
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Success(id="
                r0.<init>(r1)
                java.lang.String r1 = r2.f47680a
                r0.append(r1)
                java.lang.String r1 = ", title="
                r0.append(r1)
                java.lang.String r1 = r2.f47681b
                r0.append(r1)
                java.lang.String r1 = ", headerData="
                r0.append(r1)
                com.apple.android.music.profiles.d0 r1 = r2.f47682c
                r0.append(r1)
                java.lang.String r1 = ", shelves="
                r0.append(r1)
                java.util.List<com.apple.android.music.profiles.o0> r1 = r2.f47683d
                r0.append(r1)
                java.lang.String r1 = ", entity="
                r0.append(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f47684e
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public W() {
            r0 = this;
            r0.<init>()
            return
    }
}
