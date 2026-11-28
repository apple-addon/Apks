package Ei;

/* JADX INFO: renamed from: Ei.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1069b extends Ei.InterfaceC1068a, Ei.A {

    /* JADX INFO: renamed from: Ei.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Ei.InterfaceC1069b.a> {
        private static final /* synthetic */ Ei.InterfaceC1069b.a[] $VALUES = null;
        public static final Ei.InterfaceC1069b.a DECLARATION = null;
        public static final Ei.InterfaceC1069b.a DELEGATION = null;
        public static final Ei.InterfaceC1069b.a FAKE_OVERRIDE = null;
        public static final Ei.InterfaceC1069b.a SYNTHESIZED = null;

        static {
                Ei.b$a r0 = new Ei.b$a
                java.lang.String r1 = "DECLARATION"
                r2 = 0
                r0.<init>(r1, r2)
                Ei.InterfaceC1069b.a.DECLARATION = r0
                Ei.b$a r1 = new Ei.b$a
                java.lang.String r2 = "FAKE_OVERRIDE"
                r3 = 1
                r1.<init>(r2, r3)
                Ei.InterfaceC1069b.a.FAKE_OVERRIDE = r1
                Ei.b$a r2 = new Ei.b$a
                java.lang.String r3 = "DELEGATION"
                r4 = 2
                r2.<init>(r3, r4)
                Ei.InterfaceC1069b.a.DELEGATION = r2
                Ei.b$a r3 = new Ei.b$a
                java.lang.String r4 = "SYNTHESIZED"
                r5 = 3
                r3.<init>(r4, r5)
                Ei.InterfaceC1069b.a.SYNTHESIZED = r3
                Ei.b$a[] r0 = new Ei.InterfaceC1069b.a[]{r0, r1, r2, r3}
                Ei.InterfaceC1069b.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Ei.InterfaceC1069b.a valueOf(java.lang.String r1) {
                java.lang.Class<Ei.b$a> r0 = Ei.InterfaceC1069b.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Ei.b$a r1 = (Ei.InterfaceC1069b.a) r1
                return r1
        }

        public static Ei.InterfaceC1069b.a[] values() {
                Ei.b$a[] r0 = Ei.InterfaceC1069b.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Ei.b$a[] r0 = (Ei.InterfaceC1069b.a[]) r0
                return r0
        }
    }

    void C0(java.util.Collection<? extends Ei.InterfaceC1069b> r1);

    Ei.InterfaceC1069b E(Ei.InterfaceC1072e r1, Ei.B r2, Ei.AbstractC1083p r3, Ei.InterfaceC1069b.a r4);

    @Override // Ei.InterfaceC1068a, Ei.InterfaceC1078k
    Ei.InterfaceC1069b a();

    Ei.InterfaceC1069b.a getKind();

    @Override // Ei.InterfaceC1068a
    java.util.Collection<? extends Ei.InterfaceC1069b> k();
}
