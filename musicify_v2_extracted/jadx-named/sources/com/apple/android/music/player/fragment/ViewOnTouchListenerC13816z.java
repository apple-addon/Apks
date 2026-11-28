package com.apple.android.music.player.fragment;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.LinkedList;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnTouchListenerC13816z implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final int f48178a;

    /* JADX INFO: renamed from: b */
    public final LinkedList f48179b;

    /* JADX INFO: renamed from: c */
    public float f48180c;

    /* JADX INFO: renamed from: d */
    public boolean f48181d;

    /* JADX INFO: renamed from: e */
    public MotionEvent f48182e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ NewPlayerQueueViewFragment f48183f;

    public ViewOnTouchListenerC13816z(NewPlayerQueueViewFragment newPlayerQueueViewFragment) {
        this.f48183f = newPlayerQueueViewFragment;
        Context context = newPlayerQueueViewFragment.getContext();
        C19981l.m26522d(context);
        this.f48178a = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f48179b = new LinkedList();
        this.f48180c = -1.0f;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v9, MotionEvent event) {
        C19981l.m26525g(v9, "v");
        C19981l.m26525g(event, "event");
        if (!v9.isClickable()) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(event);
        this.f48182e = motionEventObtain;
        if (motionEventObtain != null) {
            motionEventObtain.offsetLocation(-event.getX(), 0.0f);
        }
        int action = event.getAction();
        LinkedList<MotionEvent> linkedList = this.f48179b;
        if (action == 0) {
            this.f48181d = false;
            linkedList.clear();
            this.f48180c = event.getY();
            linkedList.add(this.f48182e);
            return true;
        }
        NewPlayerQueueViewFragment newPlayerQueueViewFragment = this.f48183f;
        if (action == 1) {
            linkedList.clear();
            this.f48180c = -1.0f;
            if (this.f48181d) {
                newPlayerQueueViewFragment.getRecyclerView().dispatchTouchEvent(this.f48182e);
                MotionEvent motionEvent = this.f48182e;
                if (motionEvent != null) {
                    motionEvent.recycle();
                }
            } else {
                newPlayerQueueViewFragment.mo17330S1().performClick();
            }
            this.f48181d = false;
            return true;
        }
        if (action == 2) {
            if (!this.f48181d) {
                if (this.f48180c == -1.0f) {
                    this.f48180c = event.getY();
                } else {
                    this.f48181d = Math.abs(event.getY() - this.f48180c) > ((float) this.f48178a);
                }
                linkedList.add(this.f48182e);
            }
            if (this.f48181d) {
                if (!linkedList.isEmpty()) {
                    for (MotionEvent motionEvent2 : linkedList) {
                        newPlayerQueueViewFragment.getRecyclerView().dispatchTouchEvent(motionEvent2);
                        C19981l.m26522d(motionEvent2);
                        motionEvent2.recycle();
                    }
                    linkedList.clear();
                    return true;
                }
                newPlayerQueueViewFragment.getRecyclerView().dispatchTouchEvent(this.f48182e);
                MotionEvent motionEvent3 = this.f48182e;
                if (motionEvent3 != null) {
                    motionEvent3.recycle();
                }
            }
        }
        return true;
    }
}
