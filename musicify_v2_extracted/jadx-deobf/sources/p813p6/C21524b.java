package p813p6;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10055G;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import com.airbnb.epoxy.AbstractC10420f;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10392J;
import com.airbnb.epoxy.C10424h;
import com.airbnb.epoxy.C10424h.a;
import com.google.android.gms.internal.cast.C16500B0;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.C19981l;
import p813p6.InterfaceC21525c;
import p902ui.C23533d;
import p902ui.C23535f;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: p6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21524b<P extends InterfaceC21525c> extends RecyclerView.AbstractC9418s {

    /* JADX INFO: renamed from: a */
    public final AbstractC10420f f69790a;

    /* JADX INFO: renamed from: b */
    public C23535f f69791b;

    /* JADX INFO: renamed from: c */
    public C23533d f69792c;

    /* JADX INFO: renamed from: d */
    public int f69793d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f69794e;

    /* JADX INFO: renamed from: f */
    public final C16500B0 f69795f;

    /* JADX INFO: renamed from: g */
    public final C21526d f69796g;

    public C21524b() {
        throw null;
    }

    public C21524b(AbstractC10420f abstractC10420f, List list) {
        this.f69790a = abstractC10420f;
        C23535f c23535f = C23535f.f78739d;
        this.f69791b = c23535f;
        this.f69792c = c23535f;
        this.f69793d = -1;
        List list2 = list;
        int iM14317n = C10055G.m14317n(C10077p.m14397A(list2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n < 16 ? 16 : iM14317n);
        for (Object obj : list2) {
            ((AbstractC21523a) obj).getClass();
            linkedHashMap.put(null, obj);
        }
        this.f69794e = linkedHashMap;
        this.f69795f = new C16500B0();
        this.f69796g = new C21526d(this.f69790a);
        throw new IllegalArgumentException("maxItemsToPreload must be greater than 0. Was 0".toString());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: c */
    public final void mo13323c(RecyclerView recyclerView, int i10, int i11) {
        int i12;
        Object next;
        C19981l.m26525g(recyclerView, "recyclerView");
        if (!(i10 == 0 && i11 == 0) && Math.abs(i10) <= 75 && Math.abs(i11) <= 75) {
            RecyclerView.AbstractC9405f adapter = recyclerView.getAdapter();
            this.f69793d = adapter != null ? adapter.mo8627d() : 0;
            RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
            C19981l.m26523e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iM13398e1 = linearLayoutManager.m13398e1();
            int iM13400f1 = linearLayoutManager.m13400f1();
            if (iM13398e1 == -1 || iM13398e1 >= (i12 = this.f69793d) || iM13400f1 == -1 || iM13400f1 >= i12) {
                C23535f c23535f = C23535f.f78739d;
                this.f69791b = c23535f;
                this.f69792c = c23535f;
                return;
            }
            C23535f c23535f2 = new C23535f(iM13398e1, iM13400f1, 1);
            if (c23535f2.equals(this.f69791b)) {
                return;
            }
            C23535f c23535f3 = this.f69791b;
            boolean z10 = iM13398e1 > c23535f3.f78732a || c23535f2.f78733b > c23535f3.f78733b;
            int i13 = z10 ? iM13400f1 + 1 : iM13398e1 - 1;
            C23533d c23533d = new C23533d(Math.min(this.f69793d - 1, Math.max(i13, 0)), Math.min(this.f69793d - 1, Math.max((z10 ? -1 : 1) + i13, 0)), z10 ? 1 : -1);
            Iterator it = C10083v.m14419F0(c23533d, this.f69792c).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                AbstractC10420f abstractC10420f = this.f69790a;
                C19981l.m26525g(abstractC10420f, "<this>");
                AbstractC10469w<?> abstractC10469wMo14952y = abstractC10420f.mo14952y(iIntValue);
                if (abstractC10469wMo14952y == null) {
                    abstractC10469wMo14952y = null;
                }
                if (abstractC10469wMo14952y != null) {
                    Object obj = this.f69794e.get(abstractC10469wMo14952y.getClass());
                    AbstractC21523a abstractC21523a = obj instanceof AbstractC21523a ? (AbstractC21523a) obj : null;
                    if (abstractC21523a == null) {
                        continue;
                    } else {
                        C21526d c21526d = this.f69796g;
                        c21526d.getClass();
                        C21526d.a aVarM28224a = c21526d.m28224a(abstractC21523a, abstractC10469wMo14952y, iIntValue);
                        LinkedHashMap linkedHashMap = c21526d.f69798b;
                        Object obj2 = linkedHashMap.get(aVarM28224a);
                        if (obj2 == null) {
                            AbstractC10420f abstractC10420f2 = c21526d.f69797a;
                            C19981l.m26525g(abstractC10420f2, "<this>");
                            C10424h c10424hMo14950w = abstractC10420f2.mo14950w();
                            C19981l.m26524f(c10424hMo14950w, "adapter.boundViewHoldersInternal()");
                            C10424h.a aVar = c10424hMo14950w.new a();
                            while (true) {
                                if (!aVar.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = aVar.next();
                                C10392J c10392j = (C10392J) next;
                                c10392j.m14895s();
                                AbstractC10469w abstractC10469w = c10392j.f37987u;
                                if (abstractC10469w.getClass() == abstractC10469wMo14952y.getClass()) {
                                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                                    View view = c10392j.f33718a;
                                    if (view.isAttachedToWindow() && view.isLaidOut() && c21526d.m28224a(abstractC21523a, abstractC10469w, c10392j.m13514c()).equals(aVarM28224a)) {
                                        break;
                                    }
                                }
                            }
                            C10392J c10392j2 = (C10392J) next;
                            if (c10392j2 != null && c10392j2.f33718a != null) {
                                C19981l.m26524f(c10392j2.m14897u(), "objectToBind()");
                                throw null;
                            }
                            linkedHashMap.put(aVarM28224a, null);
                            obj2 = null;
                        }
                        List<C21527e> list = obj2 instanceof List ? (List) obj2 : null;
                        if (list == null) {
                            list = C10085x.f36819a;
                        }
                        for (C21527e c21527e : list) {
                            ArrayDeque arrayDeque = (ArrayDeque) this.f69795f.f54304a;
                            InterfaceC21525c interfaceC21525c = (InterfaceC21525c) arrayDeque.poll();
                            arrayDeque.offer(interfaceC21525c);
                            interfaceC21525c.clear();
                            abstractC21523a.m28223a();
                        }
                    }
                }
            }
            this.f69791b = c23535f2;
            this.f69792c = c23533d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: a */
    public final void mo13322a(RecyclerView recyclerView, int i10) {
    }
}
