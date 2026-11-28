package com.apple.android.music.model;

import android.graphics.drawable.Drawable;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CommonHeaderCollectionItem extends BaseContentItem {
    private boolean enabled;
    private Drawable iconDrawable;
    private boolean inLibrary;
    private boolean isSubmenuExpanded;
    private boolean showArrowUpForward;
    private boolean showCheckMark;
    private boolean showChevronIcon;
    private boolean showPlayShuffle;
    private String subMenuSubtitle;
    private String subTitle;
    private String title;

    public CommonHeaderCollectionItem(String str) {
        this(str, null);
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSubTitle() {
        return this.subTitle;
    }

    public String getSubmenuItemSubTitle() {
        return this.subMenuSubtitle;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getTitle() {
        return this.title;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isInLibrary() {
        return this.inLibrary;
    }

    public boolean isShowArrowUpForward() {
        return this.showArrowUpForward;
    }

    public boolean isShowCheckMark() {
        return this.showCheckMark;
    }

    public boolean isShowChevronIcon() {
        return this.showChevronIcon;
    }

    public boolean isShowPlayShuffle() {
        return this.showPlayShuffle;
    }

    public boolean isSubMenuExpanded() {
        return this.isSubmenuExpanded;
    }

    public void setEnabled(boolean z10) {
        this.enabled = z10;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setInLibrary(boolean z10) {
        this.inLibrary = z10;
        notifyPropertyChanged(C13449BR.inLibrary);
    }

    public void setShowArrowUpForward(boolean z10) {
        this.showArrowUpForward = z10;
    }

    public void setShowCheckmark(boolean z10) {
        this.showCheckMark = z10;
    }

    public void setShowChevronIcon(boolean z10) {
        this.showChevronIcon = z10;
    }

    public void setShowPlayShuffle(boolean z10) {
        this.showPlayShuffle = z10;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(String str) {
        this.subTitle = str;
        notifyPropertyChanged(C13449BR.subTitle);
    }

    public void setSubmenuExpanded(boolean z10) {
        this.isSubmenuExpanded = z10;
    }

    public void setSubmenuItemSubTitle(String str) {
        this.subMenuSubtitle = str;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(String str) {
        this.title = str;
    }

    public CommonHeaderCollectionItem(String str, Drawable drawable) {
        super(17);
        this.showCheckMark = false;
        this.showArrowUpForward = false;
        this.showChevronIcon = false;
        this.isSubmenuExpanded = false;
        this.enabled = true;
        this.showPlayShuffle = true;
        this.title = str;
        this.iconDrawable = drawable;
    }
}
