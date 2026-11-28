package Y3;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, d.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j.a f26681c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GestureDetector f26683e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PointF f26679a = new PointF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f26680b = new PointF();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f26682d = 25.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile float f26684f = 3.1415927f;

    public k(Context context, j.a aVar) {
        this.f26681c = aVar;
        this.f26683e = new GestureDetector(context, this);
    }

    @Override // Y3.d.a
    public final void a(float f10, float[] fArr) {
        this.f26684f = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f26679a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x10 = (motionEvent2.getX() - this.f26679a.x) / this.f26682d;
        float y10 = motionEvent2.getY();
        PointF pointF = this.f26679a;
        float f12 = (y10 - pointF.y) / this.f26682d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d10 = this.f26684f;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        PointF pointF2 = this.f26680b;
        pointF2.x -= (fCos * x10) - (fSin * f12);
        float f13 = (fCos * f12) + (fSin * x10) + pointF2.y;
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f13));
        j.a aVar = this.f26681c;
        PointF pointF3 = this.f26680b;
        synchronized (aVar) {
            float f14 = pointF3.y;
            aVar.f26675g = f14;
            Matrix.setRotateM(aVar.f26673e, 0, -f14, (float) Math.cos(aVar.f26676h), (float) Math.sin(aVar.f26676h), 0.0f);
            Matrix.setRotateM(aVar.f26674f, 0, -pointF3.x, 0.0f, 1.0f, 0.0f);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return j.this.performClick();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f26683e.onTouchEvent(motionEvent);
    }
}
