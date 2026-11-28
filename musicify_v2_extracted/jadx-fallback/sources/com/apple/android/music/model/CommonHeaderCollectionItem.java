package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CommonHeaderCollectionItem extends com.apple.android.music.model.BaseContentItem {
    private boolean enabled;
    private android.graphics.drawable.Drawable iconDrawable;
    private boolean inLibrary;
    private boolean isSubmenuExpanded;
    private boolean showArrowUpForward;
    private boolean showCheckMark;
    private boolean showChevronIcon;
    private boolean showPlayShuffle;
    private java.lang.String subMenuSubtitle;
    private java.lang.String subTitle;
    private java.lang.String title;

    public CommonHeaderCollectionItem(java.lang.String r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public CommonHeaderCollectionItem(java.lang.String r2, android.graphics.drawable.Drawable r3) {
            r1 = this;
            r0 = 17
            r1.<init>(r0)
            r0 = 0
            r1.showCheckMark = r0
            r1.showArrowUpForward = r0
            r1.showChevronIcon = r0
            r1.isSubmenuExpanded = r0
            r0 = 1
            r1.enabled = r0
            r1.showPlayShuffle = r0
            r1.title = r2
            r1.iconDrawable = r3
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public android.graphics.drawable.Drawable getIconDrawable() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.iconDrawable
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r0 = this;
            java.lang.String r0 = r0.subTitle
            return r0
    }

    public java.lang.String getSubmenuItemSubTitle() {
            r0 = this;
            java.lang.String r0 = r0.subMenuSubtitle
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public boolean isEnabled() {
            r0 = this;
            boolean r0 = r0.enabled
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isInLibrary() {
            r0 = this;
            boolean r0 = r0.inLibrary
            return r0
    }

    public boolean isShowArrowUpForward() {
            r0 = this;
            boolean r0 = r0.showArrowUpForward
            return r0
    }

    public boolean isShowCheckMark() {
            r0 = this;
            boolean r0 = r0.showCheckMark
            return r0
    }

    public boolean isShowChevronIcon() {
            r0 = this;
            boolean r0 = r0.showChevronIcon
            return r0
    }

    public boolean isShowPlayShuffle() {
            r0 = this;
            boolean r0 = r0.showPlayShuffle
            return r0
    }

    public boolean isSubMenuExpanded() {
            r0 = this;
            boolean r0 = r0.isSubmenuExpanded
            return r0
    }

    public void setEnabled(boolean r1) {
            r0 = this;
            r0.enabled = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setInLibrary(boolean r1) {
            r0 = this;
            r0.inLibrary = r1
            r1 = 195(0xc3, float:2.73E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setShowArrowUpForward(boolean r1) {
            r0 = this;
            r0.showArrowUpForward = r1
            return
    }

    public void setShowCheckmark(boolean r1) {
            r0 = this;
            r0.showCheckMark = r1
            return
    }

    public void setShowChevronIcon(boolean r1) {
            r0 = this;
            r0.showChevronIcon = r1
            return
    }

    public void setShowPlayShuffle(boolean r1) {
            r0 = this;
            r0.showPlayShuffle = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            r0.subTitle = r1
            r1 = 423(0x1a7, float:5.93E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setSubmenuExpanded(boolean r1) {
            r0 = this;
            r0.isSubmenuExpanded = r1
            return
    }

    public void setSubmenuItemSubTitle(java.lang.String r1) {
            r0 = this;
            r0.subMenuSubtitle = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(java.lang.String r1) {
            r0 = this;
            r0.title = r1
            return
    }
}
