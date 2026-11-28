package com.airbnb.epoxy.paging;

import Ak.RunnableC0957k;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import androidx.paging.T;
import androidx.paging.V;
import androidx.recyclerview.widget.m;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.J;
import com.airbnb.epoxy.r;
import com.apple.android.music.playback.queue.LookupType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p042bi.D;
import p042bi.o;
import p042bi.x;
import p296o6.e;
import p308oi.p;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 &*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001'B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0004¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u001a\u001a\u00020\u00122\f\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\n2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\n¢\u0006\u0004\b\"\u0010\fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/airbnb/epoxy/paging/PagedListEpoxyController;", "T", "Lcom/airbnb/epoxy/r;", "Landroid/os/Handler;", "modelBuildingHandler", "diffingHandler", "Landroidx/recyclerview/widget/m$e;", "itemDiffCallback", "<init>", "(Landroid/os/Handler;Landroid/os/Handler;Landroidx/recyclerview/widget/m$e;)V", "", "buildModels", "()V", "", "Lcom/airbnb/epoxy/w;", "models", "addModels", "(Ljava/util/List;)V", "", "currentPosition", LookupType.ITEM, "buildItemModel", "(ILjava/lang/Object;)Lcom/airbnb/epoxy/w;", "Lcom/airbnb/epoxy/J;", "holder", "boundModel", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "Landroidx/paging/T;", "newList", "submitList", "(Landroidx/paging/T;)V", "requestForcedModelBuild", "Lo6/e;", "modelCache", "Lo6/e;", "Companion", "b", "epoxy-paging_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class PagedListEpoxyController<T> extends r {
    private static final m.e<Object> DEFAULT_ITEM_DIFF_CALLBACK = new a();
    private final e<T> modelCache;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends m.e<Object> {
        @Override // androidx.recyclerview.widget.m.e
        @SuppressLint({"DiffUtilEquals"})
        public final boolean a(Object oldItem, Object newItem) {
            l.g(oldItem, "oldItem");
            l.g(newItem, "newItem");
            return oldItem.equals(newItem);
        }

        @Override // androidx.recyclerview.widget.m.e
        public final boolean b(Object oldItem, Object newItem) {
            l.g(oldItem, "oldItem");
            l.g(newItem, "newItem");
            return oldItem.equals(newItem);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p<Integer, T, AbstractC3245w<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagedListEpoxyController<T> f37516a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PagedListEpoxyController<T> pagedListEpoxyController) {
            super(2);
            this.f37516a = pagedListEpoxyController;
        }

        @Override // p308oi.p
        public final AbstractC3245w<?> invoke(Integer num, Object obj) {
            return this.f37516a.buildItemModel(num.intValue(), obj);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagedListEpoxyController<T> f37517a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PagedListEpoxyController<T> pagedListEpoxyController) {
            super(0);
            this.f37517a = pagedListEpoxyController;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            this.f37517a.requestModelBuild();
            return Unit.f62964a;
        }
    }

    public PagedListEpoxyController() {
        this(null, null, null, 7, null);
    }

    public void addModels(List<? extends AbstractC3245w<?>> models) {
        l.g(models, "models");
        super.add(models);
    }

    public abstract AbstractC3245w<?> buildItemModel(int currentPosition, T item);

    @Override // com.airbnb.epoxy.r
    public final void buildModels() {
        ArrayList<AbstractC3245w<?>> arrayList;
        e<T> eVar = this.modelCache;
        synchronized (eVar) {
            try {
                List listA = eVar.f66867g.a();
                if (listA == null) {
                    listA = x.f36258a;
                }
                int i10 = 0;
                if (l.c(Looper.myLooper(), eVar.f66863c.getLooper())) {
                    Iterator<Integer> it = j.n(0, eVar.f66864d.size()).iterator();
                    while (((p425ui.e) it).f76981c) {
                        int iA = ((D) it).a();
                        if (eVar.f66864d.get(iA) == null) {
                            eVar.f66864d.set(iA, eVar.f66861a.invoke(Integer.valueOf(iA), listA.get(iA)));
                        }
                    }
                    Integer num = eVar.f66865e;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        T<Object> tA = eVar.f66867g.a();
                        if (tA != null) {
                            V<Object> v9 = tA.f32608d;
                            if (v9.getSize() > 0) {
                                tA.s(Math.min(iIntValue, v9.getSize() - 1));
                            }
                        }
                    }
                    arrayList = eVar.f66864d;
                    l.e(arrayList, "null cannot be cast to non-null type kotlin.collections.List<com.airbnb.epoxy.EpoxyModel<*>>");
                } else {
                    List list = listA;
                    arrayList = new ArrayList<>(p042bi.p.A(list, 10));
                    for (T t9 : list) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            o.z();
                            throw null;
                        }
                        arrayList.add(eVar.f66861a.invoke(Integer.valueOf(i10), t9));
                        i10 = i11;
                    }
                    eVar.f66863c.post(new RunnableC0957k(eVar, listA, arrayList, 2));
                }
                addModels(arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.airbnb.epoxy.r
    public void onModelBound(J holder, AbstractC3245w<?> boundModel, int position, AbstractC3245w<?> previouslyBoundModel) {
        l.g(holder, "holder");
        l.g(boundModel, "boundModel");
        e<T> eVar = this.modelCache;
        T<Object> tA = eVar.f66867g.a();
        if (tA != null) {
            V<Object> v9 = tA.f32608d;
            if (v9.getSize() > 0) {
                tA.s(Math.min(position, v9.getSize() - 1));
            }
        }
        eVar.f66865e = Integer.valueOf(position);
    }

    public final void requestForcedModelBuild() {
        e<T> eVar = this.modelCache;
        eVar.getClass();
        eVar.f66863c.post(new R1.a(eVar, 5));
        requestModelBuild();
    }

    public final void submitList(T<T> newList) {
        e<T> eVar = this.modelCache;
        synchronized (eVar) {
            eVar.f66866f = true;
            eVar.f66867g.d(newList);
            eVar.f66866f = false;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PagedListEpoxyController(Handler defaultModelBuildingHandler, Handler defaultDiffingHandler, m.e eVar, int i10, C5263g c5263g) {
        if ((i10 & 1) != 0) {
            defaultModelBuildingHandler = r.defaultModelBuildingHandler;
            l.f(defaultModelBuildingHandler, "defaultModelBuildingHandler");
        }
        if ((i10 & 2) != 0) {
            defaultDiffingHandler = r.defaultDiffingHandler;
            l.f(defaultDiffingHandler, "defaultDiffingHandler");
        }
        if ((i10 & 4) != 0) {
            eVar = DEFAULT_ITEM_DIFF_CALLBACK;
            l.e(eVar, "null cannot be cast to non-null type androidx.recyclerview.widget.DiffUtil.ItemCallback<T of com.airbnb.epoxy.paging.PagedListEpoxyController>");
        }
        this(defaultModelBuildingHandler, defaultDiffingHandler, eVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagedListEpoxyController(Handler modelBuildingHandler, Handler diffingHandler, m.e<T> itemDiffCallback) {
        super(modelBuildingHandler, diffingHandler);
        l.g(modelBuildingHandler, "modelBuildingHandler");
        l.g(diffingHandler, "diffingHandler");
        l.g(itemDiffCallback, "itemDiffCallback");
        this.modelCache = new e<>(new c(this), new d(this), itemDiffCallback, modelBuildingHandler);
    }
}
