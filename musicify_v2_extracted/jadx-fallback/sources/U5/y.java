package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y implements U5.InterfaceC2448w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f22166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U5.y.a f22167b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.room.AbstractC2972f<U5.C2447v> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c r2, U5.C2447v r3) {
                r1 = this;
                U5.v r3 = (U5.C2447v) r3
                java.lang.String r1 = "statement"
                kotlin.jvm.internal.l.g(r2, r1)
                java.lang.String r1 = "entity"
                kotlin.jvm.internal.l.g(r3, r1)
                r1 = 1
                java.lang.String r0 = r3.f22161a
                r2.J(r1, r0)
                androidx.work.b r1 = androidx.work.b.f34062b
                androidx.work.b r1 = r3.f22162b
                byte[] r1 = androidx.work.b.C0407b.c(r1)
                r3 = 2
                r2.A(r3, r1)
                return
        }

        @Override // androidx.room.AbstractC2972f
        public final java.lang.String createQuery() {
                r0 = this;
                java.lang.String r0 = "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)"
                return r0
        }
    }

    public y(androidx.room.w r1) {
            r0 = this;
            r0.<init>()
            r0.f22166a = r1
            U5.y$a r1 = new U5.y$a
            r1.<init>()
            r0.f22167b = r1
            return
    }

    @Override // U5.InterfaceC2448w
    public final void a(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "workSpecId"
            kotlin.jvm.internal.l.g(r3, r0)
            K.w0 r0 = new K.w0
            r1 = 1
            r0.<init>(r3, r1)
            androidx.room.w r2 = r2.f22166a
            r3 = 0
            p423ue.a.j(r2, r3, r1, r0)
            return
    }

    @Override // U5.InterfaceC2448w
    public final void b() {
            r3 = this;
            Sa.D r0 = new Sa.D
            r1 = 1
            r0.<init>(r1)
            androidx.room.w r3 = r3.f22166a
            r1 = 0
            r2 = 1
            p423ue.a.j(r3, r1, r2, r0)
            return
    }

    @Override // U5.InterfaceC2448w
    public final void c(U5.C2447v r3) {
            r2 = this;
            U5.x r0 = new U5.x
            r1 = 0
            r0.<init>(r2, r1, r3)
            androidx.room.w r2 = r2.f22166a
            r3 = 0
            r1 = 1
            p423ue.a.j(r2, r3, r1, r0)
            return
    }
}
