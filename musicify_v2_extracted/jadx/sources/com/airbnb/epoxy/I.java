package com.airbnb.epoxy;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class I extends androidx.recyclerview.widget.p.d {
    @Override // androidx.recyclerview.widget.p.d
    public final boolean a(RecyclerView recyclerView, RecyclerView.D current, RecyclerView.D target) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.l.g(current, "current");
        kotlin.jvm.internal.l.g(target, "target");
        J j10 = (J) target;
        j10.s();
        return ((C) this).y(j10.f37401u);
    }

    @Override // androidx.recyclerview.widget.p.d
    public final RecyclerView.D b(RecyclerView.D selected, ArrayList dropTargets, int i10, int i11) {
        kotlin.jvm.internal.l.g(selected, "selected");
        kotlin.jvm.internal.l.g(dropTargets, "dropTargets");
        RecyclerView.D dB = super.b((J) selected, dropTargets, i10, i11);
        if (dB instanceof J) {
            return (J) dB;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void c(RecyclerView recyclerView, RecyclerView.D viewHolder) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        u(recyclerView, (J) viewHolder);
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void f(RecyclerView.D viewHolder) {
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
    }

    @Override // androidx.recyclerview.widget.p.d
    public final int g(RecyclerView recyclerView, RecyclerView.D viewHolder) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        J j10 = (J) viewHolder;
        C c10 = (C) this;
        j10.s();
        AbstractC3245w<?> abstractC3245w = j10.f37401u;
        if ((c10.f37365f == null && c10.f37366g == null && recyclerView.getTag(R.id.epoxy_touch_helper_selection_status) != null) || !c10.y(abstractC3245w)) {
            return 0;
        }
        j10.c();
        return c10.z();
    }

    @Override // androidx.recyclerview.widget.p.d
    public final float i(RecyclerView.D viewHolder) {
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        return v((J) viewHolder);
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void o(Canvas c10, RecyclerView recyclerView, RecyclerView.D viewHolder, float f10, float f11, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        w(c10, recyclerView, (J) viewHolder, f10, f11, i10, z10);
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void p(Canvas c10, RecyclerView recyclerView, RecyclerView.D viewHolder, float f10, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        kotlin.jvm.internal.l.e(viewHolder instanceof J ? (J) viewHolder : null, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
    }

    @Override // androidx.recyclerview.widget.p.d
    public final boolean q(RecyclerView recyclerView, RecyclerView.D viewHolder, RecyclerView.D d10) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        J j10 = (J) viewHolder;
        J j11 = (J) d10;
        C c10 = (C) this;
        r rVar = c10.f37363d;
        if (rVar == null) {
            throw new IllegalStateException("A controller must be provided in the constructor if dragging is enabled");
        }
        int iC = j10.c();
        int iC2 = j11.c();
        rVar.moveModel(iC, iC2);
        j10.s();
        AbstractC3245w<?> abstractC3245w = j10.f37401u;
        if (c10.y(abstractC3245w)) {
            c10.C(iC, iC2, j10.f33215a, abstractC3245w);
            return true;
        }
        throw new IllegalStateException("A model was dragged that is not a valid target: " + abstractC3245w.getClass());
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void r(RecyclerView recyclerView, RecyclerView.D viewHolder, int i10, RecyclerView.D d10, int i11, int i12, int i13) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        super.r(recyclerView, (J) viewHolder, i10, (J) d10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void s(RecyclerView.D d10, int i10) {
        J j10 = (J) d10;
        C c10 = (C) this;
        if (j10 == null) {
            J j11 = c10.f37365f;
            if (j11 != null) {
                j11.s();
                View view = c10.f37365f.f33215a;
                c10.A();
                c10.f37365f = null;
                return;
            }
            J j12 = c10.f37366g;
            if (j12 != null) {
                j12.s();
                View view2 = c10.f37366g.f33215a;
                c10.F();
                c10.f37366g = null;
                return;
            }
            return;
        }
        j10.s();
        AbstractC3245w<?> abstractC3245w = j10.f37401u;
        if (!c10.y(abstractC3245w)) {
            throw new IllegalStateException("A model was selected that is not a valid target: " + abstractC3245w.getClass());
        }
        View view3 = j10.f33215a;
        ((RecyclerView) view3.getParent()).setTag(R.id.epoxy_touch_helper_selection_status, Boolean.TRUE);
        if (i10 == 1) {
            c10.f37366g = j10;
            c10.G(abstractC3245w, view3, j10.c());
        } else if (i10 == 2) {
            c10.f37365f = j10;
            j10.c();
            c10.B();
        }
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void t(RecyclerView.D viewHolder, int i10) {
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        J j10 = (J) viewHolder;
        C c10 = (C) this;
        j10.s();
        AbstractC3245w<?> abstractC3245w = j10.f37401u;
        int iC = j10.c();
        if (c10.y(abstractC3245w)) {
            c10.D(iC, i10, j10.f33215a, abstractC3245w);
        } else {
            throw new IllegalStateException("A model was swiped that is not a valid target: " + abstractC3245w.getClass());
        }
    }

    public void u(RecyclerView recyclerView, J viewHolder) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        super.c(recyclerView, viewHolder);
    }

    public float v(J viewHolder) {
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        return 0.5f;
    }

    public void w(Canvas c10, RecyclerView recyclerView, J viewHolder, float f10, float f11, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        super.o(c10, recyclerView, viewHolder, f10, f11, i10, z10);
    }
}
