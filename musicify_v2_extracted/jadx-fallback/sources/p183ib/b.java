package p183ib;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p183ib.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f59748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f59749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f59750c;

        public a(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
                r0 = this;
                r0.<init>()
                r0.f59748a = r1
                r0.f59749b = r2
                r0.f59750c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof ib.b.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                ib.b$a r5 = (ib.b.a) r5
                java.lang.String r1 = r5.f59748a
                java.lang.String r3 = r4.f59748a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f59749b
                java.lang.String r3 = r5.f59749b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r4 = r4.f59750c
                java.lang.String r5 = r5.f59750c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                r0 = 0
                java.lang.String r1 = r3.f59748a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                int r1 = r1 * 31
                java.lang.String r2 = r3.f59749b
                if (r2 != 0) goto L13
                r2 = r0
                goto L17
            L13:
                int r2 = r2.hashCode()
            L17:
                int r1 = r1 + r2
                int r1 = r1 * 31
                java.lang.String r3 = r3.f59750c
                if (r3 != 0) goto L1f
                goto L23
            L1f:
                int r0 = r3.hashCode()
            L23:
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AiTrait(kind="
                r0.<init>(r1)
                java.lang.String r1 = r2.f59748a
                r0.append(r1)
                java.lang.String r1 = ", title="
                r0.append(r1)
                java.lang.String r1 = r2.f59749b
                r0.append(r1)
                java.lang.String r1 = ", subtitle="
                r0.append(r1)
                java.lang.String r2 = r2.f59750c
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: ib.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0706b implements p183ib.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f59751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f59752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f59753c;

        public C0706b(int r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f59751a = r1
                r0.f59752b = r2
                r0.f59753c = r3
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L20
            L3:
                boolean r0 = r3 instanceof p183ib.b.C0706b
                if (r0 != 0) goto L8
                goto L1e
            L8:
                ib.b$b r3 = (p183ib.b.C0706b) r3
                int r0 = r3.f59751a
                int r1 = r2.f59751a
                if (r1 == r0) goto L11
                goto L1e
            L11:
                int r0 = r2.f59752b
                int r1 = r3.f59752b
                if (r0 == r1) goto L18
                goto L1e
            L18:
                int r2 = r2.f59753c
                int r3 = r3.f59753c
                if (r2 == r3) goto L20
            L1e:
                r2 = 0
                return r2
            L20:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                int r0 = r3.f59751a
                int r0 = java.lang.Integer.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.f59752b
                int r0 = I.W.a(r2, r0, r1)
                int r3 = r3.f59753c
                int r3 = java.lang.Integer.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AudioTrait(drawableRes="
                r0.<init>(r1)
                int r1 = r2.f59751a
                r0.append(r1)
                java.lang.String r1 = ", titleRes="
                r0.append(r1)
                int r1 = r2.f59752b
                r0.append(r1)
                java.lang.String r1 = ", subtitleRes="
                r0.append(r1)
                int r2 = r2.f59753c
                java.lang.String r1 = ")"
                java.lang.String r2 = G8.m.b(r2, r1, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p183ib.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f59754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.apple.android.music.mediaapi.models.MediaEntity f59755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f59756c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f59757d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final V0.C2558y f59758e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f59759f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final java.lang.String f59760g;

        public c(java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3, java.lang.String r4, V0.C2558y r5, java.lang.String r6, java.lang.String r7) {
                r0 = this;
                r0.<init>()
                r0.f59754a = r1
                r0.f59755b = r2
                r0.f59756c = r3
                r0.f59757d = r4
                r0.f59758e = r5
                r0.f59759f = r6
                r0.f59760g = r7
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof ib.b.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                ib.b$c r5 = (ib.b.c) r5
                java.lang.String r1 = r5.f59754a
                java.lang.String r3 = r4.f59754a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r4.f59755b
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r5.f59755b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r1 = r4.f59756c
                java.lang.String r3 = r5.f59756c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.lang.String r1 = r4.f59757d
                java.lang.String r3 = r5.f59757d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L38
                return r2
            L38:
                V0.y r1 = r4.f59758e
                V0.y r3 = r5.f59758e
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L43
                return r2
            L43:
                java.lang.String r1 = r4.f59759f
                java.lang.String r3 = r5.f59759f
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L4e
                return r2
            L4e:
                java.lang.String r4 = r4.f59760g
                java.lang.String r5 = r5.f59760g
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L59
                return r2
            L59:
                return r0
        }

        public final int hashCode() {
                r5 = this;
                r0 = 0
                java.lang.String r1 = r5.f59754a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                r2 = 31
                int r1 = r1 * r2
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r5.f59755b
                if (r3 != 0) goto L14
                r3 = r0
                goto L18
            L14:
                int r3 = r3.hashCode()
            L18:
                int r1 = r1 + r3
                int r1 = r1 * r2
                java.lang.String r3 = r5.f59756c
                int r1 = J3.C.a(r1, r2, r3)
                java.lang.String r3 = r5.f59757d
                if (r3 != 0) goto L26
                r3 = r0
                goto L2a
            L26:
                int r3 = r3.hashCode()
            L2a:
                int r1 = r1 + r3
                int r1 = r1 * r2
                V0.y r3 = r5.f59758e
                if (r3 != 0) goto L32
                r3 = r0
                goto L38
            L32:
                long r3 = r3.f23313a
                int r3 = java.lang.Long.hashCode(r3)
            L38:
                int r1 = r1 + r3
                int r1 = r1 * r2
                java.lang.String r3 = r5.f59759f
                if (r3 != 0) goto L40
                r3 = r0
                goto L44
            L40:
                int r3 = r3.hashCode()
            L44:
                int r1 = r1 + r3
                int r1 = r1 * r2
                java.lang.String r5 = r5.f59760g
                if (r5 != 0) goto L4b
                goto L4f
            L4b:
                int r0 = r5.hashCode()
            L4f:
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "CreditArtist(creditArtistId="
                r0.<init>(r1)
                java.lang.String r1 = r2.f59754a
                r0.append(r1)
                java.lang.String r1 = ", associatedArtist="
                r0.append(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f59755b
                r0.append(r1)
                java.lang.String r1 = ", songId="
                r0.append(r1)
                java.lang.String r1 = r2.f59756c
                r0.append(r1)
                java.lang.String r1 = ", artworkUrl="
                r0.append(r1)
                java.lang.String r1 = r2.f59757d
                r0.append(r1)
                java.lang.String r1 = ", bgColor="
                r0.append(r1)
                V0.y r1 = r2.f59758e
                r0.append(r1)
                java.lang.String r1 = ", title="
                r0.append(r1)
                java.lang.String r1 = r2.f59759f
                r0.append(r1)
                java.lang.String r1 = ", subtitle="
                r0.append(r1)
                java.lang.String r2 = r2.f59760g
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }
}
