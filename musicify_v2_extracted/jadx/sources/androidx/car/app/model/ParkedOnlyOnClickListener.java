package androidx.car.app.model;

import android.annotation.SuppressLint;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ListenerInterface"})
public final class ParkedOnlyOnClickListener implements n {
    private final n mListener;

    private ParkedOnlyOnClickListener(n nVar) {
        this.mListener = nVar;
    }

    @SuppressLint({"ExecutorRegistration"})
    public static ParkedOnlyOnClickListener create(n nVar) {
        Objects.requireNonNull(nVar);
        return new ParkedOnlyOnClickListener(nVar);
    }

    @Override // androidx.car.app.model.n
    public void onClick() {
        this.mListener.onClick();
    }
}
