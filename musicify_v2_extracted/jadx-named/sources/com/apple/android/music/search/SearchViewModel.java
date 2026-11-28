package com.apple.android.music.search;

import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.common.StoreResponseViewModel;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.mediaapi.models.QueryContext;
import com.apple.android.music.mediaapi.models.internals.Citation;
import com.apple.android.music.mediaapi.models.internals.QueryContextLink;
import com.apple.android.music.model.SearchHintPageResponse;
import p076Da.AbstractC0841a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SearchViewModel<T> extends StoreResponseViewModel<T> {
    final String TAG;
    public Citation[] citations;
    private MutableLiveData<String> currentQueryTermLiveData;
    SearchHintPageResponse hintResponse;
    private String hintTerm;
    public boolean isLoading;
    private boolean isMusicAddedMode;
    protected String lastHintSearchTerm;
    protected String lastSearchedTerm;
    public QueryContextLink[] links;
    private Boolean mSearchCloseButtonClicked;
    private Boolean mShowKeyboardAutomatically;
    private String mTypingTerm;
    private String newSearchTerm;
    public QueryContext queryContext;
    private String queryTerm;
    AbstractC0841a.a searchType;
    private boolean showDataEmpty;

    public SearchViewModel(PageRenderEvent pageRenderEvent) {
        super(pageRenderEvent);
        this.TAG = "SearchViewModel";
        this.isLoading = false;
        this.showDataEmpty = false;
        this.mShowKeyboardAutomatically = Boolean.TRUE;
        this.mSearchCloseButtonClicked = Boolean.FALSE;
        this.citations = null;
        this.links = null;
        this.queryContext = null;
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.currentQueryTermLiveData = mutableLiveData;
        mutableLiveData.setValue("");
    }

    public void changeIntoHintState(String str) {
        this.hintTerm = str;
        this.queryTerm = null;
    }

    public void changeIntoInitialState() {
        this.queryTerm = null;
        this.hintTerm = null;
    }

    public void changeIntoQueryState(String str) {
        this.queryTerm = str;
        this.hintTerm = null;
    }

    public AbstractC9138H<String> getCurrentQueryTerm() {
        return this.currentQueryTermLiveData;
    }

    public SearchHintPageResponse getHintResponse() {
        return this.hintResponse;
    }

    public String getHintTerm() {
        return this.hintTerm;
    }

    public String getLastHintSearchTerm() {
        return this.lastHintSearchTerm;
    }

    public String getLastSearchedTerm() {
        return this.lastSearchedTerm;
    }

    public String getNewSearchTerm() {
        return this.newSearchTerm;
    }

    public String getQueryTerm() {
        return this.queryTerm;
    }

    public AbstractC0841a.a getSearchType() {
        return this.searchType;
    }

    public Boolean getShowSearchKeyboardAutomatically() {
        return this.mShowKeyboardAutomatically;
    }

    public String getTypingTerm() {
        return this.mTypingTerm;
    }

    public boolean isAddMusicMode() {
        return this.isMusicAddedMode;
    }

    public Boolean isSearchCloseButtonClicked() {
        return this.mSearchCloseButtonClicked;
    }

    public void setAddMusicMode(boolean z10) {
        this.isMusicAddedMode = z10;
    }

    public void setCurrentQueryTerm(String str) {
        this.currentQueryTermLiveData.setValue(str);
    }

    public void setNewSearchTerm(String str) {
        this.newSearchTerm = str;
    }

    public void setSearchCloseButtonClicked(Boolean bool) {
        this.mSearchCloseButtonClicked = bool;
    }

    public void setSearchType(AbstractC0841a.a aVar) {
        this.searchType = aVar;
    }

    public void setShowDataEmpty(boolean z10) {
        this.showDataEmpty = z10;
    }

    public void setShowSearchKeyboardAutomatically(Boolean bool) {
        this.mShowKeyboardAutomatically = bool;
    }

    public void setTypingTerm(String str) {
        this.mTypingTerm = str;
    }

    public boolean showDataEmpty() {
        return this.showDataEmpty;
    }
}
