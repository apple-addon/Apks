package p266mf;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dialog f65470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f65471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65472c;

    public a(Dialog dialog, Rect rect) {
        this.f65470a = dialog;
        this.f65471b = rect.left;
        this.f65472c = rect.top;
        ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = viewFindViewById.getLeft() + this.f65471b;
        int width = viewFindViewById.getWidth() + left;
        int top = viewFindViewById.getTop() + this.f65472c;
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        view.performClick();
        return this.f65470a.onTouchEvent(motionEventObtain);
    }
}
