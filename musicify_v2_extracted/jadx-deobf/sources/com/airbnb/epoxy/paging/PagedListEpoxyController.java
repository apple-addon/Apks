package com.airbnb.epoxy.paging;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import androidx.paging.AbstractC9299T;
import androidx.paging.C9301V;
import androidx.recyclerview.widget.C9444m;
import bi.AbstractC10052D;
import bi.C10076o;
import bi.C10077p;
import bi.C10085x;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10392J;
import com.apple.android.music.playback.queue.LookupType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p020Ak.RunnableC0193k;
import p358R1.RunnableC4922a;
import p791o6.C21057e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p902ui.C23534e;
import p902ui.C23539j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 &*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001'B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0004¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u001a\u001a\u00020\u00122\f\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\n2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\n¢\u0006\u0004\b\"\u0010\fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, m26487d2 = {"Lcom/airbnb/epoxy/paging/PagedListEpoxyController;", "T", "Lcom/airbnb/epoxy/r;", "Landroid/os/Handler;", "modelBuildingHandler", "diffingHandler", "Landroidx/recyclerview/widget/m$e;", "itemDiffCallback", "<init>", "(Landroid/os/Handler;Landroid/os/Handler;Landroidx/recyclerview/widget/m$e;)V", "", "buildModels", "()V", "", "Lcom/airbnb/epoxy/w;", "models", "addModels", "(Ljava/util/List;)V", "", "currentPosition", LookupType.ITEM, "buildItemModel", "(ILjava/lang/Object;)Lcom/airbnb/epoxy/w;", "Lcom/airbnb/epoxy/J;", "holder", "boundModel", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "Landroidx/paging/T;", "newList", "submitList", "(Landroidx/paging/T;)V", "requestForcedModelBuild", "Lo6/e;", "modelCache", "Lo6/e;", "Companion", "b", "epoxy-paging_release"}, m26488k = 1, m26489mv = {1, 7, 1}, m26491xi = 48)
public abstract class PagedListEpoxyController<T> extends AbstractC10449r {
    private static final C9444m.e<Object> DEFAULT_ITEM_DIFF_CALLBACK = new C10442a();
    private final C21057e<T> modelCache;

    /* JADX INFO: renamed from: com.airbnb.epoxy.paging.PagedListEpoxyController$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10442a extends C9444m.e<Object> {
        @Override // androidx.recyclerview.widget.C9444m.e
        @SuppressLint({"DiffUtilEquals"})
        /* JADX INFO: renamed from: a */
        public final boolean mo13735a(Object oldItem, Object newItem) {
            C19981l.m26525g(oldItem, "oldItem");
            C19981l.m26525g(newItem, "newItem");
            return oldItem.equals(newItem);
        }

        @Override // androidx.recyclerview.widget.C9444m.e
        /* JADX INFO: renamed from: b */
        public final boolean mo13736b(Object oldItem, Object newItem) {
            C19981l.m26525g(oldItem, "oldItem");
            C19981l.m26525g(newItem, "newItem");
            return oldItem.equals(newItem);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.paging.PagedListEpoxyController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10444c extends AbstractC19983n implements InterfaceC21237p<Integer, T, AbstractC10469w<?>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ PagedListEpoxyController<T> f38104a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10444c(PagedListEpoxyController<T> pagedListEpoxyController) {
            super(2);
            this.f38104a = pagedListEpoxyController;
        }

        @Override // p803oi.InterfaceC21237p
        public final AbstractC10469w<?> invoke(Integer num, Object obj) {
            return this.f38104a.buildItemModel(num.intValue(), obj);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.paging.PagedListEpoxyController$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10445d extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ PagedListEpoxyController<T> f38105a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10445d(PagedListEpoxyController<T> pagedListEpoxyController) {
            super(0);
            this.f38105a = pagedListEpoxyController;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            this.f38105a.requestModelBuild();
            return Unit.f64582a;
        }
    }

    public PagedListEpoxyController() {
        this(null, null, null, 7, null);
    }

    public void addModels(List<? extends AbstractC10469w<?>> models) {
        C19981l.m26525g(models, "models");
        super.add(models);
    }

    public abstract AbstractC10469w<?> buildItemModel(int currentPosition, T item);

    @Override // com.airbnb.epoxy.AbstractC10449r
    public final void buildModels() {
        ArrayList<AbstractC10469w<?>> arrayList;
        C21057e<T> c21057e = this.modelCache;
        synchronized (c21057e) {
            try {
                List listM13188a = c21057e.f68541g.m13188a();
                if (listM13188a == null) {
                    listM13188a = C10085x.f36819a;
                }
                int i10 = 0;
                if (C19981l.m26521c(Looper.myLooper(), c21057e.f68537c.getLooper())) {
                    Iterator<Integer> it = C23539j.m29866n(0, c21057e.f68538d.size()).iterator();
                    while (((C23534e) it).f78737c) {
                        int iMo2110a = ((AbstractC10052D) it).mo2110a();
                        if (c21057e.f68538d.get(iMo2110a) == null) {
                            c21057e.f68538d.set(iMo2110a, c21057e.f68535a.invoke(Integer.valueOf(iMo2110a), listM13188a.get(iMo2110a)));
                        }
                    }
                    Integer num = c21057e.f68539e;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        AbstractC9299T<Object> abstractC9299TM13188a = c21057e.f68541g.m13188a();
                        if (abstractC9299TM13188a != null) {
                            C9301V<Object> c9301v = abstractC9299TM13188a.f33104d;
                            if (c9301v.getSize() > 0) {
                                abstractC9299TM13188a.m13168s(Math.min(iIntValue, c9301v.getSize() - 1));
                            }
                        }
                    }
                    arrayList = c21057e.f68538d;
                    C19981l.m26523e(arrayList, "null cannot be cast to non-null type kotlin.collections.List<com.airbnb.epoxy.EpoxyModel<*>>");
                } else {
                    List list = listM13188a;
                    arrayList = new ArrayList<>(C10077p.m14397A(list, 10));
                    for (T t9 : list) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            C10076o.m14396z();
                            throw null;
                        }
                        arrayList.add(c21057e.f68535a.invoke(Integer.valueOf(i10), t9));
                        i10 = i11;
                    }
                    c21057e.f68537c.post(new RunnableC0193k(c21057e, listM13188a, arrayList, 2));
                }
                addModels(arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onModelBound(C10392J holder, AbstractC10469w<?> boundModel, int position, AbstractC10469w<?> previouslyBoundModel) {
        C19981l.m26525g(holder, "holder");
        C19981l.m26525g(boundModel, "boundModel");
        C21057e<T> c21057e = this.modelCache;
        AbstractC9299T<Object> abstractC9299TM13188a = c21057e.f68541g.m13188a();
        if (abstractC9299TM13188a != null) {
            C9301V<Object> c9301v = abstractC9299TM13188a.f33104d;
            if (c9301v.getSize() > 0) {
                abstractC9299TM13188a.m13168s(Math.min(position, c9301v.getSize() - 1));
            }
        }
        c21057e.f68539e = Integer.valueOf(position);
    }

    public final void requestForcedModelBuild() {
        C21057e<T> c21057e = this.modelCache;
        c21057e.getClass();
        c21057e.f68537c.post(new RunnableC4922a(c21057e, 5));
        requestModelBuild();
    }

    public final void submitList(AbstractC9299T<T> newList) {
        C21057e<T> c21057e = this.modelCache;
        synchronized (c21057e) {
            c21057e.f68540f = true;
            c21057e.f68541g.m13191d(newList);
            c21057e.f68540f = false;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PagedListEpoxyController(Handler defaultModelBuildingHandler, Handler defaultDiffingHandler, C9444m.e eVar, int i10, C19976g c19976g) {
        if ((i10 & 1) != 0) {
            defaultModelBuildingHandler = AbstractC10449r.defaultModelBuildingHandler;
            C19981l.m26524f(defaultModelBuildingHandler, "defaultModelBuildingHandler");
        }
        if ((i10 & 2) != 0) {
            defaultDiffingHandler = AbstractC10449r.defaultDiffingHandler;
            C19981l.m26524f(defaultDiffingHandler, "defaultDiffingHandler");
        }
        if ((i10 & 4) != 0) {
            eVar = DEFAULT_ITEM_DIFF_CALLBACK;
            C19981l.m26523e(eVar, "null cannot be cast to non-null type androidx.recyclerview.widget.DiffUtil.ItemCallback<T of com.airbnb.epoxy.paging.PagedListEpoxyController>");
        }
        this(defaultModelBuildingHandler, defaultDiffingHandler, eVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagedListEpoxyController(Handler modelBuildingHandler, Handler diffingHandler, C9444m.e<T> itemDiffCallback) {
        super(modelBuildingHandler, diffingHandler);
        C19981l.m26525g(modelBuildingHandler, "modelBuildingHandler");
        C19981l.m26525g(diffingHandler, "diffingHandler");
        C19981l.m26525g(itemDiffCallback, "itemDiffCallback");
        this.modelCache = new C21057e<>(new C10444c(this), new C10445d(this), itemDiffCallback, modelBuildingHandler);
    }
}
