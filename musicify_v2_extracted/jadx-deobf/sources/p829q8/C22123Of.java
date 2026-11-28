package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Of */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22123Of extends AbstractC22455i0 {

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f72492a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f72493b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f72494c0;

    /* JADX INFO: renamed from: d0 */
    public long f72495d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22123Of(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        this.f72495d0 = -1L;
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[1];
        this.f72492a0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[2];
        this.f72493b0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[3];
        this.f72494c0 = customTextView3;
        customTextView3.setTag(null);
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
        if (286 == i10) {
            this.f74282X = (String) obj;
            synchronized (this) {
                this.f72495d0 |= 1;
            }
            notifyPropertyChanged(C13449BR.maxLevelText);
            m11684b0();
            return true;
        }
        if (293 == i10) {
            this.f74284Z = (String) obj;
            synchronized (this) {
                this.f72495d0 |= 2;
            }
            notifyPropertyChanged(C13449BR.minLevelText);
            m11684b0();
            return true;
        }
        if (73 != i10) {
            return false;
        }
        this.f74283Y = (String) obj;
        synchronized (this) {
            this.f72495d0 |= 4;
        }
        notifyPropertyChanged(73);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f72495d0;
            this.f72495d0 = 0L;
        }
        String str = (String) this.f74282X;
        String str2 = (String) this.f74284Z;
        String str3 = (String) this.f74283Y;
        long j11 = 9 & j10;
        long j12 = 10 & j10;
        long j13 = j10 & 12;
        if (j11 != 0) {
            C2177e.m3548a(this.f72492a0, str);
        }
        if (j13 != 0) {
            C2177e.m3548a(this.f72493b0, str3);
        }
        if (j12 != 0) {
            C2177e.m3548a(this.f72494c0, str2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72495d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72495d0 = 8L;
        }
        m11684b0();
    }
}
