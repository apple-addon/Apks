package Y0;

import V0.C2558y;
import V0.b0;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RenderNode;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p248lh.f f26566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X0.a f26567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RenderNode f26568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f26569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f26570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Matrix f26571f;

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
    public b0 f26587x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f26588y;

    public h() {
        p248lh.f fVar = new p248lh.f();
        X0.a aVar = new X0.a();
        this.f26566a = fVar;
        this.f26567b = aVar;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.f26568c = renderNode;
        this.f26569d = 0L;
        renderNode.setClipToBounds(false);
        b(renderNode, 0);
        this.f26573h = 1.0f;
        this.f26574i = 3;
        this.f26575j = 1.0f;
        this.f26576k = 1.0f;
        long j10 = C2558y.f23304b;
        this.f26579o = j10;
        this.f26580p = j10;
        this.f26584t = 8.0f;
        this.f26588y = 0;
    }

    public final void a() {
        boolean z10 = this.f26585u;
        boolean z11 = false;
        boolean z12 = z10 && !this.f26572g;
        if (z10 && this.f26572g) {
            z11 = true;
        }
        boolean z13 = this.f26586v;
        RenderNode renderNode = this.f26568c;
        if (z12 != z13) {
            this.f26586v = z12;
            renderNode.setClipToBounds(z12);
        }
        if (z11 != this.w) {
            this.w = z11;
            renderNode.setClipToOutline(z11);
        }
    }

    public final void b(RenderNode renderNode, int i10) {
        if (i10 == 1) {
            renderNode.setUseCompositingLayer(true, this.f26570e);
            renderNode.setHasOverlappingRendering(true);
        } else if (i10 == 2) {
            renderNode.setUseCompositingLayer(false, this.f26570e);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.f26570e);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void c() {
        this.f26568c.discardDisplayList();
    }

    public final void d(boolean z10) {
        this.f26585u = z10;
        a();
    }

    public final void e(Outline outline, long j10) {
        this.f26568c.setOutline(outline);
        this.f26572g = outline != null;
        a();
    }

    public final void f() {
        int i10 = this.f26588y;
        RenderNode renderNode = this.f26568c;
        if (i10 != 1 && this.f26574i == 3 && this.f26587x == null) {
            b(renderNode, i10);
        } else {
            b(renderNode, 1);
        }
    }
}
