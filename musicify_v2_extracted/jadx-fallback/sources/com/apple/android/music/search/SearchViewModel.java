package com.apple.android.music.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SearchViewModel<T> extends com.apple.android.music.common.StoreResponseViewModel<T> {
    final java.lang.String TAG;
    public com.apple.android.music.mediaapi.models.internals.Citation[] citations;
    private androidx.lifecycle.MutableLiveData<java.lang.String> currentQueryTermLiveData;
    com.apple.android.music.model.SearchHintPageResponse hintResponse;
    private java.lang.String hintTerm;
    public boolean isLoading;
    private boolean isMusicAddedMode;
    protected java.lang.String lastHintSearchTerm;
    protected java.lang.String lastSearchedTerm;
    public com.apple.android.music.mediaapi.models.internals.QueryContextLink[] links;
    private java.lang.Boolean mSearchCloseButtonClicked;
    private java.lang.Boolean mShowKeyboardAutomatically;
    private java.lang.String mTypingTerm;
    private java.lang.String newSearchTerm;
    public com.apple.android.music.mediaapi.models.QueryContext queryContext;
    private java.lang.String queryTerm;
    Da.a.EnumC0030a searchType;
    private boolean showDataEmpty;

    public SearchViewModel(com.apple.android.music.figarometrics.events.PageRenderEvent r1) {
            r0 = this;
            r0.<init>(r1)
            java.lang.String r1 = "SearchViewModel"
            r0.TAG = r1
            r1 = 0
            r0.isLoading = r1
            r0.showDataEmpty = r1
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.mShowKeyboardAutomatically = r1
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.mSearchCloseButtonClicked = r1
            r1 = 0
            r0.citations = r1
            r0.links = r1
            r0.queryContext = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.currentQueryTermLiveData = r1
            java.lang.String r0 = ""
            r1.setValue(r0)
            return
    }

    public void changeIntoHintState(java.lang.String r1) {
            r0 = this;
            r0.hintTerm = r1
            r1 = 0
            r0.queryTerm = r1
            return
    }

    public void changeIntoInitialState() {
            r1 = this;
            r0 = 0
            r1.queryTerm = r0
            r1.hintTerm = r0
            return
    }

    public void changeIntoQueryState(java.lang.String r1) {
            r0 = this;
            r0.queryTerm = r1
            r1 = 0
            r0.hintTerm = r1
            return
    }

    public androidx.lifecycle.H<java.lang.String> getCurrentQueryTerm() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.currentQueryTermLiveData
            return r0
    }

    public com.apple.android.music.model.SearchHintPageResponse getHintResponse() {
            r0 = this;
            com.apple.android.music.model.SearchHintPageResponse r0 = r0.hintResponse
            return r0
    }

    public java.lang.String getHintTerm() {
            r0 = this;
            java.lang.String r0 = r0.hintTerm
            return r0
    }

    public java.lang.String getLastHintSearchTerm() {
            r0 = this;
            java.lang.String r0 = r0.lastHintSearchTerm
            return r0
    }

    public java.lang.String getLastSearchedTerm() {
            r0 = this;
            java.lang.String r0 = r0.lastSearchedTerm
            return r0
    }

    public java.lang.String getNewSearchTerm() {
            r0 = this;
            java.lang.String r0 = r0.newSearchTerm
            return r0
    }

    public java.lang.String getQueryTerm() {
            r0 = this;
            java.lang.String r0 = r0.queryTerm
            return r0
    }

    public Da.a.EnumC0030a getSearchType() {
            r0 = this;
            Da.a$a r0 = r0.searchType
            return r0
    }

    public java.lang.Boolean getShowSearchKeyboardAutomatically() {
            r0 = this;
            java.lang.Boolean r0 = r0.mShowKeyboardAutomatically
            return r0
    }

    public java.lang.String getTypingTerm() {
            r0 = this;
            java.lang.String r0 = r0.mTypingTerm
            return r0
    }

    public boolean isAddMusicMode() {
            r0 = this;
            boolean r0 = r0.isMusicAddedMode
            return r0
    }

    public java.lang.Boolean isSearchCloseButtonClicked() {
            r0 = this;
            java.lang.Boolean r0 = r0.mSearchCloseButtonClicked
            return r0
    }

    public void setAddMusicMode(boolean r1) {
            r0 = this;
            r0.isMusicAddedMode = r1
            return
    }

    public void setCurrentQueryTerm(java.lang.String r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.currentQueryTermLiveData
            r0.setValue(r1)
            return
    }

    public void setNewSearchTerm(java.lang.String r1) {
            r0 = this;
            r0.newSearchTerm = r1
            return
    }

    public void setSearchCloseButtonClicked(java.lang.Boolean r1) {
            r0 = this;
            r0.mSearchCloseButtonClicked = r1
            return
    }

    public void setSearchType(Da.a.EnumC0030a r1) {
            r0 = this;
            r0.searchType = r1
            return
    }

    public void setShowDataEmpty(boolean r1) {
            r0 = this;
            r0.showDataEmpty = r1
            return
    }

    public void setShowSearchKeyboardAutomatically(java.lang.Boolean r1) {
            r0 = this;
            r0.mShowKeyboardAutomatically = r1
            return
    }

    public void setTypingTerm(java.lang.String r1) {
            r0 = this;
            r0.mTypingTerm = r1
            return
    }

    public boolean showDataEmpty() {
            r0 = this;
            boolean r0 = r0.showDataEmpty
            return r0
    }
}
