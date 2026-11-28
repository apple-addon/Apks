package B7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: B7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0013a implements B7.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f920b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final V0.C2558y f921c;

        public C0013a(java.lang.String r1, java.lang.String r2, V0.C2558y r3) {
                r0 = this;
                r0.<init>()
                r0.f919a = r1
                r0.f920b = r2
                r0.f921c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof B7.a.C0013a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                B7.a$a r5 = (B7.a.C0013a) r5
                java.lang.String r1 = r5.f919a
                java.lang.String r3 = r4.f919a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f920b
                java.lang.String r3 = r5.f920b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                V0.y r4 = r4.f921c
                V0.y r5 = r5.f921c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f919a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                r1 = 0
                java.lang.String r2 = r3.f920b
                if (r2 != 0) goto Lf
                r2 = r1
                goto L13
            Lf:
                int r2 = r2.hashCode()
            L13:
                int r0 = r0 + r2
                int r0 = r0 * 31
                V0.y r3 = r3.f921c
                if (r3 != 0) goto L1b
                goto L21
            L1b:
                long r1 = r3.f23313a
                int r1 = java.lang.Long.hashCode(r1)
            L21:
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Motion(videoUrl="
                r0.<init>(r1)
                java.lang.String r1 = r2.f919a
                r0.append(r1)
                java.lang.String r1 = ", freezeFrameUrl="
                r0.append(r1)
                java.lang.String r1 = r2.f920b
                r0.append(r1)
                java.lang.String r1 = ", bgColor="
                r0.append(r1)
                V0.y r2 = r2.f921c
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements B7.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final V0.C2558y f924c;

        public b(java.lang.String r1, int r2, V0.C2558y r3) {
                r0 = this;
                r0.<init>()
                r0.f922a = r1
                r0.f923b = r2
                r0.f924c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof B7.a.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                B7.a$b r5 = (B7.a.b) r5
                java.lang.String r1 = r5.f922a
                java.lang.String r3 = r4.f922a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r1 = r4.f923b
                int r3 = r5.f923b
                if (r1 == r3) goto L1e
                return r2
            L1e:
                V0.y r4 = r4.f924c
                V0.y r5 = r5.f924c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L29
                return r2
            L29:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                r0 = 0
                java.lang.String r1 = r4.f922a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                r2 = 31
                int r1 = r1 * r2
                int r3 = r4.f923b
                int r1 = I.W.a(r3, r1, r2)
                V0.y r4 = r4.f924c
                if (r4 != 0) goto L19
                goto L1f
            L19:
                long r2 = r4.f23313a
                int r0 = java.lang.Long.hashCode(r2)
            L1f:
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Static(url="
                r0.<init>(r1)
                java.lang.String r1 = r2.f922a
                r0.append(r1)
                java.lang.String r1 = ", placeholderResId="
                r0.append(r1)
                int r1 = r2.f923b
                r0.append(r1)
                java.lang.String r1 = ", bgColor="
                r0.append(r1)
                V0.y r2 = r2.f924c
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }
}
