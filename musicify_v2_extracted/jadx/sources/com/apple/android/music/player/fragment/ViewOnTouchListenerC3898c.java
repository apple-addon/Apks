package com.apple.android.music.player.fragment;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnTouchListenerC3898c implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedList f46732b = new LinkedList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f46733c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f46734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f46735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MotionEvent f46736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final GestureDetector f46737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractC3902e f46738h;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            ViewOnTouchListenerC3898c viewOnTouchListenerC3898c = ViewOnTouchListenerC3898c.this;
            viewOnTouchListenerC3898c.f46735e = true;
            LinkedList<MotionEvent> linkedList = viewOnTouchListenerC3898c.f46732b;
            boolean zIsEmpty = linkedList.isEmpty();
            AbstractC3902e abstractC3902e = viewOnTouchListenerC3898c.f46738h;
            if (zIsEmpty) {
                if (viewOnTouchListenerC3898c.f46736f != null) {
                    abstractC3902e.getRecyclerView().dispatchTouchEvent(viewOnTouchListenerC3898c.f46736f);
                    viewOnTouchListenerC3898c.f46736f.recycle();
                    viewOnTouchListenerC3898c.f46736f = null;
                    return;
                }
                return;
            }
            for (MotionEvent motionEvent2 : linkedList) {
                abstractC3902e.getRecyclerView().dispatchTouchEvent(motionEvent2);
                motionEvent2.recycle();
            }
            linkedList.clear();
        }
    }

    public ViewOnTouchListenerC3898c(AbstractC3902e abstractC3902e) {
        this.f46738h = abstractC3902e;
        this.f46731a = ViewConfiguration.get(abstractC3902e.getContext()).getScaledTouchSlop();
        this.f46737g = new GestureDetector(abstractC3902e.getContext(), new a());
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (!view.isClickable()) {
            return false;
        }
        this.f46736f = MotionEvent.obtain(motionEvent);
        this.f46737g.onTouchEvent(motionEvent);
        int[] iArr = new int[2];
        AbstractC3902e abstractC3902e = this.f46738h;
        abstractC3902e.T1().getLocationOnScreen(iArr);
        int i10 = iArr[1];
        abstractC3902e.getRecyclerView().getLocationOnScreen(iArr);
        this.f46736f.offsetLocation(0.0f, i10 - iArr[1]);
        int action = motionEvent.getAction();
        LinkedList<MotionEvent> linkedList = this.f46732b;
        if (action == 0) {
            this.f46734d = false;
            this.f46735e = false;
            linkedList.clear();
            this.f46733c = motionEvent.getY();
            linkedList.add(this.f46736f);
            this.f46736f = null;
            return true;
        }
        if (action == 1) {
            linkedList.clear();
            this.f46733c = -1.0f;
            if (!this.f46734d && !this.f46735e) {
                abstractC3902e.T1().performClick();
            } else if (this.f46736f != null) {
                abstractC3902e.getRecyclerView().dispatchTouchEvent(this.f46736f);
                this.f46736f.recycle();
                this.f46736f = null;
            }
            this.f46734d = false;
            this.f46735e = false;
            return true;
        }
        if (action == 2) {
            if (!this.f46734d) {
                if (this.f46733c != -1.0f) {
                    this.f46734d = Math.abs(motionEvent.getY() - this.f46733c) > ((float) this.f46731a);
                } else {
                    this.f46733c = motionEvent.getY();
                }
                linkedList.add(this.f46736f);
                this.f46736f = null;
            }
            if (this.f46734d) {
                if (!linkedList.isEmpty()) {
                    for (MotionEvent motionEvent2 : linkedList) {
                        abstractC3902e.getRecyclerView().dispatchTouchEvent(motionEvent2);
                        motionEvent2.recycle();
                    }
                    linkedList.clear();
                    return true;
                }
                if (this.f46736f != null) {
                    abstractC3902e.getRecyclerView().dispatchTouchEvent(this.f46736f);
                    this.f46736f.recycle();
                    this.f46736f = null;
                }
            }
        }
        return true;
    }
}
