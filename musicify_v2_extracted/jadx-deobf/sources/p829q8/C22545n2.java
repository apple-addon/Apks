package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.ConnectPost;
import com.google.android.flexbox.FlexboxLayout;

/* JADX INFO: renamed from: q8.n2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22545n2 extends AbstractC22329b0 {

    /* JADX INFO: renamed from: Z */
    public final CustomImageView f74736Z;

    /* JADX INFO: renamed from: a0 */
    public long f74737a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22545n2(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
        this.f74737a0 = -1L;
        ((FlexboxLayout) objArrM11671C[0]).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f74736Z = customImageView;
        customImageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74737a0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f73591Y = (InterfaceC11571R0) obj;
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        ConnectPost connectPost = (ConnectPost) obj;
        m11695n0(0, connectPost);
        this.f73590X = connectPost;
        synchronized (this) {
            this.f74737a0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74737a0;
            this.f74737a0 = 0L;
        }
        ConnectPost connectPost = (ConnectPost) this.f73590X;
        if ((j10 & 9) != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74736Z, null, connectPost, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74737a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74737a0 = 8L;
        }
        m11684b0();
    }
}
