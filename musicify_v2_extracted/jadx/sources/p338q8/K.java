package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K extends AbstractC6136u {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final SparseIntArray f70308Y;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f70309X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70308Y = sparseIntArray;
        sparseIntArray.put(R.id.fragment_container, 1);
        sparseIntArray.put(R.id.textview_join_or_invite, 2);
        sparseIntArray.put(R.id.radiogroup_icloudmember_inviteoptions, 3);
        sparseIntArray.put(R.id.radio_send_invitation, 4);
        sparseIntArray.put(R.id.radio_enter_password, 5);
        sparseIntArray.put(R.id.buttons_bottom_bar, 6);
        sparseIntArray.put(R.id.add_icloudmember_loader, 7);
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
            this.f70309X = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70309X != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70309X = 1L;
        }
        b0();
    }
}
