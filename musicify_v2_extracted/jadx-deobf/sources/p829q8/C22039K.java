package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22039K extends AbstractC22661u {

    /* JADX INFO: renamed from: Y */
    public static final SparseIntArray f72016Y;

    /* JADX INFO: renamed from: X */
    public long f72017X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72016Y = sparseIntArray;
        sparseIntArray.put(R.id.fragment_container, 1);
        sparseIntArray.put(R.id.textview_join_or_invite, 2);
        sparseIntArray.put(R.id.radiogroup_icloudmember_inviteoptions, 3);
        sparseIntArray.put(R.id.radio_send_invitation, 4);
        sparseIntArray.put(R.id.radio_enter_password, 5);
        sparseIntArray.put(R.id.buttons_bottom_bar, 6);
        sparseIntArray.put(R.id.add_icloudmember_loader, 7);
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
            this.f72017X = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72017X != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72017X = 1L;
        }
        m11684b0();
    }
}
