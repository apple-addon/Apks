package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.z5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6227z5 extends AbstractC6136u {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final SparseIntArray f74029Y;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f74030X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74029Y = sparseIntArray;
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
            this.f74030X = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f74030X != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f74030X = 1L;
        }
        b0();
    }
}
