package H;

/* JADX INFO: renamed from: H.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1195w0 extends kotlin.jvm.internal.n implements p308oi.l<EnumC1176m0, V0.l0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V0.l0 f5897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M0 f5898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0 f5899c;

    /* JADX INFO: renamed from: H.w0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5900a;

        static {
            int[] iArr = new int[EnumC1176m0.values().length];
            try {
                iArr[EnumC1176m0.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1176m0.PreEnter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1176m0.PostExit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f5900a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1195w0(V0.l0 l0Var, M0 m10, O0 o10) {
        super(1);
        this.f5897a = l0Var;
        this.f5898b = m10;
        this.f5899c = o10;
    }

    @Override // p308oi.l
    public final V0.l0 invoke(EnumC1176m0 enumC1176m0) {
        V0.l0 l0Var;
        int i10 = a.f5900a[enumC1176m0.ordinal()];
        if (i10 != 1) {
            M0 m10 = this.f5898b;
            l0Var = null;
            O0 o10 = this.f5899c;
            if (i10 == 2) {
                V0 v9 = m10.a().f5795d;
                if (v9 != null) {
                    l0Var = new V0.l0(v9.f5704b);
                } else {
                    V0 v10 = o10.a().f5795d;
                    if (v10 != null) {
                        l0Var = new V0.l0(v10.f5704b);
                    }
                }
            } else {
                if (i10 != 3) {
                    throw new p020ai.n();
                }
                V0 v11 = o10.a().f5795d;
                if (v11 != null) {
                    l0Var = new V0.l0(v11.f5704b);
                } else {
                    V0 v12 = m10.a().f5795d;
                    if (v12 != null) {
                        l0Var = new V0.l0(v12.f5704b);
                    }
                }
            }
        } else {
            l0Var = this.f5897a;
        }
        return new V0.l0(l0Var != null ? l0Var.f23290a : V0.l0.f23288b);
    }
}
