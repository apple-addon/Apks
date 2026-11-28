package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class TemplateWrapper {
    private int mCurrentTaskStep;
    private java.lang.String mId;
    private boolean mIsRefresh;
    private androidx.car.app.model.A mTemplate;
    private java.util.List<androidx.car.app.model.TemplateInfo> mTemplateInfoForScreenStack;

    private TemplateWrapper() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mTemplateInfoForScreenStack = r0
            r0 = 0
            r1.mTemplate = r0
            java.lang.String r0 = ""
            r1.mId = r0
            return
    }

    private TemplateWrapper(androidx.car.app.model.A r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mTemplateInfoForScreenStack = r0
            r1.mTemplate = r2
            r1.mId = r3
            return
    }

    public static androidx.car.app.model.TemplateWrapper copyOf(androidx.car.app.model.TemplateWrapper r2) {
            androidx.car.app.model.A r0 = r2.getTemplate()
            java.lang.String r1 = r2.getId()
            androidx.car.app.model.TemplateWrapper r0 = wrap(r0, r1)
            boolean r1 = r2.isRefresh()
            r0.setRefresh(r1)
            int r1 = r2.getCurrentTaskStep()
            r0.setCurrentTaskStep(r1)
            java.util.List r2 = r2.getTemplateInfosForScreenStack()
            if (r2 == 0) goto L23
            r0.setTemplateInfosForScreenStack(r2)
        L23:
            return r0
    }

    private static java.lang.String createRandomId() {
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            return r0
    }

    public static androidx.car.app.model.TemplateWrapper wrap(androidx.car.app.model.A r1) {
            java.lang.String r0 = createRandomId()
            androidx.car.app.model.TemplateWrapper r1 = wrap(r1, r0)
            return r1
    }

    public static androidx.car.app.model.TemplateWrapper wrap(androidx.car.app.model.A r1, java.lang.String r2) {
            androidx.car.app.model.TemplateWrapper r0 = new androidx.car.app.model.TemplateWrapper
            java.util.Objects.requireNonNull(r1)
            androidx.car.app.model.A r1 = (androidx.car.app.model.A) r1
            java.util.Objects.requireNonNull(r2)
            r0.<init>(r1, r2)
            return r0
    }

    public int getCurrentTaskStep() {
            r0 = this;
            int r0 = r0.mCurrentTaskStep
            return r0
    }

    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.mId
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.model.A getTemplate() {
            r0 = this;
            androidx.car.app.model.A r0 = r0.mTemplate
            java.util.Objects.requireNonNull(r0)
            androidx.car.app.model.A r0 = (androidx.car.app.model.A) r0
            return r0
    }

    public java.util.List<androidx.car.app.model.TemplateInfo> getTemplateInfosForScreenStack() {
            r0 = this;
            java.util.List<androidx.car.app.model.TemplateInfo> r0 = r0.mTemplateInfoForScreenStack
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public boolean isRefresh() {
            r0 = this;
            boolean r0 = r0.mIsRefresh
            return r0
    }

    public void setCurrentTaskStep(int r1) {
            r0 = this;
            r0.mCurrentTaskStep = r1
            return
    }

    public void setId(java.lang.String r1) {
            r0 = this;
            r0.mId = r1
            return
    }

    public void setRefresh(boolean r1) {
            r0 = this;
            r0.mIsRefresh = r1
            return
    }

    public void setTemplate(androidx.car.app.model.A r1) {
            r0 = this;
            r0.mTemplate = r1
            return
    }

    public void setTemplateInfosForScreenStack(java.util.List<androidx.car.app.model.TemplateInfo> r1) {
            r0 = this;
            r0.mTemplateInfoForScreenStack = r1
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[template: "
            r0.<init>(r1)
            androidx.car.app.model.A r1 = r2.mTemplate
            r0.append(r1)
            java.lang.String r1 = ", ID: "
            r0.append(r1)
            java.lang.String r2 = r2.mId
            java.lang.String r1 = "]"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
