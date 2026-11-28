package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.airbnb.epoxy.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10437n0 {

    /* JADX INFO: renamed from: a */
    public final ViewGroup f38094a;

    /* JADX INFO: renamed from: b */
    public final ViewStub f38095b;

    /* JADX INFO: renamed from: c */
    public final int f38096c;

    public C10437n0(ViewGroup viewGroup, ViewStub viewStub, int i10) {
        C19981l.m26525g(viewStub, "viewStub");
        this.f38094a = viewGroup;
        this.f38095b = viewStub;
        this.f38096c = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m14961a() {
        ViewGroup viewGroup = this.f38094a;
        int i10 = this.f38096c;
        View childAt = viewGroup.getChildAt(i10);
        if (childAt != null) {
            viewGroup.removeView(childAt);
        } else {
            throw new IllegalStateException("No view exists at position " + i10);
        }
    }
}
