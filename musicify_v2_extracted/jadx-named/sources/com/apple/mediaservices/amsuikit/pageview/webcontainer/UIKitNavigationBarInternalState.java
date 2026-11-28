package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.mediaservices.amskit.webcontainers.INavigationBar;
import com.apple.mediaservices.amskit.webcontainers.IViewColor;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u001d\u001eJ\b\u0010\u001b\u001a\u00020\u001cH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\bR\u0012\u0010\u000f\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\bR\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0012\u0010\u0017\u001a\u00020\u0018X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0082\u0001\u0002\u001c\u001f¨\u0006 "}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;", "", "title", "", "getTitle", "()Ljava/lang/String;", "isVisualEffectViewHidden", "", "()Z", TtmlNode.TAG_STYLE, "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "getStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "prefersLargeTitles", "getPrefersLargeTitles", "isHidden", "leftItems", "", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;", "getLeftItems", "()Ljava/util/List;", "rightItems", "getRightItems", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "freeze", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;", "Frozen", "Live", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
interface UIKitNavigationBarInternalState {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010!\u001a\u00020\"H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000eR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;", "bar", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;)V", "getBar", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;", "title", "", "getTitle", "()Ljava/lang/String;", "isVisualEffectViewHidden", "", "()Z", TtmlNode.TAG_STYLE, "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "getStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "prefersLargeTitles", "getPrefersLargeTitles", "isHidden", "leftItems", "", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;", "getLeftItems", "()Ljava/util/List;", "rightItems", "getRightItems", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "freeze", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Live implements UIKitNavigationBarInternalState {
        public static final int $stable = 8;
        private final UIKitNavigationBar bar;

        public Live(UIKitNavigationBar bar) {
            C19981l.m26525g(bar, "bar");
            this.bar = bar;
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public Frozen freeze() {
            return new Frozen(this.bar);
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public UIKitColor getBackgroundColor() {
            IViewColor backgroundColor = this.bar.getBackgroundColor();
            C19981l.m26523e(backgroundColor, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor");
            return (UIKitColor) backgroundColor;
        }

        public final UIKitNavigationBar getBar() {
            return this.bar;
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public List<UIKitBarButtonItem> getLeftItems() {
            return this.bar.getLeftItems().getValue();
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public boolean getPrefersLargeTitles() {
            return this.bar.getPrefersLargeTitlesState().getValue().booleanValue();
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public List<UIKitBarButtonItem> getRightItems() {
            return this.bar.getRightItems().getValue();
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public INavigationBar.Style getStyle() {
            return this.bar.getStyleState().getValue();
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public String getTitle() {
            return this.bar.getTitleState().getValue();
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        /* JADX INFO: renamed from: isHidden */
        public boolean getIsHidden() {
            return this.bar.isHiddenState().getValue().booleanValue();
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        /* JADX INFO: renamed from: isVisualEffectViewHidden */
        public boolean getIsVisualEffectViewHidden() {
            return this.bar.isVisualEffectViewHiddenState().getValue().booleanValue();
        }
    }

    Frozen freeze();

    UIKitColor getBackgroundColor();

    List<UIKitBarButtonItem> getLeftItems();

    boolean getPrefersLargeTitles();

    List<UIKitBarButtonItem> getRightItems();

    INavigationBar.Style getStyle();

    String getTitle();

    /* JADX INFO: renamed from: isHidden */
    boolean getIsHidden();

    /* JADX INFO: renamed from: isVisualEffectViewHidden */
    boolean getIsVisualEffectViewHidden();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001f\u001a\u00020\u0000H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;", "bar", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;)V", "title", "", "getTitle", "()Ljava/lang/String;", "isVisualEffectViewHidden", "", "()Z", TtmlNode.TAG_STYLE, "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "getStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "prefersLargeTitles", "getPrefersLargeTitles", "isHidden", "leftItems", "", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;", "getLeftItems", "()Ljava/util/List;", "rightItems", "getRightItems", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "freeze", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Frozen implements UIKitNavigationBarInternalState {
        public static final int $stable = 8;
        private final UIKitColor backgroundColor;
        private final boolean isHidden;
        private final boolean isVisualEffectViewHidden;
        private final List<UIKitBarButtonItem> leftItems;
        private final boolean prefersLargeTitles;
        private final List<UIKitBarButtonItem> rightItems;
        private final INavigationBar.Style style;
        private final String title;

        public Frozen(UIKitNavigationBar bar) {
            C19981l.m26525g(bar, "bar");
            this.title = bar.getTitle();
            this.isVisualEffectViewHidden = bar.isVisualEffectViewHidden();
            this.style = bar.getStyle();
            this.prefersLargeTitles = bar.getPrefersLargeTitles();
            this.isHidden = bar.isHidden();
            this.leftItems = bar.getLeftItems().getValue();
            this.rightItems = bar.getRightItems().getValue();
            IViewColor backgroundColor = bar.getBackgroundColor();
            C19981l.m26523e(backgroundColor, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor");
            this.backgroundColor = (UIKitColor) backgroundColor;
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public UIKitColor getBackgroundColor() {
            return this.backgroundColor;
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public List<UIKitBarButtonItem> getLeftItems() {
            return this.leftItems;
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public boolean getPrefersLargeTitles() {
            return this.prefersLargeTitles;
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public List<UIKitBarButtonItem> getRightItems() {
            return this.rightItems;
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public INavigationBar.Style getStyle() {
            return this.style;
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public String getTitle() {
            return this.title;
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        /* JADX INFO: renamed from: isHidden, reason: from getter */
        public boolean getIsHidden() {
            return this.isHidden;
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        /* JADX INFO: renamed from: isVisualEffectViewHidden, reason: from getter */
        public boolean getIsVisualEffectViewHidden() {
            return this.isVisualEffectViewHidden;
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarInternalState
        public Frozen freeze() {
            return this;
        }
    }
}
