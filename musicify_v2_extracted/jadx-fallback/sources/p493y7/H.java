package p493y7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface H {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p493y7.H {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D7.s f84924a;

        public a(D7.s r1) {
                r0 = this;
                r0.<init>()
                r0.f84924a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof y7.H.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                y7.H$a r4 = (y7.H.a) r4
                D7.s r3 = r3.f84924a
                D7.s r4 = r4.f84924a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                D7.s r0 = r0.f84924a
                java.lang.String r0 = r0.f2744c
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ContextualMenuClick(rowId="
                r0.<init>(r1)
                D7.s r2 = r2.f84924a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p493y7.H {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<D7.s> f84925a;

        public b(java.util.List<D7.s> r2) {
                r1 = this;
                java.lang.String r0 = "rowIds"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f84925a = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof y7.H.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                y7.H$b r4 = (y7.H.b) r4
                java.util.List<D7.s> r3 = r3.f84925a
                java.util.List<D7.s> r4 = r4.f84925a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<D7.s> r0 = r0.f84925a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "HeaderClick(rowIds="
                r0.<init>(r1)
                java.util.List<D7.s> r2 = r2.f84925a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p493y7.H {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y7.H.c f84926a = null;

        static {
                y7.H$c r0 = new y7.H$c
                r0.<init>()
                y7.H.c.f84926a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof y7.H.c
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 2125467630(0x7eb00fee, float:1.1701342E38)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "ShowCompleteAlbum"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p493y7.H {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D7.s f84927a;

        public d(D7.s r1) {
                r0 = this;
                r0.<init>()
                r0.f84927a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof y7.H.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                y7.H$d r4 = (y7.H.d) r4
                D7.s r3 = r3.f84927a
                D7.s r4 = r4.f84927a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                D7.s r0 = r0.f84927a
                java.lang.String r0 = r0.f2744c
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "TrackClick(rowId="
                r0.<init>(r1)
                D7.s r2 = r2.f84927a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p493y7.H {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D7.s f84928a;

        public e(D7.s r1) {
                r0 = this;
                r0.<init>()
                r0.f84928a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof y7.H.e
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                y7.H$e r4 = (y7.H.e) r4
                D7.s r3 = r3.f84928a
                D7.s r4 = r4.f84928a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                D7.s r0 = r0.f84928a
                java.lang.String r0 = r0.f2744c
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "TrackLongClick(rowId="
                r0.<init>(r1)
                D7.s r2 = r2.f84928a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }
}
