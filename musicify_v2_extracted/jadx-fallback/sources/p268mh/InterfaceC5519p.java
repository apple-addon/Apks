package p268mh;

/* JADX INFO: renamed from: mh.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC5519p {

    /* JADX INFO: renamed from: mh.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p268mh.InterfaceC5519p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p268mh.InterfaceC5519p.a f65593a = null;

        static {
                mh.p$a r0 = new mh.p$a
                r0.<init>()
                p268mh.InterfaceC5519p.a.f65593a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof p268mh.InterfaceC5519p.a
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 861328510(0x3356d47e, float:5.001902E-8)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Auto"
                return r0
        }
    }

    /* JADX INFO: renamed from: mh.p$b */
    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class b implements p268mh.InterfaceC5519p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f65594a;

        public /* synthetic */ b(float r1) {
                r0 = this;
                r0.<init>()
                r0.f65594a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof p268mh.InterfaceC5519p.b
                if (r0 != 0) goto L5
                goto L11
            L5:
                mh.p$b r2 = (p268mh.InterfaceC5519p.b) r2
                float r2 = r2.f65594a
                float r1 = r1.f65594a
                int r1 = java.lang.Float.compare(r1, r2)
                if (r1 == 0) goto L13
            L11:
                r1 = 0
                return r1
            L13:
                r1 = 1
                return r1
        }

        public final int hashCode() {
                r0 = this;
                float r0 = r0.f65594a
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Fixed(scale="
                r0.<init>(r1)
                float r2 = r2.f65594a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: mh.p$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p268mh.InterfaceC5519p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p268mh.InterfaceC5519p.c f65595a = null;

        static {
                mh.p$c r0 = new mh.p$c
                r0.<init>()
                p268mh.InterfaceC5519p.c.f65595a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof p268mh.InterfaceC5519p.c
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 861709831(0x335ca607, float:5.1373743E-8)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "None"
                return r0
        }
    }
}
