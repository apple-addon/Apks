package eightbitlab.com.blurview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import gd.C18719a;
import p152H1.C1865a;
import p781nh.C20879d;
import p781nh.C20881f;
import p781nh.C20882g;
import p781nh.InterfaceC20876a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BlurView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public InterfaceC20876a f58867a;

    /* JADX INFO: renamed from: b */
    public int f58868b;

    /* JADX INFO: renamed from: c */
    public final boolean f58869c;

    public BlurView(Context context) {
        super(context);
        this.f58867a = new C1865a(8);
        this.f58869c = true;
        m24334a(null, 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m24334a(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C18719a.f60279a, i10, 0);
        this.f58868b = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC20876a m24335b(BlurTarget blurTarget) {
        boolean z10 = BlurTarget.f58865b;
        C20882g c20882g = z10 ? null : new C20882g(getContext());
        this.f58867a.destroy();
        if (z10) {
            this.f58867a = new C20881f(this, blurTarget, this.f58868b);
        } else {
            this.f58867a = new C20879d(this, blurTarget, this.f58868b, c20882g);
        }
        return this.f58867a;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.f58867a.mo3105f(canvas)) {
            super.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isHardwareAccelerated()) {
            this.f58867a.mo3101b(this.f58869c);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f58867a.mo3101b(false);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f58867a.mo3104e();
    }

    @Override // android.view.View
    public void setRotation(float f10) {
        super.setRotation(f10);
        InterfaceC20876a interfaceC20876a = this.f58867a;
        if (interfaceC20876a instanceof C20881f) {
            ((C20881f) interfaceC20876a).f67740e.setRotationZ(-f10);
        }
    }

    public BlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f58867a = new C1865a(8);
        this.f58869c = true;
        m24334a(attributeSet, 0);
    }

    public BlurView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f58867a = new C1865a(8);
        this.f58869c = true;
        m24334a(attributeSet, i10);
    }
}
