package p286nh;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.renderscript.Allocation;
import android.view.ViewTreeObserver;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements p286nh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f66064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f66065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f66066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BlurView f66067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f66068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BlurTarget f66069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f66070g = new int[2];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f66071h = new int[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f66072j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f66073k;
    public Drawable l;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            d.this.g();
            return true;
        }
    }

    public d(BlurView blurView, BlurTarget blurTarget, int i10, g gVar) {
        this.f66069f = blurTarget;
        this.f66067d = blurView;
        this.f66068e = i10;
        this.f66064a = gVar;
        a(blurView.getMeasuredWidth(), blurView.getMeasuredHeight());
    }

    public final void a(int i10, int i11) {
        b(true);
        float f10 = i11;
        int iCeil = (int) Math.ceil(f10 / 4.0f);
        BlurView blurView = this.f66067d;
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
                this.f66064a.getClass();
                this.f66066c = Bitmap.createBitmap(iCeil2, iCeil3, Bitmap.Config.ARGB_8888);
                this.f66065b = new b(this.f66066c);
                this.f66073k = true;
                g();
                return;
            }
        }
        blurView.setWillNotDraw(true);
    }

    @Override // p286nh.a
    public final p286nh.a b(boolean z10) {
        BlurTarget blurTarget = this.f66069f;
        ViewTreeObserver viewTreeObserver = blurTarget.getViewTreeObserver();
        a aVar = this.f66072j;
        viewTreeObserver.removeOnPreDrawListener(aVar);
        BlurView blurView = this.f66067d;
        blurView.getViewTreeObserver().removeOnPreDrawListener(aVar);
        if (z10) {
            blurTarget.getViewTreeObserver().addOnPreDrawListener(aVar);
            if (blurTarget.getWindowId() != blurView.getWindowId()) {
                blurView.getViewTreeObserver().addOnPreDrawListener(aVar);
            }
        }
        return this;
    }

    @Override // p286nh.a
    public final p286nh.a d(Drawable drawable) {
        this.l = drawable;
        return this;
    }

    @Override // p286nh.a
    public final void destroy() {
        b(false);
        g gVar = this.f66064a;
        gVar.f66091c.destroy();
        gVar.f66090b.destroy();
        Allocation allocation = gVar.f66092d;
        if (allocation != null) {
            allocation.destroy();
        }
        this.f66073k = false;
    }

    @Override // p286nh.a
    public final void e() {
        BlurView blurView = this.f66067d;
        a(blurView.getMeasuredWidth(), blurView.getMeasuredHeight());
    }

    @Override // p286nh.a
    public final boolean f(Canvas canvas) {
        if (!this.f66073k) {
            return true;
        }
        if (canvas instanceof b) {
            return false;
        }
        BlurView blurView = this.f66067d;
        float height = blurView.getHeight() / this.f66066c.getHeight();
        float width = blurView.getWidth() / this.f66066c.getWidth();
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, blurView.getWidth(), blurView.getHeight());
        canvas.save();
        canvas.scale(width, height);
        canvas.drawBitmap(this.f66066c, 0.0f, 0.0f, this.f66064a.f66089a);
        canvas.restore();
        c.a(canvas, blurView.getContext(), blurView.getWidth(), blurView.getHeight());
        int i10 = this.f66068e;
        if (i10 != 0) {
            canvas.drawColor(i10);
        }
        canvas.restore();
        return true;
    }

    public final void g() {
        if (this.f66073k) {
            Drawable drawable = this.l;
            if (drawable == null) {
                this.f66066c.eraseColor(0);
            } else {
                drawable.draw(this.f66065b);
            }
            this.f66065b.save();
            int[] iArr = this.f66070g;
            BlurTarget blurTarget = this.f66069f;
            blurTarget.getLocationOnScreen(iArr);
            BlurView blurView = this.f66067d;
            int[] iArr2 = this.f66071h;
            blurView.getLocationOnScreen(iArr2);
            int i10 = iArr2[0] - iArr[0];
            int i11 = iArr2[1] - iArr[1];
            float height = blurView.getHeight() / this.f66066c.getHeight();
            float width = blurView.getWidth() / this.f66066c.getWidth();
            this.f66065b.translate((-i10) / width, (-i11) / height);
            this.f66065b.scale(1.0f / width, 1.0f / height);
            try {
                blurTarget.draw(this.f66065b);
            } catch (Exception unused) {
            }
            this.f66065b.restore();
            Bitmap bitmap = this.f66066c;
            g gVar = this.f66064a;
            gVar.a(bitmap, 16.0f);
            this.f66066c = bitmap;
            gVar.getClass();
        }
    }

    @Override // p286nh.a
    public final p286nh.a c() {
        return this;
    }
}
