package p207jf;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f61187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f61188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f61189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e.d f61190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f61191e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void c(Canvas canvas);

        boolean d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(a aVar) {
        this.f61187a = (FrameLayout) aVar;
        View view = (View) aVar;
        this.f61188b = view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.f61189c = paint;
        paint.setColor(0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.widget.FrameLayout, jf.d$a] */
    public final void a(Canvas canvas) {
        Canvas canvas2;
        e.d dVar = this.f61190d;
        boolean z10 = dVar == null || dVar.f61198c == Float.MAX_VALUE;
        Paint paint = this.f61189c;
        ?? r10 = this.f61187a;
        View view = this.f61188b;
        if (z10) {
            r10.c(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, view.getWidth(), view.getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        } else {
            r10.c(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, view.getWidth(), view.getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        }
        Drawable drawable = this.f61191e;
        if (drawable == null || this.f61190d == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        float fWidth = this.f61190d.f61196a - (bounds.width() / 2.0f);
        float fHeight = this.f61190d.f61197b - (bounds.height() / 2.0f);
        canvas2.translate(fWidth, fHeight);
        this.f61191e.draw(canvas2);
        canvas2.translate(-fWidth, -fHeight);
    }

    public final void b(e.d dVar) {
        View view = this.f61188b;
        if (dVar == null) {
            this.f61190d = null;
        } else {
            e.d dVar2 = this.f61190d;
            if (dVar2 == null) {
                this.f61190d = new e.d(dVar);
            } else {
                float f10 = dVar.f61196a;
                float f11 = dVar.f61197b;
                float f12 = dVar.f61198c;
                dVar2.f61196a = f10;
                dVar2.f61197b = f11;
                dVar2.f61198c = f12;
            }
            if (dVar.f61198c + 1.0E-4f >= C5335f0.q(dVar.f61196a, dVar.f61197b, view.getWidth(), view.getHeight())) {
                this.f61190d.f61198c = Float.MAX_VALUE;
            }
        }
        view.invalidate();
    }
}
