package p781nh;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.renderscript.Allocation;
import android.view.ViewTreeObserver;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;

/* JADX INFO: renamed from: nh.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20879d implements InterfaceC20876a {

    /* JADX INFO: renamed from: a */
    public final C20882g f67722a;

    /* JADX INFO: renamed from: b */
    public C20877b f67723b;

    /* JADX INFO: renamed from: c */
    public Bitmap f67724c;

    /* JADX INFO: renamed from: d */
    public final BlurView f67725d;

    /* JADX INFO: renamed from: e */
    public final int f67726e;

    /* JADX INFO: renamed from: f */
    public final BlurTarget f67727f;

    /* JADX INFO: renamed from: g */
    public final int[] f67728g = new int[2];

    /* JADX INFO: renamed from: h */
    public final int[] f67729h = new int[2];

    /* JADX INFO: renamed from: j */
    public final a f67730j = new a();

    /* JADX INFO: renamed from: k */
    public boolean f67731k;

    /* JADX INFO: renamed from: l */
    public Drawable f67732l;

    /* JADX INFO: renamed from: nh.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            C20879d.this.m27441g();
            return true;
        }
    }

    public C20879d(BlurView blurView, BlurTarget blurTarget, int i10, C20882g c20882g) {
        this.f67727f = blurTarget;
        this.f67725d = blurView;
        this.f67726e = i10;
        this.f67722a = c20882g;
        m27440a(blurView.getMeasuredWidth(), blurView.getMeasuredHeight());
    }

    /* JADX INFO: renamed from: a */
    public final void m27440a(int i10, int i11) {
        mo3101b(true);
        float f10 = i11;
        int iCeil = (int) Math.ceil(f10 / 4.0f);
        BlurView blurView = this.f67725d;
        if (iCeil != 0) {
            float f11 = i10;
            double d10 = f11 / 4.0f;
            if (((int) Math.ceil(d10)) != 0) {
                blurView.setWillNotDraw(false);
                int iCeil2 = (int) Math.ceil(d10);
                int i12 = iCeil2 % 64;
                if (i12 != 0) {
                    iCeil2 = (iCeil2 - i12) + 64;
                }
                int iCeil3 = (int) Math.ceil(f10 / (f11 / iCeil2));
                this.f67722a.getClass();
                this.f67724c = Bitmap.createBitmap(iCeil2, iCeil3, Bitmap.Config.ARGB_8888);
                this.f67723b = new C20877b(this.f67724c);
                this.f67731k = true;
                m27441g();
                return;
            }
        }
        blurView.setWillNotDraw(true);
    }

    @Override // p781nh.InterfaceC20876a
    /* JADX INFO: renamed from: b */
    public final InterfaceC20876a mo3101b(boolean z10) {
        BlurTarget blurTarget = this.f67727f;
        ViewTreeObserver viewTreeObserver = blurTarget.getViewTreeObserver();
        a aVar = this.f67730j;
        viewTreeObserver.removeOnPreDrawListener(aVar);
        BlurView blurView = this.f67725d;
        blurView.getViewTreeObserver().removeOnPreDrawListener(aVar);
        if (z10) {
            blurTarget.getViewTreeObserver().addOnPreDrawListener(aVar);
            if (blurTarget.getWindowId() != blurView.getWindowId()) {
                blurView.getViewTreeObserver().addOnPreDrawListener(aVar);
            }
        }
        return this;
    }

    @Override // p781nh.InterfaceC20876a
    /* JADX INFO: renamed from: d */
    public final InterfaceC20876a mo3103d(Drawable drawable) {
        this.f67732l = drawable;
        return this;
    }

    @Override // p781nh.InterfaceC20876a
    public final void destroy() {
        mo3101b(false);
        C20882g c20882g = this.f67722a;
        c20882g.f67751c.destroy();
        c20882g.f67750b.destroy();
        Allocation allocation = c20882g.f67752d;
        if (allocation != null) {
            allocation.destroy();
        }
        this.f67731k = false;
    }

    @Override // p781nh.InterfaceC20876a
    /* JADX INFO: renamed from: e */
    public final void mo3104e() {
        BlurView blurView = this.f67725d;
        m27440a(blurView.getMeasuredWidth(), blurView.getMeasuredHeight());
    }

    @Override // p781nh.InterfaceC20876a
    /* JADX INFO: renamed from: f */
    public final boolean mo3105f(Canvas canvas) {
        if (!this.f67731k) {
            return true;
        }
        if (canvas instanceof C20877b) {
            return false;
        }
        BlurView blurView = this.f67725d;
        float height = blurView.getHeight() / this.f67724c.getHeight();
        float width = blurView.getWidth() / this.f67724c.getWidth();
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, blurView.getWidth(), blurView.getHeight());
        canvas.save();
        canvas.scale(width, height);
        canvas.drawBitmap(this.f67724c, 0.0f, 0.0f, this.f67722a.f67749a);
        canvas.restore();
        C20878c.m27439a(canvas, blurView.getContext(), blurView.getWidth(), blurView.getHeight());
        int i10 = this.f67726e;
        if (i10 != 0) {
            canvas.drawColor(i10);
        }
        canvas.restore();
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m27441g() {
        if (this.f67731k) {
            Drawable drawable = this.f67732l;
            if (drawable == null) {
                this.f67724c.eraseColor(0);
            } else {
                drawable.draw(this.f67723b);
            }
            this.f67723b.save();
            int[] iArr = this.f67728g;
            BlurTarget blurTarget = this.f67727f;
            blurTarget.getLocationOnScreen(iArr);
            BlurView blurView = this.f67725d;
            int[] iArr2 = this.f67729h;
            blurView.getLocationOnScreen(iArr2);
            int i10 = iArr2[0] - iArr[0];
            int i11 = iArr2[1] - iArr[1];
            float height = blurView.getHeight() / this.f67724c.getHeight();
            float width = blurView.getWidth() / this.f67724c.getWidth();
            this.f67723b.translate((-i10) / width, (-i11) / height);
            this.f67723b.scale(1.0f / width, 1.0f / height);
            try {
                blurTarget.draw(this.f67723b);
            } catch (Exception unused) {
            }
            this.f67723b.restore();
            Bitmap bitmap = this.f67724c;
            C20882g c20882g = this.f67722a;
            c20882g.m27444a(bitmap, 16.0f);
            this.f67724c = bitmap;
            c20882g.getClass();
        }
    }

    @Override // p781nh.InterfaceC20876a
    /* JADX INFO: renamed from: c */
    public final InterfaceC20876a mo3102c() {
        return this;
    }
}
