package p190ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k extends p190ij.g<kotlin.Unit> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p190ij.k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f59909b;

        public a(java.lang.String r2) {
                r1 = this;
                kotlin.Unit r0 = kotlin.Unit.f62964a
                r1.<init>(r0)
                r1.f59909b = r2
                return
        }

        @Override // p190ij.g
        public final p426uj.AbstractC6333z a(Ei.D r2) {
                r1 = this;
                java.lang.String r0 = "module"
                kotlin.jvm.internal.l.g(r2, r0)
                wj.k r2 = wj.k.ERROR_CONSTANT_VALUE
                java.lang.String r1 = r1.f59909b
                java.lang.String[] r1 = new java.lang.String[]{r1}
                wj.i r1 = wj.l.c(r2, r1)
                return r1
        }

        @Override // p190ij.g
        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.f59909b
                return r0
        }
    }

    @Override // p190ij.g
    public final kotlin.Unit b() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }
}
