package eightbitlab.com.blurview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import p286nh.a;
import p286nh.d;
import p286nh.f;
import p286nh.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BlurView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f57346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f57348c;

    public BlurView(Context context) {
        super(context);
        this.f57346a = new H1.a(8);
        this.f57348c = true;
        a(null, 0);
    }

    public final void a(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p145gd.a.f58722a, i10, 0);
        this.f57347b = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final a b(BlurTarget blurTarget) {
        boolean z10 = BlurTarget.f57344b;
        g gVar = z10 ? null : new g(getContext());
        this.f57346a.destroy();
        if (z10) {
            this.f57346a = new f(this, blurTarget, this.f57347b);
        } else {
            this.f57346a = new d(this, blurTarget, this.f57347b, gVar);
        }
        return this.f57346a;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.f57346a.f(canvas)) {
            super.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isHardwareAccelerated()) {
            this.f57346a.b(this.f57348c);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f57346a.b(false);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f57346a.e();
    }

    @Override // android.view.View
    public void setRotation(float f10) {
        super.setRotation(f10);
        a aVar = this.f57346a;
        if (aVar instanceof f) {
            ((f) aVar).f66081e.setRotationZ(-f10);
        }
    }

    public BlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57346a = new H1.a(8);
        this.f57348c = true;
        a(attributeSet, 0);
    }

    public BlurView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f57346a = new H1.a(8);
        this.f57348c = true;
        a(attributeSet, i10);
    }
}
