package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.R3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22161R3 extends AbstractC22145Q3 {

    /* JADX INFO: renamed from: Z */
    public final View f72694Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f72695a0;

    /* JADX INFO: renamed from: b0 */
    public long f72696b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22161R3(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        this.f72696b0 = -1L;
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        View view2 = (View) objArrM11671C[1];
        this.f72694Z = view2;
        view2.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f72695a0 = customTextView;
        customTextView.setTag(null);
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
        if (441 == i10) {
            this.f72572Y = (String) obj;
            synchronized (this) {
                this.f72696b0 |= 1;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (336 != i10) {
            return false;
        }
        this.f72571X = ((Integer) obj).intValue();
        synchronized (this) {
            this.f72696b0 |= 2;
        }
        notifyPropertyChanged(336);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f72696b0;
            this.f72696b0 = 0L;
        }
        String str = this.f72572Y;
        int i10 = this.f72571X;
        long j11 = j10 & 6;
        int i11 = 0;
        if (j11 != 0) {
            boolean z10 = i10 == 0;
            if (j11 != 0) {
                j10 |= z10 ? 16L : 8L;
            }
            if (z10) {
                i11 = 8;
            }
        }
        if ((j10 & 6) != 0) {
            this.f72694Z.setVisibility(i11);
        }
        if ((j10 & 5) != 0) {
            C2177e.m3548a(this.f72695a0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72696b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72696b0 = 4L;
        }
        m11684b0();
    }
}
