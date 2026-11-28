package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class TabTemplate implements androidx.car.app.model.A {
    private final java.lang.String mActiveTabContentId;
    private final androidx.car.app.model.Action mHeaderAction;
    private final boolean mIsLoading;
    private final androidx.car.app.model.y mTabCallbackDelegate;
    private final androidx.car.app.model.TabContents mTabContents;
    private final java.util.List<androidx.car.app.model.Tab> mTabs;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    private TabTemplate() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mIsLoading = r0
            r0 = 0
            r2.mHeaderAction = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r2.mTabs = r1
            r2.mTabContents = r0
            r2.mTabCallbackDelegate = r0
            r2.mActiveTabContentId = r0
            return
    }

    public TabTemplate(androidx.car.app.model.TabTemplate.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.model.TabTemplate
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.TabTemplate r5 = (androidx.car.app.model.TabTemplate) r5
            boolean r1 = r4.mIsLoading
            boolean r3 = r5.mIsLoading
            if (r1 != r3) goto L3d
            androidx.car.app.model.Action r1 = r4.mHeaderAction
            androidx.car.app.model.Action r3 = r5.mHeaderAction
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3d
            java.util.List<androidx.car.app.model.Tab> r1 = r4.mTabs
            java.util.List<androidx.car.app.model.Tab> r3 = r5.mTabs
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3d
            androidx.car.app.model.TabContents r1 = r4.mTabContents
            androidx.car.app.model.TabContents r3 = r5.mTabContents
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3d
            java.lang.String r4 = r4.mActiveTabContentId
            java.lang.String r5 = r5.getActiveTabContentId()
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L3d
            return r0
        L3d:
            return r2
    }

    public java.lang.String getActiveTabContentId() {
            r0 = this;
            java.lang.String r0 = r0.mActiveTabContentId
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.model.Action getHeaderAction() {
            r0 = this;
            androidx.car.app.model.Action r0 = r0.mHeaderAction
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.model.y getTabCallbackDelegate() {
            r0 = this;
            androidx.car.app.model.y r0 = r0.mTabCallbackDelegate
            java.util.Objects.requireNonNull(r0)
            androidx.car.app.model.y r0 = (androidx.car.app.model.y) r0
            return r0
    }

    public androidx.car.app.model.TabContents getTabContents() {
            r0 = this;
            androidx.car.app.model.TabContents r0 = r0.mTabContents
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public java.util.List<androidx.car.app.model.Tab> getTabs() {
            r0 = this;
            java.util.List<androidx.car.app.model.Tab> r0 = r0.mTabs
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public int hashCode() {
            r4 = this;
            boolean r0 = r4.mIsLoading
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            androidx.car.app.model.Action r1 = r4.mHeaderAction
            java.util.List<androidx.car.app.model.Tab> r2 = r4.mTabs
            androidx.car.app.model.TabContents r3 = r4.mTabContents
            java.lang.String r4 = r4.mActiveTabContentId
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r1, r2, r3, r4}
            int r4 = java.util.Objects.hash(r4)
            return r4
    }

    public boolean isLoading() {
            r0 = this;
            boolean r0 = r0.mIsLoading
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "TabTemplate"
            return r0
    }
}
