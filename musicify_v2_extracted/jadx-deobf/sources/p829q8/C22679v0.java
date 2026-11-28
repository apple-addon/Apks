package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22679v0 extends AbstractC22661u {

    /* JADX INFO: renamed from: Y */
    public static final SparseIntArray f75378Y;

    /* JADX INFO: renamed from: X */
    public long f75379X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75378Y = sparseIntArray;
        sparseIntArray.put(R.id.user_profile_image_container, 1);
        sparseIntArray.put(R.id.profile_imageview, 2);
        sparseIntArray.put(R.id.button_camera, 3);
        sparseIntArray.put(R.id.button_camera_text, 4);
        sparseIntArray.put(R.id.textinput_layout_name, 5);
        sparseIntArray.put(R.id.profileedit_name_value, 6);
        sparseIntArray.put(R.id.textinput_layout_handle, 7);
        sparseIntArray.put(R.id.profileedit_handle_value, 8);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (248 != i10) {
            return false;
        }
        ((Boolean) obj).getClass();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f75379X = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75379X != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75379X = 2L;
        }
        m11684b0();
    }
}
