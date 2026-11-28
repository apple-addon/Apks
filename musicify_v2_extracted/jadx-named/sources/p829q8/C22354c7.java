package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.c7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22354c7 extends AbstractC22750z3 {

    /* JADX INFO: renamed from: Y */
    public final CustomTextView f73707Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f73708Z;

    /* JADX INFO: renamed from: a0 */
    public long f73709a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22354c7(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        this.f73709a0 = -1L;
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[1];
        this.f73707Y = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[2];
        this.f73708Z = customTextView2;
        customTextView2.setTag(null);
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
                this.f73709a0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73709a0 |= 2;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f73709a0 |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f75731X = collectionItemView;
        synchronized (this) {
            this.f73709a0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String subTitle;
        synchronized (this) {
            j10 = this.f73709a0;
            this.f73709a0 = 0L;
        }
        CollectionItemView collectionItemView = this.f75731X;
        String title = null;
        int i10 = 0;
        if ((15 & j10) != 0) {
            long j11 = j10 & 13;
            if (j11 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                boolean z10 = subTitle == null;
                if (j11 != 0) {
                    j10 |= z10 ? 32L : 16L;
                }
                if (z10) {
                    i10 = 8;
                }
            } else {
                subTitle = null;
            }
            if ((j10 & 11) != 0 && collectionItemView != null) {
                title = collectionItemView.getTitle();
            }
        } else {
            subTitle = null;
        }
        if ((j10 & 11) != 0) {
            C2177e.m3548a(this.f73707Y, title);
        }
        if ((j10 & 13) != 0) {
            C2177e.m3548a(this.f73708Z, subTitle);
            this.f73708Z.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73709a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73709a0 = 8L;
        }
        m11684b0();
    }
}
