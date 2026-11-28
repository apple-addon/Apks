package com.airbnb.epoxy.paging;

import androidx.paging.T;
import androidx.paging.m0;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.J;
import com.airbnb.epoxy.r;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class PagingEpoxyController<T> extends r {
    private static final T.d DEFAULT_CONFIG;
    private boolean hasNotifiedInsufficientPageSize;
    private T<T> pagedList;
    private List<T> list = Collections.EMPTY_LIST;
    private int lastBoundPositionWithinList = 0;
    private boolean scrollingTowardsEnd = true;
    private int lastBuiltLowerBound = 0;
    private int lastBuiltUpperBound = 0;
    private T.d customConfig = null;
    private boolean isFirstBuildForList = true;
    private final T.b callback = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a extends T.b {
        public a() {
        }

        @Override // androidx.paging.T.b
        public final void a(int i10, int i11) {
            PagingEpoxyController.this.updatePagedListSnapshot();
        }

        @Override // androidx.paging.T.b
        public final void b(int i10, int i11) {
            PagingEpoxyController.this.updatePagedListSnapshot();
        }

        @Override // androidx.paging.T.b
        public final void c(int i10, int i11) {
            PagingEpoxyController.this.updatePagedListSnapshot();
        }
    }

    static {
        T.d.a aVar = new T.d.a();
        aVar.f32621d = false;
        aVar.b(100);
        aVar.f32620c = 100;
        aVar.f32619b = 20;
        DEFAULT_CONFIG = aVar.a();
    }

    private T.d config() {
        T.d dVar = this.customConfig;
        if (dVar != null) {
            return dVar;
        }
        T<T> t9 = this.pagedList;
        return t9 != null ? t9.f32609e : DEFAULT_CONFIG;
    }

    private boolean hasBuiltFirstItem() {
        return this.lastBuiltLowerBound == 0;
    }

    private boolean hasBuiltLastItem() {
        return this.lastBuiltUpperBound >= totalListSize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePagedListSnapshot() {
        m0 m0Var = this.pagedList;
        if (m0Var == null) {
            m0Var = (List<T>) Collections.EMPTY_LIST;
        } else if (!m0Var.r()) {
            m0Var = new m0(m0Var);
        }
        this.list = m0Var;
        requestModelBuild();
    }

    @Override // com.airbnb.epoxy.r
    public final void buildModels() {
        int i10 = this.isFirstBuildForList ? config().f32617d : config().f32614a;
        if (!this.list.isEmpty()) {
            this.isFirstBuildForList = false;
        }
        int iK = getAdapter().f37487f.f37491a.k();
        if (!this.hasNotifiedInsufficientPageSize && iK > i10) {
            onExceptionSwallowed(new IllegalStateException("The page size specified in your PagedList config is smaller than the number of items shown on screen. Increase your page size and/or initial load size."));
            this.hasNotifiedInsufficientPageSize = true;
        }
        int i11 = (int) (i10 * (this.scrollingTowardsEnd ? 0.7f : 0.3f));
        int i12 = i10 - i11;
        int size = this.list.size();
        int i13 = this.lastBoundPositionWithinList;
        int i14 = i11 - ((size - i13) - 1);
        if (i14 > 0) {
            i12 += i14;
            i11 -= i14;
        }
        int i15 = i12 - i13;
        if (i15 > 0) {
            i12 -= i15;
            i11 += i15;
        }
        this.lastBuiltLowerBound = Math.max(i13 - i12, 0);
        int iMin = Math.min(this.lastBoundPositionWithinList + i11, this.list.size());
        this.lastBuiltUpperBound = iMin;
        buildModels(this.list.subList(this.lastBuiltLowerBound, iMin));
    }

    public abstract void buildModels(List<T> list);

    public List<T> getCurrentList() {
        return this.list;
    }

    public T<T> getPagedList() {
        return this.pagedList;
    }

    @Override // com.airbnb.epoxy.r
    public void onModelBound(J j10, AbstractC3245w<?> abstractC3245w, int i10, AbstractC3245w<?> abstractC3245w2) {
        int i11 = this.lastBuiltLowerBound + i10;
        T<T> t9 = this.pagedList;
        if (t9 != null && !t9.isEmpty()) {
            this.pagedList.s(i11);
        }
        this.scrollingTowardsEnd = this.lastBoundPositionWithinList < i11;
        this.lastBoundPositionWithinList = i11;
        int i12 = config().f32615b;
        if ((getAdapter().l - i10 >= i12 || hasBuiltLastItem() || !this.scrollingTowardsEnd) && (i10 >= i12 || hasBuiltFirstItem() || this.scrollingTowardsEnd)) {
            return;
        }
        requestModelBuild();
    }

    public void setConfig(T.d dVar) {
        this.customConfig = dVar;
    }

    public void setList(List<T> list) {
        if (list == this.list) {
            return;
        }
        if (this.pagedList != null) {
            setList((T) null);
        }
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.list = list;
        this.isFirstBuildForList = true;
        requestModelBuild();
    }

    public int totalListSize() {
        T<T> t9 = this.pagedList;
        return t9 != null ? t9.f32608d.getSize() : this.list.size();
    }

    public void setList(T<T> t9) {
        T<T> t10 = this.pagedList;
        if (t9 == t10) {
            return;
        }
        this.pagedList = t9;
        if (t10 != null) {
            t10.B(this.callback);
        }
        if (t9 != null) {
            T.b callback = this.callback;
            l.g(callback, "callback");
            t9.d(callback);
        }
        this.isFirstBuildForList = true;
        updatePagedListSnapshot();
    }
}
