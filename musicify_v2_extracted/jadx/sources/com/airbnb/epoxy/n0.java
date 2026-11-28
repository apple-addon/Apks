package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f37506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewStub f37507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37508c;

    public n0(ViewGroup viewGroup, ViewStub viewStub, int i10) {
        kotlin.jvm.internal.l.g(viewStub, "viewStub");
        this.f37506a = viewGroup;
        this.f37507b = viewStub;
        this.f37508c = i10;
    }

    public final void a() {
        ViewGroup viewGroup = this.f37506a;
        int i10 = this.f37508c;
        View childAt = viewGroup.getChildAt(i10);
        if (childAt != null) {
            viewGroup.removeView(childAt);
        } else {
            throw new IllegalStateException("No view exists at position " + i10);
        }
    }
}
