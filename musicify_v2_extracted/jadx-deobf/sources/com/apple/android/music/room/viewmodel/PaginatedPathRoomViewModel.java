package com.apple.android.music.room.viewmodel;

import ai.C8535l;
import ai.InterfaceC8534k;
import android.app.Application;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.AbstractC9299T;
import androidx.paging.C9322i;
import androidx.paging.C9324j;
import androidx.paging.LivePagedList;
import bi.C10083v;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p053C9.C0584G;
import p106Ei.C1118N;
import p128Fj.C1464m;
import p196J4.C2658Y;
import p292Nj.AbstractC4044C;
import p292Nj.C4110k0;
import p346Qa.C4775a;
import p402T4.C6354x0;
import p424U5.C6644e;
import p840r.C22896c;
import p951xa.C25076a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 >2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001?B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f0\u0007¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00100\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u001d\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00100\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R.\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+\"\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\t0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R)\u0010=\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0010018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u0010<¨\u0006@"}, m26487d2 = {"Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;", "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/H;", "Landroidx/paging/T;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "loadInitial", "()Landroidx/lifecycle/H;", "", "getLoadedItemsResult", "onCleared", "()V", "Lcom/apple/android/music/common/T0;", "getLiveResult", "load", "", "path", "Ljava/lang/String;", "getPath", "()Ljava/lang/String;", "setPath", "(Ljava/lang/String;)V", "", "pathQueryParams", "Ljava/util/Map;", "getPathQueryParams", "()Ljava/util/Map;", "setPathQueryParams", "(Ljava/util/Map;)V", "", "paginationSize", "I", "getPaginationSize", "()I", "setPaginationSize", "(I)V", "", "isFromCanvasPage", "Z", "()Z", "setFromCanvasPage", "(Z)V", "", "mLoadedItems", "Ljava/util/List;", "Landroidx/lifecycle/MutableLiveData;", "mLoadedItemsResult", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/paging/T$d;", "mPageConfig$delegate", "Lai/k;", "getMPageConfig", "()Landroidx/paging/T$d;", "mPageConfig", "mStatusResult$delegate", "getMStatusResult", "()Landroidx/lifecycle/MutableLiveData;", "mStatusResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PaginatedPathRoomViewModel extends BaseMediaApiRoomViewModel<Unit> {
    public static final int $stable = 8;
    public static final int DEFAULT_PAGINATION_SIZE = 10;
    private static final String TAG = "PaginatedPathRoomViewModel";
    private boolean isFromCanvasPage;
    private final List<MediaEntity> mLoadedItems;
    private final MutableLiveData<List<MediaEntity>> mLoadedItemsResult;

    /* JADX INFO: renamed from: mPageConfig$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mPageConfig;

    /* JADX INFO: renamed from: mStatusResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mStatusResult;
    private int paginationSize;
    private String path;
    private Map<String, String> pathQueryParams;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaginatedPathRoomViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.pathQueryParams = C0584G.m1154l();
        this.paginationSize = 10;
        this.mLoadedItems = new ArrayList();
        this.mLoadedItemsResult = new MutableLiveData<>();
        this.mPageConfig = C8535l.m11031b(new C1464m(this, 17));
        this.mStatusResult = C8535l.m11031b(new C4775a(7));
    }

    private final AbstractC9299T.d getMPageConfig() {
        return (AbstractC9299T.d) this.mPageConfig.getValue();
    }

    private final MutableLiveData<C11590T0<Unit>> getMStatusResult() {
        return (MutableLiveData) this.mStatusResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List loadInitial$lambda$2(PaginatedPathRoomViewModel paginatedPathRoomViewModel, List loadedPage) {
        C19981l.m26525g(loadedPage, "loadedPage");
        List list = loadedPage;
        if (!list.isEmpty()) {
            loadedPage.size();
            MediaEntity mediaEntity = (MediaEntity) C10083v.m14448d0(loadedPage);
            if (mediaEntity != null) {
                mediaEntity.getTitle();
            }
            MediaEntity mediaEntity2 = (MediaEntity) C10083v.m14457m0(loadedPage);
            if (mediaEntity2 != null) {
                mediaEntity2.getTitle();
            }
            paginatedPathRoomViewModel.mLoadedItems.addAll(list);
            paginatedPathRoomViewModel.mLoadedItemsResult.postValue(paginatedPathRoomViewModel.mLoadedItems);
        }
        return loadedPage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC9299T.d mPageConfig_delegate$lambda$0(PaginatedPathRoomViewModel paginatedPathRoomViewModel) {
        AbstractC9299T.d.a aVar = new AbstractC9299T.d.a();
        aVar.f33117d = false;
        aVar.m13179b(paginatedPathRoomViewModel.paginationSize);
        return aVar.m13178a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mStatusResult_delegate$lambda$1() {
        return new MutableLiveData();
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public AbstractC9138H<C11590T0<Unit>> getLiveResult() {
        return getMStatusResult();
    }

    public final AbstractC9138H<List<MediaEntity>> getLoadedItemsResult() {
        return this.mLoadedItemsResult;
    }

    public final int getPaginationSize() {
        return this.paginationSize;
    }

    public final String getPath() {
        return this.path;
    }

    public final Map<String, String> getPathQueryParams() {
        return this.pathQueryParams;
    }

    /* JADX INFO: renamed from: isFromCanvasPage, reason: from getter */
    public final boolean getIsFromCanvasPage() {
        return this.isFromCanvasPage;
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public AbstractC9138H<C11590T0<Unit>> load() {
        return getLiveResult();
    }

    public final AbstractC9138H<AbstractC9299T<MediaEntity>> loadInitial() {
        this.mLoadedItems.clear();
        this.mLoadedItemsResult.postValue(this.mLoadedItems);
        C9324j c9324j = new C9324j(new C25076a(this.path, this.pathQueryParams, getMStatusResult(), C9161c0.m12808a(this), this.isFromCanvasPage), new C2658Y(new C6644e(this, 11), 2));
        AbstractC9299T.d config = getMPageConfig();
        C19981l.m26525g(config, "config");
        C4110k0 c4110k0 = C4110k0.f13810a;
        AbstractC4044C abstractC4044CM1831d = C1118N.m1831d(C22896c.f76369e);
        return new LivePagedList(c4110k0, null, config, null, new C6354x0(abstractC4044CM1831d, new C9322i(abstractC4044CM1831d, c9324j)), C1118N.m1831d(C22896c.f76368d), abstractC4044CM1831d);
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        this.mLoadedItems.clear();
        this.mLoadedItemsResult.postValue(this.mLoadedItems);
    }

    public final void setFromCanvasPage(boolean z10) {
        this.isFromCanvasPage = z10;
    }

    public final void setPaginationSize(int i10) {
        this.paginationSize = i10;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setPathQueryParams(Map<String, String> map) {
        C19981l.m26525g(map, "<set-?>");
        this.pathQueryParams = map;
    }
}
