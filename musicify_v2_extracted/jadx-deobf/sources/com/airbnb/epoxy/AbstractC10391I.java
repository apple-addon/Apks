package com.airbnb.epoxy;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.airbnb.epoxy.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10391I extends C9447p.d {
    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: a */
    public final boolean mo13767a(RecyclerView recyclerView, RecyclerView.AbstractC9399D current, RecyclerView.AbstractC9399D target) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(current, "current");
        C19981l.m26525g(target, "target");
        C10392J c10392j = (C10392J) target;
        c10392j.m14895s();
        return ((AbstractC10378C) this).mo3719y(c10392j.f37987u);
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: b */
    public final RecyclerView.AbstractC9399D mo13768b(RecyclerView.AbstractC9399D selected, ArrayList dropTargets, int i10, int i11) {
        C19981l.m26525g(selected, "selected");
        C19981l.m26525g(dropTargets, "dropTargets");
        RecyclerView.AbstractC9399D abstractC9399DMo13768b = super.mo13768b((C10392J) selected, dropTargets, i10, i11);
        if (abstractC9399DMo13768b instanceof C10392J) {
            return (C10392J) abstractC9399DMo13768b;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: c */
    public final void mo13769c(RecyclerView recyclerView, RecyclerView.AbstractC9399D viewHolder) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(viewHolder, "viewHolder");
        mo14880u(recyclerView, (C10392J) viewHolder);
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: f */
    public final void mo13770f(RecyclerView.AbstractC9399D viewHolder) {
        C19981l.m26525g(viewHolder, "viewHolder");
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: g */
    public final int mo3723g(RecyclerView recyclerView, RecyclerView.AbstractC9399D viewHolder) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(viewHolder, "viewHolder");
        C10392J c10392j = (C10392J) viewHolder;
        AbstractC10378C abstractC10378C = (AbstractC10378C) this;
        c10392j.m14895s();
        AbstractC10469w<?> abstractC10469w = c10392j.f37987u;
        if ((abstractC10378C.f37949f == null && abstractC10378C.f37950g == null && recyclerView.getTag(R.id.epoxy_touch_helper_selection_status) != null) || !abstractC10378C.mo3719y(abstractC10469w)) {
            return 0;
        }
        c10392j.m13514c();
        return abstractC10378C.mo3720z();
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: i */
    public final float mo13771i(RecyclerView.AbstractC9399D viewHolder) {
        C19981l.m26525g(viewHolder, "viewHolder");
        return mo3717v((C10392J) viewHolder);
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: o */
    public final void mo3724o(Canvas c10, RecyclerView recyclerView, RecyclerView.AbstractC9399D viewHolder, float f10, float f11, int i10, boolean z10) {
        C19981l.m26525g(c10, "c");
        C19981l.m26525g(viewHolder, "viewHolder");
        mo14881w(c10, recyclerView, (C10392J) viewHolder, f10, f11, i10, z10);
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: p */
    public final void mo13775p(Canvas c10, RecyclerView recyclerView, RecyclerView.AbstractC9399D viewHolder, float f10, int i10, boolean z10) {
        C19981l.m26525g(c10, "c");
        C19981l.m26525g(viewHolder, "viewHolder");
        C19981l.m26523e(viewHolder instanceof C10392J ? (C10392J) viewHolder : null, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: q */
    public final boolean mo3725q(RecyclerView recyclerView, RecyclerView.AbstractC9399D viewHolder, RecyclerView.AbstractC9399D abstractC9399D) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(viewHolder, "viewHolder");
        C10392J c10392j = (C10392J) viewHolder;
        C10392J c10392j2 = (C10392J) abstractC9399D;
        AbstractC10378C abstractC10378C = (AbstractC10378C) this;
        AbstractC10449r abstractC10449r = abstractC10378C.f37947d;
        if (abstractC10449r == null) {
            throw new IllegalStateException("A controller must be provided in the constructor if dragging is enabled");
        }
        int iM13514c = c10392j.m13514c();
        int iM13514c2 = c10392j2.m13514c();
        abstractC10449r.moveModel(iM13514c, iM13514c2);
        c10392j.m14895s();
        AbstractC10469w<?> abstractC10469w = c10392j.f37987u;
        if (abstractC10378C.mo3719y(abstractC10469w)) {
            abstractC10378C.mo14879C(iM13514c, iM13514c2, c10392j.f33718a, abstractC10469w);
            return true;
        }
        throw new IllegalStateException("A model was dragged that is not a valid target: " + abstractC10469w.getClass());
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: r */
    public final void mo13776r(RecyclerView recyclerView, RecyclerView.AbstractC9399D viewHolder, int i10, RecyclerView.AbstractC9399D abstractC9399D, int i11, int i12, int i13) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(viewHolder, "viewHolder");
        super.mo13776r(recyclerView, (C10392J) viewHolder, i10, (C10392J) abstractC9399D, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: s */
    public final void mo13777s(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        C10392J c10392j = (C10392J) abstractC9399D;
        AbstractC10378C abstractC10378C = (AbstractC10378C) this;
        if (c10392j == null) {
            C10392J c10392j2 = abstractC10378C.f37949f;
            if (c10392j2 != null) {
                c10392j2.m14895s();
                View view = abstractC10378C.f37949f.f33718a;
                abstractC10378C.mo14877A();
                abstractC10378C.f37949f = null;
                return;
            }
            C10392J c10392j3 = abstractC10378C.f37950g;
            if (c10392j3 != null) {
                c10392j3.m14895s();
                View view2 = abstractC10378C.f37950g.f33718a;
                abstractC10378C.mo3713F();
                abstractC10378C.f37950g = null;
                return;
            }
            return;
        }
        c10392j.m14895s();
        AbstractC10469w<?> abstractC10469w = c10392j.f37987u;
        if (!abstractC10378C.mo3719y(abstractC10469w)) {
            throw new IllegalStateException("A model was selected that is not a valid target: " + abstractC10469w.getClass());
        }
        View view3 = c10392j.f33718a;
        ((RecyclerView) view3.getParent()).setTag(R.id.epoxy_touch_helper_selection_status, Boolean.TRUE);
        if (i10 == 1) {
            abstractC10378C.f37950g = c10392j;
            abstractC10378C.mo3714G(abstractC10469w, view3, c10392j.m13514c());
        } else if (i10 == 2) {
            abstractC10378C.f37949f = c10392j;
            c10392j.m13514c();
            abstractC10378C.mo14878B();
        }
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: t */
    public final void mo3726t(RecyclerView.AbstractC9399D viewHolder, int i10) {
        C19981l.m26525g(viewHolder, "viewHolder");
        C10392J c10392j = (C10392J) viewHolder;
        AbstractC10378C abstractC10378C = (AbstractC10378C) this;
        c10392j.m14895s();
        AbstractC10469w<?> abstractC10469w = c10392j.f37987u;
        int iM13514c = c10392j.m13514c();
        if (abstractC10378C.mo3719y(abstractC10469w)) {
            abstractC10378C.mo3711D(iM13514c, i10, c10392j.f33718a, abstractC10469w);
        } else {
            throw new IllegalStateException("A model was swiped that is not a valid target: " + abstractC10469w.getClass());
        }
    }

    /* JADX INFO: renamed from: u */
    public void mo14880u(RecyclerView recyclerView, C10392J viewHolder) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(viewHolder, "viewHolder");
        super.mo13769c(recyclerView, viewHolder);
    }

    /* JADX INFO: renamed from: v */
    public float mo3717v(C10392J viewHolder) {
        C19981l.m26525g(viewHolder, "viewHolder");
        return 0.5f;
    }

    /* JADX INFO: renamed from: w */
    public void mo14881w(Canvas c10, RecyclerView recyclerView, C10392J viewHolder, float f10, float f11, int i10, boolean z10) {
        C19981l.m26525g(c10, "c");
        C19981l.m26525g(viewHolder, "viewHolder");
        super.mo3724o(c10, recyclerView, viewHolder, f10, f11, i10, z10);
    }
}
