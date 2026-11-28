package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.V3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22229V3 extends AbstractC22212U3 {

    /* JADX INFO: renamed from: f0 */
    public final FrameLayout f73010f0;

    /* JADX INFO: renamed from: g0 */
    public long f73011g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22229V3(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, null);
        super(view, (ImageView) objArrM11671C[1], interfaceC8877f, (CustomTextButton) objArrM11671C[5], (CustomTextView) objArrM11671C[3], (CustomTextView) objArrM11671C[2]);
        this.f73011g0 = -1L;
        this.f72930X.setTag(null);
        this.f72931Y.setTag(null);
        this.f72932Z.setTag(null);
        this.f72933a0.setTag(null);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[4];
        this.f73010f0 = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73011g0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73011g0 |= 16;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f73011g0 |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (388 == i10) {
            this.f72936d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73011g0 |= 2;
            }
            notifyPropertyChanged(388);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f72937e0 = (InterfaceC11571R0) obj;
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f72934b0 = collectionItemView;
            synchronized (this) {
                this.f73011g0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (381 != i10) {
            return false;
        }
        this.f72935c0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f73011g0 |= 8;
        }
        notifyPropertyChanged(C13449BR.showButton);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b A[PHI: r2
      0x002b: PHI (r2v1 long) = (r2v0 long), (r2v7 long) binds: [B:7:0x0019, B:13:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        String str;
        String label;
        long j11;
        String str2;
        synchronized (this) {
            j10 = this.f73011g0;
            this.f73011g0 = 0L;
        }
        boolean z10 = this.f72936d0;
        CollectionItemView collectionItemView = this.f72934b0;
        boolean z11 = this.f72935c0;
        long j12 = j10 & 66;
        int i11 = 0;
        if (j12 == 0) {
            i10 = 0;
        } else {
            if (j12 != 0) {
                j10 |= z10 ? 256L : 128L;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        String title = null;
        if ((113 & j10) != 0) {
            label = ((j10 & 65) == 0 || collectionItemView == null) ? null : collectionItemView.getLabel();
            String description = ((j10 & 97) == 0 || collectionItemView == null) ? null : collectionItemView.getDescription();
            if ((j10 & 81) != 0 && collectionItemView != null) {
                title = collectionItemView.getTitle();
            }
            str = description;
            str2 = title;
            j11 = 0;
        } else {
            str = null;
            label = null;
            j11 = 0;
            str2 = null;
        }
        long j13 = j10 & 72;
        if (j13 != j11) {
            if (j13 != j11) {
                j10 |= z11 ? 1024L : 512L;
            }
            i11 = z11 ? 0 : 8;
        }
        if ((j10 & 65) != j11) {
            C2177e.m3548a(this.f72930X, label);
        }
        if ((j10 & 97) != j11) {
            C2177e.m3548a(this.f72931Y, str);
        }
        if ((j10 & 66) != j11) {
            this.f72932Z.setVisibility(i10);
        }
        if ((j10 & 81) != j11) {
            C2177e.m3548a(this.f72933a0, str2);
        }
        if ((j10 & 72) != j11) {
            this.f73010f0.setVisibility(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73011g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73011g0 = 64L;
        }
        m11684b0();
    }
}
