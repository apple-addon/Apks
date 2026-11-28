package U5;

/* JADX INFO: renamed from: U5.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2436j implements U5.InterfaceC2434h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f22143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U5.C2436j.a f22144b;

    /* JADX INFO: renamed from: U5.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.room.AbstractC2972f<U5.C2433g> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c r3, U5.C2433g r4) {
                r2 = this;
                U5.g r4 = (U5.C2433g) r4
                java.lang.String r2 = "statement"
                kotlin.jvm.internal.l.g(r3, r2)
                java.lang.String r2 = "entity"
                kotlin.jvm.internal.l.g(r4, r2)
                java.lang.String r2 = r4.f22138a
                r0 = 1
                r3.J(r0, r2)
                java.lang.Long r2 = r4.f22139b
                long r0 = r2.longValue()
                r2 = 2
                r3.y(r2, r0)
                return
        }

        @Override // androidx.room.AbstractC2972f
        public final java.lang.String createQuery() {
                r0 = this;
                java.lang.String r0 = "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)"
                return r0
        }
    }

    public C2436j(androidx.room.w r1) {
            r0 = this;
            r0.<init>()
            r0.f22143a = r1
            U5.j$a r1 = new U5.j$a
            r1.<init>()
            r0.f22144b = r1
            return
    }

    @Override // U5.InterfaceC2434h
    public final void a(U5.C2433g r3) {
            r2 = this;
            U5.i r0 = new U5.i
            r1 = 0
            r0.<init>(r2, r1, r3)
            androidx.room.w r2 = r2.f22143a
            r3 = 0
            r1 = 1
            p423ue.a.j(r2, r3, r1, r0)
            return
    }

    @Override // U5.InterfaceC2434h
    public final java.lang.Long b(java.lang.String r3) {
            r2 = this;
            Sb.e5 r0 = new Sb.e5
            r1 = 1
            r0.<init>(r3, r1)
            androidx.room.w r2 = r2.f22143a
            r3 = 1
            r1 = 0
            java.lang.Object r2 = p423ue.a.j(r2, r3, r1, r0)
            java.lang.Long r2 = (java.lang.Long) r2
            return r2
    }
}
