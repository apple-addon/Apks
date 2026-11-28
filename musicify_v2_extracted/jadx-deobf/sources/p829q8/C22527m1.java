package p829q8;

import android.view.View;
import android.widget.CompoundButton;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15506L0;
import p427U8.C6668a;

/* JADX INFO: renamed from: q8.m1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22527m1 extends AbstractC22510l1 implements C6668a.a {

    /* JADX INFO: renamed from: f0 */
    public final CustomCheckBox f74641f0;

    /* JADX INFO: renamed from: g0 */
    public final C6668a f74642g0;

    /* JADX INFO: renamed from: h0 */
    public long f74643h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22527m1(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null);
        this.f74643h0 = -1L;
        m11689k(InterfaceC22696w0.class);
        CustomCheckBox customCheckBox = (CustomCheckBox) objArrM11671C[0];
        this.f74641f0 = customCheckBox;
        customCheckBox.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74642g0 = new C6668a(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74643h0 |= 1;
        }
        return true;
    }

    @Override // p427U8.C6668a.a
    /* JADX INFO: renamed from: i */
    public final void mo9029i(int i10, CompoundButton compoundButton, boolean z10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74537Y;
        CollectionItemView collectionItemView = this.f74536X;
        int i11 = this.f74540b0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2727e(compoundButton, z10, collectionItemView, i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f74538Z = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74643h0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (13 == i10) {
            this.f74539a0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74643h0 |= 4;
            }
            notifyPropertyChanged(13);
            m11684b0();
            return true;
        }
        if (75 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f74536X = collectionItemView;
            synchronized (this) {
                this.f74643h0 |= 1;
            }
            notifyPropertyChanged(75);
            m11684b0();
            return true;
        }
        if (76 == i10) {
            this.f74540b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74643h0 |= 8;
            }
            notifyPropertyChanged(76);
            m11684b0();
            return true;
        }
        if (77 == i10) {
            this.f74542d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74643h0 |= 16;
            }
            notifyPropertyChanged(77);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f74537Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74643h0 |= 32;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (233 == i10) {
            this.f74541c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74643h0 |= 64;
            }
            notifyPropertyChanged(C13449BR.isItemSelected);
            m11684b0();
            return true;
        }
        if (206 != i10) {
            return false;
        }
        this.f74543e0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f74643h0 |= 128;
        }
        notifyPropertyChanged(C13449BR.isAvailable);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String string;
        synchronized (this) {
            j10 = this.f74643h0;
            this.f74643h0 = 0L;
        }
        boolean z10 = this.f74538Z;
        boolean z11 = this.f74539a0;
        CollectionItemView collectionItemView = this.f74536X;
        int i10 = this.f74542d0;
        boolean z12 = this.f74541c0;
        boolean z13 = this.f74543e0;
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
            string = C15506L0.m19367b(this.f31017d.getContext(), collectionItemView != null ? collectionItemView.getContentType() : 0);
        } else {
            string = null;
        }
        long j13 = 263 & j10;
        if (j13 != 0) {
            if (!z11) {
                string = this.f74641f0.getResources().getString(R.string.selected);
            }
            str = string;
        }
        if ((320 & j10) != 0) {
            this.f31023k.mo11711p().m28825D(this.f74641f0, z12);
        }
        if (j13 != 0 && ViewDataBinding.f31006L >= 4) {
            this.f74641f0.setContentDescription(str);
        }
        if ((384 & j10) != 0) {
            this.f74641f0.setEnabled(z13);
        }
        if ((272 & j10) != 0) {
            this.f74641f0.setVisibility(i10);
        }
        if ((j10 & 256) != 0) {
            this.f74641f0.setOnCheckedChangeListener(this.f74642g0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74643h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74643h0 = 256L;
        }
        m11684b0();
    }
}
