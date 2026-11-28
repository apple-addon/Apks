package p113f2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f57487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> f57488d;

    public d() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f57485a = r0
            r1.f57486b = r0
            r0 = 0
            r1.f57487c = r0
            return
    }

    public abstract void a(java.util.HashMap<java.lang.String, p092e2.d> r1);

    public abstract p113f2.d b();

    public p113f2.d c(p113f2.d r2) {
            r1 = this;
            int r0 = r2.f57485a
            r1.f57485a = r0
            int r0 = r2.f57486b
            r1.f57486b = r0
            java.lang.String r0 = r2.f57487c
            r1.f57487c = r0
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r2 = r2.f57488d
            r1.f57488d = r2
            return r1
    }

    public /* bridge */ /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            f2.d r0 = r0.b()
            return r0
    }

    public abstract void d(java.util.HashSet<java.lang.String> r1);

    public abstract void e(android.content.Context r1, android.util.AttributeSet r2);

    public void f(java.util.HashMap<java.lang.String, java.lang.Integer> r1) {
            r0 = this;
            return
    }
}
