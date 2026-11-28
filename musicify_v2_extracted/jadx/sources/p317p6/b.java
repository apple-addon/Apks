package p317p6;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3229f;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.C3231h;
import com.airbnb.epoxy.C3231h.a;
import com.airbnb.epoxy.J;
import com.google.android.gms.internal.cast.B0;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.l;
import p042bi.G;
import p042bi.p;
import p042bi.v;
import p042bi.x;
import p317p6.c;
import p425ui.d;
import p425ui.f;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<P extends c> extends RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3229f f68103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f68104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f68105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f68107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B0 f68108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f68109g;

    public b() {
        throw null;
    }

    public b(AbstractC3229f abstractC3229f, List list) {
        this.f68103a = abstractC3229f;
        f fVar = f.f76983d;
        this.f68104b = fVar;
        this.f68105c = fVar;
        this.f68106d = -1;
        List list2 = list;
        int iN = G.n(p.A(list2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iN < 16 ? 16 : iN);
        for (Object obj : list2) {
            ((a) obj).getClass();
            linkedHashMap.put(null, obj);
        }
        this.f68107e = linkedHashMap;
        this.f68108f = new B0();
        this.f68109g = new d(this.f68103a);
        throw new IllegalArgumentException("maxItemsToPreload must be greater than 0. Was 0".toString());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(RecyclerView recyclerView, int i10, int i11) {
        int i12;
        Object next;
        l.g(recyclerView, "recyclerView");
        if (!(i10 == 0 && i11 == 0) && Math.abs(i10) <= 75 && Math.abs(i11) <= 75) {
            RecyclerView.f adapter = recyclerView.getAdapter();
            this.f68106d = adapter != null ? adapter.d() : 0;
            RecyclerView.n layoutManager = recyclerView.getLayoutManager();
            l.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iE1 = linearLayoutManager.e1();
            int iF1 = linearLayoutManager.f1();
            if (iE1 == -1 || iE1 >= (i12 = this.f68106d) || iF1 == -1 || iF1 >= i12) {
                f fVar = f.f76983d;
                this.f68104b = fVar;
                this.f68105c = fVar;
                return;
            }
            f fVar2 = new f(iE1, iF1, 1);
            if (fVar2.equals(this.f68104b)) {
                return;
            }
            f fVar3 = this.f68104b;
            boolean z10 = iE1 > fVar3.f76976a || fVar2.f76977b > fVar3.f76977b;
            int i13 = z10 ? iF1 + 1 : iE1 - 1;
            d dVar = new d(Math.min(this.f68106d - 1, Math.max(i13, 0)), Math.min(this.f68106d - 1, Math.max((z10 ? -1 : 1) + i13, 0)), z10 ? 1 : -1);
            Iterator it = v.F0(dVar, this.f68105c).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                AbstractC3229f abstractC3229f = this.f68103a;
                l.g(abstractC3229f, "<this>");
                AbstractC3245w<?> abstractC3245wY = abstractC3229f.y(iIntValue);
                if (abstractC3245wY == null) {
                    abstractC3245wY = null;
                }
                if (abstractC3245wY != null) {
                    Object obj = this.f68107e.get(abstractC3245wY.getClass());
                    a aVar = obj instanceof a ? (a) obj : null;
                    if (aVar == null) {
                        continue;
                    } else {
                        d dVar2 = this.f68109g;
                        dVar2.getClass();
                        d.a aVarA = dVar2.a(aVar, abstractC3245wY, iIntValue);
                        LinkedHashMap linkedHashMap = dVar2.f68111b;
                        Object obj2 = linkedHashMap.get(aVarA);
                        if (obj2 == null) {
                            AbstractC3229f abstractC3229f2 = dVar2.f68110a;
                            l.g(abstractC3229f2, "<this>");
                            C3231h c3231hW = abstractC3229f2.w();
                            l.f(c3231hW, "adapter.boundViewHoldersInternal()");
                            C3231h.a aVar2 = c3231hW.new a();
                            while (true) {
                                if (!aVar2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = aVar2.next();
                                J j10 = (J) next;
                                j10.s();
                                AbstractC3245w abstractC3245w = j10.f37401u;
                                if (abstractC3245w.getClass() == abstractC3245wY.getClass()) {
                                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                                    View view = j10.f33215a;
                                    if (view.isAttachedToWindow() && view.isLaidOut() && dVar2.a(aVar, abstractC3245w, j10.c()).equals(aVarA)) {
                                        break;
                                    }
                                }
                            }
                            J j11 = (J) next;
                            if (j11 != null && j11.f33215a != null) {
                                l.f(j11.u(), "objectToBind()");
                                throw null;
                            }
                            linkedHashMap.put(aVarA, null);
                            obj2 = null;
                        }
                        List<e> list = obj2 instanceof List ? (List) obj2 : null;
                        if (list == null) {
                            list = x.f36258a;
                        }
                        for (e eVar : list) {
                            ArrayDeque arrayDeque = (ArrayDeque) this.f68108f.f52868a;
                            c cVar = (c) arrayDeque.poll();
                            arrayDeque.offer(cVar);
                            cVar.clear();
                            aVar.a();
                        }
                    }
                }
            }
            this.f68104b = fVar2;
            this.f68105c = dVar;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(RecyclerView recyclerView, int i10) {
    }
}
