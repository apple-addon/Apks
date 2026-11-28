package p426U7;

import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ItemWrapper;
import com.apple.android.music.model.PageModule;
import java.util.List;
import p524Z6.InterfaceC8239f;

/* JADX INFO: renamed from: U7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C6667a extends PageModule {

    /* JADX INFO: renamed from: a */
    public PageModule f22503a;

    @Override // com.apple.android.music.model.PageModule, p524Z6.InterfaceC8239f
    public final void addObserver(InterfaceC8239f.a aVar) {
        this.f22503a.addObserver(aVar);
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final int getBackgroundColor() {
        return this.f22503a.getBackgroundColor();
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getCaption() {
        return this.f22503a.getCaption();
    }

    @Override // com.apple.android.music.model.PageModule
    public final List<PageModule> getChildren() {
        return this.f22503a.getChildren();
    }

    @Override // com.apple.android.music.model.PageModule
    public final List<String> getContentIds() {
        return this.f22503a.getContentIds();
    }

    @Override // com.apple.android.music.model.PageModule
    public final List<String> getContentIdsToSkipForPagination() {
        return this.f22503a.getContentIdsToSkipForPagination();
    }

    @Override // com.apple.android.music.model.PageModule
    public final List<CollectionItemView> getContentItems() {
        return this.f22503a.getContentItems();
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getDescription() {
        return this.f22503a.getDescription();
    }

    @Override // com.apple.android.music.model.PageModule
    public final PageModule.DisplayType getDisplayType() {
        return this.f22503a.getDisplayType();
    }

    @Override // com.apple.android.music.model.PageModule
    public final int getGroupedItemCountForIds() {
        return this.f22503a.getGroupedItemCountForIds();
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final boolean getHasExtraBackgroundColor() {
        return this.f22503a.getHasExtraBackgroundColor();
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getId() {
        return this.f22503a.getId();
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getImageUrlWithEditorialType(String... strArr) {
        return this.f22503a.getImageUrlWithEditorialType(strArr);
    }

    @Override // com.apple.android.music.model.PageModule
    public final int getItemCountForPagination() {
        return this.f22503a.getItemCountForPagination();
    }

    @Override // com.apple.android.music.model.PageModule, p524Z6.InterfaceC8239f
    public final int getItemPosition(CollectionItemView collectionItemView) {
        return this.f22503a.getItemPosition(collectionItemView);
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final int getKind() {
        return this.f22503a.getKind();
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getRoomUrl() {
        return this.f22503a.getRoomUrl();
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getSecondaryImageUrl() {
        return this.f22503a.getSecondaryImageUrl();
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getSecondarySubTitle() {
        return this.f22503a.getSecondarySubTitle();
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getSectionName() {
        return this.f22503a.getSectionName();
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getSectionTitle() {
        return this.f22503a.getSectionTitle();
    }

    @Override // com.apple.android.music.model.PageModule
    public final PageModule.SeparatorOverride getSeparatorOverride() {
        return this.f22503a.getSeparatorOverride();
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.ItemWrapper
    public final CollectionItemView getSourceItem() {
        CollectionItemView sourceItem;
        CollectionItemView collectionItemView = this.f22503a;
        while ((collectionItemView instanceof ItemWrapper) && (sourceItem = ((ItemWrapper) collectionItemView).getSourceItem()) != collectionItemView) {
            collectionItemView = sourceItem;
        }
        return collectionItemView;
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getSubTitle() {
        return this.f22503a.getSubTitle();
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        return this.f22503a.getTitle();
    }

    @Override // com.apple.android.music.model.PageModule
    public final int getTotalItemCount() {
        return this.f22503a.getTotalItemCount();
    }

    @Override // com.apple.android.music.model.PageModule
    public final int getTrackChartViewItemCount() {
        return this.f22503a.getTrackChartViewItemCount();
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final boolean isDividerVisible() {
        return this.f22503a.isDividerVisible();
    }

    @Override // com.apple.android.music.model.PageModule, p524Z6.InterfaceC8239f
    public final boolean isGroupedCollectionItemDataSource() {
        return this.f22503a.isGroupedCollectionItemDataSource();
    }

    @Override // com.apple.android.music.model.PageModule
    public final void release() {
        this.f22503a.release();
    }

    @Override // com.apple.android.music.model.PageModule, p524Z6.InterfaceC8239f
    public final void removeItemAt(int i10) {
        this.f22503a.removeItemAt(i10);
    }

    @Override // com.apple.android.music.model.PageModule, p524Z6.InterfaceC8239f
    public final void removeObserver(InterfaceC8239f.a aVar) {
        this.f22503a.removeObserver(aVar);
    }

    @Override // com.apple.android.music.model.PageModule
    public final void setContentIds(List<String> list) {
        this.f22503a.setContentIds(list);
    }

    @Override // com.apple.android.music.model.PageModule
    public final void setContentItems(List<CollectionItemView> list) {
        this.f22503a.setContentItems(list);
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final void setDividerVisible(boolean z10) {
        super.setDividerVisible(z10);
        this.f22503a.setDividerVisible(z10);
    }

    @Override // com.apple.android.music.model.PageModule
    public final void setSeparatorOverride(String str) {
        this.f22503a.setSeparatorOverride(str);
    }

    @Override // com.apple.android.music.model.PageModule
    public final void setTrackChartViewItemCount(int i10) {
        this.f22503a.setTrackChartViewItemCount(i10);
    }
}
