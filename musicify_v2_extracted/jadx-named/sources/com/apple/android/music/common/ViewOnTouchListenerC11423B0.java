package com.apple.android.music.common;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.apple.android.music.common.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnTouchListenerC11423B0 implements View.OnTouchListener {

    /* JADX INFO: renamed from: g */
    public static int f41519g;

    /* JADX INFO: renamed from: a */
    public RecyclerView f41520a;

    /* JADX INFO: renamed from: b */
    public View f41521b;

    /* JADX INFO: renamed from: c */
    public boolean f41522c;

    /* JADX INFO: renamed from: d */
    public boolean f41523d;

    /* JADX INFO: renamed from: e */
    public float f41524e;

    /* JADX INFO: renamed from: f */
    public float f41525f;

    /* JADX INFO: renamed from: a */
    public final void m15742a(View view, MotionEvent motionEvent) {
        if (view != null) {
            RecyclerView recyclerView = this.f41520a;
            int scrollX = recyclerView.getScrollX() - view.getLeft();
            int scrollY = recyclerView.getScrollY() - view.getTop();
            motionEvent.offsetLocation(scrollX, scrollY);
            view.dispatchTouchEvent(motionEvent);
            motionEvent.offsetLocation(-scrollX, -scrollY);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View view2;
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f41524e = x10;
            this.f41525f = y10;
            this.f41523d = false;
            this.f41522c = false;
            View viewM13446E = this.f41520a.m13446E(motionEvent.getX(), motionEvent.getY());
            this.f41521b = viewM13446E;
            m15742a(viewM13446E, MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 3, this.f41524e, this.f41525f, motionEvent.getMetaState()));
            m15742a(this.f41521b, motionEvent);
        } else if (action == 1) {
            view2 = this.f41521b;
            if (view2 != null && (this.f41522c || !this.f41523d)) {
                m15742a(view2, motionEvent);
            }
        } else if (action != 2) {
            if (action == 3) {
                view2 = this.f41521b;
                if (view2 != null) {
                    m15742a(view2, motionEvent);
                }
            }
        } else if (this.f41521b != null) {
            if (!this.f41523d) {
                if (Math.abs(x10 - this.f41524e) > f41519g) {
                    this.f41522c = true;
                    this.f41523d = true;
                }
                if (Math.abs(y10 - this.f41525f) > f41519g) {
                    this.f41522c = false;
                    this.f41523d = true;
                    m15742a(this.f41521b, MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 3, this.f41524e, this.f41525f, motionEvent.getMetaState()));
                }
            }
            if (this.f41522c) {
                m15742a(this.f41521b, motionEvent);
            }
        }
        return this.f41521b != null && this.f41522c;
    }
}
