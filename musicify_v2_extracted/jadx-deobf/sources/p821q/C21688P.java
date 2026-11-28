package p821q;

/* JADX INFO: renamed from: q.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21688P {

    /* JADX INFO: renamed from: a */
    public int f70441a;

    /* JADX INFO: renamed from: b */
    public int f70442b;

    /* JADX INFO: renamed from: c */
    public int f70443c;

    /* JADX INFO: renamed from: d */
    public int f70444d;

    /* JADX INFO: renamed from: e */
    public int f70445e;

    /* JADX INFO: renamed from: f */
    public int f70446f;

    /* JADX INFO: renamed from: g */
    public boolean f70447g;

    /* JADX INFO: renamed from: h */
    public boolean f70448h;

    /* JADX INFO: renamed from: a */
    public final void m28368a(int i10, int i11) {
        this.f70443c = i10;
        this.f70444d = i11;
        this.f70448h = true;
        if (this.f70447g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f70441a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f70442b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f70441a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f70442b = i11;
        }
    }
}
