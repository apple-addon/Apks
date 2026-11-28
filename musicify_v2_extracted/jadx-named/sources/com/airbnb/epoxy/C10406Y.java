package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10085x;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.airbnb.epoxy.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10406Y extends AbstractC10467u {

    /* JADX INFO: renamed from: g */
    public static final C10398P f38027g = new C10398P();

    /* JADX INFO: renamed from: a */
    public final ViewGroup f38028a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<C10392J> f38029b;

    /* JADX INFO: renamed from: c */
    public final RecyclerView.C9419t f38030c;

    /* JADX INFO: renamed from: d */
    public ViewGroup f38031d;

    /* JADX INFO: renamed from: e */
    public Object f38032e;

    /* JADX INFO: renamed from: f */
    public C10376A f38033f;

    /* JADX INFO: renamed from: com.airbnb.epoxy.Y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static RecyclerView.C9419t m14909a(ViewParent viewParent) {
            RecyclerView.C9419t recycledViewPool = null;
            while (recycledViewPool == null) {
                if (viewParent instanceof RecyclerView) {
                    recycledViewPool = ((RecyclerView) viewParent).getRecycledViewPool();
                } else {
                    ViewParent parent = viewParent.getParent();
                    recycledViewPool = parent != null ? m14909a(parent) : new C10403V();
                }
            }
            return recycledViewPool;
        }
    }

    public C10406Y(ViewGroup modelGroupParent) {
        C19981l.m26525g(modelGroupParent, "modelGroupParent");
        this.f38028a = modelGroupParent;
        this.f38029b = new ArrayList<>(4);
        this.f38030c = a.m14909a(modelGroupParent);
    }

    /* JADX INFO: renamed from: b */
    public static void m14907b(ViewGroup viewGroup, ArrayList arrayList) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof ViewGroup) {
                m14907b((ViewGroup) childAt, arrayList);
            } else if (childAt instanceof ViewStub) {
                arrayList.add(new C10437n0(viewGroup, (ViewStub) childAt, i10));
            }
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10467u
    /* JADX INFO: renamed from: a */
    public final void mo2335a(View itemView) {
        Object obj;
        C19981l.m26525g(itemView, "itemView");
        if (!(itemView instanceof ViewGroup)) {
            throw new IllegalStateException("The layout provided to EpoxyModelGroup must be a ViewGroup");
        }
        ViewGroup viewGroup = (ViewGroup) itemView;
        View viewFindViewById = viewGroup.findViewById(R.id.epoxy_model_group_child_container);
        ViewGroup viewGroup2 = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        this.f38031d = viewGroup;
        if (viewGroup.getChildCount() != 0) {
            ViewGroup viewGroup3 = this.f38031d;
            if (viewGroup3 == null) {
                C19981l.m26531m("childContainer");
                throw null;
            }
            ArrayList arrayList = new ArrayList(4);
            m14907b(viewGroup3, arrayList);
            boolean zIsEmpty = arrayList.isEmpty();
            obj = arrayList;
            if (zIsEmpty) {
                throw new IllegalStateException("No view stubs found. If viewgroup is not empty it must contain ViewStubs.");
            }
        } else {
            obj = C10085x.f36819a;
        }
        this.f38032e = obj;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: c */
    public final void m14908c(int i10) {
        Object obj = this.f38032e;
        if (obj == null) {
            C19981l.m26531m("stubs");
            throw null;
        }
        if (((Collection) obj).isEmpty()) {
            ViewGroup viewGroup = this.f38031d;
            if (viewGroup == null) {
                C19981l.m26531m("childContainer");
                throw null;
            }
            viewGroup.removeViewAt(i10);
        } else {
            ?? r10 = this.f38032e;
            if (r10 == 0) {
                C19981l.m26531m("stubs");
                throw null;
            }
            C10437n0 c10437n0 = (C10437n0) r10.get(i10);
            c10437n0.m14961a();
            c10437n0.f38094a.addView(c10437n0.f38095b, c10437n0.f38096c);
        }
        C10392J c10392jRemove = this.f38029b.remove(i10);
        C19981l.m26524f(c10392jRemove, "viewHolders.removeAt(modelPosition)");
        C10392J c10392j = c10392jRemove;
        c10392j.m14895s();
        c10392j.f37987u.mo2337A(c10392j.m14897u());
        c10392j.f37987u = null;
        this.f38030c.mo13611d(c10392j);
    }
}
