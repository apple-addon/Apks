package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RadioGroupingResponse extends com.apple.android.music.model.BaseStorePlatformResponse {
    public RadioGroupingResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public void collectItemIds(com.apple.android.music.model.PageModule r2, java.util.Set<java.lang.String> r3) {
            r1 = this;
            if (r2 != 0) goto L3
            goto L22
        L3:
            java.util.List r0 = r2.getContentIds()
            r3.addAll(r0)
            java.util.List r2 = r2.getChildren()
            java.util.Iterator r2 = r2.iterator()
        L12:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r2.next()
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            r1.collectItemIds(r0, r3)
            goto L12
        L22:
            return
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getContentItems() {
            r0 = this;
            java.util.Map r0 = r0.getStorePlatformData()
            return r0
    }

    public abstract com.apple.android.music.model.RadioGroupingPageData getPageData();
}
