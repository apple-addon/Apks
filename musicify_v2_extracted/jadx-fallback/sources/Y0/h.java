package Y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Y0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p248lh.f f26566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X0.a f26567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.RenderNode f26568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f26569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.graphics.Paint f26570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.graphics.Matrix f26571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f26573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f26574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f26575j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f26576k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f26577m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f26578n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f26579o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f26580p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f26581q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f26582r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f26583s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f26584t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f26585u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f26586v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public V0.b0 f26587x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f26588y;

    public h() {
            r4 = this;
            lh.f r0 = new lh.f
            r0.<init>()
            X0.a r1 = new X0.a
            r1.<init>()
            r4.<init>()
            r4.f26566a = r0
            r4.f26567b = r1
            android.graphics.RenderNode r0 = new android.graphics.RenderNode
            java.lang.String r1 = "graphicsLayer"
            r0.<init>(r1)
            r4.f26568c = r0
            r1 = 0
            r4.f26569d = r1
            r1 = 0
            r0.setClipToBounds(r1)
            r4.b(r0, r1)
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.f26573h = r0
            r2 = 3
            r4.f26574i = r2
            r4.f26575j = r0
            r4.f26576k = r0
            long r2 = V0.C2558y.f23304b
            r4.f26579o = r2
            r4.f26580p = r2
            r0 = 1090519040(0x41000000, float:8.0)
            r4.f26584t = r0
            r4.f26588y = r1
            return
    }

    public final void a() {
            r4 = this;
            boolean r0 = r4.f26585u
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lc
            boolean r3 = r4.f26572g
            if (r3 != 0) goto Lc
            r3 = r2
            goto Ld
        Lc:
            r3 = r1
        Ld:
            if (r0 == 0) goto L14
            boolean r0 = r4.f26572g
            if (r0 == 0) goto L14
            r1 = r2
        L14:
            boolean r0 = r4.f26586v
            android.graphics.RenderNode r2 = r4.f26568c
            if (r3 == r0) goto L1f
            r4.f26586v = r3
            r2.setClipToBounds(r3)
        L1f:
            boolean r0 = r4.w
            if (r1 == r0) goto L28
            r4.w = r1
            r2.setClipToOutline(r1)
        L28:
            return
    }

    public final void b(android.graphics.RenderNode r4, int r5) {
            r3 = this;
            r0 = 1
            if (r5 != r0) goto Lc
            android.graphics.Paint r3 = r3.f26570e
            r4.setUseCompositingLayer(r0, r3)
            r4.setHasOverlappingRendering(r0)
            return
        Lc:
            r1 = 0
            r2 = 2
            if (r5 != r2) goto L19
            android.graphics.Paint r3 = r3.f26570e
            r4.setUseCompositingLayer(r1, r3)
            r4.setHasOverlappingRendering(r1)
            return
        L19:
            android.graphics.Paint r3 = r3.f26570e
            r4.setUseCompositingLayer(r1, r3)
            r4.setHasOverlappingRendering(r0)
            return
    }

    public final void c() {
            r0 = this;
            android.graphics.RenderNode r0 = r0.f26568c
            r0.discardDisplayList()
            return
    }

    public final void d(boolean r1) {
            r0 = this;
            r0.f26585u = r1
            r0.a()
            return
    }

    public final void e(android.graphics.Outline r1, long r2) {
            r0 = this;
            android.graphics.RenderNode r2 = r0.f26568c
            r2.setOutline(r1)
            if (r1 == 0) goto L9
            r1 = 1
            goto La
        L9:
            r1 = 0
        La:
            r0.f26572g = r1
            r0.a()
            return
    }

    public final void f() {
            r5 = this;
            int r0 = r5.f26588y
            android.graphics.RenderNode r1 = r5.f26568c
            r2 = 1
            if (r0 != r2) goto L8
            goto L16
        L8:
            int r3 = r5.f26574i
            r4 = 3
            if (r3 != r4) goto L16
            V0.b0 r3 = r5.f26587x
            if (r3 == 0) goto L12
            goto L16
        L12:
            r5.b(r1, r0)
            return
        L16:
            r5.b(r1, r2)
            return
    }
}
