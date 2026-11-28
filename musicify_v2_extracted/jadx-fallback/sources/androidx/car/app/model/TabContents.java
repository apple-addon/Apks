package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class TabContents {
    public static final java.lang.String CONTENT_ID = "TAB_CONTENTS_CONTENT_ID";
    private final androidx.car.app.model.A mTemplate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private TabContents() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mTemplate = r0
            return
    }

    public TabContents(androidx.car.app.model.TabContents.a r1) {
            r0 = this;
            r0.<init>()
            r0 = 0
            throw r0
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof androidx.car.app.model.TabContents
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            androidx.car.app.model.TabContents r2 = (androidx.car.app.model.TabContents) r2
            androidx.car.app.model.A r1 = r1.mTemplate
            androidx.car.app.model.A r2 = r2.mTemplate
            boolean r1 = java.util.Objects.equals(r1, r2)
            return r1
    }

    public java.lang.String getContentId() {
            r0 = this;
            java.lang.String r0 = "TAB_CONTENTS_CONTENT_ID"
            return r0
    }

    public androidx.car.app.model.A getTemplate() {
            r0 = this;
            androidx.car.app.model.A r0 = r0.mTemplate
            java.util.Objects.requireNonNull(r0)
            androidx.car.app.model.A r0 = (androidx.car.app.model.A) r0
            return r0
    }

    public int hashCode() {
            r0 = this;
            androidx.car.app.model.A r0 = r0.mTemplate
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Objects.hash(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[template: "
            r0.<init>(r1)
            androidx.car.app.model.A r2 = r2.mTemplate
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
