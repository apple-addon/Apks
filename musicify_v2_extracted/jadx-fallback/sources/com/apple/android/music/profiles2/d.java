package com.apple.android.music.profiles2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.apple.android.music.profiles2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.Error> f47951a;

        public a() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public a(java.util.List<com.apple.android.music.mediaapi.models.Error> r1) {
                r0 = this;
                r0.<init>()
                r0.f47951a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.profiles2.d.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.profiles2.d$a r4 = (com.apple.android.music.profiles2.d.a) r4
                java.util.List<com.apple.android.music.mediaapi.models.Error> r3 = r3.f47951a
                java.util.List<com.apple.android.music.mediaapi.models.Error> r4 = r4.f47951a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f47951a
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
                java.util.List<com.apple.android.music.mediaapi.models.Error> r2 = r2.f47951a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.apple.android.music.profiles2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.profiles2.d.b f47952a = null;

        static {
                com.apple.android.music.profiles2.d$b r0 = new com.apple.android.music.profiles2.d$b
                r0.<init>()
                com.apple.android.music.profiles2.d.b.f47952a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.android.music.profiles2.d.b
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 1518411722(0x5a811fca, float:1.8172612E16)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Loading"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.apple.android.music.profiles2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.Error> f47953a;

        public c() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public c(java.util.List<com.apple.android.music.mediaapi.models.Error> r1) {
                r0 = this;
                r0.<init>()
                r0.f47953a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.profiles2.d.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.profiles2.d$c r4 = (com.apple.android.music.profiles2.d.c) r4
                java.util.List<com.apple.android.music.mediaapi.models.Error> r3 = r3.f47953a
                java.util.List<com.apple.android.music.mediaapi.models.Error> r4 = r4.f47953a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f47953a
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
                java.util.List<com.apple.android.music.mediaapi.models.Error> r2 = r2.f47953a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0559d extends com.apple.android.music.profiles2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f47954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f47955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.apple.android.music.profiles.d0 f47956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.profiles.o0> f47957d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final com.apple.android.music.mediaapi.models.MediaEntity f47958e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f47959f;

        public C0559d(java.lang.String r2, java.lang.String r3, com.apple.android.music.profiles.d0 r4, java.util.List<com.apple.android.music.profiles.o0> r5, com.apple.android.music.mediaapi.models.MediaEntity r6, long r7) {
                r1 = this;
                java.lang.String r0 = "headerData"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "shelves"
                kotlin.jvm.internal.l.g(r5, r0)
                r1.<init>()
                r1.f47954a = r2
                r1.f47955b = r3
                r1.f47956c = r4
                r1.f47957d = r5
                r1.f47958e = r6
                r1.f47959f = r7
                return
        }

        public final boolean equals(java.lang.Object r6) {
                r5 = this;
                r0 = 1
                if (r5 != r6) goto L4
                return r0
            L4:
                boolean r1 = r6 instanceof com.apple.android.music.profiles2.d.C0559d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.profiles2.d$d r6 = (com.apple.android.music.profiles2.d.C0559d) r6
                java.lang.String r1 = r6.f47954a
                java.lang.String r3 = r5.f47954a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r5.f47955b
                java.lang.String r3 = r6.f47955b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                com.apple.android.music.profiles.d0 r1 = r5.f47956c
                com.apple.android.music.profiles.d0 r3 = r6.f47956c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.util.List<com.apple.android.music.profiles.o0> r1 = r5.f47957d
                java.util.List<com.apple.android.music.profiles.o0> r3 = r6.f47957d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L38
                return r2
            L38:
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r5.f47958e
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r6.f47958e
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L43
                return r2
            L43:
                long r3 = r5.f47959f
                long r5 = r6.f47959f
                int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r5 == 0) goto L4c
                return r2
            L4c:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                r0 = 0
                java.lang.String r1 = r4.f47954a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                r2 = 31
                int r1 = r1 * r2
                java.lang.String r3 = r4.f47955b
                if (r3 != 0) goto L13
                goto L17
            L13:
                int r0 = r3.hashCode()
            L17:
                int r1 = r1 + r0
                int r1 = r1 * r2
                com.apple.android.music.profiles.d0 r0 = r4.f47956c
                int r0 = r0.hashCode()
                int r0 = r0 + r1
                int r0 = r0 * r2
                java.util.List<com.apple.android.music.profiles.o0> r1 = r4.f47957d
                int r0 = F9.i.d(r0, r2, r1)
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r4.f47958e
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                int r1 = r1 * r2
                long r2 = r4.f47959f
                int r4 = java.lang.Long.hashCode(r2)
                int r4 = r4 + r1
                return r4
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Success(id="
                r0.<init>(r1)
                java.lang.String r1 = r3.f47954a
                r0.append(r1)
                java.lang.String r1 = ", title="
                r0.append(r1)
                java.lang.String r1 = r3.f47955b
                r0.append(r1)
                java.lang.String r1 = ", headerData="
                r0.append(r1)
                com.apple.android.music.profiles.d0 r1 = r3.f47956c
                r0.append(r1)
                java.lang.String r1 = ", shelves="
                r0.append(r1)
                java.util.List<com.apple.android.music.profiles.o0> r1 = r3.f47957d
                r0.append(r1)
                java.lang.String r1 = ", entity="
                r0.append(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f47958e
                r0.append(r1)
                java.lang.String r1 = ", revision="
                r0.append(r1)
                long r1 = r3.f47959f
                java.lang.String r3 = ")"
                java.lang.String r3 = F9.k.b(r1, r3, r0)
                return r3
        }
    }

    public d() {
            r0 = this;
            r0.<init>()
            return
    }
}
