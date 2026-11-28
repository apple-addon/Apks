package com.apple.android.music.player.fragment;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnTouchListenerC3932z implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedList f46905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f46906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f46907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MotionEvent f46908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NewPlayerQueueViewFragment f46909f;

    public ViewOnTouchListenerC3932z(NewPlayerQueueViewFragment newPlayerQueueViewFragment) {
        this.f46909f = newPlayerQueueViewFragment;
        Context context = newPlayerQueueViewFragment.getContext();
        kotlin.jvm.internal.l.d(context);
        this.f46904a = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f46905b = new LinkedList();
        this.f46906c = -1.0f;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v9, MotionEvent event) {
        kotlin.jvm.internal.l.g(v9, "v");
        kotlin.jvm.internal.l.g(event, "event");
        if (!v9.isClickable()) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(event);
        this.f46908e = motionEventObtain;
        if (motionEventObtain != null) {
            motionEventObtain.offsetLocation(-event.getX(), 0.0f);
        }
        int action = event.getAction();
        LinkedList<MotionEvent> linkedList = this.f46905b;
        if (action == 0) {
            this.f46907d = false;
            linkedList.clear();
            this.f46906c = event.getY();
            linkedList.add(this.f46908e);
            return true;
        }
        NewPlayerQueueViewFragment newPlayerQueueViewFragment = this.f46909f;
        if (action == 1) {
            linkedList.clear();
            this.f46906c = -1.0f;
            if (this.f46907d) {
                newPlayerQueueViewFragment.getRecyclerView().dispatchTouchEvent(this.f46908e);
                MotionEvent motionEvent = this.f46908e;
                if (motionEvent != null) {
                    motionEvent.recycle();
                }
            } else {
                newPlayerQueueViewFragment.S1().performClick();
            }
            this.f46907d = false;
            return true;
        }
        if (action == 2) {
            if (!this.f46907d) {
                if (this.f46906c == -1.0f) {
                    this.f46906c = event.getY();
                } else {
                    this.f46907d = Math.abs(event.getY() - this.f46906c) > ((float) this.f46904a);
                }
                linkedList.add(this.f46908e);
            }
            if (this.f46907d) {
                if (!linkedList.isEmpty()) {
                    for (MotionEvent motionEvent2 : linkedList) {
                        newPlayerQueueViewFragment.getRecyclerView().dispatchTouchEvent(motionEvent2);
                        kotlin.jvm.internal.l.d(motionEvent2);
                        motionEvent2.recycle();
                    }
                    linkedList.clear();
                    return true;
                }
                newPlayerQueueViewFragment.getRecyclerView().dispatchTouchEvent(this.f46908e);
                MotionEvent motionEvent3 = this.f46908e;
                if (motionEvent3 != null) {
                    motionEvent3.recycle();
                }
            }
        }
        return true;
    }
}
