package p338q8;

import U8.a;
import android.view.View;
import android.widget.CompoundButton;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.L0;

/* JADX INFO: renamed from: q8.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6003m1 extends AbstractC5986l1 implements a.InterfaceC0232a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CustomCheckBox f72933f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final a f72934g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f72935h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6003m1(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 1, null, null);
        this.f72935h0 = -1L;
        k(InterfaceC6171w0.class);
        CustomCheckBox customCheckBox = (CustomCheckBox) objArrC[0];
        this.f72933f0 = customCheckBox;
        customCheckBox.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72934g0 = new a(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72935h0 |= 1;
        }
        return true;
    }

    @Override // U8.a.InterfaceC0232a
    public final void i(int i10, CompoundButton compoundButton, boolean z10) {
        R0 r10 = this.f72829Y;
        CollectionItemView collectionItemView = this.f72828X;
        int i11 = this.f72832b0;
        if (r10 != null) {
            r10.e(compoundButton, z10, collectionItemView, i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f72830Z = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72935h0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (13 == i10) {
            this.f72831a0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72935h0 |= 4;
            }
            notifyPropertyChanged(13);
            b0();
            return true;
        }
        if (75 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f72828X = collectionItemView;
            synchronized (this) {
                this.f72935h0 |= 1;
            }
            notifyPropertyChanged(75);
            b0();
            return true;
        }
        if (76 == i10) {
            this.f72832b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72935h0 |= 8;
            }
            notifyPropertyChanged(76);
            b0();
            return true;
        }
        if (77 == i10) {
            this.f72834d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72935h0 |= 16;
            }
            notifyPropertyChanged(77);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f72829Y = (R0) obj;
            synchronized (this) {
                this.f72935h0 |= 32;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (233 == i10) {
            this.f72833c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72935h0 |= 64;
            }
            notifyPropertyChanged(BR.isItemSelected);
            b0();
            return true;
        }
        if (206 != i10) {
            return false;
        }
        this.f72835e0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f72935h0 |= 128;
        }
        notifyPropertyChanged(BR.isAvailable);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String string;
        synchronized (this) {
            j10 = this.f72935h0;
            this.f72935h0 = 0L;
        }
        boolean z10 = this.f72830Z;
        boolean z11 = this.f72831a0;
        CollectionItemView collectionItemView = this.f72828X;
        int i10 = this.f72834d0;
        boolean z12 = this.f72833c0;
        boolean z13 = this.f72835e0;
        long j11 = j10 & 263;
        if (j11 != 0 && j11 != 0) {
            j10 |= z10 ? 4096L : 2048L;
        }
        long j12 = j10 & 263;
        if (j12 != 0) {
            if (z10) {
                z11 = true;
            }
            if (j12 != 0) {
                j10 = z11 ? j10 | 1024 : j10 | 512;
            }
        } else {
            z11 = false;
        }
        String str = null;
        if ((j10 & 1024) != 0) {
            string = L0.b(this.f30564d.getContext(), collectionItemView != null ? collectionItemView.getContentType() : 0);
        } else {
            string = null;
        }
        long j13 = 263 & j10;
        if (j13 != 0) {
            if (!z11) {
                string = this.f72933f0.getResources().getString(R.string.selected);
            }
            str = string;
        }
        if ((320 & j10) != 0) {
            this.f30570k.p().D(this.f72933f0, z12);
        }
        if (j13 != 0 && ViewDataBinding.f30553L >= 4) {
            this.f72933f0.setContentDescription(str);
        }
        if ((384 & j10) != 0) {
            this.f72933f0.setEnabled(z13);
        }
        if ((272 & j10) != 0) {
            this.f72933f0.setVisibility(i10);
        }
        if ((j10 & 256) != 0) {
            this.f72933f0.setOnCheckedChangeListener(this.f72934g0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72935h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72935h0 = 256L;
        }
        b0();
    }
}
