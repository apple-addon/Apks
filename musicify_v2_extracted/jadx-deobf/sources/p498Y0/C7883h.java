package p498Y0;

import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RenderNode;
import p438V0.AbstractC6983b0;
import p438V0.C7017y;
import p478X0.C7564a;
import p753lh.C20394f;

/* JADX INFO: renamed from: Y0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7883h implements InterfaceC7881f {

    /* JADX INFO: renamed from: a */
    public final C20394f f26922a;

    /* JADX INFO: renamed from: b */
    public final C7564a f26923b;

    /* JADX INFO: renamed from: c */
    public final RenderNode f26924c;

    /* JADX INFO: renamed from: d */
    public long f26925d;

    /* JADX INFO: renamed from: e */
    public Paint f26926e;

    /* JADX INFO: renamed from: f */
    public Matrix f26927f;

    /* JADX INFO: renamed from: g */
    public boolean f26928g;

    /* JADX INFO: renamed from: h */
    public float f26929h;

    /* JADX INFO: renamed from: i */
    public int f26930i;

    /* JADX INFO: renamed from: j */
    public float f26931j;

    /* JADX INFO: renamed from: k */
    public float f26932k;

    /* JADX INFO: renamed from: l */
    public float f26933l;

    /* JADX INFO: renamed from: m */
    public float f26934m;

    /* JADX INFO: renamed from: n */
    public float f26935n;

    /* JADX INFO: renamed from: o */
    public long f26936o;

    /* JADX INFO: renamed from: p */
    public long f26937p;

    /* JADX INFO: renamed from: q */
    public float f26938q;

    /* JADX INFO: renamed from: r */
    public float f26939r;

    /* JADX INFO: renamed from: s */
    public float f26940s;

    /* JADX INFO: renamed from: t */
    public float f26941t;

    /* JADX INFO: renamed from: u */
    public boolean f26942u;

    /* JADX INFO: renamed from: v */
    public boolean f26943v;

    /* JADX INFO: renamed from: w */
    public boolean f26944w;

    /* JADX INFO: renamed from: x */
    public AbstractC6983b0 f26945x;

    /* JADX INFO: renamed from: y */
    public int f26946y;

    public C7883h() {
        C20394f c20394f = new C20394f();
        C7564a c7564a = new C7564a();
        this.f26922a = c20394f;
        this.f26923b = c7564a;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.f26924c = renderNode;
        this.f26925d = 0L;
        renderNode.setClipToBounds(false);
        m10335b(renderNode, 0);
        this.f26929h = 1.0f;
        this.f26930i = 3;
        this.f26931j = 1.0f;
        this.f26932k = 1.0f;
        long j10 = C7017y.f23605b;
        this.f26936o = j10;
        this.f26937p = j10;
        this.f26941t = 8.0f;
        this.f26946y = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m10334a() {
        boolean z10 = this.f26942u;
        boolean z11 = false;
        boolean z12 = z10 && !this.f26928g;
        if (z10 && this.f26928g) {
            z11 = true;
        }
        boolean z13 = this.f26943v;
        RenderNode renderNode = this.f26924c;
        if (z12 != z13) {
            this.f26943v = z12;
            renderNode.setClipToBounds(z12);
        }
        if (z11 != this.f26944w) {
            this.f26944w = z11;
            renderNode.setClipToOutline(z11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10335b(RenderNode renderNode, int i10) {
        if (i10 == 1) {
            renderNode.setUseCompositingLayer(true, this.f26926e);
            renderNode.setHasOverlappingRendering(true);
        } else if (i10 == 2) {
            renderNode.setUseCompositingLayer(false, this.f26926e);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.f26926e);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10336c() {
        this.f26924c.discardDisplayList();
    }

    /* JADX INFO: renamed from: d */
    public final void m10337d(boolean z10) {
        this.f26942u = z10;
        m10334a();
    }

    /* JADX INFO: renamed from: e */
    public final void m10338e(Outline outline, long j10) {
        this.f26924c.setOutline(outline);
        this.f26928g = outline != null;
        m10334a();
    }

    /* JADX INFO: renamed from: f */
    public final void m10339f() {
        int i10 = this.f26946y;
        RenderNode renderNode = this.f26924c;
        if (i10 != 1 && this.f26930i == 3 && this.f26945x == null) {
            m10335b(renderNode, i10);
        } else {
            m10335b(renderNode, 1);
        }
    }
}
