package p338q8;

import I2.e;
import U8.a;
import U8.b;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.playback.BR;
import java.text.DateFormat;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A7 extends AbstractC6229z7 implements a.InterfaceC0232a, b.a {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final SparseIntArray f69542n0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final a f69543k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final b f69544l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f69545m0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69542n0 = sparseIntArray;
        sparseIntArray.put(R.id.bottom_divider, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public A7(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, f69542n0);
        super(fVar, view, (View) objArrC[5], (ImageView) objArrC[4], (ImageView) objArrC[2], (CustomTextView) objArrC[3], (CustomCheckBox) objArrC[1], (ConstraintLayout) objArrC[0]);
        this.f69545m0 = -1L;
        this.f74036Y.setTag(null);
        this.f74037Z.setTag(null);
        this.f74038a0.setTag(null);
        this.f74039b0.setTag(null);
        this.f74040c0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f69543k0 = new a(this, 2);
        this.f69544l0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        View.OnClickListener onClickListener = this.f74046i0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // U8.a.InterfaceC0232a
    public final void i(int i10, CompoundButton compoundButton, boolean z10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.f74047j0;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (253 == i10) {
            this.f74044g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69545m0 |= 1;
            }
            notifyPropertyChanged(BR.isSelected);
            b0();
            return true;
        }
        if (219 == i10) {
            this.f74043f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69545m0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (372 == i10) {
            this.f74041d0 = (LibrarySections) obj;
            synchronized (this) {
                this.f69545m0 |= 4;
            }
            notifyPropertyChanged(BR.section);
            b0();
            return true;
        }
        if (380 == i10) {
            this.f74042e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69545m0 |= 8;
            }
            notifyPropertyChanged(BR.showBottomMargin);
            b0();
            return true;
        }
        if (181 == i10) {
            this.f74045h0 = (Float) obj;
            synchronized (this) {
                this.f69545m0 |= 16;
            }
            notifyPropertyChanged(BR.horizontalMarginOverride);
            b0();
            return true;
        }
        if (79 == i10) {
            this.f74046i0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f69545m0 |= 32;
            }
            notifyPropertyChanged(79);
            b0();
            return true;
        }
        if (78 != i10) {
            return false;
        }
        this.f74047j0 = (CompoundButton.OnCheckedChangeListener) obj;
        synchronized (this) {
            this.f69545m0 |= 64;
        }
        notifyPropertyChanged(78);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e A[PHI: r2
      0x002e: PHI (r2v1 long) = (r2v0 long), (r2v9 long) binds: [B:7:0x001b, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        String string;
        String string2;
        int iconResource;
        float dimension;
        float dimension2;
        int titleResourceId;
        synchronized (this) {
            j10 = this.f69545m0;
            this.f69545m0 = 0L;
        }
        boolean z10 = this.f74044g0;
        boolean z11 = this.f74043f0;
        LibrarySections librarySections = this.f74041d0;
        boolean z12 = this.f74042e0;
        Float f10 = this.f74045h0;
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
            string = this.f30564d.getContext().getString(titleResourceId);
            string2 = this.f74036Y.getResources().getString(R.string.ax_drag_instructions_with_title, string);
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
            dimension = this.f74040c0.getResources().getDimension(z12 ? R.dimen.library_section_list_bottom_margin : R.dimen.library_section_list_no_margin);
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
            dimension2 = z13 ? this.f74040c0.getResources().getDimension(R.dimen.endMargin) : f10.floatValue();
        } else {
            dimension2 = 0.0f;
        }
        if ((j10 & 132) != r4) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f74036Y.setContentDescription(string2);
                this.f74039b0.setContentDescription(string);
            }
            ImageView imageView = this.f74037Z;
            DateFormat dateFormat = G0.f69971a;
            imageView.setImageResource(iconResource);
            e.a(this.f74038a0, string);
        }
        if ((j10 & 130) != r4) {
            this.f74036Y.setVisibility(i10);
            this.f74039b0.setVisibility(i10);
        }
        if ((129 & j10) != r4) {
            I2.a.a(this.f74039b0, z10);
        }
        if ((128 & j10) != r4) {
            this.f74039b0.setOnCheckedChangeListener(this.f69543k0);
            this.f74040c0.setOnClickListener(this.f69544l0);
        }
        if (j14 != r4) {
            I8.z(this.f74040c0, dimension2);
            I8.y(this.f74040c0, dimension2);
        }
        if ((j10 & 136) != 0) {
            G0.A(this.f74040c0, 0.0f, dimension);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69545m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69545m0 = 128L;
        }
        b0();
    }
}
