package p716jf;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import la.C20236f0;

/* JADX INFO: renamed from: jf.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19540d {

    /* JADX INFO: renamed from: a */
    public final FrameLayout f62776a;

    /* JADX INFO: renamed from: b */
    public final View f62777b;

    /* JADX INFO: renamed from: c */
    public final Paint f62778c;

    /* JADX INFO: renamed from: d */
    public InterfaceC19541e.d f62779d;

    /* JADX INFO: renamed from: e */
    public Drawable f62780e;

    /* JADX INFO: renamed from: jf.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: c */
        void mo25907c(Canvas canvas);

        /* JADX INFO: renamed from: d */
        boolean mo25908d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19540d(a aVar) {
        this.f62776a = (FrameLayout) aVar;
        View view = (View) aVar;
        this.f62777b = view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.f62778c = paint;
        paint.setColor(0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.widget.FrameLayout, jf.d$a] */
    /* JADX INFO: renamed from: a */
    public final void m25909a(Canvas canvas) {
        Canvas canvas2;
        InterfaceC19541e.d dVar = this.f62779d;
        boolean z10 = dVar == null || dVar.f62787c == Float.MAX_VALUE;
        Paint paint = this.f62778c;
        ?? r10 = this.f62776a;
        View view = this.f62777b;
        if (z10) {
            r10.mo25907c(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, view.getWidth(), view.getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        } else {
            r10.mo25907c(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, view.getWidth(), view.getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        }
        Drawable drawable = this.f62780e;
        if (drawable == null || this.f62779d == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        float fWidth = this.f62779d.f62785a - (bounds.width() / 2.0f);
        float fHeight = this.f62779d.f62786b - (bounds.height() / 2.0f);
        canvas2.translate(fWidth, fHeight);
        this.f62780e.draw(canvas2);
        canvas2.translate(-fWidth, -fHeight);
    }

    /* JADX INFO: renamed from: b */
    public final void m25910b(InterfaceC19541e.d dVar) {
        View view = this.f62777b;
        if (dVar == null) {
            this.f62779d = null;
        } else {
            InterfaceC19541e.d dVar2 = this.f62779d;
            if (dVar2 == null) {
                this.f62779d = new InterfaceC19541e.d(dVar);
            } else {
                float f10 = dVar.f62785a;
                float f11 = dVar.f62786b;
                float f12 = dVar.f62787c;
                dVar2.f62785a = f10;
                dVar2.f62786b = f11;
                dVar2.f62787c = f12;
            }
            if (dVar.f62787c + 1.0E-4f >= C20236f0.m26735q(dVar.f62785a, dVar.f62786b, view.getWidth(), view.getHeight())) {
                this.f62779d.f62787c = Float.MAX_VALUE;
            }
        }
        view.invalidate();
    }
}
