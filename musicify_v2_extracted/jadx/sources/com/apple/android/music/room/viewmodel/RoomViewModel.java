package com.apple.android.music.room.viewmodel;

import com.apple.android.music.common.w0;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.rooms.RoomResponse;
import com.apple.android.music.room.BaseRoomViewModel;
import com.apple.android.music.room.m;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class RoomViewModel extends BaseRoomViewModel<RoomResponse> {
    public RoomViewModel(PageRenderEvent pageRenderEvent) {
        super(pageRenderEvent);
    }

    @Override // com.apple.android.music.room.BaseRoomViewModel
    public Class<RoomResponse> getResponseType() {
        return RoomResponse.class;
    }

    @Override // com.apple.android.music.room.BaseRoomViewModel
    public w0 getPageSectionDataSource(RoomResponse roomResponse) {
        m mVar = new m();
        mVar.f48641c = roomResponse.getRootPageModule();
        return mVar;
    }

    @Override // com.apple.android.music.room.BaseRoomViewModel
    public void updateDataSourceWithNextPageData(RoomResponse roomResponse) {
        List<CollectionItemView> contentItems = roomResponse.getRootPageModule().getChildren().get(0).getContentItems();
        if (contentItems == null || contentItems.isEmpty()) {
            return;
        }
        this.dataSource.getItemCount();
        this.dataSource.getClass();
        notifyPageChanged(this.dataSource);
    }
}
