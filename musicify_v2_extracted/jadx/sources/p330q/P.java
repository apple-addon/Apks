package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f68748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f68752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f68753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f68754h;

    public final void a(int i10, int i11) {
        this.f68749c = i10;
        this.f68750d = i11;
        this.f68754h = true;
        if (this.f68753g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f68747a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f68748b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f68747a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f68748b = i11;
        }
    }
}
