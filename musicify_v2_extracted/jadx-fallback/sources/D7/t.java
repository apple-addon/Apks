package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface t {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements D7.t {
        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof D7.t.a
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                D7.t$a r2 = (D7.t.a) r2
                r2.getClass()
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 0
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Artwork(url=null)"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements D7.t {
        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof D7.t.b
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                D7.t$b r2 = (D7.t.b) r2
                r2.getClass()
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 0
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "ChartPosition(value=0)"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements D7.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Integer f2745a;

        public c(java.lang.Integer r1) {
                r0 = this;
                r0.<init>()
                r0.f2745a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof D7.t.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                D7.t$c r4 = (D7.t.c) r4
                java.lang.Integer r3 = r3.f2745a
                java.lang.Integer r4 = r4.f2745a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.lang.Integer r0 = r0.f2745a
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
                java.lang.String r1 = "TrackNumber(value="
                r0.<init>(r1)
                java.lang.Integer r2 = r2.f2745a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }
}
