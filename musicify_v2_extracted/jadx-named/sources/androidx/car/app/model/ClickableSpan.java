package androidx.car.app.model;

import android.annotation.SuppressLint;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final InterfaceC8753l mOnClickDelegate;

    private ClickableSpan(InterfaceC8755n interfaceC8755n) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(interfaceC8755n);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static ClickableSpan create(InterfaceC8755n interfaceC8755n) {
        Objects.requireNonNull(interfaceC8755n);
        return new ClickableSpan(interfaceC8755n);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClickableSpan)) {
            return false;
        }
        return Boolean.valueOf(this.mOnClickDelegate == null).equals(Boolean.valueOf(((ClickableSpan) obj).mOnClickDelegate == null));
    }

    public InterfaceC8753l getOnClickDelegate() {
        InterfaceC8753l interfaceC8753l = this.mOnClickDelegate;
        Objects.requireNonNull(interfaceC8753l);
        return interfaceC8753l;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.mOnClickDelegate == null));
    }

    public String toString() {
        return "[clickable]";
    }

    private ClickableSpan() {
        this.mOnClickDelegate = null;
    }
}
