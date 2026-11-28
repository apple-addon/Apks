package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MultiplyRadioGroupingPageData extends com.apple.android.music.model.RadioGroupingPageData {

    @com.google.gson.annotations.SerializedName("liveURLDataArray")
    private java.util.List<com.apple.android.music.model.LiveUrlData> multiplyLiveURLDataArray;

    @com.google.gson.annotations.SerializedName("fcStructure")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.MultiplyFcStructureTypeAdapter.class)
    private com.apple.android.music.model.PageModule rootPageModule;

    public MultiplyRadioGroupingPageData() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.multiplyLiveURLDataArray = r0
            return
    }

    @Override // com.apple.android.music.model.RadioGroupingPageData
    public java.util.List<? extends com.apple.android.music.model.LiveUrlData> getLiveURLData() {
            r0 = this;
            java.util.List<com.apple.android.music.model.LiveUrlData> r0 = r0.multiplyLiveURLDataArray
            return r0
    }

    @Override // com.apple.android.music.model.RadioGroupingPageData
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r1 = this;
            com.apple.android.music.model.PageModule r0 = r1.rootPageModule
            if (r0 == 0) goto L5
            return r0
        L5:
            return r1
    }
}
