package H;

/* JADX INFO: renamed from: H.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1191u0 extends kotlin.jvm.internal.n implements p308oi.l<EnumC1176m0, Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M0 f5889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0 f5890b;

    /* JADX INFO: renamed from: H.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5891a;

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
            f5891a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1191u0(M0 m10, O0 o10) {
        super(1);
        this.f5889a = m10;
        this.f5890b = o10;
    }

    @Override // p308oi.l
    public final Float invoke(EnumC1176m0 enumC1176m0) {
        int i10 = a.f5891a[enumC1176m0.ordinal()];
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                V0 v9 = this.f5889a.a().f5795d;
                if (v9 != null) {
                    f10 = v9.f5703a;
                }
            } else {
                if (i10 != 3) {
                    throw new p020ai.n();
                }
                V0 v10 = this.f5890b.a().f5795d;
                if (v10 != null) {
                    f10 = v10.f5703a;
                }
            }
        }
        return Float.valueOf(f10);
    }
}
