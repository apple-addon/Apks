package p411u1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap<p411u1.b.C0833b, java.lang.ref.WeakReference<u1.b.a>> f76391a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p025b1.d f76392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f76393b;

        public a(p025b1.d r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f76392a = r1
                r0.f76393b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof u1.b.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                u1.b$a r5 = (u1.b.a) r5
                b1.d r1 = r5.f76392a
                b1.d r3 = r4.f76392a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r4 = r4.f76393b
                int r5 = r5.f76393b
                if (r4 == r5) goto L1e
                return r2
            L1e:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                b1.d r0 = r1.f76392a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                int r1 = r1.f76393b
                int r1 = java.lang.Integer.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ImageVectorEntry(imageVector="
                r0.<init>(r1)
                b1.d r1 = r2.f76392a
                r0.append(r1)
                java.lang.String r1 = ", configFlags="
                r0.append(r1)
                int r2 = r2.f76393b
                r1 = 41
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: u1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0833b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.res.Resources.Theme f76394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f76395b;

        public C0833b(android.content.res.Resources.Theme r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f76394a = r1
                r0.f76395b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof p411u1.b.C0833b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                u1.b$b r5 = (p411u1.b.C0833b) r5
                android.content.res.Resources$Theme r1 = r5.f76394a
                android.content.res.Resources$Theme r3 = r4.f76394a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r4 = r4.f76395b
                int r5 = r5.f76395b
                if (r4 == r5) goto L1e
                return r2
            L1e:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                android.content.res.Resources$Theme r0 = r1.f76394a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                int r1 = r1.f76395b
                int r1 = java.lang.Integer.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Key(theme="
                r0.<init>(r1)
                android.content.res.Resources$Theme r1 = r2.f76394a
                r0.append(r1)
                java.lang.String r1 = ", id="
                r0.append(r1)
                int r2 = r2.f76395b
                r1 = 41
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }

    public b() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f76391a = r0
            return
    }
}
