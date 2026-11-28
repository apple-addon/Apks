package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PageModule extends com.apple.android.music.model.BaseCollectionItemView implements Z6.f, com.apple.android.music.model.ItemWrapper {
    public static final int RADIO_CHART_VIEW_ITEM_COUNT = 3;
    public static final int SWOOSH_EXPANDED_VIEW_ITEM_COUNT = 4;
    private java.util.List<java.lang.String> alternateIds;
    private int backgroundColor;
    private java.lang.String badge;
    private java.util.List<com.apple.android.music.model.PageModule> children;
    private java.util.List<java.lang.String> contentIds;
    private java.util.List<java.lang.String> contentIdsToSkipForPagination;
    private java.util.List<com.apple.android.music.model.CollectionItemView> contentItems;
    private int contentType;
    private java.lang.String description;
    private boolean hasExtraBackgroundColor;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f45535id;
    private java.lang.String imageUrl;
    private boolean isDividerVisible;
    private boolean isGroupedCollection;
    private boolean isHidden;
    private boolean isLinkExternal;
    private boolean isUberImage;
    private int kind;
    private java.lang.String label;
    private java.util.List<com.apple.android.music.model.Link> links;
    private long maxAge;
    private java.lang.String moduleType;
    private java.lang.String reason;
    private java.lang.String recoId;
    private com.apple.android.music.model.RecoMetricsObject recoMetricsObject;
    private java.util.Map<java.lang.String, com.apple.android.music.model.PageModuleExtras> recommendedProfilesToSocialNetworks;
    private java.lang.String roomUrl;
    private java.lang.String sectionName;
    private com.apple.android.music.model.PageModule.SeparatorOverride separatorOverride;
    private java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> staticContentItems;
    private java.lang.String tag;
    private java.lang.String timeStamp;
    private java.lang.String title;
    public int trackChartViewItemCount;
    private int uberBgColor;
    private boolean unavailableInAppleMusic;
    private java.lang.String url;
    private com.apple.android.music.model.PageModule.DisplayType viewDisplayType;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum DisplayType extends java.lang.Enum<com.apple.android.music.model.PageModule.DisplayType> {
        private static final /* synthetic */ com.apple.android.music.model.PageModule.DisplayType[] $VALUES = null;
        public static final com.apple.android.music.model.PageModule.DisplayType COMPACT = null;
        public static final com.apple.android.music.model.PageModule.DisplayType EXPANDED = null;
        public static final com.apple.android.music.model.PageModule.DisplayType LARGE = null;
        public static final com.apple.android.music.model.PageModule.DisplayType NONE = null;
        public static final com.apple.android.music.model.PageModule.DisplayType SMALL = null;
        private final java.lang.String displayType;

        private static /* synthetic */ com.apple.android.music.model.PageModule.DisplayType[] $values() {
                com.apple.android.music.model.PageModule$DisplayType r0 = com.apple.android.music.model.PageModule.DisplayType.COMPACT
                com.apple.android.music.model.PageModule$DisplayType r1 = com.apple.android.music.model.PageModule.DisplayType.EXPANDED
                com.apple.android.music.model.PageModule$DisplayType r2 = com.apple.android.music.model.PageModule.DisplayType.LARGE
                com.apple.android.music.model.PageModule$DisplayType r3 = com.apple.android.music.model.PageModule.DisplayType.SMALL
                com.apple.android.music.model.PageModule$DisplayType r4 = com.apple.android.music.model.PageModule.DisplayType.NONE
                com.apple.android.music.model.PageModule$DisplayType[] r0 = new com.apple.android.music.model.PageModule.DisplayType[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                com.apple.android.music.model.PageModule$DisplayType r0 = new com.apple.android.music.model.PageModule$DisplayType
                r1 = 0
                java.lang.String r2 = "compact"
                java.lang.String r3 = "COMPACT"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.PageModule.DisplayType.COMPACT = r0
                com.apple.android.music.model.PageModule$DisplayType r0 = new com.apple.android.music.model.PageModule$DisplayType
                r1 = 1
                java.lang.String r2 = "expanded"
                java.lang.String r3 = "EXPANDED"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.PageModule.DisplayType.EXPANDED = r0
                com.apple.android.music.model.PageModule$DisplayType r0 = new com.apple.android.music.model.PageModule$DisplayType
                r1 = 2
                java.lang.String r2 = "large"
                java.lang.String r3 = "LARGE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.PageModule.DisplayType.LARGE = r0
                com.apple.android.music.model.PageModule$DisplayType r0 = new com.apple.android.music.model.PageModule$DisplayType
                r1 = 3
                java.lang.String r2 = "small"
                java.lang.String r3 = "SMALL"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.PageModule.DisplayType.SMALL = r0
                com.apple.android.music.model.PageModule$DisplayType r0 = new com.apple.android.music.model.PageModule$DisplayType
                r1 = 4
                java.lang.String r2 = "none"
                java.lang.String r3 = "NONE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.PageModule.DisplayType.NONE = r0
                com.apple.android.music.model.PageModule$DisplayType[] r0 = $values()
                com.apple.android.music.model.PageModule.DisplayType.$VALUES = r0
                return
        }

        private DisplayType(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.displayType = r3
                return
        }

        public static com.apple.android.music.model.PageModule.DisplayType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.PageModule$DisplayType> r0 = com.apple.android.music.model.PageModule.DisplayType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.PageModule$DisplayType r1 = (com.apple.android.music.model.PageModule.DisplayType) r1
                return r1
        }

        public static com.apple.android.music.model.PageModule.DisplayType[] values() {
                com.apple.android.music.model.PageModule$DisplayType[] r0 = com.apple.android.music.model.PageModule.DisplayType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.PageModule$DisplayType[] r0 = (com.apple.android.music.model.PageModule.DisplayType[]) r0
                return r0
        }

        public java.lang.String getDisplayType() {
                r0 = this;
                java.lang.String r0 = r0.displayType
                return r0
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.displayType
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum SeparatorOverride extends java.lang.Enum<com.apple.android.music.model.PageModule.SeparatorOverride> {
        private static final /* synthetic */ com.apple.android.music.model.PageModule.SeparatorOverride[] $VALUES = null;
        public static final com.apple.android.music.model.PageModule.SeparatorOverride ADD = null;
        public static final com.apple.android.music.model.PageModule.SeparatorOverride HIDDEN = null;
        public static final com.apple.android.music.model.PageModule.SeparatorOverride HIDE = null;
        public static final com.apple.android.music.model.PageModule.SeparatorOverride NONE = null;
        private final java.lang.String separatorOverrideType;

        private static /* synthetic */ com.apple.android.music.model.PageModule.SeparatorOverride[] $values() {
                com.apple.android.music.model.PageModule$SeparatorOverride r0 = com.apple.android.music.model.PageModule.SeparatorOverride.ADD
                com.apple.android.music.model.PageModule$SeparatorOverride r1 = com.apple.android.music.model.PageModule.SeparatorOverride.HIDDEN
                com.apple.android.music.model.PageModule$SeparatorOverride r2 = com.apple.android.music.model.PageModule.SeparatorOverride.HIDE
                com.apple.android.music.model.PageModule$SeparatorOverride r3 = com.apple.android.music.model.PageModule.SeparatorOverride.NONE
                com.apple.android.music.model.PageModule$SeparatorOverride[] r0 = new com.apple.android.music.model.PageModule.SeparatorOverride[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.android.music.model.PageModule$SeparatorOverride r0 = new com.apple.android.music.model.PageModule$SeparatorOverride
                r1 = 0
                java.lang.String r2 = "add"
                java.lang.String r3 = "ADD"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.PageModule.SeparatorOverride.ADD = r0
                com.apple.android.music.model.PageModule$SeparatorOverride r0 = new com.apple.android.music.model.PageModule$SeparatorOverride
                r1 = 1
                java.lang.String r2 = "hidden"
                java.lang.String r3 = "HIDDEN"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.PageModule.SeparatorOverride.HIDDEN = r0
                com.apple.android.music.model.PageModule$SeparatorOverride r0 = new com.apple.android.music.model.PageModule$SeparatorOverride
                r1 = 2
                java.lang.String r2 = "hide"
                java.lang.String r3 = "HIDE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.PageModule.SeparatorOverride.HIDE = r0
                com.apple.android.music.model.PageModule$SeparatorOverride r0 = new com.apple.android.music.model.PageModule$SeparatorOverride
                r1 = 3
                java.lang.String r2 = "none"
                java.lang.String r3 = "NONE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.PageModule.SeparatorOverride.NONE = r0
                com.apple.android.music.model.PageModule$SeparatorOverride[] r0 = $values()
                com.apple.android.music.model.PageModule.SeparatorOverride.$VALUES = r0
                return
        }

        private SeparatorOverride(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.separatorOverrideType = r3
                return
        }

        public static com.apple.android.music.model.PageModule.SeparatorOverride valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.PageModule$SeparatorOverride> r0 = com.apple.android.music.model.PageModule.SeparatorOverride.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.PageModule$SeparatorOverride r1 = (com.apple.android.music.model.PageModule.SeparatorOverride) r1
                return r1
        }

        public static com.apple.android.music.model.PageModule.SeparatorOverride[] values() {
                com.apple.android.music.model.PageModule$SeparatorOverride[] r0 = com.apple.android.music.model.PageModule.SeparatorOverride.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.PageModule$SeparatorOverride[] r0 = (com.apple.android.music.model.PageModule.SeparatorOverride[]) r0
                return r0
        }

        public java.lang.String getSeparatorOverrideType() {
                r0 = this;
                java.lang.String r0 = r0.separatorOverrideType
                return r0
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.separatorOverrideType
                return r0
        }
    }

    public PageModule() {
            r2 = this;
            r2.<init>()
            r0 = 4
            r2.trackChartViewItemCount = r0
            r0 = 1
            r2.isDividerVisible = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r2.children = r0
            r2.links = r0
            r2.contentIds = r0
            r2.contentItems = r0
            com.apple.android.music.model.PageModule$DisplayType r1 = com.apple.android.music.model.PageModule.DisplayType.NONE
            r2.viewDisplayType = r1
            r1 = 0
            r2.contentType = r1
            r2.alternateIds = r0
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r2.recommendedProfilesToSocialNetworks = r0
            r2.staticContentItems = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.contentIdsToSkipForPagination = r0
            return
    }

    public void addObserver(Z6.f.a r1) {
            r0 = this;
            return
    }

    @Override // androidx.databinding.a, androidx.databinding.h
    public void addOnPropertyChangedCallback(androidx.databinding.h.a r1) {
            r0 = this;
            return
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof com.apple.android.music.model.PageModule
            r1 = 0
            if (r0 == 0) goto L25
            java.util.List r0 = r3.getContentItems()
            int r0 = r0.size()
            com.apple.android.music.model.PageModule r4 = (com.apple.android.music.model.PageModule) r4
            java.util.List r2 = r4.getContentItems()
            int r2 = r2.size()
            if (r0 == r2) goto L1a
            return r1
        L1a:
            java.util.List r3 = r3.getContentItems()
            java.util.List<com.apple.android.music.model.CollectionItemView> r4 = r4.contentItems
            boolean r3 = r3.equals(r4)
            return r3
        L25:
            return r1
    }

    public java.util.List<java.lang.String> getAlternateIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.alternateIds
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getBackgroundColor() {
            r0 = this;
            int r0 = r0.backgroundColor
            if (r0 != 0) goto L7
            r0 = 17170445(0x106000d, float:2.461195E-38)
        L7:
            return r0
    }

    public java.lang.String getBadge() {
            r0 = this;
            java.lang.String r0 = r0.badge
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r0 = this;
            java.lang.String r0 = r0.getBadge()
            return r0
    }

    public java.util.List<com.apple.android.music.model.PageModule> getChildren() {
            r0 = this;
            java.util.List<com.apple.android.music.model.PageModule> r0 = r0.children
            return r0
    }

    public java.util.List<java.lang.String> getContentIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.contentIds
            return r0
    }

    public java.util.List<java.lang.String> getContentIdsToSkipForPagination() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.contentIdsToSkipForPagination
            return r0
    }

    public java.util.List<com.apple.android.music.model.CollectionItemView> getContentItems() {
            r0 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r0.contentItems
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r3 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r3.contentItems
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1b
            int r0 = r0.size()
            if (r0 != r2) goto L1b
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r3.contentItems
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            if (r0 == 0) goto L1b
            int r3 = r0.getContentType()
            return r3
        L1b:
            java.util.List<com.apple.android.music.model.Link> r0 = r3.links
            int r0 = r0.size()
            if (r0 != r2) goto L32
            java.util.List<com.apple.android.music.model.Link> r0 = r3.links
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.model.Link r0 = (com.apple.android.music.model.Link) r0
            if (r0 == 0) goto L32
            int r3 = r0.getContentType()
            return r3
        L32:
            int r3 = r3.contentType
            return r3
    }

    public int getCountPerGroup() {
            r4 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r4.contentItems
            r1 = 0
            if (r0 == 0) goto L32
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L32
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r4.contentItems
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            int r0 = r0.getContentType()
            r2 = 1
            if (r0 == r2) goto L2f
            r2 = 9
            r3 = 3
            if (r0 == r2) goto L2e
            r2 = 36
            if (r0 == r2) goto L2f
            r2 = 42
            if (r0 == r2) goto L2f
            r4 = 4
            if (r0 == r3) goto L2d
            if (r0 == r4) goto L2d
            goto L32
        L2d:
            return r4
        L2e:
            return r3
        L2f:
            int r4 = r4.trackChartViewItemCount
            return r4
        L32:
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r2 = this;
            java.lang.String r0 = r2.description
            if (r0 != 0) goto L39
            int r0 = r2.kind
            r1 = 317(0x13d, float:4.44E-43)
            if (r0 != r1) goto L39
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r2.contentItems
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L39
            java.util.List<com.apple.android.music.model.CollectionItemView> r2 = r2.contentItems
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            int r0 = r2.getContentType()
            r1 = 14
            if (r0 == r1) goto L34
            r1 = 42
            if (r0 == r1) goto L34
            r1 = 26
            if (r0 == r1) goto L34
            r1 = 27
            if (r0 == r1) goto L34
            switch(r0) {
                case 1: goto L34;
                case 2: goto L34;
                case 3: goto L34;
                case 4: goto L34;
                case 5: goto L34;
                case 6: goto L34;
                default: goto L32;
            }
        L32:
            r2 = 0
            return r2
        L34:
            java.lang.String r2 = r2.getShortDescription()
            return r2
        L39:
            java.lang.String r2 = r2.description
            return r2
    }

    public com.apple.android.music.model.PageModule.DisplayType getDisplayType() {
            r0 = this;
            com.apple.android.music.model.PageModule$DisplayType r0 = r0.viewDisplayType
            return r0
    }

    public java.util.List<java.lang.String> getGroupedCollectionIdsAtIndex(int r3) {
            r2 = this;
            int r0 = r2.getCountPerGroup()
            int r3 = r3 * r0
            int r0 = r0 + r3
            java.util.List<java.lang.String> r1 = r2.contentIds
            int r1 = r1.size()
            int r1 = java.lang.Math.min(r0, r1)
            if (r3 <= r1) goto L15
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            return r2
        L15:
            java.util.List<java.lang.String> r2 = r2.contentIds
            int r1 = r2.size()
            int r0 = java.lang.Math.min(r0, r1)
            java.util.List r2 = r2.subList(r3, r0)
            return r2
    }

    @Override // Z6.f
    public java.util.List<com.apple.android.music.model.CollectionItemView> getGroupedCollectionItemAtIndex(int r3) {
            r2 = this;
            int r0 = r2.getCountPerGroup()
            java.util.List<com.apple.android.music.model.CollectionItemView> r2 = r2.contentItems
            int r3 = r3 * r0
            int r0 = r0 + r3
            int r1 = r2.size()
            int r0 = java.lang.Math.min(r0, r1)
            java.util.List r2 = r2.subList(r3, r0)
            return r2
    }

    public int getGroupedItemCountForIds() {
            r6 = this;
            boolean r0 = r6.isGroupedCollectionItemDataSource()
            if (r0 == 0) goto L61
            java.util.List<java.lang.String> r0 = r6.contentIds
            int r0 = r0.size()
            if (r0 <= 0) goto L61
            java.util.List<java.lang.String> r0 = r6.contentIds
            int r0 = r0.size()
            r1 = 0
            if (r0 <= 0) goto L60
            java.util.List<com.apple.android.music.model.CollectionItemView> r2 = r6.contentItems
            boolean r2 = r2.isEmpty()
            r3 = 1
            if (r2 == 0) goto L21
            return r3
        L21:
            java.util.List<com.apple.android.music.model.CollectionItemView> r2 = r6.contentItems
            java.lang.Object r2 = r2.get(r1)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            int r2 = r2.getContentType()
            if (r2 == 0) goto L5b
            if (r2 == r3) goto L52
            r4 = 4
            r5 = 3
            if (r2 == r5) goto L4b
            if (r2 == r4) goto L4b
            r4 = 9
            if (r2 == r4) goto L44
            r4 = 36
            if (r2 == r4) goto L52
            r4 = 42
            if (r2 == r4) goto L52
            goto L60
        L44:
            int r6 = r0 / 3
            int r0 = r0 % r5
            if (r0 <= 0) goto L4a
            int r6 = r6 + r3
        L4a:
            return r6
        L4b:
            int r6 = r0 / 4
            int r0 = r0 % r4
            if (r0 <= 0) goto L51
            int r6 = r6 + r3
        L51:
            return r6
        L52:
            int r6 = r6.trackChartViewItemCount
            int r1 = r0 / r6
            int r0 = r0 % r6
            if (r0 <= 0) goto L5a
            int r1 = r1 + r3
        L5a:
            return r1
        L5b:
            int r6 = r6.getItemCount()
            return r6
        L60:
            return r1
        L61:
            java.util.List<java.lang.String> r0 = r6.contentIds
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L70
            java.util.List<java.lang.String> r6 = r6.contentIds
            int r6 = r6.size()
            return r6
        L70:
            java.util.List<com.apple.android.music.model.Link> r6 = r6.links
            int r6 = r6.size()
            return r6
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean getHasExtraBackgroundColor() {
            r0 = this;
            boolean r0 = r0.hasExtraBackgroundColor
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public android.graphics.drawable.Drawable getIconDrawable() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getId() {
            r2 = this;
            java.util.List<java.lang.String> r0 = r2.contentIds
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L13
            java.util.List<java.lang.String> r2 = r2.contentIds
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            return r2
        L13:
            java.lang.String r2 = r2.f45535id
            return r2
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
            r2 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r2.contentItems
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L17
            java.util.List<com.apple.android.music.model.CollectionItemView> r2 = r2.contentItems
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            float r2 = r2.getImageAspectRatio()
            return r2
        L17:
            r2 = 1065353216(0x3f800000, float:1.0)
            return r2
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrl() {
            r2 = this;
            java.lang.String r0 = r2.imageUrl
            if (r0 == 0) goto Ld
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld
            java.lang.String r2 = r2.imageUrl
            return r2
        Ld:
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r2.contentItems
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L24
            java.util.List<com.apple.android.music.model.CollectionItemView> r2 = r2.contentItems
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            java.lang.String r2 = r2.getImageUrl()
            return r2
        L24:
            java.lang.String r2 = r2.imageUrl
            return r2
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrlWithEditorialType(java.lang.String... r3) {
            r2 = this;
            java.lang.String r0 = r2.imageUrl
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r2.contentItems
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L1c
            java.util.List<com.apple.android.music.model.CollectionItemView> r2 = r2.contentItems
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            java.lang.String r2 = r2.getImageUrlWithEditorialType(r3)
            return r2
        L1c:
            java.lang.String r2 = r2.imageUrl
            return r2
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String[] getImageUrls() {
            r0 = this;
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            return r0
    }

    public com.apple.android.music.model.CollectionItemView getItemAtIndex(int r2) {
            r1 = this;
            java.util.List<com.apple.android.music.model.PageModule> r0 = r1.children
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L11
            java.util.List<com.apple.android.music.model.PageModule> r1 = r1.children
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            return r1
        L11:
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r1.contentItems
            if (r0 == 0) goto L2c
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2c
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r1.contentItems
            int r0 = r0.size()
            if (r0 <= r2) goto L2c
            java.util.List<com.apple.android.music.model.CollectionItemView> r1 = r1.contentItems
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            return r1
        L2c:
            java.util.List<com.apple.android.music.model.Link> r0 = r1.links
            if (r0 == 0) goto L3f
            int r0 = r0.size()
            if (r0 <= r2) goto L3f
            java.util.List<com.apple.android.music.model.Link> r1 = r1.links
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            return r1
        L3f:
            r1 = 0
            return r1
    }

    public int getItemCount() {
            r6 = this;
            boolean r0 = r6.isGroupedCollectionItemDataSource()
            if (r0 == 0) goto L61
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r6.contentItems
            int r0 = r0.size()
            if (r0 <= 0) goto L61
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r6.contentItems
            int r0 = r0.size()
            r1 = 0
            if (r0 <= 0) goto L60
            java.util.List<com.apple.android.music.model.CollectionItemView> r2 = r6.contentItems
            boolean r2 = r2.isEmpty()
            r3 = 1
            if (r2 == 0) goto L21
            return r3
        L21:
            java.util.List<com.apple.android.music.model.CollectionItemView> r2 = r6.contentItems
            java.lang.Object r2 = r2.get(r1)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            int r2 = r2.getContentType()
            if (r2 == 0) goto L5b
            if (r2 == r3) goto L52
            r4 = 4
            r5 = 3
            if (r2 == r5) goto L4b
            if (r2 == r4) goto L4b
            r4 = 9
            if (r2 == r4) goto L44
            r4 = 36
            if (r2 == r4) goto L52
            r4 = 42
            if (r2 == r4) goto L52
            goto L60
        L44:
            int r6 = r0 / 3
            int r0 = r0 % r5
            if (r0 <= 0) goto L4a
            int r6 = r6 + r3
        L4a:
            return r6
        L4b:
            int r6 = r0 / 4
            int r0 = r0 % r4
            if (r0 <= 0) goto L51
            int r6 = r6 + r3
        L51:
            return r6
        L52:
            int r6 = r6.trackChartViewItemCount
            int r1 = r0 / r6
            int r0 = r0 % r6
            if (r0 <= 0) goto L5a
            int r1 = r1 + r3
        L5a:
            return r1
        L5b:
            int r6 = r6.getItemCount()
            return r6
        L60:
            return r1
        L61:
            java.util.List<com.apple.android.music.model.PageModule> r0 = r6.children
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L70
            java.util.List<com.apple.android.music.model.PageModule> r6 = r6.children
            int r6 = r6.size()
            return r6
        L70:
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r6.contentItems
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L7f
            java.util.List<com.apple.android.music.model.CollectionItemView> r6 = r6.contentItems
            int r6 = r6.size()
            return r6
        L7f:
            java.util.List<com.apple.android.music.model.Link> r6 = r6.links
            int r6 = r6.size()
            return r6
    }

    public int getItemCountForPagination() {
            r1 = this;
            java.util.List<com.apple.android.music.model.PageModule> r0 = r1.children
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lf
            java.util.List<com.apple.android.music.model.PageModule> r1 = r1.children
            int r1 = r1.size()
            return r1
        Lf:
            java.util.List<com.apple.android.music.model.Link> r0 = r1.links
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1e
            java.util.List<com.apple.android.music.model.Link> r1 = r1.links
            int r1 = r1.size()
            return r1
        L1e:
            java.util.List<java.lang.String> r0 = r1.contentIds
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2d
            java.util.List<java.lang.String> r1 = r1.contentIds
            int r1 = r1.size()
            return r1
        L2d:
            java.util.List<com.apple.android.music.model.CollectionItemView> r1 = r1.contentItems
            int r1 = r1.size()
            return r1
    }

    public int getItemPosition(com.apple.android.music.model.CollectionItemView r2) {
            r1 = this;
            java.util.List<com.apple.android.music.model.PageModule> r0 = r1.children
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lf
            java.util.List<com.apple.android.music.model.PageModule> r1 = r1.children
            int r1 = r1.indexOf(r2)
            return r1
        Lf:
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r1.contentItems
            if (r0 == 0) goto L20
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L20
            java.util.List<com.apple.android.music.model.CollectionItemView> r1 = r1.contentItems
            int r1 = r1.indexOf(r2)
            return r1
        L20:
            java.util.List<com.apple.android.music.model.Link> r1 = r1.links
            int r1 = r1.indexOf(r2)
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getKind() {
            r0 = this;
            int r0 = r0.kind
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getLabel() {
            r0 = this;
            java.lang.String r0 = r0.label
            return r0
    }

    public java.util.List<com.apple.android.music.model.Link> getLinks() {
            r0 = this;
            java.util.List<com.apple.android.music.model.Link> r0 = r0.links
            return r0
    }

    public long getMaxAge() {
            r2 = this;
            long r0 = r2.maxAge
            return r0
    }

    public java.lang.String getModuleType() {
            r0 = this;
            java.lang.String r0 = r0.moduleType
            return r0
    }

    public java.lang.String getPlayActivityFeatureName() {
            r2 = this;
            java.lang.String r0 = r2.moduleType
            if (r0 == 0) goto L6a
            java.lang.String r1 = "RECENTLY_PLAYED"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lf
            java.lang.String r2 = "recently_played"
            return r2
        Lf:
            java.lang.String r0 = "NEW_RELEASES"
            java.lang.String r1 = r2.moduleType
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1c
            java.lang.String r2 = "new_releases"
            return r2
        L1c:
            java.lang.String r0 = "ARTIST_PLAYLISTS"
            java.lang.String r1 = r2.moduleType
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L29
            java.lang.String r2 = "artist_playlist"
            return r2
        L29:
            java.lang.String r0 = "TODAYS_PLAYLISTS"
            java.lang.String r1 = r2.moduleType
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L36
            java.lang.String r2 = "days_playlist"
            return r2
        L36:
            java.lang.String r0 = "ALBUM_GROUPS"
            java.lang.String r1 = r2.moduleType
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L43
            java.lang.String r2 = "days_albums"
            return r2
        L43:
            java.lang.String r0 = "HEAVY_ROTATION"
            java.lang.String r1 = r2.moduleType
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L50
            java.lang.String r2 = "heavy_rotation"
            return r2
        L50:
            java.lang.String r0 = "PERSONALIZED_MIX"
            java.lang.String r1 = r2.moduleType
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L5d
            java.lang.String r2 = "personalized_mix"
            return r2
        L5d:
            java.lang.String r0 = "MUSIC_RECO_MODULE"
            java.lang.String r1 = r2.moduleType
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L6a
            java.lang.String r2 = "music_recommendation"
            return r2
        L6a:
            int r2 = r2.kind
            r0 = 316(0x13c, float:4.43E-43)
            if (r2 == r0) goto L72
            r2 = 0
            return r2
        L72:
            java.lang.String r2 = "flowcase"
            return r2
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getReason() {
            r0 = this;
            java.lang.String r0 = r0.reason
            return r0
    }

    public java.lang.String getRecoId() {
            r0 = this;
            java.lang.String r0 = r0.recoId
            return r0
    }

    public com.apple.android.music.model.RecoMetricsObject getRecoMetricsObject() {
            r0 = this;
            com.apple.android.music.model.RecoMetricsObject r0 = r0.recoMetricsObject
            return r0
    }

    public java.util.Map<java.lang.String, com.apple.android.music.model.PageModuleExtras> getRecommendedProfilesToSocialNetworks() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.PageModuleExtras> r0 = r0.recommendedProfilesToSocialNetworks
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getRoomUrl() {
            r0 = this;
            java.lang.String r0 = r0.roomUrl
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondaryImageUrl() {
            r2 = this;
            int r0 = r2.kind
            r1 = 317(0x13d, float:4.44E-43)
            if (r0 != r1) goto L43
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r2.contentItems
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L43
            java.util.List<com.apple.android.music.model.CollectionItemView> r2 = r2.contentItems
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            int r0 = r2.getContentType()
            r1 = 1
            if (r0 == r1) goto L3e
            r1 = 2
            if (r0 == r1) goto L3e
            r1 = 3
            if (r0 == r1) goto L3e
            r1 = 5
            if (r0 == r1) goto L3e
            r1 = 14
            if (r0 == r1) goto L3e
            r1 = 27
            if (r0 == r1) goto L39
            r1 = 30
            if (r0 == r1) goto L39
            r1 = 42
            if (r0 == r1) goto L3e
            r2 = 0
            return r2
        L39:
            java.lang.String r2 = r2.getSecondaryImageUrl()
            return r2
        L3e:
            java.lang.String r2 = r2.getImageUrl()
            return r2
        L43:
            java.lang.String r2 = super.getSecondaryImageUrl()
            return r2
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondarySubTitle() {
            r4 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r4.contentItems
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L3b
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r4.contentItems
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            int r2 = r4.kind
            r3 = 386(0x182, float:5.41E-43)
            if (r2 != r3) goto L3b
            com.apple.android.music.model.BaseContentItem r0 = (com.apple.android.music.model.BaseContentItem) r0
            int r4 = r0.contentType
            if (r4 == r1) goto L36
            r1 = 2
            if (r4 == r1) goto L36
            r1 = 3
            if (r4 == r1) goto L36
            r1 = 14
            if (r4 == r1) goto L31
            r1 = 42
            if (r4 == r1) goto L31
            java.lang.String r4 = r0.getTitle()
            return r4
        L31:
            java.lang.String r4 = r0.getSecondarySubTitle()
            return r4
        L36:
            java.lang.String r4 = r0.getSubTitle()
            return r4
        L3b:
            int r0 = r4.kind
            r1 = 394(0x18a, float:5.52E-43)
            if (r0 != r1) goto L46
            java.lang.String r4 = r4.getTag()
            return r4
        L46:
            r4 = 0
            return r4
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSectionName() {
            r0 = this;
            java.lang.String r0 = r0.sectionName
            return r0
    }

    public com.apple.android.music.model.PageModule.SeparatorOverride getSeparatorOverride() {
            r0 = this;
            com.apple.android.music.model.PageModule$SeparatorOverride r0 = r0.separatorOverride
            return r0
    }

    public com.apple.android.music.model.CollectionItemView getSourceItem() {
            r2 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r2.contentItems
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L12
            java.util.List<com.apple.android.music.model.CollectionItemView> r2 = r2.contentItems
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
        L12:
            return r2
    }

    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getStaticContentItems() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r0 = r0.staticContentItems
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r4 = this;
            java.lang.String r0 = r4.tag
            if (r0 == 0) goto Ld
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld
            java.lang.String r4 = r4.tag
            return r4
        Ld:
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r4.contentItems
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L127
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r4.contentItems
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            int r2 = r4.kind
            r3 = 317(0x13d, float:4.44E-43)
            if (r2 != r3) goto Ld1
            r2 = r0
            com.apple.android.music.model.BaseContentItem r2 = (com.apple.android.music.model.BaseContentItem) r2
            int r0 = r0.getContentType()
            r3 = 6
            if (r0 == r3) goto Lb6
            r3 = 30
            if (r0 == r3) goto L96
            r3 = 33
            if (r0 == r3) goto L74
            switch(r0) {
                case 10: goto L65;
                case 11: goto L4b;
                case 12: goto L3c;
                default: goto L3a;
            }
        L3a:
            goto L11a
        L3c:
            com.apple.android.music.model.Notes r0 = r2.getNotes()
            if (r0 == 0) goto L11a
            com.apple.android.music.model.Notes r4 = r2.getNotes()
            java.lang.String r4 = r4.getShortNotes()
            return r4
        L4b:
            java.lang.String r0 = r2.getShortDescription()
            if (r0 == 0) goto L56
            java.lang.String r4 = r2.getShortDescription()
            return r4
        L56:
            com.apple.android.music.model.Notes r0 = r2.getNotes()
            if (r0 == 0) goto L11a
            com.apple.android.music.model.Notes r4 = r2.getNotes()
            java.lang.String r4 = r4.getShortNotes()
            return r4
        L65:
            com.apple.android.music.model.Notes r0 = r2.getNotes()
            if (r0 == 0) goto L11a
            com.apple.android.music.model.Notes r4 = r2.getNotes()
            java.lang.String r4 = r4.getShortNotes()
            return r4
        L74:
            com.apple.android.music.model.Notes r0 = r2.getNotes()
            if (r0 == 0) goto L11a
            com.apple.android.music.model.Notes r4 = r2.getNotes()
            java.lang.String r4 = r4.getTagline()
            if (r4 == 0) goto L8d
            com.apple.android.music.model.Notes r4 = r2.getNotes()
            java.lang.String r4 = r4.getTagline()
            return r4
        L8d:
            com.apple.android.music.model.Notes r4 = r2.getNotes()
            java.lang.String r4 = r4.getShortNotes()
            return r4
        L96:
            com.apple.android.music.model.Notes r4 = r2.getNotes()
            if (r4 == 0) goto Laf
            com.apple.android.music.model.Notes r4 = r2.getNotes()
            java.lang.String r4 = r4.getTagline()
            if (r4 == 0) goto Laf
            com.apple.android.music.model.Notes r4 = r2.getNotes()
            java.lang.String r4 = r4.getTagline()
            return r4
        Laf:
            com.apple.android.music.model.Movie r2 = (com.apple.android.music.model.Movie) r2
            java.lang.String r4 = r2.getGenreName()
            return r4
        Lb6:
            com.apple.android.music.model.ArtistCollectionItem r2 = (com.apple.android.music.model.ArtistCollectionItem) r2
            java.util.List r0 = r2.getGenresList()
            int r0 = r0.size()
            if (r0 <= 0) goto L11a
            java.util.List r4 = r2.getGenresList()
            java.lang.Object r4 = r4.get(r1)
            com.apple.android.music.model.Link r4 = (com.apple.android.music.model.Link) r4
            java.lang.String r4 = r4.getTitle()
            return r4
        Ld1:
            int r0 = r4.getContentType()
            r2 = 11
            if (r0 != r2) goto Le6
            java.util.List<com.apple.android.music.model.CollectionItemView> r4 = r4.contentItems
            java.lang.Object r4 = r4.get(r1)
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            java.lang.String r4 = r4.getShortDescription()
            return r4
        Le6:
            int r0 = r4.kind
            r2 = 320(0x140, float:4.48E-43)
            if (r0 != r2) goto Lef
            java.lang.String r4 = r4.tag
            return r4
        Lef:
            r2 = 489(0x1e9, float:6.85E-43)
            if (r0 != r2) goto L11a
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r4.contentItems
            java.lang.Object r0 = r0.get(r1)
            boolean r0 = r0 instanceof com.apple.android.music.model.RadioStation
            if (r0 == 0) goto L11a
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r4.contentItems
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.model.RadioStation r0 = (com.apple.android.music.model.RadioStation) r0
            com.apple.android.music.model.Notes r2 = r0.getNotes()
            if (r2 == 0) goto L11a
            com.apple.android.music.model.Notes r4 = r0.getNotes()
            java.lang.String r4 = r4.getTagline()
            if (r4 == 0) goto L119
            java.lang.String r4 = r4.trim()
        L119:
            return r4
        L11a:
            java.util.List<com.apple.android.music.model.CollectionItemView> r4 = r4.contentItems
            java.lang.Object r4 = r4.get(r1)
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            java.lang.String r4 = r4.getSubTitle()
            return r4
        L127:
            r4 = 0
            return r4
    }

    public java.lang.String getTag() {
            r0 = this;
            java.lang.String r0 = r0.tag
            return r0
    }

    public java.lang.String getTimeStamp() {
            r0 = this;
            java.lang.String r0 = r0.timeStamp
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r3 = this;
            java.lang.String r0 = r3.title
            if (r0 == 0) goto Ld
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld
            java.lang.String r3 = r3.title
            return r3
        Ld:
            java.lang.String r0 = r3.label
            if (r0 == 0) goto L1a
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1a
            java.lang.String r3 = r3.label
            return r3
        L1a:
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r3.contentItems
            int r0 = r0.size()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L3a
            int r0 = r3.kind
            r2 = 320(0x140, float:4.48E-43)
            if (r0 != r2) goto L2d
            java.lang.String r3 = r3.tag
            return r3
        L2d:
            java.util.List<com.apple.android.music.model.CollectionItemView> r3 = r3.contentItems
            java.lang.Object r3 = r3.get(r1)
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            java.lang.String r3 = r3.getTitle()
            return r3
        L3a:
            java.util.List<com.apple.android.music.model.Link> r0 = r3.links
            int r0 = r0.size()
            if (r0 != r2) goto L4f
            java.util.List<com.apple.android.music.model.Link> r3 = r3.links
            java.lang.Object r3 = r3.get(r1)
            com.apple.android.music.model.Link r3 = (com.apple.android.music.model.Link) r3
            java.lang.String r3 = r3.getTitle()
            return r3
        L4f:
            java.lang.String r3 = r3.title
            return r3
    }

    public int getTotalItemCount() {
            r1 = this;
            java.util.List<com.apple.android.music.model.PageModule> r0 = r1.children
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lf
            java.util.List<com.apple.android.music.model.PageModule> r1 = r1.children
            int r1 = r1.size()
            return r1
        Lf:
            java.util.List<java.lang.String> r0 = r1.contentIds
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1e
            java.util.List<java.lang.String> r1 = r1.contentIds
            int r1 = r1.size()
            return r1
        L1e:
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r1.contentItems
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2d
            java.util.List<com.apple.android.music.model.CollectionItemView> r1 = r1.contentItems
            int r1 = r1.size()
            return r1
        L2d:
            java.util.List<com.apple.android.music.model.Link> r1 = r1.links
            int r1 = r1.size()
            return r1
    }

    public int getTrackChartViewItemCount() {
            r0 = this;
            int r0 = r0.trackChartViewItemCount
            return r0
    }

    public int getUberBgColor() {
            r0 = this;
            int r0 = r0.uberBgColor
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getUrl() {
            r3 = this;
            java.lang.String r0 = r3.url
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r3.contentItems
            int r0 = r0.size()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L1c
            java.util.List<com.apple.android.music.model.CollectionItemView> r3 = r3.contentItems
            java.lang.Object r3 = r3.get(r1)
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            java.lang.String r3 = r3.getUrl()
            return r3
        L1c:
            java.util.List<com.apple.android.music.model.Link> r0 = r3.links
            int r0 = r0.size()
            if (r0 != r2) goto L31
            java.util.List<com.apple.android.music.model.Link> r3 = r3.links
            java.lang.Object r3 = r3.get(r1)
            com.apple.android.music.model.Link r3 = (com.apple.android.music.model.Link) r3
            java.lang.String r3 = r3.getUrl()
            return r3
        L31:
            r3 = 0
            return r3
    }

    public boolean hasBackgroundColor() {
            r0 = this;
            int r0 = r0.backgroundColor
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isCompact() {
            r2 = this;
            com.apple.android.music.model.PageModule$DisplayType r0 = r2.getDisplayType()
            com.apple.android.music.model.PageModule$DisplayType r1 = com.apple.android.music.model.PageModule.DisplayType.COMPACT
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L29
            com.apple.android.music.model.PageModule$DisplayType r0 = r2.getDisplayType()
            com.apple.android.music.model.PageModule$DisplayType r1 = com.apple.android.music.model.PageModule.DisplayType.SMALL
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L29
            int r0 = r2.getItemCount()
            r1 = 0
            if (r0 <= 0) goto L28
            com.apple.android.music.model.CollectionItemView r2 = r2.getItemAtIndex(r1)
            boolean r2 = r2 instanceof com.apple.android.music.model.ArtistCollectionItem
            if (r2 == 0) goto L28
            goto L29
        L28:
            return r1
        L29:
            r2 = 1
            return r2
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isDividerVisible() {
            r0 = this;
            boolean r0 = r0.isDividerVisible
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isGroupedCollection() {
            r0 = this;
            boolean r0 = r0.isGroupedCollectionItemDataSource()
            return r0
    }

    public boolean isGroupedCollectionItemDataSource() {
            r5 = this;
            boolean r0 = r5.isGroupedCollection
            r1 = 1
            if (r0 == 0) goto L6
            return r1
        L6:
            int r0 = r5.kind
            r2 = 326(0x146, float:4.57E-43)
            r3 = 9
            r4 = 0
            if (r0 == r2) goto L49
            r2 = 327(0x147, float:4.58E-43)
            if (r0 == r2) goto L46
            r2 = 388(0x184, float:5.44E-43)
            if (r0 == r2) goto L1e
            r2 = 401(0x191, float:5.62E-43)
            if (r0 == r2) goto L49
            r5.isGroupedCollection = r4
            goto L7c
        L1e:
            java.util.List r0 = r5.getContentItems()
            int r0 = r0.size()
            if (r0 <= 0) goto L41
            java.util.List r0 = r5.getContentItems()
            java.lang.Object r0 = r0.get(r4)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            int r0 = r0.getContentType()
            if (r0 != r3) goto L41
            com.apple.android.music.model.PageModule$DisplayType r0 = r5.getDisplayType()
            com.apple.android.music.model.PageModule$DisplayType r2 = com.apple.android.music.model.PageModule.DisplayType.COMPACT
            if (r0 != r2) goto L41
            r4 = r1
        L41:
            r0 = r4 ^ 1
            r5.isGroupedCollection = r0
            goto L7c
        L46:
            r5.isGroupedCollection = r1
            goto L7c
        L49:
            java.util.List r0 = r5.getContentItems()
            int r0 = r0.size()
            if (r0 <= 0) goto L7c
            java.util.List r0 = r5.getContentItems()
            java.lang.Object r0 = r0.get(r4)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            int r0 = r0.getContentType()
            if (r0 == r3) goto L6c
            r2 = 3
            if (r0 == r2) goto L6c
            r2 = 4
            if (r0 != r2) goto L6a
            goto L6c
        L6a:
            r0 = r4
            goto L6d
        L6c:
            r0 = r1
        L6d:
            com.apple.android.music.model.PageModule$DisplayType r2 = r5.getDisplayType()
            com.apple.android.music.model.PageModule$DisplayType r3 = com.apple.android.music.model.PageModule.DisplayType.EXPANDED
            if (r2 != r3) goto L76
            r4 = r1
        L76:
            if (r0 == 0) goto L7c
            if (r4 == 0) goto L7c
            r5.isGroupedCollection = r1
        L7c:
            boolean r5 = r5.isGroupedCollection
            return r5
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isHiddenOnSocialProfile() {
            r0 = this;
            boolean r0 = r0.isHidden
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isLinkExternal() {
            r3 = this;
            boolean r0 = r3.isLinkExternal
            r1 = 1
            if (r0 != 0) goto L20
            java.util.List<com.apple.android.music.model.Link> r0 = r3.links
            r2 = 0
            if (r0 == 0) goto L1f
            int r0 = r0.size()
            if (r0 != r1) goto L1f
            java.util.List<com.apple.android.music.model.Link> r3 = r3.links
            java.lang.Object r3 = r3.get(r2)
            com.apple.android.music.model.Link r3 = (com.apple.android.music.model.Link) r3
            boolean r3 = r3.isLinkExternal()
            if (r3 == 0) goto L1f
            goto L20
        L1f:
            return r2
        L20:
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlayableContent() {
            r3 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r3.contentItems
            int r0 = r0.size()
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L17
            java.util.List<com.apple.android.music.model.CollectionItemView> r3 = r3.contentItems
            java.lang.Object r3 = r3.get(r2)
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            boolean r3 = r3.isPlayableContent()
            return r3
        L17:
            return r2
    }

    public boolean isUberImage() {
            r0 = this;
            boolean r0 = r0.isUberImage
            return r0
    }

    public boolean isUnavailableInAppleMusic() {
            r0 = this;
            boolean r0 = r0.unavailableInAppleMusic
            return r0
    }

    public void release() {
            r0 = this;
            return
    }

    public void removeItemAt(int r3) {
            r2 = this;
            java.util.List<com.apple.android.music.model.PageModule> r0 = r2.children
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Le
            java.util.List<com.apple.android.music.model.PageModule> r2 = r2.children
            r2.remove(r3)
            return
        Le:
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r2.contentItems
            if (r0 == 0) goto L2f
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2f
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r2.contentItems
            java.lang.Object r0 = r0.get(r3)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            java.util.List<com.apple.android.music.model.CollectionItemView> r1 = r2.contentItems
            r1.remove(r3)
            java.util.List<java.lang.String> r2 = r2.contentIdsToSkipForPagination
            java.lang.String r3 = r0.getId()
            r2.add(r3)
            return
        L2f:
            java.util.List<com.apple.android.music.model.Link> r2 = r2.links
            r2.remove(r3)
            return
    }

    public void removeObserver(Z6.f.a r1) {
            r0 = this;
            return
    }

    @Override // androidx.databinding.a, androidx.databinding.h
    public void removeOnPropertyChangedCallback(androidx.databinding.h.a r1) {
            r0 = this;
            return
    }

    public void setAlternateIds(java.util.List<java.lang.String> r1) {
            r0 = this;
            r0.alternateIds = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setBackgroundColor(int r1) {
            r0 = this;
            r0.backgroundColor = r1
            return
    }

    public void setBadge(java.lang.String r1) {
            r0 = this;
            r0.badge = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView
    public void setCaption(java.lang.String r1) {
            r0 = this;
            r0.setBadge(r1)
            return
    }

    public void setChildren(java.util.List<com.apple.android.music.model.PageModule> r1) {
            r0 = this;
            r0.children = r1
            return
    }

    public void setContentIds(java.util.List<java.lang.String> r1) {
            r0 = this;
            r0.contentIds = r1
            return
    }

    public void setContentItems(java.util.List<com.apple.android.music.model.CollectionItemView> r3) {
            r2 = this;
            if (r3 == 0) goto L4
            r2.contentItems = r3
        L4:
            java.lang.String r3 = r2.recoId
            if (r3 == 0) goto L22
            java.util.List<com.apple.android.music.model.CollectionItemView> r3 = r2.contentItems
            if (r3 == 0) goto L22
            java.util.Iterator r3 = r3.iterator()
        L10:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r3.next()
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            java.lang.String r1 = r2.recoId
            r0.setRecommendationId(r1)
            goto L10
        L22:
            return
    }

    public void setContentType(int r1) {
            r0 = this;
            r0.contentType = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDescription(java.lang.String r1) {
            r0 = this;
            r0.description = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDividerVisible(boolean r1) {
            r0 = this;
            r0.isDividerVisible = r1
            return
    }

    public void setGroupedCollection(boolean r1) {
            r0 = this;
            r0.isGroupedCollection = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setHasExtraBackgroundColor(boolean r1) {
            r0 = this;
            r0.hasExtraBackgroundColor = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setHiddenOnSocialProfile(boolean r1) {
            r0 = this;
            r0.isHidden = r1
            return
    }

    public void setId(java.lang.String r1) {
            r0 = this;
            r0.f45535id = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setImageUrl(java.lang.String r1) {
            r0 = this;
            r0.imageUrl = r1
            return
    }

    public void setKind(int r1) {
            r0 = this;
            r0.kind = r1
            return
    }

    public void setLabel(java.lang.String r1) {
            r0 = this;
            r0.label = r1
            return
    }

    public void setLinkExternal(boolean r1) {
            r0 = this;
            r0.isLinkExternal = r1
            return
    }

    public void setLinks(java.util.List<com.apple.android.music.model.Link> r1) {
            r0 = this;
            r0.links = r1
            return
    }

    public void setMaxAge(long r1) {
            r0 = this;
            r0.maxAge = r1
            return
    }

    public void setModuleType(java.lang.String r1) {
            r0 = this;
            r0.moduleType = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setReason(java.lang.String r1) {
            r0 = this;
            r0.reason = r1
            return
    }

    public void setRecoId(java.lang.String r1) {
            r0 = this;
            r0.recoId = r1
            return
    }

    public void setRecoMetricsObject(com.apple.android.music.model.RecoMetricsObject r1) {
            r0 = this;
            r0.recoMetricsObject = r1
            return
    }

    public void setRecommendedProfilesToSocialNetworks(java.util.Map<java.lang.String, com.apple.android.music.model.PageModuleExtras> r1) {
            r0 = this;
            r0.recommendedProfilesToSocialNetworks = r1
            return
    }

    public void setRoomUrl(java.lang.String r1) {
            r0 = this;
            r0.roomUrl = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSectionName(java.lang.String r1) {
            r0 = this;
            r0.sectionName = r1
            return
    }

    public void setSeparatorOverride(java.lang.String r3) {
            r2 = this;
            if (r3 == 0) goto L2f
            com.apple.android.music.model.PageModule$SeparatorOverride r0 = com.apple.android.music.model.PageModule.SeparatorOverride.ADD
            java.lang.String r1 = r0.toString()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L11
            r2.separatorOverride = r0
            return
        L11:
            com.apple.android.music.model.PageModule$SeparatorOverride r0 = com.apple.android.music.model.PageModule.SeparatorOverride.HIDDEN
            java.lang.String r1 = r0.toString()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L20
            r2.separatorOverride = r0
            return
        L20:
            com.apple.android.music.model.PageModule$SeparatorOverride r0 = com.apple.android.music.model.PageModule.SeparatorOverride.HIDE
            java.lang.String r1 = r0.toString()
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L2e
            r2.separatorOverride = r0
        L2e:
            return
        L2f:
            com.apple.android.music.model.PageModule$SeparatorOverride r3 = com.apple.android.music.model.PageModule.SeparatorOverride.NONE
            r2.separatorOverride = r3
            return
    }

    public void setStaticContentItems(java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r1) {
            r0 = this;
            r0.staticContentItems = r1
            return
    }

    public void setTag(java.lang.String r1) {
            r0 = this;
            r0.tag = r1
            return
    }

    public void setTimeStamp(java.lang.String r1) {
            r0 = this;
            r0.timeStamp = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(java.lang.String r1) {
            r0 = this;
            r0.title = r1
            return
    }

    public void setTrackChartViewItemCount(int r1) {
            r0 = this;
            r0.trackChartViewItemCount = r1
            return
    }

    public void setUberBgColor(int r1) {
            r0 = this;
            r0.uberBgColor = r1
            return
    }

    public void setUberImage(boolean r1) {
            r0 = this;
            r0.isUberImage = r1
            return
    }

    public void setUnavailableInAppleMusic(boolean r1) {
            r0 = this;
            r0.unavailableInAppleMusic = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }

    public void setViewDisplayType(java.lang.String r3) {
            r2 = this;
            if (r3 == 0) goto L3e
            com.apple.android.music.model.PageModule$DisplayType r0 = com.apple.android.music.model.PageModule.DisplayType.COMPACT
            java.lang.String r1 = r0.toString()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L11
            r2.viewDisplayType = r0
            return
        L11:
            com.apple.android.music.model.PageModule$DisplayType r0 = com.apple.android.music.model.PageModule.DisplayType.EXPANDED
            java.lang.String r1 = r0.toString()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L20
            r2.viewDisplayType = r0
            return
        L20:
            com.apple.android.music.model.PageModule$DisplayType r0 = com.apple.android.music.model.PageModule.DisplayType.LARGE
            java.lang.String r1 = r0.toString()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L2f
            r2.viewDisplayType = r0
            return
        L2f:
            com.apple.android.music.model.PageModule$DisplayType r0 = com.apple.android.music.model.PageModule.DisplayType.SMALL
            java.lang.String r1 = r0.toString()
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L3d
            r2.viewDisplayType = r0
        L3d:
            return
        L3e:
            com.apple.android.music.model.PageModule$DisplayType r3 = com.apple.android.music.model.PageModule.DisplayType.NONE
            r2.viewDisplayType = r3
            return
    }
}
