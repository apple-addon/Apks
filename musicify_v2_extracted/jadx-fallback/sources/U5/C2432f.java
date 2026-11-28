package U5;

/* JADX INFO: renamed from: U5.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2432f implements U5.InterfaceC2428b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f22136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U5.C2432f.a f22137b;

    /* JADX INFO: renamed from: U5.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.room.AbstractC2972f<U5.C2427a> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c r2, U5.C2427a r3) {
                r1 = this;
                U5.a r3 = (U5.C2427a) r3
                java.lang.String r1 = "statement"
                kotlin.jvm.internal.l.g(r2, r1)
                java.lang.String r1 = "entity"
                kotlin.jvm.internal.l.g(r3, r1)
                java.lang.String r1 = r3.f22128a
                r0 = 1
                r2.J(r0, r1)
                r1 = 2
                java.lang.String r3 = r3.f22129b
                r2.J(r1, r3)
                return
        }

        @Override // androidx.room.AbstractC2972f
        public final java.lang.String createQuery() {
                r0 = this;
                java.lang.String r0 = "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)"
                return r0
        }
    }

    public C2432f(androidx.room.w r1) {
            r0 = this;
            r0.<init>()
            r0.f22136a = r1
            U5.f$a r1 = new U5.f$a
            r1.<init>()
            r0.f22137b = r1
            return
    }

    @Override // U5.InterfaceC2428b
    public final java.util.List<java.lang.String> a(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r3, r0)
            U5.d r0 = new U5.d
            r1 = 0
            r0.<init>(r3, r1)
            androidx.room.w r2 = r2.f22136a
            r3 = 1
            java.lang.Object r2 = p423ue.a.j(r2, r3, r1, r0)
            java.util.List r2 = (java.util.List) r2
            return r2
    }

    @Override // U5.InterfaceC2428b
    public final boolean b(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r3, r0)
            U5.e r0 = new U5.e
            r1 = 0
            r0.<init>(r3, r1)
            androidx.room.w r2 = r2.f22136a
            r3 = 1
            java.lang.Object r2 = p423ue.a.j(r2, r3, r1, r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
    }

    @Override // U5.InterfaceC2428b
    public final void c(U5.C2427a r3) {
            r2 = this;
            Sb.Y2 r0 = new Sb.Y2
            r1 = 1
            r0.<init>(r2, r1, r3)
            androidx.room.w r2 = r2.f22136a
            r3 = 0
            p423ue.a.j(r2, r3, r1, r0)
            return
    }

    @Override // U5.InterfaceC2428b
    public final boolean d(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r3, r0)
            U5.c r0 = new U5.c
            r1 = 0
            r0.<init>(r3, r1)
            androidx.room.w r2 = r2.f22136a
            r3 = 1
            java.lang.Object r2 = p423ue.a.j(r2, r3, r1, r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
    }
}
