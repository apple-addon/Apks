package p501Y3;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: Y3.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC7915k extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, C7908d.a {

    /* JADX INFO: renamed from: c */
    public final C7914j.a f27042c;

    /* JADX INFO: renamed from: e */
    public final GestureDetector f27044e;

    /* JADX INFO: renamed from: a */
    public final PointF f27040a = new PointF();

    /* JADX INFO: renamed from: b */
    public final PointF f27041b = new PointF();

    /* JADX INFO: renamed from: d */
    public final float f27043d = 25.0f;

    /* JADX INFO: renamed from: f */
    public volatile float f27045f = 3.1415927f;

    public ViewOnTouchListenerC7915k(Context context, C7914j.a aVar) {
        this.f27042c = aVar;
        this.f27044e = new GestureDetector(context, this);
    }

    @Override // p501Y3.C7908d.a
    /* JADX INFO: renamed from: a */
    public final void mo10371a(float f10, float[] fArr) {
        this.f27045f = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f27040a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x10 = (motionEvent2.getX() - this.f27040a.x) / this.f27043d;
        float y10 = motionEvent2.getY();
        PointF pointF = this.f27040a;
        float f12 = (y10 - pointF.y) / this.f27043d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d10 = this.f27045f;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        PointF pointF2 = this.f27041b;
        pointF2.x -= (fCos * x10) - (fSin * f12);
        float f13 = (fCos * f12) + (fSin * x10) + pointF2.y;
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f13));
        C7914j.a aVar = this.f27042c;
        PointF pointF3 = this.f27041b;
        synchronized (aVar) {
            float f14 = pointF3.y;
            aVar.f27035g = f14;
            Matrix.setRotateM(aVar.f27033e, 0, -f14, (float) Math.cos(aVar.f27036h), (float) Math.sin(aVar.f27036h), 0.0f);
            Matrix.setRotateM(aVar.f27034f, 0, -pointF3.x, 0.0f, 1.0f, 0.0f);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return C7914j.this.performClick();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f27044e.onTouchEvent(motionEvent);
    }
}
