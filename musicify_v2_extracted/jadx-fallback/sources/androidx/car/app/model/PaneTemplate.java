package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class PaneTemplate implements androidx.car.app.model.A {
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.Action mHeaderAction;
    private final androidx.car.app.model.Pane mPane;
    private final androidx.car.app.model.CarText mTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private PaneTemplate() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mTitle = r0
            r1.mPane = r0
            r1.mHeaderAction = r0
            r1.mActionStrip = r0
            return
    }

    public PaneTemplate(androidx.car.app.model.PaneTemplate.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.model.PaneTemplate
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.PaneTemplate r5 = (androidx.car.app.model.PaneTemplate) r5
            androidx.car.app.model.CarText r1 = r4.mTitle
            androidx.car.app.model.CarText r3 = r5.mTitle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L35
            androidx.car.app.model.Pane r1 = r4.mPane
            androidx.car.app.model.Pane r3 = r5.mPane
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L35
            androidx.car.app.model.Action r1 = r4.mHeaderAction
            androidx.car.app.model.Action r3 = r5.mHeaderAction
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L35
            androidx.car.app.model.ActionStrip r4 = r4.mActionStrip
            androidx.car.app.model.ActionStrip r5 = r5.mActionStrip
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L35
            return r0
        L35:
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

    public androidx.car.app.model.Pane getPane() {
            r0 = this;
            androidx.car.app.model.Pane r0 = r0.mPane
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.model.CarText getTitle() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mTitle
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.car.app.model.CarText r0 = r3.mTitle
            androidx.car.app.model.Pane r1 = r3.mPane
            androidx.car.app.model.Action r2 = r3.mHeaderAction
            androidx.car.app.model.ActionStrip r3 = r3.mActionStrip
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r2, r3}
            int r3 = java.util.Objects.hash(r3)
            return r3
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "PaneTemplate"
            return r0
    }
}
