package Wi;

import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final D f25070k = new D(false, false, false, false, false, new D(false, false, false, false, false, null, false, null, null, 1023), false, null, null, 988);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f25072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f25073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f25074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f25075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D f25076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f25077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final D f25078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final D f25079i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f25080j;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25081a;

        static {
            int[] iArr = new int[p0.values().length];
            try {
                iArr[p0.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p0.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f25081a = iArr;
        }
    }

    public D(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, D d10, boolean z15, D d11, D d12, int i10) {
        z10 = (i10 & 1) != 0 ? true : z10;
        z11 = (i10 & 2) != 0 ? true : z11;
        z12 = (i10 & 4) != 0 ? false : z12;
        z13 = (i10 & 8) != 0 ? false : z13;
        z14 = (i10 & 16) != 0 ? false : z14;
        d10 = (i10 & 32) != 0 ? null : d10;
        z15 = (i10 & 64) != 0 ? true : z15;
        d11 = (i10 & 128) != 0 ? d10 : d11;
        d12 = (i10 & 256) != 0 ? d10 : d12;
        boolean z16 = (i10 & 512) == 0;
        this.f25071a = z10;
        this.f25072b = z11;
        this.f25073c = z12;
        this.f25074d = z13;
        this.f25075e = z14;
        this.f25076f = d10;
        this.f25077g = z15;
        this.f25078h = d11;
        this.f25079i = d12;
        this.f25080j = z16;
    }
}
