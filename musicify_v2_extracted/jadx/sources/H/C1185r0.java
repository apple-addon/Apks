package H;

/* JADX INFO: renamed from: H.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1185r0 extends kotlin.jvm.internal.n implements p308oi.l<EnumC1176m0, Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M0 f5875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0 f5876b;

    /* JADX INFO: renamed from: H.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5877a;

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
            f5877a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1185r0(M0 m10, O0 o10) {
        super(1);
        this.f5875a = m10;
        this.f5876b = o10;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    @Override // p308oi.l
    public final Float invoke(EnumC1176m0 enumC1176m0) {
        int i10 = a.f5877a[enumC1176m0.ordinal()];
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new p020ai.n();
                }
                if (this.f5876b.a().f5792a != null) {
                    f10 = 0.0f;
                }
            } else if (this.f5875a.a().f5792a != null) {
                f10 = 0.0f;
            }
        }
        return Float.valueOf(f10);
    }
}
