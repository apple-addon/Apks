package Af;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f475i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f476j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f477k = null;
    public static final float[] l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Paint f478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.Paint f479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.Paint f480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f483f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.graphics.Path f484g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.graphics.Paint f485h;

    static {
            r0 = 3
            int[] r1 = new int[r0]
            Af.a.f475i = r1
            float[] r0 = new float[r0]
            r0 = {x001a: FILL_ARRAY_DATA , data: [0, 1056964608, 1065353216} // fill-array
            Af.a.f476j = r0
            r0 = 4
            int[] r1 = new int[r0]
            Af.a.f477k = r1
            float[] r0 = new float[r0]
            r0 = {x0024: FILL_ARRAY_DATA , data: [0, 0, 1056964608, 1065353216} // fill-array
            Af.a.l = r0
            return
    }

    public a() {
            r2 = this;
            r2.<init>()
            android.graphics.Path r0 = new android.graphics.Path
            r0.<init>()
            r2.f484g = r0
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r2.f485h = r0
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>()
            r2.f478a = r1
            r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r2.a(r1)
            r1 = 0
            r0.setColor(r1)
            android.graphics.Paint r0 = new android.graphics.Paint
            r1 = 4
            r0.<init>(r1)
            r2.f479b = r0
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.FILL
            r0.setStyle(r1)
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>(r0)
            r2.f480c = r1
            return
    }

    public final void a(int r2) {
            r1 = this;
            r0 = 68
            int r0 = p272n2.a.i(r2, r0)
            r1.f481d = r0
            r0 = 20
            int r0 = p272n2.a.i(r2, r0)
            r1.f482e = r0
            r0 = 0
            int r2 = p272n2.a.i(r2, r0)
            r1.f483f = r2
            android.graphics.Paint r2 = r1.f478a
            int r1 = r1.f481d
            r2.setColor(r1)
            return
    }
}
