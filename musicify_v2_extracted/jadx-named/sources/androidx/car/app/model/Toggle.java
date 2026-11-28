package androidx.car.app.model;

import java.util.Objects;
import p195J3.C2501h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Toggle {
    private final boolean mIsChecked;
    private final boolean mIsEnabled;
    private final InterfaceC8751j mOnCheckedChangeDelegate;

    /* JADX INFO: renamed from: androidx.car.app.model.Toggle$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8740a {
    }

    /* JADX INFO: renamed from: androidx.car.app.model.Toggle$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8741b {
    }

    public Toggle(C8740a c8740a) {
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Toggle)) {
            return false;
        }
        Toggle toggle = (Toggle) obj;
        return this.mIsChecked == toggle.mIsChecked && this.mIsEnabled == toggle.mIsEnabled;
    }

    public InterfaceC8751j getOnCheckedChangeDelegate() {
        InterfaceC8751j interfaceC8751j = this.mOnCheckedChangeDelegate;
        Objects.requireNonNull(interfaceC8751j);
        return interfaceC8751j;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.mIsChecked), Boolean.valueOf(this.mIsEnabled));
    }

    public boolean isChecked() {
        return this.mIsChecked;
    }

    public boolean isEnabled() {
        return this.mIsEnabled;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[ isChecked: ");
        sb2.append(this.mIsChecked);
        sb2.append(", isEnabled: ");
        return C2501h.m3991b(sb2, this.mIsEnabled, "]");
    }

    private Toggle() {
        this.mOnCheckedChangeDelegate = null;
        this.mIsChecked = false;
        this.mIsEnabled = true;
    }
}
