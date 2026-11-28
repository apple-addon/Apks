package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.sb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6114sb extends AbstractC6097rb {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomImageView f73467Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f73468Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6114sb(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, null, null);
        this.f73468Z = -1L;
        ((ConstraintLayout) objArrC[0]).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        this.f73467Y = customImageView;
        customImageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (190 != i10) {
            return false;
        }
        this.f73384X = (String) obj;
        synchronized (this) {
            this.f73468Z |= 1;
        }
        notifyPropertyChanged(BR.imageUrl);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73468Z;
            this.f73468Z = 0L;
        }
        String str = this.f73384X;
        if ((j10 & 3) != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f73467Y, str, null, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73468Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73468Z = 2L;
        }
        b0();
    }
}
