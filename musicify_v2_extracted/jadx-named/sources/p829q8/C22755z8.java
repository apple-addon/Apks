package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.z8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22755z8 extends AbstractC22738y8 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: h0 */
    public static final SparseIntArray f75756h0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f75757f0;

    /* JADX INFO: renamed from: g0 */
    public long f75758g0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75756h0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 4);
        sparseIntArray.put(R.id.btn_back, 5);
        sparseIntArray.put(R.id.btn_check, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22755z8(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, f75756h0);
        super(interfaceC8877f, view, (View) objArrM11671C[4], (CustomTextView) objArrM11671C[3], (ConstraintLayout) objArrM11671C[0], (RelativeLayout) objArrM11671C[1], (CustomSearchView) objArrM11671C[2]);
        this.f75758g0 = -1L;
        ((CustomTextView) this.f75648a0).setTag(null);
        ((ConstraintLayout) this.f75649b0).setTag(null);
        ((RelativeLayout) this.f75650c0).setTag(null);
        ((CustomSearchView) this.f75651d0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f75757f0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f75758g0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f75758g0 |= 8;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f75758g0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f75645X;
        int i11 = this.f75646Y;
        CollectionItemView collectionItemView = this.f75652e0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f75646Y = ((Integer) obj).intValue();
            synchronized (this) {
                this.f75758g0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f75645X = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f75758g0 |= 4;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f75652e0 = collectionItemView;
        synchronized (this) {
            this.f75758g0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.f75758g0;
            this.f75758g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f75652e0;
        String title = null;
        if ((57 & j10) != 0) {
            String description = ((j10 & 49) == 0 || collectionItemView == null) ? null : collectionItemView.getDescription();
            if ((j10 & 41) != 0 && collectionItemView != null) {
                title = collectionItemView.getTitle();
            }
            str = title;
            title = description;
        } else {
            str = null;
        }
        if ((49 & j10) != 0 && ViewDataBinding.f31006L >= 4) {
            ((CustomTextView) this.f75648a0).setContentDescription(title);
        }
        if ((j10 & 41) != 0) {
            C2177e.m3548a((CustomTextView) this.f75648a0, str);
            ((CustomSearchView) this.f75651d0).setQueryHint(str);
        }
        if ((j10 & 32) != 0) {
            ((CustomTextView) this.f75648a0).setOnClickListener(this.f75757f0);
            RelativeLayout relativeLayout = (RelativeLayout) this.f75650c0;
            C21972G0.m28626q(relativeLayout, relativeLayout.getResources().getDimension(R.dimen.endMargin));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75758g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75758g0 = 32L;
        }
        m11684b0();
    }
}
