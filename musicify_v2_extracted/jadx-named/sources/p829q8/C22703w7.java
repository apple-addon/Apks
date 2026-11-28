package p829q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.w7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22703w7 extends AbstractC22008I2 {

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f75480c0;

    /* JADX INFO: renamed from: d0 */
    public long f75481d0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22703w7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(interfaceC8877f, view, (CustomImageView) objArrM11671C[1], (CustomTextView) objArrM11671C[2]);
        this.f75481d0 = -1L;
        ((ConstraintLayout) objArrM11671C[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[3];
        this.f75480c0 = customTextView;
        customTextView.setTag(null);
        ((CustomImageView) this.f71850Z).setTag(null);
        ((CustomTextView) this.f71848X).setTag(null);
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
        if (185 == i10) {
            this.f71852b0 = (Drawable) obj;
            synchronized (this) {
                this.f75481d0 |= 1;
            }
            notifyPropertyChanged(C13449BR.iconDrawable);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f71849Y = (String) obj;
            synchronized (this) {
                this.f75481d0 |= 2;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (424 != i10) {
            return false;
        }
        this.f71851a0 = (String) obj;
        synchronized (this) {
            this.f75481d0 |= 4;
        }
        notifyPropertyChanged(C13449BR.subtitle);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037 A[PHI: r2
      0x0037: PHI (r2v1 long) = (r2v0 long), (r2v7 long) binds: [B:7:0x0020, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f75481d0;
            this.f75481d0 = 0L;
        }
        Drawable drawable = (Drawable) this.f71852b0;
        String str = (String) this.f71849Y;
        String str2 = (String) this.f71851a0;
        long j11 = j10 & 9;
        int i11 = 0;
        if (j11 == 0) {
            i10 = 0;
        } else {
            boolean z10 = drawable != null;
            if (j11 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j12 = j10 & 12;
        if (j12 != 0) {
            boolean z11 = str2 == null;
            if (j12 != 0) {
                j10 |= z11 ? 32L : 16L;
            }
            i11 = z11 ? 8 : 0;
        }
        if ((j10 & 12) != 0) {
            C2177e.m3548a(this.f75480c0, str2);
            this.f75480c0.setVisibility(i11);
        }
        if ((j10 & 9) != 0) {
            ((CustomImageView) this.f71850Z).setVisibility(i10);
            ((CustomImageView) this.f71850Z).setImageDrawable(drawable);
        }
        if ((j10 & 10) != 0) {
            C2177e.m3548a((CustomTextView) this.f71848X, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75481d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75481d0 = 8L;
        }
        m11684b0();
    }
}
