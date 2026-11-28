package com.google.android.material.timepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements android.view.View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.GestureDetector f55345a;

    public d(android.view.GestureDetector r1) {
            r0 = this;
            r0.<init>()
            r0.f55345a = r1
            return
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(android.view.View r1, android.view.MotionEvent r2) {
            r0 = this;
            android.widget.Checkable r1 = (android.widget.Checkable) r1
            boolean r1 = r1.isChecked()
            if (r1 == 0) goto Lf
            android.view.GestureDetector r0 = r0.f55345a
            boolean r0 = r0.onTouchEvent(r2)
            return r0
        Lf:
            r0 = 0
            return r0
    }
}
