package com.apple.android.music.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 ]*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001^B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0012\u0010\u0010J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u000e2\b\u0010*\u001a\u0004\u0018\u00010'¢\u0006\u0004\b+\u0010,J\u0011\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b.\u0010/R\"\u00100\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b0\u0010\u0019\"\u0004\b2\u0010\u001bR\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00101R$\u00104\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010:R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010:R\"\u0010;\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00101\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010\u001bR\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\f0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R$\u0010@\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010:\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\u0010R$\u0010D\u001a\u0004\u0018\u00010-8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010/\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR \u0010P\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010?R.\u0010R\u001a\u0004\u0018\u00010\f2\b\u0010Q\u001a\u0004\u0018\u00010\f8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010:\u001a\u0004\bS\u0010B\"\u0004\bT\u0010\u0010R.\u0010U\u001a\u0004\u0018\u00010\f2\b\u0010Q\u001a\u0004\u0018\u00010\f8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010:\u001a\u0004\bV\u0010B\"\u0004\bW\u0010\u0010R\"\u0010X\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bX\u00101\u001a\u0004\bX\u0010\u0019\"\u0004\bY\u0010\u001bR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0Z8F¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006_"}, d2 = {"Lcom/apple/android/music/search/Search2ViewModel;", "T", "Lcom/apple/android/music/common/StoreResponseViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "hintTerm", "", "changeIntoHintState", "(Ljava/lang/String;)V", "queryTerm", "changeIntoQueryState", "changeIntoInitialState", "()V", "currentQueryTerm", "setCurrentQueryTerm", "", "showDataEmpty", "()Z", "setShowDataEmpty", "(Z)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "Landroidx/lifecycle/C;", "lifecycleOwner", "observeWithLifeCycleOwner", "(Landroidx/lifecycle/C;)V", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getPidLiveData", "()Landroidx/lifecycle/MutableLiveData;", "item", "getPid", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "createSearchSession", "()Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "isLoading", "Z", "setLoading", "LDa/a$a;", "searchType", "LDa/a$a;", "getSearchType", "()LDa/a$a;", "setSearchType", "(LDa/a$a;)V", "Ljava/lang/String;", "forceRequery", "getForceRequery", "setForceRequery", "currentQueryTermLiveData", "Landroidx/lifecycle/MutableLiveData;", "lastSearchedTerm", "getLastSearchedTerm", "()Ljava/lang/String;", "setLastSearchedTerm", "searchSession", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "getSearchSession", "setSearchSession", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "apiRepo", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "getApiRepo", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "setApiRepo", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;)V", "mediaPidLiveData", "value", "lastHintSearchTerm", "getLastHintSearchTerm", "setLastHintSearchTerm", "lastSocialProfiletSearchTerm", "getLastSocialProfiletSearchTerm", "setLastSocialProfiletSearchTerm", "isAddMusicMode", "setAddMusicMode", "Landroidx/lifecycle/H;", "getCurrentQueryTerm", "()Landroidx/lifecycle/H;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Search2ViewModel<T> extends com.apple.android.music.common.StoreResponseViewModel<T> {
    public static final int $stable = 8;
    public static final com.apple.android.music.search.Search2ViewModel.a Companion = null;
    private static final java.lang.String TAG = "Search2ViewModel";
    private com.apple.android.music.mediaapi.repository.MediaApiRepository apiRepo;
    private final androidx.lifecycle.MutableLiveData<java.lang.String> currentQueryTermLiveData;
    private boolean forceRequery;
    private java.lang.String hintTerm;
    private boolean isAddMusicMode;
    private boolean isLoading;
    private java.lang.String lastHintSearchTerm;
    private java.lang.String lastSearchedTerm;
    private java.lang.String lastSocialProfiletSearchTerm;
    private androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.models.MediaEntity> mediaPidLiveData;
    private java.lang.String queryTerm;
    private com.apple.android.music.mediaapi.repository.MediaApiSearchSession searchSession;
    private Da.a.EnumC0030a searchType;
    private boolean showDataEmpty;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.search.Search2ViewModel$a r0 = new com.apple.android.music.search.Search2ViewModel$a
            r0.<init>()
            com.apple.android.music.search.Search2ViewModel.Companion = r0
            return
    }

    public Search2ViewModel(com.apple.android.music.viewmodel.a r2, com.apple.android.music.viewmodel.a r3, com.apple.android.music.library2.LibraryViewModel r4, com.apple.android.music.viewmodel.c r5) {
            r1 = this;
            java.lang.String r0 = "activityLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "playerLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "notifyActivityOfChanges"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>(r2, r3, r4, r5)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r2 = r2.getInstance()
            r1.apiRepo = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.currentQueryTermLiveData = r2
            java.lang.String r3 = ""
            r2.setValue(r3)
            r1.createSearchSession()
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.search.Search2ViewModel.TAG
            return r0
    }

    public static /* synthetic */ void b(com.apple.android.music.mediaapi.models.MediaEntity r0, com.apple.android.music.search.Search2ViewModel r1, java.lang.Long r2) {
            getPid$lambda$0(r0, r1, r2)
            return
    }

    private final com.apple.android.music.mediaapi.repository.MediaApiSearchSession createSearchSession() {
            r7 = this;
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0 = r7.searchSession
            if (r0 != 0) goto L1b
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r0.getInstance()
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r2 = r7.sessionType()
            u3.a r3 = androidx.lifecycle.c0.a(r7)
            r6 = 0
            r4 = 0
            r5 = 4
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.DefaultImpls.createMediaApiSearchSession$default(r1, r2, r3, r4, r5, r6)
            r7.searchSession = r0
        L1b:
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r7 = r7.searchSession
            return r7
    }

    private static final void getPid$lambda$0(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.search.Search2ViewModel r3, java.lang.Long r4) {
            if (r4 == 0) goto L14
            if (r2 == 0) goto Lb
            long r0 = r4.longValue()
            r2.setPersistentId(r0)
        Lb:
            androidx.lifecycle.MutableLiveData r3 = r3.getPidLiveData()
            if (r3 == 0) goto L14
            r3.postValue(r2)
        L14:
            return
    }

    public final void changeIntoHintState(java.lang.String r1) {
            r0 = this;
            r0.hintTerm = r1
            r1 = 0
            r0.queryTerm = r1
            return
    }

    public final void changeIntoInitialState() {
            r1 = this;
            r0 = 0
            r1.queryTerm = r0
            r1.hintTerm = r0
            return
    }

    public final void changeIntoQueryState(java.lang.String r1) {
            r0 = this;
            r0.queryTerm = r1
            r1 = 0
            r0.hintTerm = r1
            return
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiRepository getApiRepo() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepository r0 = r0.apiRepo
            return r0
    }

    public final androidx.lifecycle.H<java.lang.String> getCurrentQueryTerm() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.currentQueryTermLiveData
            return r0
    }

    public final boolean getForceRequery() {
            r0 = this;
            boolean r0 = r0.forceRequery
            return r0
    }

    public final java.lang.String getLastHintSearchTerm() {
            r0 = this;
            java.lang.String r0 = r0.lastHintSearchTerm
            return r0
    }

    public final java.lang.String getLastSearchedTerm() {
            r0 = this;
            java.lang.String r0 = r0.lastSearchedTerm
            return r0
    }

    public final java.lang.String getLastSocialProfiletSearchTerm() {
            r0 = this;
            java.lang.String r0 = r0.lastSocialProfiletSearchTerm
            return r0
    }

    public final void getPid(com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L8
            com.apple.android.music.model.CollectionItemView r1 = r4.toCollectionItemView(r0)
            goto L9
        L8:
            r1 = r0
        L9:
            boolean r2 = r1 instanceof com.apple.android.music.model.BaseContentItem
            if (r2 == 0) goto L10
            r0 = r1
            com.apple.android.music.model.BaseContentItem r0 = (com.apple.android.music.model.BaseContentItem) r0
        L10:
            if (r0 == 0) goto L15
            r0.getTitle()
        L15:
            if (r0 == 0) goto L1a
            r0.getId()
        L1a:
            zh.m r0 = F9.o.n(r0)
            com.apple.android.music.search.c r1 = new com.apple.android.music.search.c
            r1.<init>(r4, r3)
            Dh.e r4 = F9.o.e()
            Hh.f r4 = r0.j(r1, r4)
            Ah.a r3 = r3.getCompositeDisposable()
            r3.c(r4)
            return
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.models.MediaEntity> getPidLiveData() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r1.mediaPidLiveData
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mediaPidLiveData = r0
        Lb:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.mediaPidLiveData
            return r1
    }

    public final J9.a getPlaylistSession() {
            r2 = this;
            com.apple.android.music.viewmodel.a r2 = r2.activityLevelAttributesReaderInterface
            if (r2 == 0) goto Lf
            r0 = 32
            java.lang.Class<J9.a> r1 = J9.a.class
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            J9.a r2 = (J9.a) r2
            return r2
        Lf:
            r2 = 0
            return r2
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiSearchSession getSearchSession() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0 = r0.searchSession
            return r0
    }

    public final Da.a.EnumC0030a getSearchType() {
            r0 = this;
            Da.a$a r0 = r0.searchType
            return r0
    }

    public boolean isAddMusicMode() {
            r0 = this;
            boolean r0 = r0.isAddMusicMode
            return r0
    }

    public final boolean isLoading() {
            r0 = this;
            boolean r0 = r0.isLoading
            return r0
    }

    public void observeWithLifeCycleOwner(androidx.lifecycle.C r1) {
            r0 = this;
            java.lang.String r0 = "lifecycleOwner"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public abstract com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType sessionType();

    public void setAddMusicMode(boolean r1) {
            r0 = this;
            r0.isAddMusicMode = r1
            return
    }

    public final void setApiRepo(com.apple.android.music.mediaapi.repository.MediaApiRepository r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.apiRepo = r2
            return
    }

    public final void setCurrentQueryTerm(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "currentQueryTerm"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MutableLiveData<java.lang.String> r1 = r1.currentQueryTermLiveData
            r1.setValue(r2)
            return
    }

    public final void setForceRequery(boolean r1) {
            r0 = this;
            r0.forceRequery = r1
            return
    }

    public final void setLastHintSearchTerm(java.lang.String r1) {
            r0 = this;
            r0.lastHintSearchTerm = r1
            return
    }

    public final void setLastSearchedTerm(java.lang.String r1) {
            r0 = this;
            r0.lastSearchedTerm = r1
            return
    }

    public final void setLastSocialProfiletSearchTerm(java.lang.String r1) {
            r0 = this;
            r0.lastSocialProfiletSearchTerm = r1
            return
    }

    public final void setLoading(boolean r1) {
            r0 = this;
            r0.isLoading = r1
            return
    }

    public final void setSearchSession(com.apple.android.music.mediaapi.repository.MediaApiSearchSession r1) {
            r0 = this;
            r0.searchSession = r1
            return
    }

    public final void setSearchType(Da.a.EnumC0030a r1) {
            r0 = this;
            r0.searchType = r1
            return
    }

    public final void setShowDataEmpty(boolean r1) {
            r0 = this;
            r0.showDataEmpty = r1
            return
    }

    public final boolean showDataEmpty() {
            r0 = this;
            boolean r0 = r0.showDataEmpty
            return r0
    }
}
