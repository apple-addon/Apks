package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RadioGroupingPageData extends com.apple.android.music.model.PageModule {

    @com.google.gson.annotations.SerializedName("liveURLData")
    com.apple.android.music.model.LiveUrlData liveURLData;

    @com.google.gson.annotations.SerializedName("metricsBase")
    public com.apple.android.music.model.MetricsBase metricsBase;

    public RadioGroupingPageData() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.util.List<? extends com.apple.android.music.model.LiveUrlData> getLiveURLData() {
            r1 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.model.LiveUrlData r1 = r1.liveURLData
            if (r1 == 0) goto Lc
            r0.add(r1)
        Lc:
            return r0
    }

    public abstract com.apple.android.music.model.PageModule getRootPageModule();
}
