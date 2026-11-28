package p013ab;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p013ab.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f28950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f28951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f28952c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f28953d;

        public a(java.lang.String r1, java.lang.String r2, java.util.List r3) {
                r0 = this;
                r0.<init>()
                r0.f28950a = r1
                r0.f28951b = r3
                r0.f28952c = r2
                r1 = 1
                r0.f28953d = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L33
            L3:
                boolean r0 = r3 instanceof ab.f.a
                if (r0 != 0) goto L8
                goto L31
            L8:
                ab.f$a r3 = (ab.f.a) r3
                java.lang.String r0 = r3.f28950a
                java.lang.String r1 = r2.f28950a
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 != 0) goto L15
                goto L31
            L15:
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r2.f28951b
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r3.f28951b
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L20
                goto L31
            L20:
                java.lang.String r0 = r2.f28952c
                java.lang.String r1 = r3.f28952c
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L2b
                goto L31
            L2b:
                boolean r2 = r2.f28953d
                boolean r3 = r3.f28953d
                if (r2 == r3) goto L33
            L31:
                r2 = 0
                return r2
            L33:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f28950a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r3.f28951b
                int r0 = F9.i.d(r0, r1, r2)
                java.lang.String r2 = r3.f28952c
                int r0 = J3.C.a(r0, r1, r2)
                boolean r3 = r3.f28953d
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ContentModule(title="
                r0.<init>(r1)
                java.lang.String r1 = r2.f28950a
                r0.append(r1)
                java.lang.String r1 = ", entities="
                r0.append(r1)
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r2.f28951b
                r0.append(r1)
                java.lang.String r1 = ", moduleType="
                r0.append(r1)
                java.lang.String r1 = r2.f28952c
                r0.append(r1)
                java.lang.String r1 = ", showSeeAll="
                r0.append(r1)
                boolean r2 = r2.f28953d
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p013ab.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ab.f.b f28954a = null;

        static {
                ab.f$b r0 = new ab.f$b
                r0.<init>()
                ab.f.b.f28954a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p013ab.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p013ab.c f28955a;

        public c(p013ab.c r1) {
                r0 = this;
                r0.<init>()
                r0.f28955a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof ab.f.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                ab.f$c r4 = (ab.f.c) r4
                ab.c r3 = r3.f28955a
                ab.c r4 = r4.f28955a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                ab.c r0 = r0.f28955a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Header(data="
                r0.<init>(r1)
                ab.c r2 = r2.f28955a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p013ab.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f28956a;

        public d(int r1) {
                r0 = this;
                r0.<init>()
                r0.f28956a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof ab.f.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                ab.f$d r4 = (ab.f.d) r4
                int r3 = r3.f28956a
                int r4 = r4.f28956a
                if (r3 == r4) goto L13
                return r2
            L13:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                int r0 = r0.f28956a
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PendingFollowRequests(count="
                r0.<init>(r1)
                int r2 = r2.f28956a
                java.lang.String r1 = ")"
                java.lang.String r2 = G8.m.b(r2, r1, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p013ab.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f28957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f28958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f28959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f28960d;

        public e(java.lang.String r1, java.lang.String r2, java.util.List r3) {
                r0 = this;
                r0.<init>()
                r0.f28957a = r1
                r0.f28958b = r3
                r0.f28959c = r2
                r1 = 1
                r0.f28960d = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L33
            L3:
                boolean r0 = r3 instanceof ab.f.e
                if (r0 != 0) goto L8
                goto L31
            L8:
                ab.f$e r3 = (ab.f.e) r3
                java.lang.String r0 = r3.f28957a
                java.lang.String r1 = r2.f28957a
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 != 0) goto L15
                goto L31
            L15:
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r2.f28958b
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r3.f28958b
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L20
                goto L31
            L20:
                java.lang.String r0 = r2.f28959c
                java.lang.String r1 = r3.f28959c
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L2b
                goto L31
            L2b:
                boolean r2 = r2.f28960d
                boolean r3 = r3.f28960d
                if (r2 == r3) goto L33
            L31:
                r2 = 0
                return r2
            L33:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f28957a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r3.f28958b
                int r0 = F9.i.d(r0, r1, r2)
                java.lang.String r2 = r3.f28959c
                int r0 = J3.C.a(r0, r1, r2)
                boolean r3 = r3.f28960d
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PeopleModule(title="
                r0.<init>(r1)
                java.lang.String r1 = r2.f28957a
                r0.append(r1)
                java.lang.String r1 = ", entities="
                r0.append(r1)
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r2.f28958b
                r0.append(r1)
                java.lang.String r1 = ", moduleType="
                r0.append(r1)
                java.lang.String r1 = r2.f28959c
                r0.append(r1)
                java.lang.String r1 = ", showSeeAll="
                r0.append(r1)
                boolean r2 = r2.f28960d
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: ab.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0334f extends p013ab.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p013ab.f.C0334f f28961a = null;

        static {
                ab.f$f r0 = new ab.f$f
                r0.<init>()
                p013ab.f.C0334f.f28961a = r0
                return
        }
    }

    public f() {
            r0 = this;
            r0.<init>()
            return
    }
}
