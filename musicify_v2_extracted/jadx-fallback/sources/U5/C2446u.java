package U5;

/* JADX INFO: renamed from: U5.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2446u implements U5.InterfaceC2445t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f22159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U5.C2446u.a f22160b;

    /* JADX INFO: renamed from: U5.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.room.AbstractC2972f<U5.C2444s> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c r2, U5.C2444s r3) {
                r1 = this;
                U5.s r3 = (U5.C2444s) r3
                java.lang.String r1 = "statement"
                kotlin.jvm.internal.l.g(r2, r1)
                java.lang.String r1 = "entity"
                kotlin.jvm.internal.l.g(r3, r1)
                r1 = 1
                java.lang.String r0 = r3.f22157a
                r2.J(r1, r0)
                java.lang.String r1 = r3.f22158b
                r3 = 2
                r2.J(r3, r1)
                return
        }

        @Override // androidx.room.AbstractC2972f
        public final java.lang.String createQuery() {
                r0 = this;
                java.lang.String r0 = "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)"
                return r0
        }
    }

    public C2446u(androidx.room.w r1) {
            r0 = this;
            r0.<init>()
            r0.f22159a = r1
            U5.u$a r1 = new U5.u$a
            r1.<init>()
            r0.f22160b = r1
            return
    }

    @Override // U5.InterfaceC2445t
    public final void a(U5.C2444s r3) {
            r2 = this;
            I.y0 r0 = new I.y0
            r1 = 1
            r0.<init>(r2, r1, r3)
            androidx.room.w r2 = r2.f22159a
            r3 = 0
            p423ue.a.j(r2, r3, r1, r0)
            return
    }

    @Override // U5.InterfaceC2445t
    public final java.util.List<java.lang.String> b(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "workSpecId"
            kotlin.jvm.internal.l.g(r3, r0)
            D0.g r0 = new D0.g
            r1 = 1
            r0.<init>(r3, r1)
            androidx.room.w r2 = r2.f22159a
            r3 = 1
            r1 = 0
            java.lang.Object r2 = p423ue.a.j(r2, r3, r1, r0)
            java.util.List r2 = (java.util.List) r2
            return r2
    }
}
