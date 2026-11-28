package p348qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qj.r.a f74475a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements p348qj.r {
        public static /* synthetic */ void c(int r4) {
                r0 = 3
                java.lang.Object[] r0 = new java.lang.Object[r0]
                r1 = 0
                r2 = 1
                if (r4 == r2) goto Lc
                java.lang.String r3 = "descriptor"
                r0[r1] = r3
                goto L10
            Lc:
                java.lang.String r3 = "unresolvedSuperClasses"
                r0[r1] = r3
            L10:
                java.lang.String r1 = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1"
                r0[r2] = r1
                r1 = 2
                if (r4 == r1) goto L1c
                java.lang.String r4 = "reportIncompleteHierarchy"
                r0[r1] = r4
                goto L20
            L1c:
                java.lang.String r4 = "reportCannotInferVisibility"
                r0[r1] = r4
            L20:
                java.lang.String r4 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r4 = java.lang.String.format(r4, r0)
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>(r4)
                throw r0
        }

        @Override // p348qj.r
        public final void a(Ei.InterfaceC1069b r1) {
                r0 = this;
                if (r1 == 0) goto L3
                return
            L3:
                r0 = 2
                c(r0)
                r0 = 0
                throw r0
        }

        @Override // p348qj.r
        public final void b(Ei.InterfaceC1072e r1, java.util.ArrayList r2) {
                r0 = this;
                if (r1 == 0) goto L3
                return
            L3:
                r0 = 0
                c(r0)
                r0 = 0
                throw r0
        }
    }

    static {
            qj.r$a r0 = new qj.r$a
            r0.<init>()
            p348qj.r.f74475a = r0
            return
    }

    void a(Ei.InterfaceC1069b r1);

    void b(Ei.InterfaceC1072e r1, java.util.ArrayList r2);
}
