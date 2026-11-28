package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y extends AbstractC3243u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final P f37439g = new P();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f37440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<J> f37441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecyclerView.t f37442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewGroup f37443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f37444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public A f37445f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static RecyclerView.t a(ViewParent viewParent) {
            RecyclerView.t recycledViewPool = null;
            while (recycledViewPool == null) {
                if (viewParent instanceof RecyclerView) {
                    recycledViewPool = ((RecyclerView) viewParent).getRecycledViewPool();
                } else {
                    ViewParent parent = viewParent.getParent();
                    recycledViewPool = parent != null ? a(parent) : new V();
                }
            }
            return recycledViewPool;
        }
    }

    public Y(ViewGroup modelGroupParent) {
        kotlin.jvm.internal.l.g(modelGroupParent, "modelGroupParent");
        this.f37440a = modelGroupParent;
        this.f37441b = new ArrayList<>(4);
        this.f37442c = a.a(modelGroupParent);
    }

    public static void b(ViewGroup viewGroup, ArrayList arrayList) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof ViewGroup) {
                b((ViewGroup) childAt, arrayList);
            } else if (childAt instanceof ViewStub) {
                arrayList.add(new n0(viewGroup, (ViewStub) childAt, i10));
            }
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3243u
    public final void a(View itemView) {
        Object obj;
        kotlin.jvm.internal.l.g(itemView, "itemView");
        if (!(itemView instanceof ViewGroup)) {
            throw new IllegalStateException("The layout provided to EpoxyModelGroup must be a ViewGroup");
        }
        ViewGroup viewGroup = (ViewGroup) itemView;
        View viewFindViewById = viewGroup.findViewById(R.id.epoxy_model_group_child_container);
        ViewGroup viewGroup2 = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        this.f37443d = viewGroup;
        if (viewGroup.getChildCount() != 0) {
            ViewGroup viewGroup3 = this.f37443d;
            if (viewGroup3 == null) {
                kotlin.jvm.internal.l.m("childContainer");
                throw null;
            }
            ArrayList arrayList = new ArrayList(4);
            b(viewGroup3, arrayList);
            boolean zIsEmpty = arrayList.isEmpty();
            obj = arrayList;
            if (zIsEmpty) {
                throw new IllegalStateException("No view stubs found. If viewgroup is not empty it must contain ViewStubs.");
            }
        } else {
            obj = p042bi.x.f36258a;
        }
        this.f37444e = obj;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, java.util.List] */
    public final void c(int i10) {
        Object obj = this.f37444e;
        if (obj == null) {
            kotlin.jvm.internal.l.m("stubs");
            throw null;
        }
        if (((Collection) obj).isEmpty()) {
            ViewGroup viewGroup = this.f37443d;
            if (viewGroup == null) {
                kotlin.jvm.internal.l.m("childContainer");
                throw null;
            }
            viewGroup.removeViewAt(i10);
        } else {
            ?? r10 = this.f37444e;
            if (r10 == 0) {
                kotlin.jvm.internal.l.m("stubs");
                throw null;
            }
            n0 n0Var = (n0) r10.get(i10);
            n0Var.a();
            n0Var.f37506a.addView(n0Var.f37507b, n0Var.f37508c);
        }
        J jRemove = this.f37441b.remove(i10);
        kotlin.jvm.internal.l.f(jRemove, "viewHolders.removeAt(modelPosition)");
        J j10 = jRemove;
        j10.s();
        j10.f37401u.A(j10.u());
        j10.f37401u = null;
        this.f37442c.d(j10);
    }
}
