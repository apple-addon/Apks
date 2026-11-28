package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class TemplateInfo {
    private final java.lang.Class<? extends androidx.car.app.model.A> mTemplateClass;
    private final java.lang.String mTemplateId;

    private TemplateInfo() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mTemplateClass = r0
            r1.mTemplateId = r0
            return
    }

    public TemplateInfo(java.lang.Class<? extends androidx.car.app.model.A> r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.mTemplateClass = r1
            r0.mTemplateId = r2
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.model.TemplateInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.TemplateInfo r5 = (androidx.car.app.model.TemplateInfo) r5
            java.lang.Class<? extends androidx.car.app.model.A> r1 = r4.mTemplateClass
            java.lang.Class<? extends androidx.car.app.model.A> r3 = r5.mTemplateClass
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L21
            java.lang.String r4 = r4.mTemplateId
            java.lang.String r5 = r5.mTemplateId
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    public java.lang.Class<? extends androidx.car.app.model.A> getTemplateClass() {
            r0 = this;
            java.lang.Class<? extends androidx.car.app.model.A> r0 = r0.mTemplateClass
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public java.lang.String getTemplateId() {
            r0 = this;
            java.lang.String r0 = r0.mTemplateId
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.lang.Class<? extends androidx.car.app.model.A> r0 = r1.mTemplateClass
            java.lang.String r1 = r1.mTemplateId
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }
}
