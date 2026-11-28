package com.apple.android.music.room.viewmodel;

import com.apple.android.music.common.C12174w0;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.rooms.RoomResponse;
import com.apple.android.music.room.BaseRoomViewModel;
import com.apple.android.music.room.C14583m;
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
    public C12174w0 getPageSectionDataSource(RoomResponse roomResponse) {
        C14583m c14583m = new C14583m();
        c14583m.f50002c = roomResponse.getRootPageModule();
        return c14583m;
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
