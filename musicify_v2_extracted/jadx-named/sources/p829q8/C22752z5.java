package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.z5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22752z5 extends AbstractC22661u {

    /* JADX INFO: renamed from: Y */
    public static final SparseIntArray f75737Y;

    /* JADX INFO: renamed from: X */
    public long f75738X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75737Y = sparseIntArray;
        sparseIntArray.put(R.id.scrim, 1);
        sparseIntArray.put(R.id.signin_toolbar, 2);
        sparseIntArray.put(R.id.signin_close_button, 3);
        sparseIntArray.put(R.id.main_container, 4);
        sparseIntArray.put(R.id.signin_title_tv, 5);
        sparseIntArray.put(R.id.signin_title_description, 6);
        sparseIntArray.put(R.id.signin_label, 7);
        sparseIntArray.put(R.id.signin_id, 8);
        sparseIntArray.put(R.id.signin_password, 9);
        sparseIntArray.put(R.id.collection_permission_checkbox_container, 10);
        sparseIntArray.put(R.id.collection_permission_checkbox, 11);
        sparseIntArray.put(R.id.collection_permission_text, 12);
        sparseIntArray.put(R.id.transfer_permission_checkbox_container, 13);
        sparseIntArray.put(R.id.transfer_permission_checkbox, 14);
        sparseIntArray.put(R.id.transfer_permission_text, 15);
        sparseIntArray.put(R.id.signin_buttons_container, 16);
        sparseIntArray.put(R.id.signin_continue_button, 17);
        sparseIntArray.put(R.id.register_button, 18);
        sparseIntArray.put(R.id.forgot_password_button, 19);
        sparseIntArray.put(R.id.signin_loader, 20);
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
            this.f75738X = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75738X != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75738X = 1L;
        }
        m11684b0();
    }
}
