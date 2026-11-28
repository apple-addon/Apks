package p433v5;

import C3.RunnableC0987e;
import I6.O;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Y;
import java.util.ArrayList;
import p352r2.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class h extends Y {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends p.c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends p.c {
    }

    @Override // androidx.fragment.app.Y
    public final void a(View view, Object obj) {
        ((p) obj).b(view);
    }

    @Override // androidx.fragment.app.Y
    public final void b(Object obj, ArrayList<View> arrayList) {
        p pVar = (p) obj;
        if (pVar == null) {
            return;
        }
        int i10 = 0;
        if (pVar instanceof u) {
            u uVar = (u) pVar;
            int size = uVar.f77377e0.size();
            while (i10 < size) {
                b((i10 < 0 || i10 >= uVar.f77377e0.size()) ? null : uVar.f77377e0.get(i10), arrayList);
                i10++;
            }
            return;
        }
        if (Y.h(pVar.f77348e) && Y.h(pVar.f77349f)) {
            int size2 = arrayList.size();
            while (i10 < size2) {
                pVar.b(arrayList.get(i10));
                i10++;
            }
        }
    }

    @Override // androidx.fragment.app.Y
    public final void c(ViewGroup viewGroup, Object obj) {
        t.a(viewGroup, (p) obj);
    }

    @Override // androidx.fragment.app.Y
    public final boolean e(Object obj) {
        return obj instanceof p;
    }

    @Override // androidx.fragment.app.Y
    public final Object f(Object obj) {
        if (obj != null) {
            return ((p) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.Y
    public final Object i(Object obj, Object obj2, Object obj3) {
        p pVar = (p) obj;
        p pVar2 = (p) obj2;
        p pVar3 = (p) obj3;
        if (pVar != null && pVar2 != null) {
            u uVar = new u();
            uVar.M(pVar);
            uVar.M(pVar2);
            uVar.P(1);
            pVar = uVar;
        } else if (pVar == null) {
            pVar = pVar2 != null ? pVar2 : null;
        }
        if (pVar3 == null) {
            return pVar;
        }
        u uVar2 = new u();
        if (pVar != null) {
            uVar2.M(pVar);
        }
        uVar2.M(pVar3);
        return uVar2;
    }

    @Override // androidx.fragment.app.Y
    public final Object j(Object obj, Object obj2) {
        u uVar = new u();
        if (obj != null) {
            uVar.M((p) obj);
        }
        uVar.M((p) obj2);
        return uVar;
    }

    @Override // androidx.fragment.app.Y
    public final void k(Object obj, View view, ArrayList<View> arrayList) {
        ((p) obj).a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.Y
    public final void l(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((p) obj).a(new i(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // androidx.fragment.app.Y
    public final void m(View view, Object obj) {
        if (view != null) {
            Y.g(new Rect(), view);
            ((p) obj).D(new a());
        }
    }

    @Override // androidx.fragment.app.Y
    public final void n(Object obj, Rect rect) {
        ((p) obj).D(new c());
    }

    @Override // androidx.fragment.app.Y
    public final void o(Object obj, d dVar, RunnableC0987e runnableC0987e) {
        p pVar = (p) obj;
        dVar.a(new O(pVar, runnableC0987e));
        pVar.a(new j(runnableC0987e));
    }

    @Override // androidx.fragment.app.Y
    public final void p(Object obj, View view, ArrayList<View> arrayList) {
        u uVar = (u) obj;
        ArrayList<View> arrayList2 = uVar.f77349f;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Y.d(arrayList.get(i10), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(uVar, arrayList);
    }

    @Override // androidx.fragment.app.Y
    public final void q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        u uVar = (u) obj;
        if (uVar != null) {
            ArrayList<View> arrayList3 = uVar.f77349f;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            s(uVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.Y
    public final Object r(Object obj) {
        if (obj == null) {
            return null;
        }
        u uVar = new u();
        uVar.M((p) obj);
        return uVar;
    }

    public final void s(Object obj, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList2) {
        p pVar = (p) obj;
        int i10 = 0;
        if (pVar instanceof u) {
            u uVar = (u) pVar;
            int size = uVar.f77377e0.size();
            while (i10 < size) {
                s((i10 < 0 || i10 >= uVar.f77377e0.size()) ? null : uVar.f77377e0.get(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (Y.h(pVar.f77348e)) {
            ArrayList<View> arrayList3 = pVar.f77349f;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i10 < size2) {
                    pVar.b(arrayList2.get(i10));
                    i10++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    pVar.z(arrayList.get(size3));
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements p.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f77308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f77309b;

        public b(View view, ArrayList arrayList) {
            this.f77308a = view;
            this.f77309b = arrayList;
        }

        @Override // v5.p.d
        public final void e(p pVar) {
            pVar.y(this);
            this.f77308a.setVisibility(8);
            ArrayList arrayList = this.f77309b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) arrayList.get(i10)).setVisibility(0);
            }
        }

        @Override // v5.p.d
        public final void f(p pVar) {
            pVar.y(this);
            pVar.a(this);
        }

        @Override // v5.p.d
        public final void a() {
        }

        @Override // v5.p.d
        public final void d() {
        }

        @Override // v5.p.d
        public final void c(p pVar) {
        }
    }
}
