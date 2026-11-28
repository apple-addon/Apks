package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5799a0 extends Z {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f71791c0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f71792b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71791c0 = sparseIntArray;
        sparseIntArray.put(R.id.close_button, 1);
        sparseIntArray.put(R.id.notification_upsell_title, 2);
        sparseIntArray.put(R.id.notifications_upsell_subtitle, 3);
        sparseIntArray.put(R.id.notifications_upsell_art, 4);
        sparseIntArray.put(R.id.notifications_upsell_turn_on_button, 5);
        sparseIntArray.put(R.id.notifications_upsell_customize_settings_button, 6);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f71792b0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71792b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71792b0 = 1L;
        }
        b0();
    }
}
