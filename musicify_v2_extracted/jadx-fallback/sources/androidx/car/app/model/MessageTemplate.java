package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class MessageTemplate implements androidx.car.app.model.A {
    private final java.util.List<androidx.car.app.model.Action> mActionList;
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.CarText mDebugMessage;
    private final androidx.car.app.model.Action mHeaderAction;
    private final androidx.car.app.model.CarIcon mIcon;
    private final boolean mIsLoading;
    private final androidx.car.app.model.CarText mMessage;
    private final androidx.car.app.model.CarText mTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private MessageTemplate() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mIsLoading = r0
            r0 = 0
            r1.mTitle = r0
            r1.mMessage = r0
            r1.mDebugMessage = r0
            r1.mIcon = r0
            r1.mHeaderAction = r0
            r1.mActionStrip = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.mActionList = r0
            return
    }

    public MessageTemplate(androidx.car.app.model.MessageTemplate.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.model.MessageTemplate
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.MessageTemplate r5 = (androidx.car.app.model.MessageTemplate) r5
            boolean r1 = r4.mIsLoading
            boolean r3 = r5.mIsLoading
            if (r1 != r3) goto L59
            androidx.car.app.model.CarText r1 = r4.mTitle
            androidx.car.app.model.CarText r3 = r5.mTitle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L59
            androidx.car.app.model.CarText r1 = r4.mMessage
            androidx.car.app.model.CarText r3 = r5.mMessage
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L59
            androidx.car.app.model.CarText r1 = r4.mDebugMessage
            androidx.car.app.model.CarText r3 = r5.mDebugMessage
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L59
            androidx.car.app.model.Action r1 = r4.mHeaderAction
            androidx.car.app.model.Action r3 = r5.mHeaderAction
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L59
            java.util.List<androidx.car.app.model.Action> r1 = r4.mActionList
            java.util.List<androidx.car.app.model.Action> r3 = r5.mActionList
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L59
            androidx.car.app.model.CarIcon r1 = r4.mIcon
            androidx.car.app.model.CarIcon r3 = r5.mIcon
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L59
            androidx.car.app.model.ActionStrip r4 = r4.mActionStrip
            androidx.car.app.model.ActionStrip r5 = r5.mActionStrip
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L59
            return r0
        L59:
            return r2
    }

    public androidx.car.app.model.ActionStrip getActionStrip() {
            r0 = this;
            androidx.car.app.model.ActionStrip r0 = r0.mActionStrip
            return r0
    }

    public java.util.List<androidx.car.app.model.Action> getActions() {
            r0 = this;
            java.util.List<androidx.car.app.model.Action> r0 = r0.mActionList
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public androidx.car.app.model.CarText getDebugMessage() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mDebugMessage
            return r0
    }

    public androidx.car.app.model.Action getHeaderAction() {
            r0 = this;
            androidx.car.app.model.Action r0 = r0.mHeaderAction
            return r0
    }

    public androidx.car.app.model.CarIcon getIcon() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mIcon
            return r0
    }

    public androidx.car.app.model.CarText getMessage() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mMessage
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.model.CarText getTitle() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mTitle
            return r0
    }

    public int hashCode() {
            r9 = this;
            boolean r0 = r9.mIsLoading
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            androidx.car.app.model.CarText r2 = r9.mTitle
            androidx.car.app.model.CarText r3 = r9.mMessage
            androidx.car.app.model.CarText r4 = r9.mDebugMessage
            androidx.car.app.model.Action r5 = r9.mHeaderAction
            java.util.List<androidx.car.app.model.Action> r6 = r9.mActionList
            androidx.car.app.model.CarIcon r7 = r9.mIcon
            androidx.car.app.model.ActionStrip r8 = r9.mActionStrip
            java.lang.Object[] r9 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8}
            int r9 = java.util.Objects.hash(r9)
            return r9
    }

    public boolean isLoading() {
            r0 = this;
            boolean r0 = r0.mIsLoading
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "MessageTemplate"
            return r0
    }
}
