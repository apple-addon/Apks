package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface p {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements D7.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.List<D7.s> f2732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f2733c;

        public a(int r2, java.util.List<D7.s> r3, boolean r4) {
                r1 = this;
                java.lang.String r0 = "rowIds"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f2731a = r2
                r1.f2732b = r3
                r1.f2733c = r4
                return
        }

        @Override // D7.p
        public final java.lang.String a() {
                r1 = this;
                java.util.List<D7.s> r1 = r1.f2732b
                java.lang.Object r1 = p042bi.v.b0(r1)
                D7.s r1 = (D7.s) r1
                java.lang.String r1 = r1.f2744c
                java.lang.String r0 = "disc_"
                java.lang.String r1 = A.b.e(r0, r1)
                return r1
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof D7.p.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                D7.p$a r5 = (D7.p.a) r5
                int r1 = r5.f2731a
                int r3 = r4.f2731a
                if (r3 == r1) goto L13
                return r2
            L13:
                java.util.List<D7.s> r1 = r4.f2732b
                java.util.List<D7.s> r3 = r5.f2732b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L1e
                return r2
            L1e:
                boolean r4 = r4.f2733c
                boolean r5 = r5.f2733c
                if (r4 == r5) goto L25
                return r2
            L25:
                return r0
        }

        @Override // D7.p
        public final java.lang.String getContentType() {
                r0 = this;
                java.lang.String r0 = "disc_header"
                return r0
        }

        public final int hashCode() {
                r3 = this;
                int r0 = r3.f2731a
                int r0 = java.lang.Integer.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                java.util.List<D7.s> r2 = r3.f2732b
                int r0 = F9.i.d(r0, r1, r2)
                boolean r3 = r3.f2733c
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DiscHeader(discNumber="
                r0.<init>(r1)
                int r1 = r2.f2731a
                r0.append(r1)
                java.lang.String r1 = ", rowIds="
                r0.append(r1)
                java.util.List<D7.s> r1 = r2.f2732b
                r0.append(r1)
                java.lang.String r1 = ", showTopSpacer="
                r0.append(r1)
                boolean r2 = r2.f2733c
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements D7.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D7.h f2734a;

        public b(D7.h r2) {
                r1 = this;
                java.lang.String r0 = "displayItem"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f2734a = r2
                return
        }

        @Override // D7.p
        public final java.lang.String a() {
                r0 = this;
                D7.h r0 = r0.f2734a
                D7.s r0 = r0.f2691a
                java.lang.String r0 = r0.f2744c
                return r0
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof D7.p.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                D7.p$b r4 = (D7.p.b) r4
                D7.h r3 = r3.f2734a
                D7.h r4 = r4.f2734a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        @Override // D7.p
        public final java.lang.String getContentType() {
                r0 = this;
                java.lang.String r0 = "track"
                return r0
        }

        public final int hashCode() {
                r0 = this;
                D7.h r0 = r0.f2734a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Track(displayItem="
                r0.<init>(r1)
                D7.h r2 = r2.f2734a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements D7.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D7.a f2735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.List<D7.s> f2736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f2737c;

        public c(D7.a r2, java.util.List<D7.s> r3, boolean r4) {
                r1 = this;
                java.lang.String r0 = "work"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "rowIds"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f2735a = r2
                r1.f2736b = r3
                r1.f2737c = r4
                return
        }

        @Override // D7.p
        public final java.lang.String a() {
                r1 = this;
                java.util.List<D7.s> r1 = r1.f2736b
                java.lang.Object r1 = p042bi.v.b0(r1)
                D7.s r1 = (D7.s) r1
                java.lang.String r1 = r1.f2744c
                java.lang.String r0 = "work_"
                java.lang.String r1 = A.b.e(r0, r1)
                return r1
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof D7.p.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                D7.p$c r5 = (D7.p.c) r5
                D7.a r1 = r5.f2735a
                D7.a r3 = r4.f2735a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.util.List<D7.s> r1 = r4.f2736b
                java.util.List<D7.s> r3 = r5.f2736b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                boolean r4 = r4.f2737c
                boolean r5 = r5.f2737c
                if (r4 == r5) goto L29
                return r2
            L29:
                return r0
        }

        @Override // D7.p
        public final java.lang.String getContentType() {
                r0 = this;
                java.lang.String r0 = "work_header"
                return r0
        }

        public final int hashCode() {
                r3 = this;
                D7.a r0 = r3.f2735a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.util.List<D7.s> r2 = r3.f2736b
                int r0 = F9.i.d(r0, r1, r2)
                boolean r3 = r3.f2737c
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "WorkHeader(work="
                r0.<init>(r1)
                D7.a r1 = r2.f2735a
                r0.append(r1)
                java.lang.String r1 = ", rowIds="
                r0.append(r1)
                java.util.List<D7.s> r1 = r2.f2736b
                r0.append(r1)
                java.lang.String r1 = ", showTopSpacer="
                r0.append(r1)
                boolean r2 = r2.f2737c
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    java.lang.String a();

    java.lang.String getContentType();
}
