package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.sb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22639sb extends AbstractC22622rb {

    /* JADX INFO: renamed from: Y */
    public final CustomImageView f75175Y;

    /* JADX INFO: renamed from: Z */
    public long f75176Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22639sb(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
        this.f75176Z = -1L;
        ((ConstraintLayout) objArrM11671C[0]).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f75175Y = customImageView;
        customImageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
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
        if (190 != i10) {
            return false;
        }
        this.f75092X = (String) obj;
        synchronized (this) {
            this.f75176Z |= 1;
        }
        notifyPropertyChanged(C13449BR.imageUrl);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75176Z;
            this.f75176Z = 0L;
        }
        String str = this.f75092X;
        if ((j10 & 3) != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f75175Y, str, null, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75176Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75176Z = 2L;
        }
        m11684b0();
    }
}
