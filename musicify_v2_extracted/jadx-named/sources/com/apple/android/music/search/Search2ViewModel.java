package com.apple.android.music.search;

import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.common.StoreResponseViewModel;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiSearchSession;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p076Da.AbstractC0841a;
import p083Dh.InterfaceC0873e;
import p118F9.C1369o;
import p201J9.InterfaceC2854a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 ]*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001^B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0012\u0010\u0010J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u000e2\b\u0010*\u001a\u0004\u0018\u00010'¢\u0006\u0004\b+\u0010,J\u0011\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b.\u0010/R\"\u00100\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b0\u0010\u0019\"\u0004\b2\u0010\u001bR\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00101R$\u00104\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010:R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010:R\"\u0010;\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00101\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010\u001bR\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\f0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R$\u0010@\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010:\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\u0010R$\u0010D\u001a\u0004\u0018\u00010-8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010/\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR \u0010P\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010?R.\u0010R\u001a\u0004\u0018\u00010\f2\b\u0010Q\u001a\u0004\u0018\u00010\f8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010:\u001a\u0004\bS\u0010B\"\u0004\bT\u0010\u0010R.\u0010U\u001a\u0004\u0018\u00010\f2\b\u0010Q\u001a\u0004\u0018\u00010\f8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010:\u001a\u0004\bV\u0010B\"\u0004\bW\u0010\u0010R\"\u0010X\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bX\u00101\u001a\u0004\bX\u0010\u0019\"\u0004\bY\u0010\u001bR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0Z8F¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006_"}, m26487d2 = {"Lcom/apple/android/music/search/Search2ViewModel;", "T", "Lcom/apple/android/music/common/StoreResponseViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "hintTerm", "", "changeIntoHintState", "(Ljava/lang/String;)V", "queryTerm", "changeIntoQueryState", "changeIntoInitialState", "()V", "currentQueryTerm", "setCurrentQueryTerm", "", "showDataEmpty", "()Z", "setShowDataEmpty", "(Z)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "Landroidx/lifecycle/C;", "lifecycleOwner", "observeWithLifeCycleOwner", "(Landroidx/lifecycle/C;)V", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getPidLiveData", "()Landroidx/lifecycle/MutableLiveData;", LookupType.ITEM, "getPid", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "createSearchSession", "()Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "isLoading", "Z", "setLoading", "LDa/a$a;", "searchType", "LDa/a$a;", "getSearchType", "()LDa/a$a;", "setSearchType", "(LDa/a$a;)V", "Ljava/lang/String;", "forceRequery", "getForceRequery", "setForceRequery", "currentQueryTermLiveData", "Landroidx/lifecycle/MutableLiveData;", "lastSearchedTerm", "getLastSearchedTerm", "()Ljava/lang/String;", "setLastSearchedTerm", "searchSession", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "getSearchSession", "setSearchSession", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "apiRepo", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "getApiRepo", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "setApiRepo", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;)V", "mediaPidLiveData", "value", "lastHintSearchTerm", "getLastHintSearchTerm", "setLastHintSearchTerm", "lastSocialProfiletSearchTerm", "getLastSocialProfiletSearchTerm", "setLastSocialProfiletSearchTerm", "isAddMusicMode", "setAddMusicMode", "Landroidx/lifecycle/H;", "getCurrentQueryTerm", "()Landroidx/lifecycle/H;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class Search2ViewModel<T> extends StoreResponseViewModel<T> {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final String TAG = "Search2ViewModel";
    private MediaApiRepository apiRepo;
    private final MutableLiveData<String> currentQueryTermLiveData;
    private boolean forceRequery;
    private String hintTerm;
    private boolean isAddMusicMode;
    private boolean isLoading;
    private String lastHintSearchTerm;
    private String lastSearchedTerm;
    private String lastSocialProfiletSearchTerm;
    private MutableLiveData<MediaEntity> mediaPidLiveData;
    private String queryTerm;
    private MediaApiSearchSession searchSession;
    private AbstractC0841a.a searchType;
    private boolean showDataEmpty;

    /* JADX INFO: renamed from: com.apple.android.music.search.Search2ViewModel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Search2ViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.apiRepo = MediaApiRepositoryHolder.INSTANCE.getInstance();
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.currentQueryTermLiveData = mutableLiveData;
        mutableLiveData.setValue("");
        createSearchSession();
    }

    private final MediaApiSearchSession createSearchSession() {
        if (this.searchSession == null) {
            this.searchSession = MediaApiRepository.DefaultImpls.createMediaApiSearchSession$default(MediaApiRepositoryHolder.INSTANCE.getInstance(), sessionType(), C9161c0.m12808a(this), null, 4, null);
        }
        return this.searchSession;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPid$lambda$0(MediaEntity mediaEntity, Search2ViewModel search2ViewModel, Long l) {
        if (l != null) {
            if (mediaEntity != null) {
                mediaEntity.setPersistentId(l.longValue());
            }
            MutableLiveData<MediaEntity> pidLiveData = search2ViewModel.getPidLiveData();
            if (pidLiveData != null) {
                pidLiveData.postValue(mediaEntity);
            }
        }
    }

    public final void changeIntoHintState(String hintTerm) {
        this.hintTerm = hintTerm;
        this.queryTerm = null;
    }

    public final void changeIntoInitialState() {
        this.queryTerm = null;
        this.hintTerm = null;
    }

    public final void changeIntoQueryState(String queryTerm) {
        this.queryTerm = queryTerm;
        this.hintTerm = null;
    }

    public final MediaApiRepository getApiRepo() {
        return this.apiRepo;
    }

    public final AbstractC9138H<String> getCurrentQueryTerm() {
        return this.currentQueryTermLiveData;
    }

    public final boolean getForceRequery() {
        return this.forceRequery;
    }

    public final String getLastHintSearchTerm() {
        return this.lastHintSearchTerm;
    }

    public final String getLastSearchedTerm() {
        return this.lastSearchedTerm;
    }

    public final String getLastSocialProfiletSearchTerm() {
        return this.lastSocialProfiletSearchTerm;
    }

    public final void getPid(final MediaEntity item) {
        CollectionItemView collectionItemView = item != null ? item.toCollectionItemView(null) : null;
        BaseContentItem baseContentItem = collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null;
        if (baseContentItem != null) {
            baseContentItem.getTitle();
        }
        if (baseContentItem != null) {
            baseContentItem.getId();
        }
        getCompositeDisposable().mo316c(C1369o.m2317n(baseContentItem).m32295j(new InterfaceC0873e() { // from class: com.apple.android.music.search.c
            @Override // p083Dh.InterfaceC0873e
            public final void accept(Object obj) {
                Search2ViewModel.getPid$lambda$0(item, this, (Long) obj);
            }
        }, C1369o.m2308e()));
    }

    public final MutableLiveData<MediaEntity> getPidLiveData() {
        if (this.mediaPidLiveData == null) {
            this.mediaPidLiveData = new MutableLiveData<>();
        }
        return this.mediaPidLiveData;
    }

    public final InterfaceC2854a getPlaylistSession() {
        InterfaceC15614a interfaceC15614a = this.activityLevelAttributesReaderInterface;
        if (interfaceC15614a != null) {
            return (InterfaceC2854a) interfaceC15614a.getAttributeValue(32, InterfaceC2854a.class);
        }
        return null;
    }

    public final MediaApiSearchSession getSearchSession() {
        return this.searchSession;
    }

    public final AbstractC0841a.a getSearchType() {
        return this.searchType;
    }

    /* JADX INFO: renamed from: isAddMusicMode, reason: from getter */
    public boolean getIsAddMusicMode() {
        return this.isAddMusicMode;
    }

    /* JADX INFO: renamed from: isLoading, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public void observeWithLifeCycleOwner(InterfaceC9131C lifecycleOwner) {
        C19981l.m26525g(lifecycleOwner, "lifecycleOwner");
    }

    public abstract MediaApiRepository.SearchSessionType sessionType();

    public void setAddMusicMode(boolean z10) {
        this.isAddMusicMode = z10;
    }

    public final void setApiRepo(MediaApiRepository mediaApiRepository) {
        C19981l.m26525g(mediaApiRepository, "<set-?>");
        this.apiRepo = mediaApiRepository;
    }

    public final void setCurrentQueryTerm(String currentQueryTerm) {
        C19981l.m26525g(currentQueryTerm, "currentQueryTerm");
        this.currentQueryTermLiveData.setValue(currentQueryTerm);
    }

    public final void setForceRequery(boolean z10) {
        this.forceRequery = z10;
    }

    public final void setLastHintSearchTerm(String str) {
        this.lastHintSearchTerm = str;
    }

    public final void setLastSearchedTerm(String str) {
        this.lastSearchedTerm = str;
    }

    public final void setLastSocialProfiletSearchTerm(String str) {
        this.lastSocialProfiletSearchTerm = str;
    }

    public final void setLoading(boolean z10) {
        this.isLoading = z10;
    }

    public final void setSearchSession(MediaApiSearchSession mediaApiSearchSession) {
        this.searchSession = mediaApiSearchSession;
    }

    public final void setSearchType(AbstractC0841a.a aVar) {
        this.searchType = aVar;
    }

    public final void setShowDataEmpty(boolean showDataEmpty) {
        this.showDataEmpty = showDataEmpty;
    }

    /* JADX INFO: renamed from: showDataEmpty, reason: from getter */
    public final boolean getShowDataEmpty() {
        return this.showDataEmpty;
    }
}
