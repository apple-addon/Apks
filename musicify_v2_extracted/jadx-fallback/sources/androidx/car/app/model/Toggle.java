package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Toggle {
    private final boolean mIsChecked;
    private final boolean mIsEnabled;
    private final androidx.car.app.model.j mOnCheckedChangeDelegate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    private Toggle() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mOnCheckedChangeDelegate = r0
            r0 = 0
            r1.mIsChecked = r0
            r0 = 1
            r1.mIsEnabled = r0
            return
    }

    public Toggle(androidx.car.app.model.Toggle.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.model.Toggle
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.Toggle r5 = (androidx.car.app.model.Toggle) r5
            boolean r1 = r4.mIsChecked
            boolean r3 = r5.mIsChecked
            if (r1 != r3) goto L19
            boolean r4 = r4.mIsEnabled
            boolean r5 = r5.mIsEnabled
            if (r4 != r5) goto L19
            return r0
        L19:
            return r2
    }

    public androidx.car.app.model.j getOnCheckedChangeDelegate() {
            r0 = this;
            androidx.car.app.model.j r0 = r0.mOnCheckedChangeDelegate
            java.util.Objects.requireNonNull(r0)
            androidx.car.app.model.j r0 = (androidx.car.app.model.j) r0
            return r0
    }

    public int hashCode() {
            r1 = this;
            boolean r0 = r1.mIsChecked
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r1 = r1.mIsEnabled
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }

    public boolean isChecked() {
            r0 = this;
            boolean r0 = r0.mIsChecked
            return r0
    }

    public boolean isEnabled() {
            r0 = this;
            boolean r0 = r0.mIsEnabled
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ isChecked: "
            r0.<init>(r1)
            boolean r1 = r2.mIsChecked
            r0.append(r1)
            java.lang.String r1 = ", isEnabled: "
            r0.append(r1)
            boolean r2 = r2.mIsEnabled
            java.lang.String r1 = "]"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
