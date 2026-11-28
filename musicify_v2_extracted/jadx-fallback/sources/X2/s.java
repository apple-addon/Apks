package X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface s {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements X2.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ X2.s.a f25535a = null;

        static {
                X2.s$a r0 = new X2.s$a
                r0.<init>()
                X2.s.a.f25535a = r0
                return
        }

        @Override // X2.s
        public final boolean a(p308oi.l<? super X2.s.b, java.lang.Boolean> r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // X2.s
        public final <R> R b(R r1, p308oi.p<? super R, ? super X2.s.b, ? extends R> r2) {
                r0 = this;
                return r1
        }

        @Override // X2.s
        public final boolean c(S.z1 r1) {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // X2.s
        public final X2.s d(X2.s r1) {
                r0 = this;
                return r1
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Modifier"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b extends X2.s {
        @Override // X2.s
        default boolean a(p308oi.l<? super X2.s.b, java.lang.Boolean> r1) {
                r0 = this;
                java.lang.Object r0 = r1.invoke(r0)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                return r0
        }

        @Override // X2.s
        default <R> R b(R r1, p308oi.p<? super R, ? super X2.s.b, ? extends R> r2) {
                r0 = this;
                java.lang.Object r0 = r2.invoke(r1, r0)
                return r0
        }

        @Override // X2.s
        default boolean c(S.z1 r1) {
                r0 = this;
                java.lang.Object r0 = r1.invoke(r0)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                return r0
        }
    }

    boolean a(p308oi.l<? super X2.s.b, java.lang.Boolean> r1);

    <R> R b(R r1, p308oi.p<? super R, ? super X2.s.b, ? extends R> r2);

    boolean c(S.z1 r1);

    default X2.s d(X2.s r2) {
            r1 = this;
            X2.s$a r0 = X2.s.a.f25535a
            if (r2 != r0) goto L5
            return r1
        L5:
            X2.h r0 = new X2.h
            r0.<init>(r1, r2)
            return r0
    }
}
