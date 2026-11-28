package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import p173I2.C2173a;
import p173I2.C2177e;
import p427U8.C6668a;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.A7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21877A7 extends AbstractC22754z7 implements C6668a.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: n0 */
    public static final SparseIntArray f71250n0;

    /* JADX INFO: renamed from: k0 */
    public final C6668a f71251k0;

    /* JADX INFO: renamed from: l0 */
    public final ViewOnClickListenerC6669b f71252l0;

    /* JADX INFO: renamed from: m0 */
    public long f71253m0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71250n0 = sparseIntArray;
        sparseIntArray.put(R.id.bottom_divider, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21877A7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, f71250n0);
        super(interfaceC8877f, view, (View) objArrM11671C[5], (ImageView) objArrM11671C[4], (ImageView) objArrM11671C[2], (CustomTextView) objArrM11671C[3], (CustomCheckBox) objArrM11671C[1], (ConstraintLayout) objArrM11671C[0]);
        this.f71253m0 = -1L;
        this.f75744Y.setTag(null);
        this.f75745Z.setTag(null);
        this.f75746a0.setTag(null);
        this.f75747b0.setTag(null);
        this.f75748c0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71251k0 = new C6668a(this, 2);
        this.f71252l0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        View.OnClickListener onClickListener = this.f75754i0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // p427U8.C6668a.a
    /* JADX INFO: renamed from: i */
    public final void mo9029i(int i10, CompoundButton compoundButton, boolean z10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.f75755j0;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (253 == i10) {
            this.f75752g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71253m0 |= 1;
            }
            notifyPropertyChanged(C13449BR.isSelected);
            m11684b0();
            return true;
        }
        if (219 == i10) {
            this.f75751f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71253m0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (372 == i10) {
            this.f75749d0 = (LibrarySections) obj;
            synchronized (this) {
                this.f71253m0 |= 4;
            }
            notifyPropertyChanged(C13449BR.section);
            m11684b0();
            return true;
        }
        if (380 == i10) {
            this.f75750e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71253m0 |= 8;
            }
            notifyPropertyChanged(C13449BR.showBottomMargin);
            m11684b0();
            return true;
        }
        if (181 == i10) {
            this.f75753h0 = (Float) obj;
            synchronized (this) {
                this.f71253m0 |= 16;
            }
            notifyPropertyChanged(C13449BR.horizontalMarginOverride);
            m11684b0();
            return true;
        }
        if (79 == i10) {
            this.f75754i0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f71253m0 |= 32;
            }
            notifyPropertyChanged(79);
            m11684b0();
            return true;
        }
        if (78 != i10) {
            return false;
        }
        this.f75755j0 = (CompoundButton.OnCheckedChangeListener) obj;
        synchronized (this) {
            this.f71253m0 |= 64;
        }
        notifyPropertyChanged(78);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e A[PHI: r2
      0x002e: PHI (r2v1 long) = (r2v0 long), (r2v9 long) binds: [B:7:0x001b, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        String string;
        String string2;
        int iconResource;
        float dimension;
        float dimension2;
        int titleResourceId;
        synchronized (this) {
            j10 = this.f71253m0;
            this.f71253m0 = 0L;
        }
        boolean z10 = this.f75752g0;
        boolean z11 = this.f75751f0;
        LibrarySections librarySections = this.f75749d0;
        boolean z12 = this.f75750e0;
        Float f10 = this.f75753h0;
        long j11 = j10 & 130;
        boolean z13 = false;
        if (j11 == 0) {
            i10 = 0;
        } else {
            if (j11 != 0) {
                j10 |= z11 ? 2048L : 1024L;
            }
            if (z11) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        if ((j10 & 132) != 0) {
            if (librarySections != null) {
                iconResource = librarySections.getIconResource();
                titleResourceId = librarySections.getTitleResourceId();
            } else {
                titleResourceId = 0;
                iconResource = 0;
            }
            string = this.f31017d.getContext().getString(titleResourceId);
            string2 = this.f75744Y.getResources().getString(R.string.ax_drag_instructions_with_title, string);
        } else {
            string = null;
            string2 = null;
            iconResource = 0;
        }
        long j12 = j10 & 136;
        if (j12 != r4) {
            if (j12 != r4) {
                j10 |= z12 ? 8192L : 4096L;
            }
            dimension = this.f75748c0.getResources().getDimension(z12 ? R.dimen.library_section_list_bottom_margin : R.dimen.library_section_list_no_margin);
        } else {
            dimension = 0.0f;
        }
        long j13 = j10 & 144;
        if (j13 != r4) {
            z13 = f10 == null;
            if (j13 != r4) {
                j10 |= z13 ? 512L : 256L;
            }
        }
        long j14 = j10 & 144;
        if (j14 != r4) {
            dimension2 = z13 ? this.f75748c0.getResources().getDimension(R.dimen.endMargin) : f10.floatValue();
        } else {
            dimension2 = 0.0f;
        }
        if ((j10 & 132) != r4) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f75744Y.setContentDescription(string2);
                this.f75747b0.setContentDescription(string);
            }
            ImageView imageView = this.f75745Z;
            DateFormat dateFormat = C21972G0.f71679a;
            imageView.setImageResource(iconResource);
            C2177e.m3548a(this.f75746a0, string);
        }
        if ((j10 & 130) != r4) {
            this.f75744Y.setVisibility(i10);
            this.f75747b0.setVisibility(i10);
        }
        if ((129 & j10) != r4) {
            C2173a.m3547a(this.f75747b0, z10);
        }
        if ((128 & j10) != r4) {
            this.f75747b0.setOnCheckedChangeListener(this.f71251k0);
            this.f75748c0.setOnClickListener(this.f71252l0);
        }
        if (j14 != r4) {
            C22014I8.m28656z(this.f75748c0, dimension2);
            C22014I8.m28655y(this.f75748c0, dimension2);
        }
        if ((j10 & 136) != 0) {
            C21972G0.m28603A(this.f75748c0, 0.0f, dimension);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71253m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71253m0 = 128L;
        }
        m11684b0();
    }
}
