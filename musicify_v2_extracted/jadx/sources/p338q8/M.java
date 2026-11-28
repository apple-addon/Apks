package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.Loader;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M extends L {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f70459Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f70460Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70459Z = sparseIntArray;
        sparseIntArray.put(R.id.enter_password_text, 2);
        sparseIntArray.put(R.id.icloud_email, 3);
        sparseIntArray.put(R.id.icloudmember_password, 4);
        sparseIntArray.put(R.id.buttons_bottom_bar, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public M(f fVar, View[] viewArr) {
        Object[] objArrG = ViewDataBinding.G(fVar, viewArr, 6, f70459Z);
        View view = viewArr[0];
        Loader loader = (Loader) objArrG[1];
        super(fVar, view, loader);
        this.f70460Y = -1L;
        ((Loader) this.f70402X).setTag(null);
        ((LinearLayout) objArrG[0]).setTag(null);
        i0(viewArr);
        x();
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
            this.f70460Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70460Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70460Y = 1L;
        }
        b0();
    }
}
