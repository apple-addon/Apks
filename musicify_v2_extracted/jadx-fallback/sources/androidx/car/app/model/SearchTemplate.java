package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class SearchTemplate implements androidx.car.app.model.A {
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.Action mHeaderAction;
    private final java.lang.String mInitialSearchText;
    private final boolean mIsLoading;
    private final androidx.car.app.model.ItemList mItemList;
    private final androidx.car.app.model.v mSearchCallbackDelegate;
    private final java.lang.String mSearchHint;
    private final boolean mShowKeyboardByDefault;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    private SearchTemplate() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mInitialSearchText = r0
            r2.mSearchHint = r0
            r1 = 0
            r2.mIsLoading = r1
            r2.mItemList = r0
            r2.mHeaderAction = r0
            r2.mActionStrip = r0
            r2.mSearchCallbackDelegate = r0
            r0 = 1
            r2.mShowKeyboardByDefault = r0
            return
    }

    public SearchTemplate(androidx.car.app.model.SearchTemplate.a r1) {
            r0 = this;
            r0.<init>()
            r0 = 0
            throw r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.model.SearchTemplate
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.SearchTemplate r5 = (androidx.car.app.model.SearchTemplate) r5
            boolean r1 = r4.mIsLoading
            boolean r3 = r5.mIsLoading
            if (r1 != r3) goto L4b
            java.lang.String r1 = r4.mInitialSearchText
            java.lang.String r3 = r5.mInitialSearchText
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4b
            java.lang.String r1 = r4.mSearchHint
            java.lang.String r3 = r5.mSearchHint
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4b
            androidx.car.app.model.ItemList r1 = r4.mItemList
            androidx.car.app.model.ItemList r3 = r5.mItemList
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4b
            androidx.car.app.model.Action r1 = r4.mHeaderAction
            androidx.car.app.model.Action r3 = r5.mHeaderAction
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4b
            androidx.car.app.model.ActionStrip r1 = r4.mActionStrip
            androidx.car.app.model.ActionStrip r3 = r5.mActionStrip
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4b
            boolean r4 = r4.mShowKeyboardByDefault
            boolean r5 = r5.mShowKeyboardByDefault
            if (r4 != r5) goto L4b
            return r0
        L4b:
            return r2
    }

    public androidx.car.app.model.ActionStrip getActionStrip() {
            r0 = this;
            androidx.car.app.model.ActionStrip r0 = r0.mActionStrip
            return r0
    }

    public androidx.car.app.model.Action getHeaderAction() {
            r0 = this;
            androidx.car.app.model.Action r0 = r0.mHeaderAction
            return r0
    }

    public java.lang.String getInitialSearchText() {
            r0 = this;
            java.lang.String r0 = r0.mInitialSearchText
            return r0
    }

    public androidx.car.app.model.ItemList getItemList() {
            r0 = this;
            androidx.car.app.model.ItemList r0 = r0.mItemList
            return r0
    }

    public androidx.car.app.model.v getSearchCallbackDelegate() {
            r0 = this;
            androidx.car.app.model.v r0 = r0.mSearchCallbackDelegate
            java.util.Objects.requireNonNull(r0)
            androidx.car.app.model.v r0 = (androidx.car.app.model.v) r0
            return r0
    }

    public java.lang.String getSearchHint() {
            r0 = this;
            java.lang.String r0 = r0.mSearchHint
            return r0
    }

    public int hashCode() {
            r7 = this;
            java.lang.String r0 = r7.mInitialSearchText
            boolean r1 = r7.mIsLoading
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = r7.mSearchHint
            androidx.car.app.model.ItemList r3 = r7.mItemList
            boolean r4 = r7.mShowKeyboardByDefault
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            androidx.car.app.model.Action r5 = r7.mHeaderAction
            androidx.car.app.model.ActionStrip r6 = r7.mActionStrip
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6}
            int r7 = java.util.Objects.hash(r7)
            return r7
    }

    public boolean isLoading() {
            r0 = this;
            boolean r0 = r0.mIsLoading
            return r0
    }

    public boolean isShowKeyboardByDefault() {
            r0 = this;
            boolean r0 = r0.mShowKeyboardByDefault
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "SearchTemplate"
            return r0
    }
}
