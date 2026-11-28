package com.apple.android.music.room;

import J4.C1443o3;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.apple.android.music.R;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.StoreResponseViewModel;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.w0;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.MetricsBase;
import com.apple.android.music.model.MetricsBaseResponse;
import com.apple.android.music.model.rooms.RoomResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p224kb.C5252f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseRoomViewModel<T extends BaseResponse> extends StoreResponseViewModel<w0> {
    private static final String BUNDLE_RECYCLER_LAYOUT = BaseRoomViewModel.class.getName().concat(".BUNDLE_RECYCLER_LAYOUT");
    private Map<String, T> additionalRequests;
    private List<CollectionItemView> cache;
    public w0 dataSource;
    protected boolean isFromCache;
    private boolean isNextPageUrlInitialized;
    private List<String> itemIds;
    private final Bundle mInstanceState;
    private boolean mIsHomogeneous;
    private MetricsBase metrics;
    private String nextPageUrl;
    T response;
    private List<CollectionItemView> results;
    private String roomUrl;
    private String title;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.e<T> {
        public a() {
        }

        @Override // Dh.e
        public final void accept(Object obj) throws Throwable {
            BaseResponse baseResponse = (BaseResponse) obj;
            BaseRoomViewModel baseRoomViewModel = BaseRoomViewModel.this;
            baseRoomViewModel.setResponse(baseResponse);
            baseRoomViewModel.onResponse(baseResponse);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Dh.e<Map<String, CollectionItemView>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f48572a;

        public b(List list) {
            this.f48572a = list;
        }

        @Override // Dh.e
        public final void accept(Map<String, CollectionItemView> map) throws Throwable {
            Map<String, CollectionItemView> map2 = map;
            List list = this.f48572a;
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CollectionItemView collectionItemView = map2.get((String) it.next());
                if (collectionItemView != null) {
                    arrayList.add(collectionItemView);
                }
            }
            BaseRoomViewModel baseRoomViewModel = BaseRoomViewModel.this;
            baseRoomViewModel.setResults(arrayList);
            baseRoomViewModel.showPage(baseRoomViewModel.getPageSectionDataSource(arrayList), true);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends w0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<CollectionItemView> f48574c;

        @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
        public final int f(int i10) {
            return getItemAtIndex(i10).getContentType() != 1 ? R.layout.grid_b : R.layout.small_list_d_item;
        }

        @Override // com.apple.android.music.common.w0
        public final List<String> getContentIds() {
            ArrayList arrayList = new ArrayList();
            Iterator<CollectionItemView> it = this.f48574c.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getId());
            }
            return arrayList;
        }

        @Override // com.apple.android.music.common.w0, Z6.f
        public final CollectionItemView getItemAtIndex(int i10) {
            return this.f48574c.get(i10);
        }

        @Override // com.apple.android.music.common.w0, Z6.f
        public final int getItemCount() {
            return this.f48574c.size();
        }
    }

    public BaseRoomViewModel(PageRenderEvent pageRenderEvent) {
        super(pageRenderEvent);
        this.mInstanceState = new Bundle();
        this.isFromCache = false;
        this.mIsHomogeneous = true;
        this.additionalRequests = new LinkedHashMap();
        this.isNextPageUrlInitialized = false;
    }

    private boolean areContentsHomogeneous(w0 w0Var) {
        int itemCount = w0Var.getItemCount();
        int contentType = 0;
        for (int i10 = 0; i10 < itemCount; i10++) {
            CollectionItemView itemAtIndex = w0Var.getItemAtIndex(i10);
            if (contentType == 0) {
                contentType = itemAtIndex.getContentType();
            } else if (contentType != itemAtIndex.getContentType()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean canLaunchFragment(Bundle bundle) {
        if (extractUrlFromBundle(bundle) != null) {
            return true;
        }
        List<String> listExtractItemIds = extractItemIds(bundle);
        return ((listExtractItemIds == null || listExtractItemIds.isEmpty()) && extractCache(bundle) == null) ? false : true;
    }

    private static List<CollectionItemView> extractCache(Bundle bundle) {
        return (List) bundle.getSerializable("cachedLockupResults");
    }

    private static List<String> extractItemIds(Bundle bundle) {
        return (List) bundle.getSerializable("arrayListOfIds");
    }

    private static String extractUrlFromBundle(Bundle bundle) {
        return processRoomUrl(bundle.getString("url"));
    }

    private Collection<T> getAllAdditionalRequests() {
        return this.additionalRequests.values();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public w0 getPageSectionDataSource(List<CollectionItemView> list) {
        c cVar = new c();
        cVar.f48574c = list;
        return cVar;
    }

    private T getResponse() {
        return this.response;
    }

    private List<CollectionItemView> getResults() {
        return this.results;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadRoomData$0(Throwable th2) throws Throwable {
        List<CollectionItemView> list = this.cache;
        if (list != null) {
            loadRoomData(list);
        } else {
            getPageResponse().postValue(new T0<>(U0.FAIL, null, th2));
        }
    }

    private void loadRoomData(String str) {
        BaseResponse response = getResponse();
        if (response != null) {
            onResponse(response);
            return;
        }
        showLoader(true);
        Uri uri = Uri.parse(str);
        HashMap map = new HashMap();
        for (String str2 : uri.getQueryParameterNames()) {
            map.put(str2, uri.getQueryParameter(str2));
        }
        Uri uriBuild = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).build();
        Ah.a compositeDisposable = getCompositeDisposable();
        Mh.m mVarA = C5252f.a(uriBuild.toString(), map, null, getResponseType());
        a aVar = new a();
        D0 d10 = new D0();
        d10.f40435a = new C1443o3(this, 3);
        compositeDisposable.c(mVarA.j(aVar, d10.a()));
    }

    private void loadRoomDataByIds(List<String> list) {
        List<CollectionItemView> results = getResults();
        if (results != null) {
            showPage(getPageSectionDataSource(results), true);
            return;
        }
        showLoader(true);
        getCompositeDisposable().c(p224kb.l.b(list).j(new b(list), new D0().a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onResponse(T t9) {
        onResponseLoaded(t9);
        w0 pageSectionDataSource = getPageSectionDataSource(t9);
        if (pageSectionDataSource.getContentIds().size() != 0 || pageSectionDataSource.getItemCount() != 0) {
            showPage(pageSectionDataSource, false);
            return;
        }
        List<String> list = this.itemIds;
        if (list == null || list.isEmpty()) {
            List<CollectionItemView> list2 = this.cache;
            if (list2 != null) {
                loadRoomData(list2);
                return;
            } else {
                showPage(pageSectionDataSource, false);
                return;
            }
        }
        List<CollectionItemView> list3 = this.cache;
        if (list3 == null || list3.size() != this.itemIds.size()) {
            loadRoomDataByIds(this.itemIds);
        } else {
            loadRoomData(this.cache);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResponse(T t9) {
        this.response = t9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResults(List<CollectionItemView> list) {
        this.results = list;
    }

    private void showLoader(boolean z10) {
        if (z10) {
            getPageResponse().postValue(new T0<>(U0.LOADING, null, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPage(w0 w0Var, boolean z10) {
        this.dataSource = w0Var;
        this.isFromCache = z10;
        this.mIsHomogeneous = areContentsHomogeneous(w0Var);
        Iterator<T> it = getAllAdditionalRequests().iterator();
        while (it.hasNext()) {
            updateDataSourceWithNextPageData(it.next());
        }
        notifyPageChanged(w0Var);
    }

    public void extractFromBundle(Bundle bundle) {
        if (bundle != null) {
            String strProcessRoomUrl = processRoomUrl(bundle.getString("url"));
            if (getRoomUrl() == null) {
                setRoomUrl(strProcessRoomUrl);
            }
            this.title = bundle.getString("titleOfPage");
            this.cache = extractCache(bundle);
            this.itemIds = extractItemIds(bundle);
        }
    }

    public String getContentId(Bundle bundle) {
        return bundle.getString("adamId");
    }

    public int getContentType() {
        w0 w0Var = this.dataSource;
        if (w0Var == null || w0Var.getItemCount() == 0 || this.dataSource.getItemAtIndex(0) == null || !isHomogeneous()) {
            return 0;
        }
        return this.dataSource.getItemAtIndex(0).getContentType();
    }

    public MetricsBase getMetricsBase() {
        return this.metrics;
    }

    public String getNextPageUrl() {
        return this.nextPageUrl;
    }

    public abstract w0 getPageSectionDataSource(T t9);

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public Resources getResources() {
        return StoreResponseViewModel.getContext().getResources();
    }

    public abstract Class<T> getResponseType();

    public String getRoomUrl() {
        return this.roomUrl;
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public String getString(int i10, Object... objArr) {
        return StoreResponseViewModel.getContext().getString(i10, objArr);
    }

    public String getTitle() {
        return this.title;
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public void invalidate() {
        this.response = null;
        this.results = null;
    }

    public boolean isHomogeneous() {
        return this.mIsHomogeneous;
    }

    public boolean isNextPageUrlInitialized() {
        return this.isNextPageUrlInitialized;
    }

    public boolean isShouldShowAsTracklist() {
        T t9 = this.response;
        if (t9 instanceof RoomResponse) {
            return ((RoomResponse) t9).shouldShowAsTracklist();
        }
        return true;
    }

    public void notifyPageChanged(w0 w0Var) {
        getPageResponse().postValue(new T0<>(U0.SUCCESS, w0Var, null));
    }

    public void onResponseLoaded(T t9) {
        if (t9 instanceof MetricsBaseResponse) {
            this.metrics = ((MetricsBaseResponse) t9).getResponseMetricBase();
        }
    }

    public void onRestoreInstaceState(LinearLayoutManager linearLayoutManager) {
        if (linearLayoutManager != null) {
            Bundle bundle = this.mInstanceState;
            String str = BUNDLE_RECYCLER_LAYOUT;
            if (bundle.containsKey(str)) {
                linearLayoutManager.v0(this.mInstanceState.getParcelable(str));
                this.mInstanceState.remove(str);
            }
        }
    }

    public void onSaveInstanceState(LinearLayoutManager linearLayoutManager) {
        if (linearLayoutManager != null) {
            this.mInstanceState.putParcelable(BUNDLE_RECYCLER_LAYOUT, linearLayoutManager.w0());
        }
    }

    public void onViewCreated() {
        reload();
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public void reload() {
        if (getRoomUrl() != null) {
            loadRoomData(getRoomUrl());
            return;
        }
        List<String> list = this.itemIds;
        if (list == null || list.isEmpty()) {
            List<CollectionItemView> list2 = this.cache;
            if (list2 != null) {
                loadRoomData(list2);
                return;
            }
            return;
        }
        List<CollectionItemView> list3 = this.cache;
        if (list3 == null || list3.size() != this.itemIds.size()) {
            loadRoomDataByIds(this.itemIds);
        } else {
            loadRoomData(this.cache);
        }
    }

    public void setNextPageUrl(String str) {
        this.nextPageUrl = str;
    }

    public void setNextPageUrlInitialized(boolean z10) {
        this.isNextPageUrlInitialized = z10;
    }

    public void setRoomUrl(String str) {
        if (str != this.roomUrl) {
            this.response = null;
        }
        this.roomUrl = str;
    }

    public abstract void updateDataSourceWithNextPageData(T t9);

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public String getString(int i10) {
        return StoreResponseViewModel.getContext().getString(i10);
    }

    private void loadRoomData(List<CollectionItemView> list) {
        showLoader(true);
        showPage(getPageSectionDataSource(list), true);
    }

    private static String processRoomUrl(String str) {
        return str;
    }
}
