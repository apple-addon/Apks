package p476Wi;

import p903uj.EnumC23596p0;

/* JADX INFO: renamed from: Wi.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7486D {

    /* JADX INFO: renamed from: k */
    public static final C7486D f25407k = new C7486D(false, false, false, false, false, new C7486D(false, false, false, false, false, null, false, null, null, 1023), false, null, null, 988);

    /* JADX INFO: renamed from: a */
    public final boolean f25408a;

    /* JADX INFO: renamed from: b */
    public final boolean f25409b;

    /* JADX INFO: renamed from: c */
    public final boolean f25410c;

    /* JADX INFO: renamed from: d */
    public final boolean f25411d;

    /* JADX INFO: renamed from: e */
    public final boolean f25412e;

    /* JADX INFO: renamed from: f */
    public final C7486D f25413f;

    /* JADX INFO: renamed from: g */
    public final boolean f25414g;

    /* JADX INFO: renamed from: h */
    public final C7486D f25415h;

    /* JADX INFO: renamed from: i */
    public final C7486D f25416i;

    /* JADX INFO: renamed from: j */
    public final boolean f25417j;

    /* JADX INFO: renamed from: Wi.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25418a;

        static {
            int[] iArr = new int[EnumC23596p0.values().length];
            try {
                iArr[EnumC23596p0.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23596p0.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f25418a = iArr;
        }
    }

    public C7486D(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, C7486D c7486d, boolean z15, C7486D c7486d2, C7486D c7486d3, int i10) {
        z10 = (i10 & 1) != 0 ? true : z10;
        z11 = (i10 & 2) != 0 ? true : z11;
        z12 = (i10 & 4) != 0 ? false : z12;
        z13 = (i10 & 8) != 0 ? false : z13;
        z14 = (i10 & 16) != 0 ? false : z14;
        c7486d = (i10 & 32) != 0 ? null : c7486d;
        z15 = (i10 & 64) != 0 ? true : z15;
        c7486d2 = (i10 & 128) != 0 ? c7486d : c7486d2;
        c7486d3 = (i10 & 256) != 0 ? c7486d : c7486d3;
        boolean z16 = (i10 & 512) == 0;
        this.f25408a = z10;
        this.f25409b = z11;
        this.f25410c = z12;
        this.f25411d = z13;
        this.f25412e = z14;
        this.f25413f = c7486d;
        this.f25414g = z15;
        this.f25415h = c7486d2;
        this.f25416i = c7486d3;
        this.f25417j = z16;
    }
}
