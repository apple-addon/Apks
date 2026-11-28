package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6154v0 extends AbstractC6136u {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final SparseIntArray f73670Y;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f73671X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73670Y = sparseIntArray;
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
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (248 != i10) {
            return false;
        }
        ((Boolean) obj).getClass();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f73671X = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73671X != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73671X = 2L;
        }
        b0();
    }
}
