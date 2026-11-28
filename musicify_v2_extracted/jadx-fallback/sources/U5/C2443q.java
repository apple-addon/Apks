package U5;

/* JADX INFO: renamed from: U5.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2443q implements U5.InterfaceC2440n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f22153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U5.C2443q.a f22154b;

    /* JADX INFO: renamed from: U5.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.room.AbstractC2972f<U5.C2439m> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c r3, U5.C2439m r4) {
                r2 = this;
                U5.m r4 = (U5.C2439m) r4
                java.lang.String r2 = "statement"
                kotlin.jvm.internal.l.g(r3, r2)
                java.lang.String r2 = "entity"
                kotlin.jvm.internal.l.g(r4, r2)
                r2 = 1
                java.lang.String r0 = r4.f22145a
                r3.J(r2, r0)
                int r2 = r4.f22146b
                long r0 = (long) r2
                r2 = 2
                r3.y(r2, r0)
                int r2 = r4.f22147c
                long r0 = (long) r2
                r2 = 3
                r3.y(r2, r0)
                return
        }

        @Override // androidx.room.AbstractC2972f
        public final java.lang.String createQuery() {
                r0 = this;
                java.lang.String r0 = "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)"
                return r0
        }
    }

    public C2443q(androidx.room.w r1) {
            r0 = this;
            r0.<init>()
            r0.f22153a = r1
            U5.q$a r1 = new U5.q$a
            r1.<init>()
            r0.f22154b = r1
            return
    }

    @Override // U5.InterfaceC2440n
    public final U5.C2439m a(int r3, java.lang.String r4) {
            r2 = this;
            java.lang.String r0 = "workSpecId"
            kotlin.jvm.internal.l.g(r4, r0)
            U5.o r0 = new U5.o
            r1 = 0
            r0.<init>(r3, r1, r4)
            androidx.room.w r2 = r2.f22153a
            r3 = 1
            r4 = 0
            java.lang.Object r2 = p423ue.a.j(r2, r3, r4, r0)
            U5.m r2 = (U5.C2439m) r2
            return r2
    }

    @Override // U5.InterfaceC2440n
    public final void c(U5.C2439m r3) {
            r2 = this;
            O.b0 r0 = new O.b0
            r1 = 1
            r0.<init>(r2, r1, r3)
            androidx.room.w r2 = r2.f22153a
            r3 = 0
            p423ue.a.j(r2, r3, r1, r0)
            return
    }

    @Override // U5.InterfaceC2440n
    public final java.util.List<java.lang.String> d() {
            r3 = this;
            Fj.o r0 = new Fj.o
            r1 = 3
            r0.<init>(r1)
            androidx.room.w r3 = r3.f22153a
            r1 = 1
            r2 = 0
            java.lang.Object r3 = p423ue.a.j(r3, r1, r2, r0)
            java.util.List r3 = (java.util.List) r3
            return r3
    }

    @Override // U5.InterfaceC2440n
    public final void e(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "workSpecId"
            kotlin.jvm.internal.l.g(r3, r0)
            U5.p r0 = new U5.p
            r1 = 0
            r0.<init>(r3, r1)
            androidx.room.w r2 = r2.f22153a
            r3 = 0
            r1 = 1
            p423ue.a.j(r2, r3, r1, r0)
            return
    }
}
