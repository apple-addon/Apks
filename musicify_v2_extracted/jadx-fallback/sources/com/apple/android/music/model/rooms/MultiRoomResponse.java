package com.apple.android.music.model.rooms;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MultiRoomResponse extends com.apple.android.music.model.BaseStorePlatformResponse {

    @com.google.gson.annotations.SerializedName("pageData")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.model.rooms.MultiRoomTypeAdapter.class)
    private com.apple.android.music.model.PageModule multiRoomPageModule;

    public MultiRoomResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    private static void collectItemIds(com.apple.android.music.model.PageModule r1, java.util.Set<java.lang.String> r2) {
            java.util.List r0 = r1.getContentIds()
            r2.addAll(r0)
            java.util.List r1 = r1.getChildren()
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r1.next()
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            collectItemIds(r0, r2)
            goto Lf
        L1f:
            return
    }

    @Override // Z6.c, Z6.f
    public com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.multiRoomPageModule
            java.util.List r0 = r0.getChildren()
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            return r0
    }

    @Override // Z6.c, Z6.f
    public int getItemCount() {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.multiRoomPageModule
            java.util.List r0 = r0.getChildren()
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Collection<java.lang.String> getItemIds() {
            r1 = this;
            com.apple.android.music.model.PageModule r0 = r1.multiRoomPageModule
            if (r0 != 0) goto L7
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            return r1
        L7:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            com.apple.android.music.model.PageModule r1 = r1.multiRoomPageModule
            collectItemIds(r1, r0)
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.multiRoomPageModule
            return r0
    }
}
