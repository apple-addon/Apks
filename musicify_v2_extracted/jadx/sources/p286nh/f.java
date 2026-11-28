package p286nh;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.renderscript.Allocation;
import android.view.ViewTreeObserver;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements a {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final e f66076H;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BlurView f66079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BlurTarget f66080d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f66082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f66083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f66084h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f66085j;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Bitmap f66087x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public g f66088y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f66077a = new int[2];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f66078b = new int[2];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RenderNode f66081e = new RenderNode("BlurView node");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f66086k = 1.0f;
    public final boolean l = true;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.ViewTreeObserver$OnPreDrawListener, nh.e] */
    public f(BlurView blurView, BlurTarget blurTarget, int i10) {
        ?? r10 = new ViewTreeObserver.OnPreDrawListener() { // from class: nh.e
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                f fVar = this.f66075a;
                fVar.f66080d.getLocationOnScreen(fVar.f66077a);
                fVar.f66079c.getLocationOnScreen(fVar.f66078b);
                fVar.g();
                return true;
            }
        };
        this.f66076H = r10;
        this.f66079c = blurView;
        this.f66085j = i10;
        this.f66080d = blurTarget;
        this.f66082f = 4.0f;
        this.f66083g = true;
        blurView.setWillNotDraw(false);
        blurView.getViewTreeObserver().addOnPreDrawListener(r10);
    }

    public final void a() {
        float f10 = this.f66086k * this.f66082f;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f66081e.setRenderEffect(RenderEffect.createBlurEffect(f10, f10, Shader.TileMode.CLAMP));
    }

    @Override // p286nh.a
    public final a b(boolean z10) {
        BlurView blurView = this.f66079c;
        ViewTreeObserver viewTreeObserver = blurView.getViewTreeObserver();
        e eVar = this.f66076H;
        viewTreeObserver.removeOnPreDrawListener(eVar);
        if (z10) {
            blurView.getViewTreeObserver().addOnPreDrawListener(eVar);
        }
        return this;
    }

    @Override // p286nh.a
    public final a c() {
        this.f66086k = 16.0f;
        a();
        return this;
    }

    @Override // p286nh.a
    public final a d(Drawable drawable) {
        this.f66084h = drawable;
        return this;
    }

    @Override // p286nh.a
    public final void destroy() {
        this.f66081e.discardDisplayList();
        g gVar = this.f66088y;
        if (gVar != null) {
            gVar.f66091c.destroy();
            gVar.f66090b.destroy();
            Allocation allocation = gVar.f66092d;
            if (allocation != null) {
                allocation.destroy();
            }
            this.f66088y = null;
        }
    }

    @Override // p286nh.a
    public final boolean f(Canvas canvas) {
        if (this.l) {
            int[] iArr = this.f66077a;
            BlurTarget blurTarget = this.f66080d;
            blurTarget.getLocationOnScreen(iArr);
            int[] iArr2 = this.f66078b;
            BlurView blurView = this.f66079c;
            blurView.getLocationOnScreen(iArr2);
            boolean zIsHardwareAccelerated = canvas.isHardwareAccelerated();
            int i10 = this.f66085j;
            boolean z10 = this.f66083g;
            if (zIsHardwareAccelerated) {
                int width = blurTarget.getWidth();
                int height = blurTarget.getHeight();
                RenderNode renderNode = this.f66081e;
                renderNode.setPosition(0, 0, width, height);
                g();
                RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
                Drawable drawable = this.f66084h;
                if (drawable != null) {
                    drawable.draw(recordingCanvasBeginRecording);
                }
                recordingCanvasBeginRecording.drawRenderNode(blurTarget.f57345a);
                a();
                renderNode.endRecording();
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, blurView.getWidth(), blurView.getHeight());
                canvas.drawRenderNode(renderNode);
                if (z10) {
                    c.a(canvas, blurView.getContext(), blurView.getWidth(), blurView.getHeight());
                }
                if (i10 != 0) {
                    canvas.drawColor(i10);
                }
                canvas.restore();
                return true;
            }
            int width2 = blurView.getWidth();
            int height2 = blurView.getHeight();
            float f10 = width2;
            int iCeil = (int) Math.ceil(f10 / this.f66082f);
            int i11 = iCeil % 64;
            if (i11 != 0) {
                iCeil = (iCeil - i11) + 64;
            }
            float f11 = f10 / iCeil;
            float f12 = height2;
            int iCeil2 = (int) Math.ceil(f12 / f11);
            Bitmap bitmap = this.f66087x;
            if (bitmap == null || bitmap.getWidth() != iCeil || this.f66087x.getHeight() != iCeil2) {
                this.f66087x = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            }
            Canvas canvas2 = new Canvas(this.f66087x);
            canvas2.save();
            float f13 = f12 / iCeil2;
            canvas2.translate((-(iArr2[0] - iArr[0])) / f11, (-(iArr2[1] - iArr[1])) / f13);
            canvas2.scale(1.0f / f11, 1.0f / f13);
            Drawable drawable2 = this.f66084h;
            if (drawable2 != null) {
                drawable2.draw(canvas);
            }
            try {
                blurTarget.draw(canvas2);
            } catch (Exception unused) {
            }
            canvas2.restore();
            if (this.f66088y == null) {
                this.f66088y = new g(blurView.getContext());
            }
            this.f66088y.a(this.f66087x, this.f66086k);
            canvas.save();
            canvas.scale(f11, f13);
            canvas.drawBitmap(this.f66087x, 0.0f, 0.0f, this.f66088y.f66089a);
            canvas.restore();
            if (z10) {
                c.a(canvas, blurView.getContext(), blurView.getWidth(), blurView.getHeight());
            }
            if (i10 != 0) {
                canvas.drawColor(i10);
            }
        }
        return true;
    }

    public final void g() {
        int[] iArr = this.f66078b;
        int i10 = iArr[0];
        int[] iArr2 = this.f66077a;
        float f10 = -(i10 - iArr2[0]);
        float f11 = -(iArr[1] - iArr2[1]);
        BlurView blurView = this.f66079c;
        float width = (blurView.getWidth() / 2.0f) - f10;
        RenderNode renderNode = this.f66081e;
        renderNode.setPivotX(width);
        renderNode.setPivotY((blurView.getHeight() / 2.0f) - f11);
        renderNode.setTranslationX(f10);
        renderNode.setTranslationY(f11);
        if (Build.VERSION.SDK_INT == 31) {
            a();
        }
    }

    @Override // p286nh.a
    public final void e() {
    }
}
