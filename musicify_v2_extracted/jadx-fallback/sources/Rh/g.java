package Rh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum g extends java.lang.Enum<Rh.g> {
    private static final /* synthetic */ Rh.g[] $VALUES = null;
    public static final Rh.g COMPLETE = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.io.Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements java.io.Serializable {
        private static final long serialVersionUID = -8759979445933046293L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Throwable f18302a;

        public b(java.lang.Throwable r1) {
                r0 = this;
                r0.<init>()
                r0.f18302a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof Rh.g.b
                if (r0 == 0) goto Lf
                Rh.g$b r2 = (Rh.g.b) r2
                java.lang.Throwable r1 = r1.f18302a
                java.lang.Throwable r2 = r2.f18302a
                boolean r1 = java.util.Objects.equals(r1, r2)
                return r1
            Lf:
                r1 = 0
                return r1
        }

        public final int hashCode() {
                r0 = this;
                java.lang.Throwable r0 = r0.f18302a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "NotificationLite.Error["
                r0.<init>(r1)
                java.lang.Throwable r2 = r2.f18302a
                r0.append(r2)
                java.lang.String r2 = "]"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements java.io.Serializable {
        private static final long serialVersionUID = -1322257508628817540L;
    }

    static {
            Rh.g r0 = new Rh.g
            java.lang.String r1 = "COMPLETE"
            r2 = 0
            r0.<init>(r1, r2)
            Rh.g.COMPLETE = r0
            Rh.g[] r0 = new Rh.g[]{r0}
            Rh.g.$VALUES = r0
            return
    }

    public g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Rh.g valueOf(java.lang.String r1) {
            java.lang.Class<Rh.g> r0 = Rh.g.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Rh.g r1 = (Rh.g) r1
            return r1
    }

    public static Rh.g[] values() {
            Rh.g[] r0 = Rh.g.$VALUES
            java.lang.Object r0 = r0.clone()
            Rh.g[] r0 = (Rh.g[]) r0
            return r0
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "NotificationLite.Complete"
            return r0
    }
}
