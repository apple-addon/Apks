package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10083v;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.airbnb.epoxy.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C10376A extends AbstractC10382D<C10406Y> {

    /* JADX INFO: renamed from: k */
    public final ArrayList f37945k;

    /* JADX INFO: renamed from: l */
    public final boolean f37946l;

    /* JADX INFO: renamed from: com.airbnb.epoxy.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements b {
        @Override // com.airbnb.epoxy.C10376A.b
        /* JADX INFO: renamed from: a */
        public final void mo14876a(AbstractC10469w abstractC10469w, C10392J c10392j, int i10) {
            abstractC10469w.mo2366u(c10392j.m14897u());
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.A$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo14876a(AbstractC10469w abstractC10469w, C10392J c10392j, int i10);
    }

    public C10376A(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean z10 = false;
        this.f37946l = false;
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException("Models cannot be empty");
        }
        this.f37945k = arrayList2;
        m14991t();
        this.f38182b = R.layout.latest_release_top_songs_model_group;
        mo2346o(((AbstractC10469w) arrayList2.get(0)).f38181a);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((AbstractC10469w) it.next()).mo14695y()) {
                z10 = true;
                break;
            }
        }
        this.f37946l = z10;
    }

    /* JADX INFO: renamed from: J */
    public static void m14871J(C10392J c10392j, AbstractC10469w abstractC10469w) {
        abstractC10469w.getClass();
        c10392j.f33718a.setVisibility(0);
    }

    /* JADX INFO: renamed from: M */
    public static void m14872M(C10406Y c10406y) {
        if (c10406y.f38033f == null) {
            throw new IllegalStateException("Group is not bound");
        }
        ArrayList<C10392J> arrayList = c10406y.f38029b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            c10406y.m14908c(arrayList.size() - 1);
        }
        c10406y.f38033f = null;
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: A */
    public final /* bridge */ /* synthetic */ void mo2337A(Object obj) {
        m14872M((C10406Y) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: C */
    public final void mo2334i(AbstractC10467u abstractC10467u) {
        m14873K((C10406Y) abstractC10467u, new C10470x());
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: D */
    public final AbstractC10467u mo2338D(ViewGroup viewGroup) {
        return new C10406Y(viewGroup);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: F */
    public final void mo10216v(AbstractC10467u abstractC10467u) {
        m14873K((C10406Y) abstractC10467u, new C10377B());
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ void mo2337A(AbstractC10467u abstractC10467u) {
        m14872M((C10406Y) abstractC10467u);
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
    /* JADX INFO: renamed from: K */
    public final void m14873K(C10406Y c10406y, b bVar) {
        ViewGroup viewGroup;
        int iM14963a;
        RecyclerView.AbstractC9399D abstractC9399DMo13609b;
        C10392J c10392j;
        View view;
        int inflatedId;
        ViewGroup viewGroup2;
        ArrayList arrayList;
        int size;
        int size2;
        c10406y.getClass();
        C10376A c10376a = c10406y.f38033f;
        ArrayList arrayList2 = this.f37945k;
        ArrayList<C10392J> arrayList3 = c10406y.f38029b;
        if (c10376a != this) {
            if (c10376a != null) {
                ArrayList arrayList4 = c10376a.f37945k;
                if (arrayList4.size() > arrayList2.size() && (size2 = arrayList2.size()) <= (size = arrayList4.size() - 1)) {
                    while (true) {
                        c10406y.m14908c(size);
                        if (size == size2) {
                            break;
                        } else {
                            size--;
                        }
                    }
                }
            }
            c10406y.f38033f = this;
            int size3 = arrayList2.size();
            Object obj = c10406y.f38032e;
            if (obj == null) {
                C19981l.m26531m("stubs");
                throw null;
            }
            if (!((Collection) obj).isEmpty()) {
                ?? r10 = c10406y.f38032e;
                if (r10 == 0) {
                    C19981l.m26531m("stubs");
                    throw null;
                }
                if (r10.size() < size3) {
                    StringBuilder sbM3981c = C2495e.m3981c(size3, "Insufficient view stubs for EpoxyModelGroup. ", " models were provided but only ");
                    ?? r11 = c10406y.f38032e;
                    if (r11 == 0) {
                        C19981l.m26531m("stubs");
                        throw null;
                    }
                    sbM3981c.append(r11.size());
                    sbM3981c.append(" view stubs exist.");
                    throw new IllegalStateException(sbM3981c.toString());
                }
            }
            arrayList3.ensureCapacity(size3);
            for (int i10 = 0; i10 < size3; i10++) {
                AbstractC10469w<?> model = (AbstractC10469w) arrayList2.get(i10);
                AbstractC10469w abstractC10469w = (c10376a == null || (arrayList = c10376a.f37945k) == null) ? null : (AbstractC10469w) C10083v.m14449e0(i10, arrayList);
                ?? r12 = c10406y.f38032e;
                if (r12 == 0) {
                    C19981l.m26531m("stubs");
                    throw null;
                }
                C10437n0 c10437n0 = (C10437n0) C10083v.m14449e0(i10, r12);
                if (c10437n0 != null) {
                    viewGroup = c10437n0.f38094a;
                } else {
                    viewGroup = c10406y.f38031d;
                    if (viewGroup == null) {
                        C19981l.m26531m("childContainer");
                        throw null;
                    }
                }
                if (abstractC10469w == null) {
                    C19981l.m26524f(model, "model");
                    iM14963a = C10439o0.m14963a(model);
                    abstractC9399DMo13609b = c10406y.f38030c.mo13609b(iM14963a);
                    if (abstractC9399DMo13609b instanceof C10392J) {
                        c10392j = (C10392J) abstractC9399DMo13609b;
                    } else {
                        c10392j = null;
                    }
                    if (c10392j == null) {
                        C10398P c10398p = C10406Y.f38027g;
                        c10398p.getClass();
                        ViewGroup modelGroupParent = c10406y.f38028a;
                        C19981l.m26525g(modelGroupParent, "modelGroupParent");
                        c10398p.f38023d = model;
                        c10398p.f38024e = modelGroupParent;
                        C10392J c10392jM13532c = c10398p.m13532c(viewGroup, iM14963a);
                        c10398p.f38023d = null;
                        c10398p.f38024e = null;
                        c10392j = c10392jM13532c;
                    }
                    view = c10392j.f33718a;
                    if (c10437n0 == null) {
                        viewGroup2 = c10406y.f38031d;
                        if (viewGroup2 != null) {
                            C19981l.m26531m("childContainer");
                            throw null;
                        }
                        viewGroup2.addView(view, i10);
                    } else {
                        C19981l.m26524f(view, "holder.itemView");
                        c10437n0.m14961a();
                        ViewStub viewStub = c10437n0.f38095b;
                        inflatedId = viewStub.getInflatedId();
                        if (inflatedId != -1) {
                            view.setId(inflatedId);
                        }
                        c10437n0.f38094a.addView(view, c10437n0.f38096c, viewStub.getLayoutParams());
                    }
                    arrayList3.add(i10, c10392j);
                } else if (C10439o0.m14963a(abstractC10469w) == C10439o0.m14963a(model)) {
                    continue;
                } else {
                    c10406y.m14908c(i10);
                    C19981l.m26524f(model, "model");
                    iM14963a = C10439o0.m14963a(model);
                    abstractC9399DMo13609b = c10406y.f38030c.mo13609b(iM14963a);
                    if (abstractC9399DMo13609b instanceof C10392J) {
                        c10392j = (C10392J) abstractC9399DMo13609b;
                    } else {
                        c10392j = null;
                    }
                    if (c10392j == null) {
                        C10398P c10398p2 = C10406Y.f38027g;
                        c10398p2.getClass();
                        ViewGroup modelGroupParent2 = c10406y.f38028a;
                        C19981l.m26525g(modelGroupParent2, "modelGroupParent");
                        c10398p2.f38023d = model;
                        c10398p2.f38024e = modelGroupParent2;
                        C10392J c10392jM13532c2 = c10398p2.m13532c(viewGroup, iM14963a);
                        c10398p2.f38023d = null;
                        c10398p2.f38024e = null;
                        c10392j = c10392jM13532c2;
                    }
                    view = c10392j.f33718a;
                    if (c10437n0 == null) {
                        viewGroup2 = c10406y.f38031d;
                        if (viewGroup2 != null) {
                            C19981l.m26531m("childContainer");
                            throw null;
                        }
                        viewGroup2.addView(view, i10);
                    } else {
                        C19981l.m26524f(view, "holder.itemView");
                        c10437n0.m14961a();
                        ViewStub viewStub2 = c10437n0.f38095b;
                        inflatedId = viewStub2.getInflatedId();
                        if (inflatedId != -1) {
                            view.setId(inflatedId);
                        }
                        c10437n0.f38094a.addView(view, c10437n0.f38096c, viewStub2.getLayoutParams());
                    }
                    arrayList3.add(i10, c10392j);
                }
            }
        }
        int size4 = arrayList2.size();
        for (int i11 = 0; i11 < size4; i11++) {
            bVar.mo14876a((AbstractC10469w) arrayList2.get(i11), arrayList3.get(i11), i11);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final void mo2366u(C10406Y c10406y) {
        m14873K(c10406y, new a());
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C10376A) && super.equals(obj)) {
            return this.f37945k.equals(((C10376A) obj).f37945k);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: f */
    public final void mo14691h(AbstractC10467u abstractC10467u, AbstractC10469w abstractC10469w) {
        C10406Y c10406y = (C10406Y) abstractC10467u;
        if (abstractC10469w instanceof C10376A) {
            m14873K(c10406y, new C10472z((C10376A) abstractC10469w));
        } else {
            m14873K(c10406y, new C10470x());
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: g */
    public final void mo2375g(AbstractC10467u abstractC10467u, List list) {
        m14873K((C10406Y) abstractC10467u, new C10471y());
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: h */
    public final void mo14691h(AbstractC10469w abstractC10469w, Object obj) {
        C10406Y c10406y = (C10406Y) obj;
        if (abstractC10469w instanceof C10376A) {
            m14873K(c10406y, new C10472z((C10376A) abstractC10469w));
        } else {
            m14873K(c10406y, new C10470x());
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        return this.f37945k.hashCode() + (super.hashCode() * 31);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: i */
    public final void mo2334i(Object obj) {
        m14873K((C10406Y) obj, new C10470x());
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: j */
    public final void mo2376j(List list, Object obj) {
        m14873K((C10406Y) obj, new C10471y());
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        throw new UnsupportedOperationException("You should set a layout with layout(...) instead of using this.");
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: m */
    public int mo14693m(int i10, int i11, int i12) {
        return ((AbstractC10469w) this.f37945k.get(0)).m14992z(i10, i11, i12);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: v */
    public final void mo10216v(Object obj) {
        m14873K((C10406Y) obj, new C10377B());
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: y */
    public final boolean mo14695y() {
        return this.f37946l;
    }

    public C10376A() {
        this.f37946l = false;
        this.f37945k = new ArrayList();
        this.f37946l = false;
    }
}
