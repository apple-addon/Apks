package com.apple.android.music.room.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class RoomViewModel extends com.apple.android.music.room.BaseRoomViewModel<com.apple.android.music.model.rooms.RoomResponse> {
    public RoomViewModel(com.apple.android.music.figarometrics.events.PageRenderEvent r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // com.apple.android.music.room.BaseRoomViewModel
    public /* bridge */ /* synthetic */ com.apple.android.music.common.w0 getPageSectionDataSource(com.apple.android.music.model.BaseResponse r1) {
            r0 = this;
            com.apple.android.music.model.rooms.RoomResponse r1 = (com.apple.android.music.model.rooms.RoomResponse) r1
            com.apple.android.music.common.w0 r0 = r0.getPageSectionDataSource(r1)
            return r0
    }

    public com.apple.android.music.common.w0 getPageSectionDataSource(com.apple.android.music.model.rooms.RoomResponse r1) {
            r0 = this;
            com.apple.android.music.room.m r0 = new com.apple.android.music.room.m
            r0.<init>()
            com.apple.android.music.model.PageModule r1 = r1.getRootPageModule()
            r0.f48641c = r1
            return r0
    }

    @Override // com.apple.android.music.room.BaseRoomViewModel
    public java.lang.Class<com.apple.android.music.model.rooms.RoomResponse> getResponseType() {
            r0 = this;
            java.lang.Class<com.apple.android.music.model.rooms.RoomResponse> r0 = com.apple.android.music.model.rooms.RoomResponse.class
            return r0
    }

    @Override // com.apple.android.music.room.BaseRoomViewModel
    public /* bridge */ /* synthetic */ void updateDataSourceWithNextPageData(com.apple.android.music.model.BaseResponse r1) {
            r0 = this;
            com.apple.android.music.model.rooms.RoomResponse r1 = (com.apple.android.music.model.rooms.RoomResponse) r1
            r0.updateDataSourceWithNextPageData(r1)
            return
    }

    public void updateDataSourceWithNextPageData(com.apple.android.music.model.rooms.RoomResponse r2) {
            r1 = this;
            com.apple.android.music.model.PageModule r2 = r2.getRootPageModule()
            java.util.List r2 = r2.getChildren()
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            java.util.List r2 = r2.getContentItems()
            if (r2 == 0) goto L2a
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L2a
            com.apple.android.music.common.w0 r2 = r1.dataSource
            r2.getItemCount()
            com.apple.android.music.common.w0 r2 = r1.dataSource
            r2.getClass()
            com.apple.android.music.common.w0 r2 = r1.dataSource
            r1.notifyPageChanged(r2)
        L2a:
            return
    }
}
