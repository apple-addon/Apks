package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"ListenerInterface"})
public final class ParkedOnlyOnClickListener implements androidx.car.app.model.n {
    private final androidx.car.app.model.n mListener;

    private ParkedOnlyOnClickListener(androidx.car.app.model.n r1) {
            r0 = this;
            r0.<init>()
            r0.mListener = r1
            return
    }

    @android.annotation.SuppressLint({"ExecutorRegistration"})
    public static androidx.car.app.model.ParkedOnlyOnClickListener create(androidx.car.app.model.n r1) {
            androidx.car.app.model.ParkedOnlyOnClickListener r0 = new androidx.car.app.model.ParkedOnlyOnClickListener
            java.util.Objects.requireNonNull(r1)
            androidx.car.app.model.n r1 = (androidx.car.app.model.n) r1
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.car.app.model.n
    public void onClick() {
            r0 = this;
            androidx.car.app.model.n r0 = r0.mListener
            r0.onClick()
            return
    }
}
