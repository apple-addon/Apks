package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ClickableSpan extends androidx.car.app.model.CarSpan {
    private final androidx.car.app.model.l mOnClickDelegate;

    private ClickableSpan() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mOnClickDelegate = r0
            return
    }

    private ClickableSpan(androidx.car.app.model.n r1) {
            r0 = this;
            r0.<init>()
            androidx.car.app.model.l r1 = androidx.car.app.model.OnClickDelegateImpl.create(r1)
            r0.mOnClickDelegate = r1
            return
    }

    @android.annotation.SuppressLint({"ExecutorRegistration"})
    public static androidx.car.app.model.ClickableSpan create(androidx.car.app.model.n r1) {
            androidx.car.app.model.ClickableSpan r0 = new androidx.car.app.model.ClickableSpan
            java.util.Objects.requireNonNull(r1)
            androidx.car.app.model.n r1 = (androidx.car.app.model.n) r1
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.car.app.model.ClickableSpan
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.ClickableSpan r4 = (androidx.car.app.model.ClickableSpan) r4
            androidx.car.app.model.l r3 = r3.mOnClickDelegate
            if (r3 != 0) goto L12
            r3 = r0
            goto L13
        L12:
            r3 = r2
        L13:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            androidx.car.app.model.l r4 = r4.mOnClickDelegate
            if (r4 != 0) goto L1c
            goto L1d
        L1c:
            r0 = r2
        L1d:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            boolean r3 = r3.equals(r4)
            return r3
    }

    public androidx.car.app.model.l getOnClickDelegate() {
            r0 = this;
            androidx.car.app.model.l r0 = r0.mOnClickDelegate
            java.util.Objects.requireNonNull(r0)
            androidx.car.app.model.l r0 = (androidx.car.app.model.l) r0
            return r0
    }

    public int hashCode() {
            r0 = this;
            androidx.car.app.model.l r0 = r0.mOnClickDelegate
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Objects.hash(r0)
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "[clickable]"
            return r0
    }
}
