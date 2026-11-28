package p228kf;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.card.MaterialCardView;
import p207jf.d;
import p207jf.e;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a extends MaterialCardView implements e {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final d f62885L;

    public a(Context context) {
        this(context, null);
    }

    @Override // p207jf.e
    public final void a() {
        this.f62885L.getClass();
    }

    @Override // p207jf.e
    public final void b() {
        this.f62885L.getClass();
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
    public final void draw(Canvas canvas) {
        d dVar = this.f62885L;
        if (dVar != null) {
            dVar.a(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f62885L.f61191e;
    }

    @Override // p207jf.e
    public int getCircularRevealScrimColor() {
        return this.f62885L.f61189c.getColor();
    }

    @Override // p207jf.e
    public e.d getRevealInfo() {
        d dVar = this.f62885L;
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
        d dVar = this.f62885L;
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
        d dVar = this.f62885L;
        dVar.f61191e = drawable;
        dVar.f61188b.invalidate();
    }

    @Override // p207jf.e
    public void setCircularRevealScrimColor(int i10) {
        d dVar = this.f62885L;
        dVar.f61189c.setColor(i10);
        dVar.f61188b.invalidate();
    }

    @Override // p207jf.e
    public void setRevealInfo(e.d dVar) {
        this.f62885L.b(dVar);
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f62885L = new d(this);
    }
}
