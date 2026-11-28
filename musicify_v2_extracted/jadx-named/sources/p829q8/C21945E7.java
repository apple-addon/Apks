package p829q8;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p427U8.C6668a;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.E7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21945E7 extends AbstractC22669u7 implements ViewOnClickListenerC6669b.a, C6668a.a {

    /* JADX INFO: renamed from: f0 */
    public final ConstraintLayout f71566f0;

    /* JADX INFO: renamed from: g0 */
    public final View f71567g0;

    /* JADX INFO: renamed from: h0 */
    public final ViewOnClickListenerC6669b f71568h0;

    /* JADX INFO: renamed from: i0 */
    public final C6668a f71569i0;

    /* JADX INFO: renamed from: j0 */
    public long f71570j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C21945E7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, null);
        super(interfaceC8877f, view, (ImageView) objArrM11671C[3], (CustomTextView) objArrM11671C[4], (CustomCheckBox) objArrM11671C[2], (ImageView) objArrM11671C[5]);
        this.f71570j0 = -1L;
        m11689k(InterfaceC22696w0.class);
        ((ImageView) this.f75333c0).setTag(null);
        ((CustomTextView) this.f75334d0).setTag(null);
        this.f75328X.setTag(null);
        ((ImageView) this.f75335e0).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
        this.f71566f0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArrM11671C[1];
        this.f71567g0 = view2;
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71568h0 = new ViewOnClickListenerC6669b(this, 1);
        this.f71569i0 = new C6668a(this, 2);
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
                this.f71570j0 |= 1;
            }
            return true;
        }
        if (i11 == 195) {
            synchronized (this) {
                this.f71570j0 |= 32;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f71570j0 |= 64;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f75331a0;
        int i11 = this.f75332b0;
        CollectionItemView collectionItemView = this.f75329Y;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.C6668a.a
    /* JADX INFO: renamed from: i */
    public final void mo9029i(int i10, CompoundButton compoundButton, boolean z10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f75331a0;
        int i11 = this.f75332b0;
        CollectionItemView collectionItemView = this.f75329Y;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2727e(compoundButton, z10, collectionItemView, i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f75330Z = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71570j0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (13 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (336 == i10) {
            this.f75332b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71570j0 |= 8;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f75329Y = collectionItemView;
            synchronized (this) {
                this.f71570j0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f75331a0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f71570j0 |= 16;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:49:0x0103  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        int i10;
        boolean zIsInLibrary;
        String str;
        ImageView imageView;
        synchronized (this) {
            j10 = this.f71570j0;
            j11 = 0;
            this.f71570j0 = 0L;
        }
        boolean z10 = this.f75330Z;
        int i11 = this.f75332b0;
        CollectionItemView collectionItemView = this.f75329Y;
        long j12 = 130 & j10;
        if (j12 != 0) {
            int i12 = C22014I8.f71867b;
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        } else {
            i10 = 0;
        }
        long j13 = 137 & j10;
        String string = null;
        if ((233 & j10) != 0) {
            if ((j10 & 193) != 0) {
                string = ((ImageView) this.f75335e0).getResources().getString(R.string.ax_drag_instructions_with_title, collectionItemView != null ? collectionItemView.getTitle() : null);
            }
            if ((j10 & 161) != j11 && collectionItemView != null) {
                zIsInLibrary = collectionItemView.isInLibrary();
            }
            str = string;
            if ((j10 & 129) != j11) {
                this.f31023k.mo11711p();
                imageView = (ImageView) this.f75333c0;
                if (collectionItemView.getIconDrawable() != null) {
                    imageView.setVisibility(0);
                    imageView.setImageDrawable(collectionItemView.getIconDrawable());
                } else {
                    imageView.setVisibility(8);
                }
                this.f31023k.mo11711p().mo17204c((CustomTextView) this.f75334d0, collectionItemView);
            }
            if ((j10 & 161) != j11) {
                this.f31023k.mo11711p().m28825D(this.f75328X, zIsInLibrary);
            }
            if (j12 != 0) {
                this.f75328X.setVisibility(i10);
                ((ImageView) this.f75335e0).setVisibility(i10);
            }
            if ((128 & j10) != j11) {
                this.f75328X.setOnCheckedChangeListener(this.f71569i0);
                this.f71566f0.setOnClickListener(this.f71568h0);
                C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
                ConstraintLayout constraintLayout = this.f71566f0;
                c22245w2Mo11711p.mo17205u(constraintLayout, constraintLayout.getResources().getDimension(R.dimen.endMargin), 0.0f, null, 0);
            }
            if ((j10 & 193) != j11 && ViewDataBinding.f31006L >= 4) {
                ((ImageView) this.f75335e0).setContentDescription(str);
            }
            if (j13 != 0) {
                this.f31023k.mo11711p().mo16523a(i11, this.f71567g0, collectionItemView);
            }
        }
        j11 = 0;
        zIsInLibrary = false;
        str = string;
        if ((j10 & 129) != j11) {
            this.f31023k.mo11711p();
            imageView = (ImageView) this.f75333c0;
            if (collectionItemView.getIconDrawable() != null) {
                imageView.setVisibility(0);
                imageView.setImageDrawable(collectionItemView.getIconDrawable());
            } else {
                imageView.setVisibility(8);
            }
            this.f31023k.mo11711p().mo17204c((CustomTextView) this.f75334d0, collectionItemView);
        }
        if ((j10 & 161) != j11) {
            this.f31023k.mo11711p().m28825D(this.f75328X, zIsInLibrary);
        }
        if (j12 != 0) {
            this.f75328X.setVisibility(i10);
            ((ImageView) this.f75335e0).setVisibility(i10);
        }
        if ((128 & j10) != j11) {
            this.f75328X.setOnCheckedChangeListener(this.f71569i0);
            this.f71566f0.setOnClickListener(this.f71568h0);
            C22245W2 c22245w2Mo11711p2 = this.f31023k.mo11711p();
            ConstraintLayout constraintLayout2 = this.f71566f0;
            c22245w2Mo11711p2.mo17205u(constraintLayout2, constraintLayout2.getResources().getDimension(R.dimen.endMargin), 0.0f, null, 0);
        }
        if ((j10 & 193) != j11) {
            ((ImageView) this.f75335e0).setContentDescription(str);
        }
        if (j13 != 0) {
            this.f31023k.mo11711p().mo16523a(i11, this.f71567g0, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71570j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71570j0 = 128L;
        }
        m11684b0();
    }
}
