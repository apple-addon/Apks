package com.airbnb.epoxy;

import J3.C1334e;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class A extends D<Y> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f37362k;
    public final boolean l;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements b {
        @Override // com.airbnb.epoxy.A.b
        public final void a(AbstractC3245w abstractC3245w, J j10, int i10) {
            abstractC3245w.u(j10.u());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(AbstractC3245w abstractC3245w, J j10, int i10);
    }

    public A(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean z10 = false;
        this.l = false;
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException("Models cannot be empty");
        }
        this.f37362k = arrayList2;
        t();
        this.f37593b = R.layout.latest_release_top_songs_model_group;
        o(((AbstractC3245w) arrayList2.get(0)).f37592a);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((AbstractC3245w) it.next()).y()) {
                z10 = true;
                break;
            }
        }
        this.l = z10;
    }

    public static void J(J j10, AbstractC3245w abstractC3245w) {
        abstractC3245w.getClass();
        j10.f33215a.setVisibility(0);
    }

    public static void M(Y y10) {
        if (y10.f37445f == null) {
            throw new IllegalStateException("Group is not bound");
        }
        ArrayList<J> arrayList = y10.f37441b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            y10.c(arrayList.size() - 1);
        }
        y10.f37445f = null;
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void A(Object obj) {
        M((Y) obj);
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: C */
    public final void i(AbstractC3243u abstractC3243u) {
        K((Y) abstractC3243u, new C3246x());
    }

    @Override // com.airbnb.epoxy.D
    public final AbstractC3243u D(ViewGroup viewGroup) {
        return new Y(viewGroup);
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: F */
    public final void v(AbstractC3243u abstractC3243u) {
        K((Y) abstractC3243u, new B());
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ void A(AbstractC3243u abstractC3243u) {
        M((Y) abstractC3243u);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:64:0x0110  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object, java.util.List] */
    public final void K(Y y10, b bVar) {
        ViewGroup viewGroup;
        int iA;
        RecyclerView.D dB;
        J j10;
        View view;
        int inflatedId;
        ViewGroup viewGroup2;
        ArrayList arrayList;
        int size;
        int size2;
        y10.getClass();
        A a10 = y10.f37445f;
        ArrayList arrayList2 = this.f37362k;
        ArrayList<J> arrayList3 = y10.f37441b;
        if (a10 != this) {
            if (a10 != null) {
                ArrayList arrayList4 = a10.f37362k;
                if (arrayList4.size() > arrayList2.size() && (size2 = arrayList2.size()) <= (size = arrayList4.size() - 1)) {
                    while (true) {
                        y10.c(size);
                        if (size == size2) {
                            break;
                        } else {
                            size--;
                        }
                    }
                }
            }
            y10.f37445f = this;
            int size3 = arrayList2.size();
            Object obj = y10.f37444e;
            if (obj == null) {
                kotlin.jvm.internal.l.m("stubs");
                throw null;
            }
            if (!((Collection) obj).isEmpty()) {
                ?? r10 = y10.f37444e;
                if (r10 == 0) {
                    kotlin.jvm.internal.l.m("stubs");
                    throw null;
                }
                if (r10.size() < size3) {
                    StringBuilder sbC = C1334e.c(size3, "Insufficient view stubs for EpoxyModelGroup. ", " models were provided but only ");
                    ?? r11 = y10.f37444e;
                    if (r11 == 0) {
                        kotlin.jvm.internal.l.m("stubs");
                        throw null;
                    }
                    sbC.append(r11.size());
                    sbC.append(" view stubs exist.");
                    throw new IllegalStateException(sbC.toString());
                }
            }
            arrayList3.ensureCapacity(size3);
            for (int i10 = 0; i10 < size3; i10++) {
                AbstractC3245w<?> model = (AbstractC3245w) arrayList2.get(i10);
                AbstractC3245w abstractC3245w = (a10 == null || (arrayList = a10.f37362k) == null) ? null : (AbstractC3245w) p042bi.v.e0(i10, arrayList);
                ?? r12 = y10.f37444e;
                if (r12 == 0) {
                    kotlin.jvm.internal.l.m("stubs");
                    throw null;
                }
                n0 n0Var = (n0) p042bi.v.e0(i10, r12);
                if (n0Var != null) {
                    viewGroup = n0Var.f37506a;
                } else {
                    viewGroup = y10.f37443d;
                    if (viewGroup == null) {
                        kotlin.jvm.internal.l.m("childContainer");
                        throw null;
                    }
                }
                if (abstractC3245w == null) {
                    kotlin.jvm.internal.l.f(model, "model");
                    iA = o0.a(model);
                    dB = y10.f37442c.b(iA);
                    if (dB instanceof J) {
                        j10 = (J) dB;
                    } else {
                        j10 = null;
                    }
                    if (j10 == null) {
                        P p8 = Y.f37439g;
                        p8.getClass();
                        ViewGroup modelGroupParent = y10.f37440a;
                        kotlin.jvm.internal.l.g(modelGroupParent, "modelGroupParent");
                        p8.f37435d = model;
                        p8.f37436e = modelGroupParent;
                        J jC = p8.c(viewGroup, iA);
                        p8.f37435d = null;
                        p8.f37436e = null;
                        j10 = jC;
                    }
                    view = j10.f33215a;
                    if (n0Var == null) {
                        viewGroup2 = y10.f37443d;
                        if (viewGroup2 != null) {
                            kotlin.jvm.internal.l.m("childContainer");
                            throw null;
                        }
                        viewGroup2.addView(view, i10);
                    } else {
                        kotlin.jvm.internal.l.f(view, "holder.itemView");
                        n0Var.a();
                        ViewStub viewStub = n0Var.f37507b;
                        inflatedId = viewStub.getInflatedId();
                        if (inflatedId != -1) {
                            view.setId(inflatedId);
                        }
                        n0Var.f37506a.addView(view, n0Var.f37508c, viewStub.getLayoutParams());
                    }
                    arrayList3.add(i10, j10);
                } else if (o0.a(abstractC3245w) == o0.a(model)) {
                    continue;
                } else {
                    y10.c(i10);
                    kotlin.jvm.internal.l.f(model, "model");
                    iA = o0.a(model);
                    dB = y10.f37442c.b(iA);
                    if (dB instanceof J) {
                        j10 = (J) dB;
                    } else {
                        j10 = null;
                    }
                    if (j10 == null) {
                        P p10 = Y.f37439g;
                        p10.getClass();
                        ViewGroup modelGroupParent2 = y10.f37440a;
                        kotlin.jvm.internal.l.g(modelGroupParent2, "modelGroupParent");
                        p10.f37435d = model;
                        p10.f37436e = modelGroupParent2;
                        J jC2 = p10.c(viewGroup, iA);
                        p10.f37435d = null;
                        p10.f37436e = null;
                        j10 = jC2;
                    }
                    view = j10.f33215a;
                    if (n0Var == null) {
                        viewGroup2 = y10.f37443d;
                        if (viewGroup2 != null) {
                            kotlin.jvm.internal.l.m("childContainer");
                            throw null;
                        }
                        viewGroup2.addView(view, i10);
                    } else {
                        kotlin.jvm.internal.l.f(view, "holder.itemView");
                        n0Var.a();
                        ViewStub viewStub2 = n0Var.f37507b;
                        inflatedId = viewStub2.getInflatedId();
                        if (inflatedId != -1) {
                            view.setId(inflatedId);
                        }
                        n0Var.f37506a.addView(view, n0Var.f37508c, viewStub2.getLayoutParams());
                    }
                    arrayList3.add(i10, j10);
                }
            }
        }
        int size4 = arrayList2.size();
        for (int i11 = 0; i11 < size4; i11++) {
            bVar.a((AbstractC3245w) arrayList2.get(i11), arrayList3.get(i11), i11);
        }
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final void u(Y y10) {
        K(y10, new a());
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof A) && super.equals(obj)) {
            return this.f37362k.equals(((A) obj).f37362k);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: f */
    public final void h(AbstractC3243u abstractC3243u, AbstractC3245w abstractC3245w) {
        Y y10 = (Y) abstractC3243u;
        if (abstractC3245w instanceof A) {
            K(y10, new C3248z((A) abstractC3245w));
        } else {
            K(y10, new C3246x());
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void g(AbstractC3243u abstractC3243u, List list) {
        K((Y) abstractC3243u, new C3247y());
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void h(AbstractC3245w abstractC3245w, Object obj) {
        Y y10 = (Y) obj;
        if (abstractC3245w instanceof A) {
            K(y10, new C3248z((A) abstractC3245w));
        } else {
            K(y10, new C3246x());
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        return this.f37362k.hashCode() + (super.hashCode() * 31);
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void i(Object obj) {
        K((Y) obj, new C3246x());
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void j(List list, Object obj) {
        K((Y) obj, new C3247y());
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        throw new UnsupportedOperationException("You should set a layout with layout(...) instead of using this.");
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public int m(int i10, int i11, int i12) {
        return ((AbstractC3245w) this.f37362k.get(0)).z(i10, i11, i12);
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void v(Object obj) {
        K((Y) obj, new B());
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final boolean y() {
        return this.l;
    }

    public A() {
        this.l = false;
        this.f37362k = new ArrayList();
        this.l = false;
    }
}
