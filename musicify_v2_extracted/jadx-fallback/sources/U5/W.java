package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W implements U5.U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f22122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U5.W.a f22123b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.room.AbstractC2972f<U5.T> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c r2, U5.T r3) {
                r1 = this;
                U5.T r3 = (U5.T) r3
                java.lang.String r1 = "statement"
                kotlin.jvm.internal.l.g(r2, r1)
                java.lang.String r1 = "entity"
                kotlin.jvm.internal.l.g(r3, r1)
                r1 = 1
                java.lang.String r0 = r3.f22118a
                r2.J(r1, r0)
                r1 = 2
                java.lang.String r3 = r3.f22119b
                r2.J(r1, r3)
                return
        }

        @Override // androidx.room.AbstractC2972f
        public final java.lang.String createQuery() {
                r0 = this;
                java.lang.String r0 = "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)"
                return r0
        }
    }

    public W(androidx.room.w r1) {
            r0 = this;
            r0.<init>()
            r0.f22122a = r1
            U5.W$a r1 = new U5.W$a
            r1.<init>()
            r0.f22123b = r1
            return
    }

    @Override // U5.U
    public final java.util.List<java.lang.String> a(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r3, r0)
            Ba.X r0 = new Ba.X
            r1 = 2
            r0.<init>(r3, r1)
            androidx.room.w r2 = r2.f22122a
            r3 = 1
            r1 = 0
            java.lang.Object r2 = p423ue.a.j(r2, r3, r1, r0)
            java.util.List r2 = (java.util.List) r2
            return r2
    }

    @Override // U5.U
    public final void b(U5.T r3) {
            r2 = this;
            P.e r0 = new P.e
            r1 = 1
            r0.<init>(r2, r1, r3)
            androidx.room.w r2 = r2.f22122a
            r3 = 0
            p423ue.a.j(r2, r3, r1, r0)
            return
    }

    @Override // U5.U
    public final void c(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r3, r0)
            U5.V r0 = new U5.V
            r1 = 0
            r0.<init>(r3, r1)
            androidx.room.w r2 = r2.f22122a
            r3 = 0
            r1 = 1
            p423ue.a.j(r2, r3, r1, r0)
            return
    }
}
