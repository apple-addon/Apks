package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MultiplyRadioGroupingResponse extends com.apple.android.music.model.RadioGroupingResponse {

    @com.google.gson.annotations.SerializedName("pageData")
    private com.apple.android.music.model.MultiplyRadioGroupingPageData pageData;

    public MultiplyRadioGroupingResponse() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.model.MultiplyRadioGroupingPageData r0 = new com.apple.android.music.model.MultiplyRadioGroupingPageData
            r0.<init>()
            r1.pageData = r0
            return
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Collection<java.lang.String> getItemIds() {
            r2 = this;
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            com.apple.android.music.model.MultiplyRadioGroupingPageData r1 = r2.pageData
            com.apple.android.music.model.PageModule r1 = r1.getRootPageModule()
            r2.collectItemIds(r1, r0)
            return r0
    }

    @Override // com.apple.android.music.model.RadioGroupingResponse
    public com.apple.android.music.model.RadioGroupingPageData getPageData() {
            r0 = this;
            com.apple.android.music.model.MultiplyRadioGroupingPageData r0 = r0.pageData
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            com.apple.android.music.model.MultiplyRadioGroupingPageData r0 = r0.pageData
            com.apple.android.music.model.PageModule r0 = r0.getRootPageModule()
            return r0
    }
}
