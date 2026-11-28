package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O0 implements p308oi.p<kotlin.Pair<? extends X2.InterfaceC2702d.b, ? extends X2.s>, X2.s.b, kotlin.Pair<? extends X2.InterfaceC2702d.b, ? extends X2.s>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z2.O0 f27671a = null;

    static {
            Z2.O0 r0 = new Z2.O0
            r0.<init>()
            Z2.O0.f27671a = r0
            return
    }

    @Override // p308oi.p
    public final kotlin.Pair<? extends X2.InterfaceC2702d.b, ? extends X2.s> invoke(kotlin.Pair<? extends X2.InterfaceC2702d.b, ? extends X2.s> r1, X2.s.b r2) {
            r0 = this;
            kotlin.Pair r1 = (kotlin.Pair) r1
            X2.s$b r2 = (X2.s.b) r2
            boolean r0 = r2 instanceof X2.InterfaceC2702d.b
            if (r0 == 0) goto L12
            java.lang.Object r0 = r1.getSecond()
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r2, r0)
            return r1
        L12:
            java.lang.Object r0 = r1.getFirst()
            java.lang.Object r1 = r1.getSecond()
            X2.s r1 = (X2.s) r1
            X2.s r1 = r1.d(r2)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r1)
            return r2
    }
}
