package p348qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface s {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p348qj.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final qj.s.a f74476a = null;

        static {
                qj.s$a r0 = new qj.s$a
                r0.<init>()
                qj.s.a.f74476a = r0
                return
        }

        @Override // p348qj.s
        public final p426uj.AbstractC6333z a(Yi.p r1, java.lang.String r2, p426uj.H r3, p426uj.H r4) {
                r0 = this;
                java.lang.String r0 = "proto"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "flexibleId"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "lowerBound"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "upperBound"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "This method should not be used."
                r0.<init>(r1)
                throw r0
        }
    }

    p426uj.AbstractC6333z a(Yi.p r1, java.lang.String r2, p426uj.H r3, p426uj.H r4);
}
