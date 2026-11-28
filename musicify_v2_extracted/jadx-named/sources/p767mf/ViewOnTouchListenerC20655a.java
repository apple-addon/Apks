package p767mf;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: mf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ViewOnTouchListenerC20655a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final Dialog f67126a;

    /* JADX INFO: renamed from: b */
    public final int f67127b;

    /* JADX INFO: renamed from: c */
    public final int f67128c;

    public ViewOnTouchListenerC20655a(Dialog dialog, Rect rect) {
        this.f67126a = dialog;
        this.f67127b = rect.left;
        this.f67128c = rect.top;
        ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = viewFindViewById.getLeft() + this.f67127b;
        int width = viewFindViewById.getWidth() + left;
        int top = viewFindViewById.getTop() + this.f67128c;
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        view.performClick();
        return this.f67126a.onTouchEvent(motionEventObtain);
    }
}
