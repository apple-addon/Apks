package p338q8;

import U8.a;
import U8.b;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E7 extends AbstractC6144u7 implements b.a, a.InterfaceC0232a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final ConstraintLayout f69858f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final View f69859g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final b f69860h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final a f69861i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f69862j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public E7(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, null);
        super(fVar, view, (ImageView) objArrC[3], (CustomTextView) objArrC[4], (CustomCheckBox) objArrC[2], (ImageView) objArrC[5]);
        this.f69862j0 = -1L;
        k(InterfaceC6171w0.class);
        ((ImageView) this.f73625c0).setTag(null);
        ((CustomTextView) this.f73626d0).setTag(null);
        this.f73620X.setTag(null);
        ((ImageView) this.f73627e0).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        this.f69858f0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArrC[1];
        this.f69859g0 = view2;
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f69860h0 = new b(this, 1);
        this.f69861i0 = new a(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f69862j0 |= 1;
            }
            return true;
        }
        if (i11 == 195) {
            synchronized (this) {
                this.f69862j0 |= 32;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f69862j0 |= 64;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f73623a0;
        int i11 = this.f73624b0;
        CollectionItemView collectionItemView = this.f73621Y;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.a.InterfaceC0232a
    public final void i(int i10, CompoundButton compoundButton, boolean z10) {
        R0 r10 = this.f73623a0;
        int i11 = this.f73624b0;
        CollectionItemView collectionItemView = this.f73621Y;
        if (r10 != null) {
            r10.e(compoundButton, z10, collectionItemView, i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f73622Z = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69862j0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (13 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (336 == i10) {
            this.f73624b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f69862j0 |= 8;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f73621Y = collectionItemView;
            synchronized (this) {
                this.f69862j0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f73623a0 = (R0) obj;
        synchronized (this) {
            this.f69862j0 |= 16;
        }
        notifyPropertyChanged(95);
        b0();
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
    public final void l() {
        long j10;
        long j11;
        int i10;
        boolean zIsInLibrary;
        String str;
        ImageView imageView;
        synchronized (this) {
            j10 = this.f69862j0;
            j11 = 0;
            this.f69862j0 = 0L;
        }
        boolean z10 = this.f73622Z;
        int i11 = this.f73624b0;
        CollectionItemView collectionItemView = this.f73621Y;
        long j12 = 130 & j10;
        if (j12 != 0) {
            int i12 = I8.f70159b;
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
                string = ((ImageView) this.f73627e0).getResources().getString(R.string.ax_drag_instructions_with_title, collectionItemView != null ? collectionItemView.getTitle() : null);
            }
            if ((j10 & 161) != j11 && collectionItemView != null) {
                zIsInLibrary = collectionItemView.isInLibrary();
            }
            str = string;
            if ((j10 & 129) != j11) {
                this.f30570k.p();
                imageView = (ImageView) this.f73625c0;
                if (collectionItemView.getIconDrawable() != null) {
                    imageView.setVisibility(0);
                    imageView.setImageDrawable(collectionItemView.getIconDrawable());
                } else {
                    imageView.setVisibility(8);
                }
                this.f30570k.p().c((CustomTextView) this.f73626d0, collectionItemView);
            }
            if ((j10 & 161) != j11) {
                this.f30570k.p().D(this.f73620X, zIsInLibrary);
            }
            if (j12 != 0) {
                this.f73620X.setVisibility(i10);
                ((ImageView) this.f73627e0).setVisibility(i10);
            }
            if ((128 & j10) != j11) {
                this.f73620X.setOnCheckedChangeListener(this.f69861i0);
                this.f69858f0.setOnClickListener(this.f69860h0);
                W2 w2P = this.f30570k.p();
                ConstraintLayout constraintLayout = this.f69858f0;
                w2P.u(constraintLayout, constraintLayout.getResources().getDimension(R.dimen.endMargin), 0.0f, null, 0);
            }
            if ((j10 & 193) != j11 && ViewDataBinding.f30553L >= 4) {
                ((ImageView) this.f73627e0).setContentDescription(str);
            }
            if (j13 != 0) {
                this.f30570k.p().a(i11, this.f69859g0, collectionItemView);
            }
        }
        j11 = 0;
        zIsInLibrary = false;
        str = string;
        if ((j10 & 129) != j11) {
            this.f30570k.p();
            imageView = (ImageView) this.f73625c0;
            if (collectionItemView.getIconDrawable() != null) {
                imageView.setVisibility(0);
                imageView.setImageDrawable(collectionItemView.getIconDrawable());
            } else {
                imageView.setVisibility(8);
            }
            this.f30570k.p().c((CustomTextView) this.f73626d0, collectionItemView);
        }
        if ((j10 & 161) != j11) {
            this.f30570k.p().D(this.f73620X, zIsInLibrary);
        }
        if (j12 != 0) {
            this.f73620X.setVisibility(i10);
            ((ImageView) this.f73627e0).setVisibility(i10);
        }
        if ((128 & j10) != j11) {
            this.f73620X.setOnCheckedChangeListener(this.f69861i0);
            this.f69858f0.setOnClickListener(this.f69860h0);
            W2 w2P2 = this.f30570k.p();
            ConstraintLayout constraintLayout2 = this.f69858f0;
            w2P2.u(constraintLayout2, constraintLayout2.getResources().getDimension(R.dimen.endMargin), 0.0f, null, 0);
        }
        if ((j10 & 193) != j11) {
            ((ImageView) this.f73627e0).setContentDescription(str);
        }
        if (j13 != 0) {
            this.f30570k.p().a(i11, this.f69859g0, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69862j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69862j0 = 128L;
        }
        b0();
    }
}
