package Ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f22636j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f22637k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f22638m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final java.util.ArrayList f22639n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f22640o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f22641p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f22642q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f22643r;

    public c() {
            r1 = this;
            r1.<init>()
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1.f22627a = r0
            r1.f22628b = r0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1.f22629c = r0
            r1.f22630d = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f22639n = r0
            return
    }

    public final int a() {
            r1 = this;
            int r0 = r1.f22634h
            int r1 = r1.f22635i
            int r0 = r0 - r1
            return r0
    }

    public final void b(android.view.View r5, int r6, int r7, int r8, int r9) {
            r4 = this;
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            Ud.b r0 = (Ud.b) r0
            int r1 = r4.f22627a
            int r2 = r5.getLeft()
            int r3 = r0.T()
            int r2 = r2 - r3
            int r2 = r2 - r6
            int r6 = java.lang.Math.min(r1, r2)
            r4.f22627a = r6
            int r6 = r4.f22628b
            int r1 = r5.getTop()
            int r2 = r0.B()
            int r1 = r1 - r2
            int r1 = r1 - r7
            int r6 = java.lang.Math.min(r6, r1)
            r4.f22628b = r6
            int r6 = r4.f22629c
            int r7 = r5.getRight()
            int r1 = r0.W()
            int r1 = r1 + r7
            int r1 = r1 + r8
            int r6 = java.lang.Math.max(r6, r1)
            r4.f22629c = r6
            int r6 = r4.f22630d
            int r5 = r5.getBottom()
            int r7 = r0.R()
            int r7 = r7 + r5
            int r7 = r7 + r9
            int r5 = java.lang.Math.max(r6, r7)
            r4.f22630d = r5
            return
    }
}
