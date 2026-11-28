package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Tb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22203Tb extends AbstractC22186Sb {

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f72900Z;

    /* JADX INFO: renamed from: a0 */
    public long f72901a0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22203Tb(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
        super(interfaceC8877f, view, (FrameLayout) objArrM11671C[0]);
        this.f72901a0 = -1L;
        CustomTextView customTextView = (CustomTextView) objArrM11671C[1];
        this.f72900Z = customTextView;
        customTextView.setTag(null);
        this.f72820X.setTag(null);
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
            this.f72901a0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (441 != i10) {
            return false;
        }
        mo28750o0((AbstractC9138H) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f72901a0;
            this.f72901a0 = 0L;
        }
        AbstractC9138H<String> abstractC9138H = this.f72821Y;
        long j11 = j10 & 3;
        String value = (j11 == 0 || abstractC9138H == null) ? null : abstractC9138H.getValue();
        if (j11 != 0) {
            C2177e.m3548a(this.f72900Z, value);
        }
    }

    @Override // p829q8.AbstractC22186Sb
    /* JADX INFO: renamed from: o0 */
    public final void mo28750o0(AbstractC9138H<String> abstractC9138H) {
        m11693m0(0, abstractC9138H);
        this.f72821Y = abstractC9138H;
        synchronized (this) {
            this.f72901a0 |= 1;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72901a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72901a0 = 2L;
        }
        m11684b0();
    }
}
