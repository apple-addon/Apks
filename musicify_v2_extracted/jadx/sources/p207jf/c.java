package p207jf;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c extends FrameLayout implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f61186a;

    public c(Context context) {
        this(context, null);
    }

    @Override // p207jf.e
    public final void a() {
        this.f61186a.getClass();
    }

    @Override // p207jf.e
    public final void b() {
        this.f61186a.getClass();
    }

    @Override // jf.d.a
    public final void c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // jf.d.a
    public final boolean d() {
        return super.isOpaque();
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public final void draw(Canvas canvas) {
        d dVar = this.f61186a;
        if (dVar != null) {
            dVar.a(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f61186a.f61191e;
    }

    @Override // p207jf.e
    public int getCircularRevealScrimColor() {
        return this.f61186a.f61189c.getColor();
    }

    @Override // p207jf.e
    public e.d getRevealInfo() {
        d dVar = this.f61186a;
        e.d dVar2 = dVar.f61190d;
        if (dVar2 == null) {
            return null;
        }
        e.d dVar3 = new e.d(dVar2);
        if (dVar3.f61198c == Float.MAX_VALUE) {
            float f10 = dVar3.f61196a;
            float f11 = dVar3.f61197b;
            View view = dVar.f61188b;
            dVar3.f61198c = C5335f0.q(f10, f11, view.getWidth(), view.getHeight());
        }
        return dVar3;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [android.widget.FrameLayout, jf.d$a] */
    @Override // android.view.View
    public final boolean isOpaque() {
        d dVar = this.f61186a;
        if (dVar == null) {
            return super.isOpaque();
        }
        if (!dVar.f61187a.d()) {
            return false;
        }
        e.d dVar2 = dVar.f61190d;
        return dVar2 == null || dVar2.f61198c == Float.MAX_VALUE;
    }

    @Override // p207jf.e
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        d dVar = this.f61186a;
        dVar.f61191e = drawable;
        dVar.f61188b.invalidate();
    }

    @Override // p207jf.e
    public void setCircularRevealScrimColor(int i10) {
        d dVar = this.f61186a;
        dVar.f61189c.setColor(i10);
        dVar.f61188b.invalidate();
    }

    @Override // p207jf.e
    public void setRevealInfo(e.d dVar) {
        this.f61186a.b(dVar);
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f61186a = new d(this);
    }
}
