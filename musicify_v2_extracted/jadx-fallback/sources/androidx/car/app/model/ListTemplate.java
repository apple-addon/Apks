package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ListTemplate implements androidx.car.app.model.A {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final java.util.List<androidx.car.app.model.Action> mActions;
    private final androidx.car.app.model.Action mHeaderAction;
    private final boolean mIsLoading;
    private final java.util.List<androidx.car.app.model.SectionedItemList> mSectionedLists;
    private final androidx.car.app.model.ItemList mSingleList;
    private final androidx.car.app.model.CarText mTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f29897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.car.app.model.ItemList f29898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f29899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.car.app.model.CarText f29900d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final androidx.car.app.model.Action f29901e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final androidx.car.app.model.ActionStrip f29902f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final java.util.ArrayList f29903g;

        public a(androidx.car.app.model.ListTemplate r3) {
                r2 = this;
                r2.<init>()
                boolean r0 = r3.isLoading()
                r2.f29897a = r0
                androidx.car.app.model.Action r0 = r3.getHeaderAction()
                r2.f29901e = r0
                androidx.car.app.model.CarText r0 = r3.getTitle()
                r2.f29900d = r0
                androidx.car.app.model.ItemList r0 = r3.getSingleList()
                r2.f29898b = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List r1 = r3.getSectionedLists()
                r0.<init>(r1)
                r2.f29899c = r0
                androidx.car.app.model.ActionStrip r0 = r3.getActionStrip()
                r2.f29902f = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List r3 = r3.getActions()
                r0.<init>(r3)
                r2.f29903g = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29904a;
    }

    private ListTemplate() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mIsLoading = r0
            r0 = 0
            r2.mTitle = r0
            r2.mHeaderAction = r0
            r2.mSingleList = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r2.mSectionedLists = r1
            r2.mActionStrip = r0
            r2.mActions = r1
            return
    }

    public ListTemplate(androidx.car.app.model.ListTemplate.a r2) {
            r1 = this;
            r1.<init>()
            boolean r0 = r2.f29897a
            r1.mIsLoading = r0
            androidx.car.app.model.CarText r0 = r2.f29900d
            r1.mTitle = r0
            androidx.car.app.model.Action r0 = r2.f29901e
            r1.mHeaderAction = r0
            androidx.car.app.model.ItemList r0 = r2.f29898b
            r1.mSingleList = r0
            java.util.ArrayList r0 = r2.f29899c
            java.util.List r0 = Bi.e.l(r0)
            r1.mSectionedLists = r0
            androidx.car.app.model.ActionStrip r0 = r2.f29902f
            r1.mActionStrip = r0
            java.util.ArrayList r2 = r2.f29903g
            java.util.List r2 = Bi.e.l(r2)
            r1.mActions = r2
            return
    }

    public static java.util.List<androidx.car.app.model.SectionedItemList> getTruncatedCopy(java.util.List<androidx.car.app.model.SectionedItemList> r4) {
            androidx.car.app.model.ListTemplate$b r0 = new androidx.car.app.model.ListTemplate$b
            r0.<init>()
            r1 = 100
            r0.f29904a = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r4 = r4.iterator()
        L12:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L39
            java.lang.Object r2 = r4.next()
            androidx.car.app.model.SectionedItemList r2 = (androidx.car.app.model.SectionedItemList) r2
            androidx.car.app.model.ItemList r3 = r2.getItemList()
            androidx.car.app.model.ItemList r3 = truncate(r3, r0)
            androidx.car.app.model.CarText r2 = r2.getHeader()
            java.lang.CharSequence r2 = r2.toCharSequence()
            androidx.car.app.model.SectionedItemList r2 = androidx.car.app.model.SectionedItemList.create(r3, r2)
            r1.add(r2)
            int r2 = r0.f29904a
            if (r2 > 0) goto L12
        L39:
            return r1
    }

    public static androidx.car.app.model.ItemList truncate(androidx.car.app.model.ItemList r7, androidx.car.app.model.ListTemplate.b r8) {
            androidx.car.app.model.ItemList$a r0 = new androidx.car.app.model.ItemList$a
            r0.<init>(r7)
            java.util.ArrayList r1 = r0.f29892a
            r1.clear()
            java.util.List r7 = r7.getItems()
            java.util.Iterator r7 = r7.iterator()
        L12:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L70
            java.lang.Object r2 = r7.next()
            androidx.car.app.model.i r2 = (androidx.car.app.model.i) r2
            boolean r3 = r2 instanceof androidx.car.app.messaging.model.ConversationItem
            r4 = 1
            if (r3 != 0) goto L33
            int r3 = r8.f29904a
            if (r3 < r4) goto L70
            java.util.Objects.requireNonNull(r2)
            r1.add(r2)
            int r2 = r8.f29904a
            int r2 = r2 - r4
            r8.f29904a = r2
            goto L12
        L33:
            androidx.car.app.messaging.model.ConversationItem r2 = (androidx.car.app.messaging.model.ConversationItem) r2
            int r3 = r8.f29904a
            r5 = 2
            if (r3 < r5) goto L70
            androidx.car.app.messaging.model.ConversationItem$b r3 = new androidx.car.app.messaging.model.ConversationItem$b
            r3.<init>(r2)
            int r5 = r8.f29904a
            int r5 = r5 - r4
            r8.f29904a = r5
            r4 = 10
            int r4 = java.lang.Math.min(r5, r4)
            java.util.List r5 = r2.getMessages()
            int r5 = r5.size()
            int r4 = java.lang.Math.min(r5, r4)
            java.util.List r2 = r2.getMessages()
            int r6 = r5 - r4
            java.util.List r2 = r2.subList(r6, r5)
            r3.f29886f = r2
            androidx.car.app.messaging.model.ConversationItem r2 = new androidx.car.app.messaging.model.ConversationItem
            r2.<init>(r3)
            r1.add(r2)
            int r2 = r8.f29904a
            int r2 = r2 - r4
            r8.f29904a = r2
            goto L12
        L70:
            androidx.car.app.model.t r7 = r0.f29894c
            if (r7 == 0) goto Lc3
            int r7 = r1.size()
            if (r7 == 0) goto Lbb
            int r8 = r0.f29893b
            if (r8 >= r7) goto Lab
            java.util.Iterator r7 = r1.iterator()
        L82:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lc3
            java.lang.Object r8 = r7.next()
            androidx.car.app.model.i r8 = (androidx.car.app.model.i) r8
            androidx.car.app.model.l r1 = androidx.car.app.model.ItemList.getOnClickDelegate(r8)
            if (r1 != 0) goto La3
            androidx.car.app.model.Toggle r8 = androidx.car.app.model.ItemList.getToggle(r8)
            if (r8 != 0) goto L9b
            goto L82
        L9b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Items that belong to selectable lists can't have a toggle"
            r7.<init>(r8)
            throw r7
        La3:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead"
            r7.<init>(r8)
            throw r7
        Lab:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "The selected item index ("
            java.lang.String r2 = ") is larger than the size of the list ("
            java.lang.String r3 = ")"
            java.lang.String r7 = B3.b.a(r1, r8, r2, r7, r3)
            r0.<init>(r7)
            throw r0
        Lbb:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "A selectable list cannot be empty"
            r7.<init>(r8)
            throw r7
        Lc3:
            androidx.car.app.model.ItemList r7 = new androidx.car.app.model.ItemList
            r7.<init>(r0)
            return r7
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.model.ListTemplate
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.ListTemplate r5 = (androidx.car.app.model.ListTemplate) r5
            boolean r1 = r4.mIsLoading
            boolean r3 = r5.mIsLoading
            if (r1 != r3) goto L4f
            androidx.car.app.model.CarText r1 = r4.mTitle
            androidx.car.app.model.CarText r3 = r5.mTitle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4f
            androidx.car.app.model.Action r1 = r4.mHeaderAction
            androidx.car.app.model.Action r3 = r5.mHeaderAction
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4f
            androidx.car.app.model.ItemList r1 = r4.mSingleList
            androidx.car.app.model.ItemList r3 = r5.mSingleList
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4f
            java.util.List<androidx.car.app.model.SectionedItemList> r1 = r4.mSectionedLists
            java.util.List<androidx.car.app.model.SectionedItemList> r3 = r5.mSectionedLists
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4f
            androidx.car.app.model.ActionStrip r1 = r4.mActionStrip
            androidx.car.app.model.ActionStrip r3 = r5.mActionStrip
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4f
            java.util.List<androidx.car.app.model.Action> r4 = r4.mActions
            java.util.List<androidx.car.app.model.Action> r5 = r5.mActions
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L4f
            return r0
        L4f:
            return r2
    }

    public androidx.car.app.model.ActionStrip getActionStrip() {
            r0 = this;
            androidx.car.app.model.ActionStrip r0 = r0.mActionStrip
            return r0
    }

    public java.util.List<androidx.car.app.model.Action> getActions() {
            r0 = this;
            java.util.List<androidx.car.app.model.Action> r0 = r0.mActions
            return r0
    }

    public androidx.car.app.model.Action getHeaderAction() {
            r0 = this;
            androidx.car.app.model.Action r0 = r0.mHeaderAction
            return r0
    }

    public java.util.List<androidx.car.app.model.SectionedItemList> getSectionedLists() {
            r0 = this;
            java.util.List<androidx.car.app.model.SectionedItemList> r0 = r0.mSectionedLists
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public androidx.car.app.model.ItemList getSingleList() {
            r0 = this;
            androidx.car.app.model.ItemList r0 = r0.mSingleList
            return r0
    }

    public androidx.car.app.model.CarText getTitle() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mTitle
            return r0
    }

    public int hashCode() {
            r7 = this;
            boolean r0 = r7.mIsLoading
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            androidx.car.app.model.CarText r2 = r7.mTitle
            androidx.car.app.model.Action r3 = r7.mHeaderAction
            androidx.car.app.model.ItemList r4 = r7.mSingleList
            java.util.List<androidx.car.app.model.SectionedItemList> r5 = r7.mSectionedLists
            androidx.car.app.model.ActionStrip r6 = r7.mActionStrip
            java.lang.Object[] r7 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6}
            int r7 = java.util.Objects.hash(r7)
            return r7
    }

    public boolean isLoading() {
            r0 = this;
            boolean r0 = r0.mIsLoading
            return r0
    }

    public androidx.car.app.model.ListTemplate.a toBuilder() {
            r1 = this;
            androidx.car.app.model.ListTemplate$a r0 = new androidx.car.app.model.ListTemplate$a
            r0.<init>(r1)
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "ListTemplate"
            return r0
    }
}
