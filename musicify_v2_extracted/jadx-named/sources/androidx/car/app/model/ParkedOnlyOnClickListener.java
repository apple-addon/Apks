package androidx.car.app.model;

import android.annotation.SuppressLint;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ListenerInterface"})
public final class ParkedOnlyOnClickListener implements InterfaceC8755n {
    private final InterfaceC8755n mListener;

    private ParkedOnlyOnClickListener(InterfaceC8755n interfaceC8755n) {
        this.mListener = interfaceC8755n;
    }

    @SuppressLint({"ExecutorRegistration"})
    public static ParkedOnlyOnClickListener create(InterfaceC8755n interfaceC8755n) {
        Objects.requireNonNull(interfaceC8755n);
        return new ParkedOnlyOnClickListener(interfaceC8755n);
    }

    @Override // androidx.car.app.model.InterfaceC8755n
    public void onClick() {
        this.mListener.onClick();
    }
}
