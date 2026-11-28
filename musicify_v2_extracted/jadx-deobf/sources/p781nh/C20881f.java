package p781nh;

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

/* JADX INFO: renamed from: nh.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20881f implements InterfaceC20876a {

    /* JADX INFO: renamed from: H */
    public final ViewTreeObserverOnPreDrawListenerC20880e f67735H;

    /* JADX INFO: renamed from: c */
    public final BlurView f67738c;

    /* JADX INFO: renamed from: d */
    public final BlurTarget f67739d;

    /* JADX INFO: renamed from: f */
    public final float f67741f;

    /* JADX INFO: renamed from: g */
    public final boolean f67742g;

    /* JADX INFO: renamed from: h */
    public Drawable f67743h;

    /* JADX INFO: renamed from: j */
    public final int f67744j;

    /* JADX INFO: renamed from: x */
    public Bitmap f67747x;

    /* JADX INFO: renamed from: y */
    public C20882g f67748y;

    /* JADX INFO: renamed from: a */
    public final int[] f67736a = new int[2];

    /* JADX INFO: renamed from: b */
    public final int[] f67737b = new int[2];

    /* JADX INFO: renamed from: e */
    public final RenderNode f67740e = new RenderNode("BlurView node");

    /* JADX INFO: renamed from: k */
    public float f67745k = 1.0f;

    /* JADX INFO: renamed from: l */
    public final boolean f67746l = true;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.ViewTreeObserver$OnPreDrawListener, nh.e] */
    public C20881f(BlurView blurView, BlurTarget blurTarget, int i10) {
        ?? r10 = new ViewTreeObserver.OnPreDrawListener() { // from class: nh.e
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                C20881f c20881f = this.f67734a;
                c20881f.f67739d.getLocationOnScreen(c20881f.f67736a);
                c20881f.f67738c.getLocationOnScreen(c20881f.f67737b);
                c20881f.m27443g();
                return true;
            }
        };
        this.f67735H = r10;
        this.f67738c = blurView;
        this.f67744j = i10;
        this.f67739d = blurTarget;
        this.f67741f = 4.0f;
        this.f67742g = true;
        blurView.setWillNotDraw(false);
        blurView.getViewTreeObserver().addOnPreDrawListener(r10);
    }

    /* JADX INFO: renamed from: a */
    public final void m27442a() {
        float f10 = this.f67745k * this.f67741f;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f67740e.setRenderEffect(RenderEffect.createBlurEffect(f10, f10, Shader.TileMode.CLAMP));
    }

    @Override // p781nh.InterfaceC20876a
    /* JADX INFO: renamed from: b */
    public final InterfaceC20876a mo3101b(boolean z10) {
        BlurView blurView = this.f67738c;
        ViewTreeObserver viewTreeObserver = blurView.getViewTreeObserver();
        ViewTreeObserverOnPreDrawListenerC20880e viewTreeObserverOnPreDrawListenerC20880e = this.f67735H;
        viewTreeObserver.removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC20880e);
        if (z10) {
            blurView.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC20880e);
        }
        return this;
    }

    @Override // p781nh.InterfaceC20876a
    /* JADX INFO: renamed from: c */
    public final InterfaceC20876a mo3102c() {
        this.f67745k = 16.0f;
        m27442a();
        return this;
    }

    @Override // p781nh.InterfaceC20876a
    /* JADX INFO: renamed from: d */
    public final InterfaceC20876a mo3103d(Drawable drawable) {
        this.f67743h = drawable;
        return this;
    }

    @Override // p781nh.InterfaceC20876a
    public final void destroy() {
        this.f67740e.discardDisplayList();
        C20882g c20882g = this.f67748y;
        if (c20882g != null) {
            c20882g.f67751c.destroy();
            c20882g.f67750b.destroy();
            Allocation allocation = c20882g.f67752d;
            if (allocation != null) {
                allocation.destroy();
            }
            this.f67748y = null;
        }
    }

    @Override // p781nh.InterfaceC20876a
    /* JADX INFO: renamed from: f */
    public final boolean mo3105f(Canvas canvas) {
        if (this.f67746l) {
            int[] iArr = this.f67736a;
            BlurTarget blurTarget = this.f67739d;
            blurTarget.getLocationOnScreen(iArr);
            int[] iArr2 = this.f67737b;
            BlurView blurView = this.f67738c;
            blurView.getLocationOnScreen(iArr2);
            boolean zIsHardwareAccelerated = canvas.isHardwareAccelerated();
            int i10 = this.f67744j;
            boolean z10 = this.f67742g;
            if (zIsHardwareAccelerated) {
                int width = blurTarget.getWidth();
                int height = blurTarget.getHeight();
                RenderNode renderNode = this.f67740e;
                renderNode.setPosition(0, 0, width, height);
                m27443g();
                RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
                Drawable drawable = this.f67743h;
                if (drawable != null) {
                    drawable.draw(recordingCanvasBeginRecording);
                }
                recordingCanvasBeginRecording.drawRenderNode(blurTarget.f58866a);
                m27442a();
                renderNode.endRecording();
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, blurView.getWidth(), blurView.getHeight());
                canvas.drawRenderNode(renderNode);
                if (z10) {
                    C20878c.m27439a(canvas, blurView.getContext(), blurView.getWidth(), blurView.getHeight());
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
            int iCeil = (int) Math.ceil(f10 / this.f67741f);
            int i11 = iCeil % 64;
            if (i11 != 0) {
                iCeil = (iCeil - i11) + 64;
            }
            float f11 = f10 / iCeil;
            float f12 = height2;
            int iCeil2 = (int) Math.ceil(f12 / f11);
            Bitmap bitmap = this.f67747x;
            if (bitmap == null || bitmap.getWidth() != iCeil || this.f67747x.getHeight() != iCeil2) {
                this.f67747x = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            }
            Canvas canvas2 = new Canvas(this.f67747x);
            canvas2.save();
            float f13 = f12 / iCeil2;
            canvas2.translate((-(iArr2[0] - iArr[0])) / f11, (-(iArr2[1] - iArr[1])) / f13);
            canvas2.scale(1.0f / f11, 1.0f / f13);
            Drawable drawable2 = this.f67743h;
            if (drawable2 != null) {
                drawable2.draw(canvas);
            }
            try {
                blurTarget.draw(canvas2);
            } catch (Exception unused) {
            }
            canvas2.restore();
            if (this.f67748y == null) {
                this.f67748y = new C20882g(blurView.getContext());
            }
            this.f67748y.m27444a(this.f67747x, this.f67745k);
            canvas.save();
            canvas.scale(f11, f13);
            canvas.drawBitmap(this.f67747x, 0.0f, 0.0f, this.f67748y.f67749a);
            canvas.restore();
            if (z10) {
                C20878c.m27439a(canvas, blurView.getContext(), blurView.getWidth(), blurView.getHeight());
            }
            if (i10 != 0) {
                canvas.drawColor(i10);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m27443g() {
        int[] iArr = this.f67737b;
        int i10 = iArr[0];
        int[] iArr2 = this.f67736a;
        float f10 = -(i10 - iArr2[0]);
        float f11 = -(iArr[1] - iArr2[1]);
        BlurView blurView = this.f67738c;
        float width = (blurView.getWidth() / 2.0f) - f10;
        RenderNode renderNode = this.f67740e;
        renderNode.setPivotX(width);
        renderNode.setPivotY((blurView.getHeight() / 2.0f) - f11);
        renderNode.setTranslationX(f10);
        renderNode.setTranslationY(f11);
        if (Build.VERSION.SDK_INT == 31) {
            m27442a();
        }
    }

    @Override // p781nh.InterfaceC20876a
    /* JADX INFO: renamed from: e */
    public final void mo3104e() {
    }
}
