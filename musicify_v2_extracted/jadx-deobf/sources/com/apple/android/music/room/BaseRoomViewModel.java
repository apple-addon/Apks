package com.apple.android.music.room;

import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.apple.android.music.R;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.StoreResponseViewModel;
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
import p017Ah.C0135a;
import p083Dh.InterfaceC0873e;
import p196J4.C2756o3;
import p270Mh.C3759m;
import p734kb.C19892f;
import p734kb.C19898l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseRoomViewModel<T extends BaseResponse> extends StoreResponseViewModel<C12174w0> {
    private static final String BUNDLE_RECYCLER_LAYOUT = BaseRoomViewModel.class.getName().concat(".BUNDLE_RECYCLER_LAYOUT");
    private Map<String, T> additionalRequests;
    private List<CollectionItemView> cache;
    public C12174w0 dataSource;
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

    /* JADX INFO: renamed from: com.apple.android.music.room.BaseRoomViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C14536a implements InterfaceC0873e<T> {
        public C14536a() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) throws Throwable {
            BaseResponse baseResponse = (BaseResponse) obj;
            BaseRoomViewModel baseRoomViewModel = BaseRoomViewModel.this;
            baseRoomViewModel.setResponse(baseResponse);
            baseRoomViewModel.onResponse(baseResponse);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.BaseRoomViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C14537b implements InterfaceC0873e<Map<String, CollectionItemView>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f49932a;

        public C14537b(List list) {
            this.f49932a = list;
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Map<String, CollectionItemView> map) throws Throwable {
            Map<String, CollectionItemView> map2 = map;
            List list = this.f49932a;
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

    /* JADX INFO: renamed from: com.apple.android.music.room.BaseRoomViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C14538c extends C12174w0 {

        /* JADX INFO: renamed from: c */
        public List<CollectionItemView> f49934c;

        @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.InterfaceC10579L1
        /* JADX INFO: renamed from: f */
        public final int mo7344f(int i10) {
            return getItemAtIndex(i10).getContentType() != 1 ? R.layout.grid_b : R.layout.small_list_d_item;
        }

        @Override // com.apple.android.music.common.C12174w0
        public final List<String> getContentIds() {
            ArrayList arrayList = new ArrayList();
            Iterator<CollectionItemView> it = this.f49934c.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getId());
            }
            return arrayList;
        }

        @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
        public final CollectionItemView getItemAtIndex(int i10) {
            return this.f49934c.get(i10);
        }

        @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
        public final int getItemCount() {
            return this.f49934c.size();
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

    private boolean areContentsHomogeneous(C12174w0 c12174w0) {
        int itemCount = c12174w0.getItemCount();
        int contentType = 0;
        for (int i10 = 0; i10 < itemCount; i10++) {
            CollectionItemView itemAtIndex = c12174w0.getItemAtIndex(i10);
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
    public C12174w0 getPageSectionDataSource(List<CollectionItemView> list) {
        C14538c c14538c = new C14538c();
        c14538c.f49934c = list;
        return c14538c;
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
            getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, th2));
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
        C0135a compositeDisposable = getCompositeDisposable();
        C3759m c3759mM26350a = C19892f.m26350a(uriBuild.toString(), map, null, getResponseType());
        C14536a c14536a = new C14536a();
        C11497D0 c11497d0 = new C11497D0();
        c11497d0.f41620a = new C2756o3(this, 3);
        compositeDisposable.mo316c(c3759mM26350a.m32295j(c14536a, c11497d0.m15767a()));
    }

    private void loadRoomDataByIds(List<String> list) {
        List<CollectionItemView> results = getResults();
        if (results != null) {
            showPage(getPageSectionDataSource(results), true);
            return;
        }
        showLoader(true);
        getCompositeDisposable().mo316c(C19898l.m26354b(list).m32295j(new C14537b(list), new C11497D0().m15767a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onResponse(T t9) {
        onResponseLoaded(t9);
        C12174w0 pageSectionDataSource = getPageSectionDataSource(t9);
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
            getPageResponse().postValue(new C11590T0<>(EnumC11592U0.LOADING, null, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPage(C12174w0 c12174w0, boolean z10) {
        this.dataSource = c12174w0;
        this.isFromCache = z10;
        this.mIsHomogeneous = areContentsHomogeneous(c12174w0);
        Iterator<T> it = getAllAdditionalRequests().iterator();
        while (it.hasNext()) {
            updateDataSourceWithNextPageData(it.next());
        }
        notifyPageChanged(c12174w0);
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
        C12174w0 c12174w0 = this.dataSource;
        if (c12174w0 == null || c12174w0.getItemCount() == 0 || this.dataSource.getItemAtIndex(0) == null || !isHomogeneous()) {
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

    public abstract C12174w0 getPageSectionDataSource(T t9);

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

    public void notifyPageChanged(C12174w0 c12174w0) {
        getPageResponse().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, c12174w0, null));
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
                linearLayoutManager.mo13419v0(this.mInstanceState.getParcelable(str));
                this.mInstanceState.remove(str);
            }
        }
    }

    public void onSaveInstanceState(LinearLayoutManager linearLayoutManager) {
        if (linearLayoutManager != null) {
            this.mInstanceState.putParcelable(BUNDLE_RECYCLER_LAYOUT, linearLayoutManager.mo13422w0());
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
