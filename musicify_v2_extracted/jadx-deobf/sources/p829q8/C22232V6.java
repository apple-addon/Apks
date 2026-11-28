package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.V6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22232V6 extends AbstractC22215U6 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: e0 */
    public final LinearLayout f73044e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f73045f0;

    /* JADX INFO: renamed from: g0 */
    public long f73046g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22232V6(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
        super(interfaceC8877f, view, (View) objArrM11671C[4], (CustomTextView) objArrM11671C[3], (CustomTextView) objArrM11671C[2], (LinearLayout) objArrM11671C[0]);
        this.f73046g0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f72944X.setTag(null);
        this.f72945Y.setTag(null);
        this.f72946Z.setTag(null);
        this.f72947a0.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[1];
        this.f73044e0 = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73045f0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f73046g0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f73046g0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72949c0;
        CollectionItemView collectionItemView = this.f72948b0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2734x(view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f72950d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73046g0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            mo28786o0((CollectionItemView) obj);
            return true;
        }
        if (250 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        mo28787p0((InterfaceC11571R0) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        int i10;
        int i11;
        String str;
        int i12;
        synchronized (this) {
            j10 = this.f73046g0;
            this.f73046g0 = 0L;
        }
        int i13 = this.f72950d0;
        CollectionItemView collectionItemView = this.f72948b0;
        int i14 = 0;
        String title = null;
        if ((j10 & 49) != 0) {
            long j12 = j10 & 33;
            if (j12 != 0) {
                int i15 = C22014I8.f71867b;
                i11 = (collectionItemView == null || collectionItemView.getSubTitle() != null) ? 0 : 8;
                boolean zIsDividerVisible = collectionItemView != null ? collectionItemView.isDividerVisible() : false;
                if (j12 != 0) {
                    j10 |= zIsDividerVisible ? 128L : 64L;
                }
                i12 = zIsDividerVisible ? 0 : 8;
            } else {
                i12 = 0;
                i11 = 0;
            }
            title = collectionItemView != null ? collectionItemView.getTitle() : null;
            j11 = 0;
            String string = this.f72946Z.getResources().getString(R.string.ax_section_title_heading, title);
            boolean z10 = title == null;
            if ((j10 & 49) != 0) {
                j10 |= z10 ? 512L : 256L;
            }
            i14 = z10 ? 8 : 0;
            str = title;
            title = string;
            i10 = i14;
            i14 = i12;
        } else {
            j11 = 0;
            i10 = 0;
            i11 = 0;
            str = null;
        }
        if ((33 & j10) != j11) {
            this.f72944X.setVisibility(i14);
            this.f72945Y.setVisibility(i11);
        }
        if ((32 & j10) != j11) {
            this.f72945Y.setOnClickListener(this.f73045f0);
        }
        if ((j10 & 49) != j11) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f72946Z.setContentDescription(title);
            }
            C2177e.m3548a(this.f72946Z, str);
            this.f73044e0.setVisibility(i10);
        }
        if ((j10 & 34) != j11) {
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            LinearLayout linearLayout = this.f72947a0;
            c22245w2Mo11711p.mo17205u(linearLayout, linearLayout.getResources().getDimension(R.dimen.endMargin), this.f72947a0.getResources().getDimension(R.dimen.endMargin), null, i13);
        }
    }

    @Override // p829q8.AbstractC22215U6
    /* JADX INFO: renamed from: o0 */
    public final void mo28786o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f72948b0 = collectionItemView;
        synchronized (this) {
            this.f73046g0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22215U6
    /* JADX INFO: renamed from: p0 */
    public final void mo28787p0(InterfaceC11571R0 interfaceC11571R0) {
        this.f72949c0 = interfaceC11571R0;
        synchronized (this) {
            this.f73046g0 |= 8;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73046g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73046g0 = 32L;
        }
        m11684b0();
    }
}
