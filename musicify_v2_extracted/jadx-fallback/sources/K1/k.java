package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface k {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements K1.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final K1.k.a f9880a = null;

        static {
                K1.k$a r0 = new K1.k$a
                r0.<init>()
                K1.k.a.f9880a = r0
                return
        }

        @Override // K1.k
        public final long a() {
                r2 = this;
                int r2 = V0.C2558y.f23312j
                long r0 = V0.C2558y.f23311i
                return r0
        }

        @Override // K1.k
        public final V0.AbstractC2555v d() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // K1.k
        public final float getAlpha() {
                r0 = this;
                r0 = 2143289344(0x7fc00000, float:NaN)
                return r0
        }
    }

    long a();

    default K1.k b(p308oi.a<? extends K1.k> r2) {
            r1 = this;
            K1.k$a r0 = K1.k.a.f9880a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L9
            return r1
        L9:
            java.lang.Object r1 = r2.invoke()
            K1.k r1 = (K1.k) r1
            return r1
    }

    default K1.k c(K1.k r4) {
            r3 = this;
            boolean r0 = r4 instanceof K1.b
            if (r0 == 0) goto L1e
            boolean r1 = r3 instanceof K1.b
            if (r1 == 0) goto L1e
            K1.b r0 = new K1.b
            K1.b r4 = (K1.b) r4
            float r1 = r4.f9858b
            boolean r2 = java.lang.Float.isNaN(r1)
            if (r2 == 0) goto L18
            K1.b r3 = (K1.b) r3
            float r1 = r3.f9858b
        L18:
            V0.d0 r3 = r4.f9857a
            r0.<init>(r3, r1)
            return r0
        L1e:
            if (r0 == 0) goto L25
            boolean r1 = r3 instanceof K1.b
            if (r1 != 0) goto L25
            return r4
        L25:
            if (r0 != 0) goto L2c
            boolean r0 = r3 instanceof K1.b
            if (r0 == 0) goto L2c
            return r3
        L2c:
            Ba.N r0 = new Ba.N
            r1 = 1
            r0.<init>(r3, r1)
            K1.k r3 = r4.b(r0)
            return r3
    }

    V0.AbstractC2555v d();

    float getAlpha();
}
