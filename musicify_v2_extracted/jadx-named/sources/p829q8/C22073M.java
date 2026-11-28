package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.Loader;

/* JADX INFO: renamed from: q8.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22073M extends AbstractC22056L {

    /* JADX INFO: renamed from: Z */
    public static final SparseIntArray f72167Z;

    /* JADX INFO: renamed from: Y */
    public long f72168Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72167Z = sparseIntArray;
        sparseIntArray.put(R.id.enter_password_text, 2);
        sparseIntArray.put(R.id.icloud_email, 3);
        sparseIntArray.put(R.id.icloudmember_password, 4);
        sparseIntArray.put(R.id.buttons_bottom_bar, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22073M(InterfaceC8877f interfaceC8877f, View[] viewArr) {
        Object[] objArrM11672G = ViewDataBinding.m11672G(interfaceC8877f, viewArr, 6, f72167Z);
        View view = viewArr[0];
        Loader loader = (Loader) objArrM11672G[1];
        super(interfaceC8877f, view, loader);
        this.f72168Y = -1L;
        ((Loader) this.f72110X).setTag(null);
        ((LinearLayout) objArrM11672G[0]).setTag(null);
        m11687i0(viewArr);
        mo11697x();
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
            this.f72168Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72168Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72168Y = 1L;
        }
        m11684b0();
    }
}
