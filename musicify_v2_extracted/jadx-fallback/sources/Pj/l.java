package Pj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class l<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pj.l.b f15545b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f15546a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Pj.l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Throwable f15547a;

        public a(java.lang.Throwable r1) {
                r0 = this;
                r0.<init>()
                r0.f15547a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof Pj.l.a
                if (r0 == 0) goto L12
                Pj.l$a r2 = (Pj.l.a) r2
                java.lang.Throwable r2 = r2.f15547a
                java.lang.Throwable r1 = r1.f15547a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 == 0) goto L12
                r1 = 1
                return r1
            L12:
                r1 = 0
                return r1
        }

        public final int hashCode() {
                r0 = this;
                java.lang.Throwable r0 = r0.f15547a
                if (r0 == 0) goto L9
                int r0 = r0.hashCode()
                return r0
            L9:
                r0 = 0
                return r0
        }

        @Override // Pj.l.b
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Closed("
                r0.<init>(r1)
                java.lang.Throwable r2 = r2.f15547a
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Failed"
                return r0
        }
    }

    static {
            Pj.l$b r0 = new Pj.l$b
            r0.<init>()
            Pj.l.f15545b = r0
            return
    }

    public /* synthetic */ l(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f15546a = r1
            return
    }

    public static final java.lang.Throwable a(java.lang.Object r2) {
            boolean r0 = r2 instanceof Pj.l.a
            r1 = 0
            if (r0 == 0) goto L8
            Pj.l$a r2 = (Pj.l.a) r2
            goto L9
        L8:
            r2 = r1
        L9:
            if (r2 == 0) goto Le
            java.lang.Throwable r2 = r2.f15547a
            return r2
        Le:
            return r1
    }

    public static final T b(java.lang.Object r1) {
            boolean r0 = r1 instanceof Pj.l.b
            if (r0 != 0) goto L5
            return r1
        L5:
            r1 = 0
            return r1
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Pj.l
            if (r0 != 0) goto L5
            goto L11
        L5:
            Pj.l r2 = (Pj.l) r2
            java.lang.Object r2 = r2.f15546a
            java.lang.Object r1 = r1.f15546a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Object r0 = r0.f15546a
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.Object r2 = r2.f15546a
            boolean r0 = r2 instanceof Pj.l.a
            if (r0 == 0) goto Ld
            Pj.l$a r2 = (Pj.l.a) r2
            java.lang.String r2 = r2.toString()
            return r2
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Value("
            r0.<init>(r1)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
