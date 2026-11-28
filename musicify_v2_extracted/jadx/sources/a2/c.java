package a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends Z1.d {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Z1.f.c f28682n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f28683o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public p048c2.a f28684p0;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28685a;

        static {
            int[] iArr = new int[Z1.f.c.values().length];
            f28685a = iArr;
            try {
                iArr[Z1.f.c.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28685a[Z1.f.c.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28685a[Z1.f.c.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28685a[Z1.f.c.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f28685a[Z1.f.c.TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f28685a[Z1.f.c.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public c(Z1.f fVar) {
        super(fVar, Z1.f.d.BARRIER);
    }

    @Override // Z1.d, Z1.a, Z1.e
    public final void apply() {
        s();
        int i10 = a.f28685a[this.f28682n0.ordinal()];
        int i11 = 3;
        if (i10 == 3 || i10 == 4) {
            i11 = 1;
        } else if (i10 == 5) {
            i11 = 2;
        } else if (i10 != 6) {
            i11 = 0;
        }
        p048c2.a aVar = this.f28684p0;
        aVar.f36373x0 = i11;
        aVar.f36375z0 = this.f28683o0;
    }

    @Override // Z1.a
    public final Z1.a k(int i10) {
        this.f28683o0 = i10;
        return this;
    }

    @Override // Z1.a
    public final Z1.a l(Float f10) {
        this.f28683o0 = this.f27592k0.c(f10);
        return this;
    }

    @Override // Z1.d
    public final p048c2.j s() {
        if (this.f28684p0 == null) {
            this.f28684p0 = new p048c2.a();
        }
        return this.f28684p0;
    }
}
