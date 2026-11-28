package com.apple.android.music.common;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B0 implements View.OnTouchListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f40336g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f40337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f40338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f40339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f40340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f40341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f40342f;

    public final void a(View view, MotionEvent motionEvent) {
        if (view != null) {
            RecyclerView recyclerView = this.f40337a;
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
            this.f40341e = x10;
            this.f40342f = y10;
            this.f40340d = false;
            this.f40339c = false;
            View viewE = this.f40337a.E(motionEvent.getX(), motionEvent.getY());
            this.f40338b = viewE;
            a(viewE, MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 3, this.f40341e, this.f40342f, motionEvent.getMetaState()));
            a(this.f40338b, motionEvent);
        } else if (action == 1) {
            view2 = this.f40338b;
            if (view2 != null && (this.f40339c || !this.f40340d)) {
                a(view2, motionEvent);
            }
        } else if (action != 2) {
            if (action == 3) {
                view2 = this.f40338b;
                if (view2 != null) {
                    a(view2, motionEvent);
                }
            }
        } else if (this.f40338b != null) {
            if (!this.f40340d) {
                if (Math.abs(x10 - this.f40341e) > f40336g) {
                    this.f40339c = true;
                    this.f40340d = true;
                }
                if (Math.abs(y10 - this.f40342f) > f40336g) {
                    this.f40339c = false;
                    this.f40340d = true;
                    a(this.f40338b, MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 3, this.f40341e, this.f40342f, motionEvent.getMetaState()));
                }
            }
            if (this.f40339c) {
                a(this.f40338b, motionEvent);
            }
        }
        return this.f40338b != null && this.f40339c;
    }
}
