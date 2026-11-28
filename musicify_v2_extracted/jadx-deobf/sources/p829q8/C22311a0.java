package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22311a0 extends AbstractC22293Z {

    /* JADX INFO: renamed from: c0 */
    public static final SparseIntArray f73499c0;

    /* JADX INFO: renamed from: b0 */
    public long f73500b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73499c0 = sparseIntArray;
        sparseIntArray.put(R.id.close_button, 1);
        sparseIntArray.put(R.id.notification_upsell_title, 2);
        sparseIntArray.put(R.id.notifications_upsell_subtitle, 3);
        sparseIntArray.put(R.id.notifications_upsell_art, 4);
        sparseIntArray.put(R.id.notifications_upsell_turn_on_button, 5);
        sparseIntArray.put(R.id.notifications_upsell_customize_settings_button, 6);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f73500b0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73500b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73500b0 = 1L;
        }
        m11684b0();
    }
}
