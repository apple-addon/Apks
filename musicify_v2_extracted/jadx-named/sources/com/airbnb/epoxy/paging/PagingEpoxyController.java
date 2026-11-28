package com.airbnb.epoxy.paging;

import androidx.paging.AbstractC9299T;
import androidx.paging.C9331m0;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10392J;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class PagingEpoxyController<T> extends AbstractC10449r {
    private static final AbstractC9299T.d DEFAULT_CONFIG;
    private boolean hasNotifiedInsufficientPageSize;
    private AbstractC9299T<T> pagedList;
    private List<T> list = Collections.EMPTY_LIST;
    private int lastBoundPositionWithinList = 0;
    private boolean scrollingTowardsEnd = true;
    private int lastBuiltLowerBound = 0;
    private int lastBuiltUpperBound = 0;
    private AbstractC9299T.d customConfig = null;
    private boolean isFirstBuildForList = true;
    private final AbstractC9299T.b callback = new C10446a();

    /* JADX INFO: renamed from: com.airbnb.epoxy.paging.PagingEpoxyController$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C10446a extends AbstractC9299T.b {
        public C10446a() {
        }

        @Override // androidx.paging.AbstractC9299T.b
        /* JADX INFO: renamed from: a */
        public final void mo13174a(int i10, int i11) {
            PagingEpoxyController.this.updatePagedListSnapshot();
        }

        @Override // androidx.paging.AbstractC9299T.b
        /* JADX INFO: renamed from: b */
        public final void mo13175b(int i10, int i11) {
            PagingEpoxyController.this.updatePagedListSnapshot();
        }

        @Override // androidx.paging.AbstractC9299T.b
        /* JADX INFO: renamed from: c */
        public final void mo13176c(int i10, int i11) {
            PagingEpoxyController.this.updatePagedListSnapshot();
        }
    }

    static {
        AbstractC9299T.d.a aVar = new AbstractC9299T.d.a();
        aVar.f33117d = false;
        aVar.m13179b(100);
        aVar.f33116c = 100;
        aVar.f33115b = 20;
        DEFAULT_CONFIG = aVar.m13178a();
    }

    private AbstractC9299T.d config() {
        AbstractC9299T.d dVar = this.customConfig;
        if (dVar != null) {
            return dVar;
        }
        AbstractC9299T<T> abstractC9299T = this.pagedList;
        return abstractC9299T != null ? abstractC9299T.f33105e : DEFAULT_CONFIG;
    }

    private boolean hasBuiltFirstItem() {
        return this.lastBuiltLowerBound == 0;
    }

    private boolean hasBuiltLastItem() {
        return this.lastBuiltUpperBound >= totalListSize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePagedListSnapshot() {
        C9331m0 c9331m0 = this.pagedList;
        if (c9331m0 == null) {
            c9331m0 = (List<T>) Collections.EMPTY_LIST;
        } else if (!c9331m0.mo13167r()) {
            c9331m0 = new C9331m0(c9331m0);
        }
        this.list = c9331m0;
        requestModelBuild();
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public final void buildModels() {
        int i10 = this.isFirstBuildForList ? config().f33113d : config().f33110a;
        if (!this.list.isEmpty()) {
            this.isFirstBuildForList = false;
        }
        int iM2131k = getAdapter().f38075f.f38079a.m2131k();
        if (!this.hasNotifiedInsufficientPageSize && iM2131k > i10) {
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

    public AbstractC9299T<T> getPagedList() {
        return this.pagedList;
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onModelBound(C10392J c10392j, AbstractC10469w<?> abstractC10469w, int i10, AbstractC10469w<?> abstractC10469w2) {
        int i11 = this.lastBuiltLowerBound + i10;
        AbstractC9299T<T> abstractC9299T = this.pagedList;
        if (abstractC9299T != null && !abstractC9299T.isEmpty()) {
            this.pagedList.m13168s(i11);
        }
        this.scrollingTowardsEnd = this.lastBoundPositionWithinList < i11;
        this.lastBoundPositionWithinList = i11;
        int i12 = config().f33111b;
        if ((getAdapter().f38124l - i10 >= i12 || hasBuiltLastItem() || !this.scrollingTowardsEnd) && (i10 >= i12 || hasBuiltFirstItem() || this.scrollingTowardsEnd)) {
            return;
        }
        requestModelBuild();
    }

    public void setConfig(AbstractC9299T.d dVar) {
        this.customConfig = dVar;
    }

    public void setList(List<T> list) {
        if (list == this.list) {
            return;
        }
        if (this.pagedList != null) {
            setList((AbstractC9299T) null);
        }
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.list = list;
        this.isFirstBuildForList = true;
        requestModelBuild();
    }

    public int totalListSize() {
        AbstractC9299T<T> abstractC9299T = this.pagedList;
        return abstractC9299T != null ? abstractC9299T.f33104d.getSize() : this.list.size();
    }

    public void setList(AbstractC9299T<T> abstractC9299T) {
        AbstractC9299T<T> abstractC9299T2 = this.pagedList;
        if (abstractC9299T == abstractC9299T2) {
            return;
        }
        this.pagedList = abstractC9299T;
        if (abstractC9299T2 != null) {
            abstractC9299T2.m13159B(this.callback);
        }
        if (abstractC9299T != null) {
            AbstractC9299T.b callback = this.callback;
            C19981l.m26525g(callback, "callback");
            abstractC9299T.m13161d(callback);
        }
        this.isFirstBuildForList = true;
        updatePagedListSnapshot();
    }
}
