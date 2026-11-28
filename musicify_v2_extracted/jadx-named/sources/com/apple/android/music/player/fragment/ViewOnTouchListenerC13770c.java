package com.apple.android.music.player.fragment;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnTouchListenerC13770c implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final int f48003a;

    /* JADX INFO: renamed from: b */
    public final LinkedList f48004b = new LinkedList();

    /* JADX INFO: renamed from: c */
    public float f48005c = -1.0f;

    /* JADX INFO: renamed from: d */
    public boolean f48006d;

    /* JADX INFO: renamed from: e */
    public boolean f48007e;

    /* JADX INFO: renamed from: f */
    public MotionEvent f48008f;

    /* JADX INFO: renamed from: g */
    public final GestureDetector f48009g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC13774e f48010h;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            ViewOnTouchListenerC13770c viewOnTouchListenerC13770c = ViewOnTouchListenerC13770c.this;
            viewOnTouchListenerC13770c.f48007e = true;
            LinkedList<MotionEvent> linkedList = viewOnTouchListenerC13770c.f48004b;
            boolean zIsEmpty = linkedList.isEmpty();
            AbstractC13774e abstractC13774e = viewOnTouchListenerC13770c.f48010h;
            if (zIsEmpty) {
                if (viewOnTouchListenerC13770c.f48008f != null) {
                    abstractC13774e.getRecyclerView().dispatchTouchEvent(viewOnTouchListenerC13770c.f48008f);
                    viewOnTouchListenerC13770c.f48008f.recycle();
                    viewOnTouchListenerC13770c.f48008f = null;
                    return;
                }
                return;
            }
            for (MotionEvent motionEvent2 : linkedList) {
                abstractC13774e.getRecyclerView().dispatchTouchEvent(motionEvent2);
                motionEvent2.recycle();
            }
            linkedList.clear();
        }
    }

    public ViewOnTouchListenerC13770c(AbstractC13774e abstractC13774e) {
        this.f48010h = abstractC13774e;
        this.f48003a = ViewConfiguration.get(abstractC13774e.getContext()).getScaledTouchSlop();
        this.f48009g = new GestureDetector(abstractC13774e.getContext(), new a());
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (!view.isClickable()) {
            return false;
        }
        this.f48008f = MotionEvent.obtain(motionEvent);
        this.f48009g.onTouchEvent(motionEvent);
        int[] iArr = new int[2];
        AbstractC13774e abstractC13774e = this.f48010h;
        abstractC13774e.mo17331T1().getLocationOnScreen(iArr);
        int i10 = iArr[1];
        abstractC13774e.getRecyclerView().getLocationOnScreen(iArr);
        this.f48008f.offsetLocation(0.0f, i10 - iArr[1]);
        int action = motionEvent.getAction();
        LinkedList<MotionEvent> linkedList = this.f48004b;
        if (action == 0) {
            this.f48006d = false;
            this.f48007e = false;
            linkedList.clear();
            this.f48005c = motionEvent.getY();
            linkedList.add(this.f48008f);
            this.f48008f = null;
            return true;
        }
        if (action == 1) {
            linkedList.clear();
            this.f48005c = -1.0f;
            if (!this.f48006d && !this.f48007e) {
                abstractC13774e.mo17331T1().performClick();
            } else if (this.f48008f != null) {
                abstractC13774e.getRecyclerView().dispatchTouchEvent(this.f48008f);
                this.f48008f.recycle();
                this.f48008f = null;
            }
            this.f48006d = false;
            this.f48007e = false;
            return true;
        }
        if (action == 2) {
            if (!this.f48006d) {
                if (this.f48005c != -1.0f) {
                    this.f48006d = Math.abs(motionEvent.getY() - this.f48005c) > ((float) this.f48003a);
                } else {
                    this.f48005c = motionEvent.getY();
                }
                linkedList.add(this.f48008f);
                this.f48008f = null;
            }
            if (this.f48006d) {
                if (!linkedList.isEmpty()) {
                    for (MotionEvent motionEvent2 : linkedList) {
                        abstractC13774e.getRecyclerView().dispatchTouchEvent(motionEvent2);
                        motionEvent2.recycle();
                    }
                    linkedList.clear();
                    return true;
                }
                if (this.f48008f != null) {
                    abstractC13774e.getRecyclerView().dispatchTouchEvent(this.f48008f);
                    this.f48008f.recycle();
                    this.f48008f = null;
                }
            }
        }
        return true;
    }
}
