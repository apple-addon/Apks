package p737kf;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.card.MaterialCardView;
import la.C20236f0;
import p716jf.C19540d;
import p716jf.InterfaceC19541e;

/* JADX INFO: renamed from: kf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C19939a extends MaterialCardView implements InterfaceC19541e {

    /* JADX INFO: renamed from: L */
    public final C19540d f64501L;

    public C19939a(Context context) {
        this(context, null);
    }

    @Override // p716jf.InterfaceC19541e
    /* JADX INFO: renamed from: a */
    public final void mo25905a() {
        this.f64501L.getClass();
    }

    @Override // p716jf.InterfaceC19541e
    /* JADX INFO: renamed from: b */
    public final void mo25906b() {
        this.f64501L.getClass();
    }

    @Override // p716jf.C19540d.a
    /* JADX INFO: renamed from: c */
    public final void mo25907c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // p716jf.C19540d.a
    /* JADX INFO: renamed from: d */
    public final boolean mo25908d() {
        return super.isOpaque();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        C19540d c19540d = this.f64501L;
        if (c19540d != null) {
            c19540d.m25909a(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f64501L.f62780e;
    }

    @Override // p716jf.InterfaceC19541e
    public int getCircularRevealScrimColor() {
        return this.f64501L.f62778c.getColor();
    }

    @Override // p716jf.InterfaceC19541e
    public InterfaceC19541e.d getRevealInfo() {
        C19540d c19540d = this.f64501L;
        InterfaceC19541e.d dVar = c19540d.f62779d;
        if (dVar == null) {
            return null;
        }
        InterfaceC19541e.d dVar2 = new InterfaceC19541e.d(dVar);
        if (dVar2.f62787c == Float.MAX_VALUE) {
            float f10 = dVar2.f62785a;
            float f11 = dVar2.f62786b;
            View view = c19540d.f62777b;
            dVar2.f62787c = C20236f0.m26735q(f10, f11, view.getWidth(), view.getHeight());
        }
        return dVar2;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [android.widget.FrameLayout, jf.d$a] */
    @Override // android.view.View
    public final boolean isOpaque() {
        C19540d c19540d = this.f64501L;
        if (c19540d == null) {
            return super.isOpaque();
        }
        if (!c19540d.f62776a.mo25908d()) {
            return false;
        }
        InterfaceC19541e.d dVar = c19540d.f62779d;
        return dVar == null || dVar.f62787c == Float.MAX_VALUE;
    }

    @Override // p716jf.InterfaceC19541e
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        C19540d c19540d = this.f64501L;
        c19540d.f62780e = drawable;
        c19540d.f62777b.invalidate();
    }

    @Override // p716jf.InterfaceC19541e
    public void setCircularRevealScrimColor(int i10) {
        C19540d c19540d = this.f64501L;
        c19540d.f62778c.setColor(i10);
        c19540d.f62777b.invalidate();
    }

    @Override // p716jf.InterfaceC19541e
    public void setRevealInfo(InterfaceC19541e.d dVar) {
        this.f64501L.m25910b(dVar);
    }

    public C19939a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64501L = new C19540d(this);
    }
}
