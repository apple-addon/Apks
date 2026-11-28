package androidx.car.app.model;

import android.annotation.SuppressLint;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final l mOnClickDelegate;

    private ClickableSpan(n nVar) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(nVar);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static ClickableSpan create(n nVar) {
        Objects.requireNonNull(nVar);
        return new ClickableSpan(nVar);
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

    public l getOnClickDelegate() {
        l lVar = this.mOnClickDelegate;
        Objects.requireNonNull(lVar);
        return lVar;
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
