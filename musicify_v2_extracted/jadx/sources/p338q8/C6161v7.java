package p338q8;

import I2.e;
import U8.a;
import U8.b;
import U8.c;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.v7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6161v7 extends AbstractC6144u7 implements c.a, a.InterfaceC0232a, b.a {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final SparseIntArray f73692m0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final FrameLayout f73693f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final CustomTextView f73694g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final CustomTextView f73695h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final c f73696i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final a f73697j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final b f73698k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f73699l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73692m0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 5);
        sparseIntArray.put(R.id.text_layout, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6161v7(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 7, null, f73692m0);
        View view2 = (View) objArrC[5];
        CustomCheckBox customCheckBox = (CustomCheckBox) objArrC[1];
        CustomImageView customImageView = (CustomImageView) objArrC[2];
        super(fVar, view, view2, customCheckBox, customImageView);
        this.f73699l0 = -1L;
        k(InterfaceC6171w0.class);
        this.f73620X.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f73693f0 = frameLayout;
        frameLayout.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[3];
        this.f73694g0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[4];
        this.f73695h0 = customTextView2;
        customTextView2.setTag(null);
        ((CustomImageView) this.f73626d0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73696i0 = new c(this, 2);
        this.f73697j0 = new a(this, 3);
        this.f73698k0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73699l0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73699l0 |= 128;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73699l0 |= 256;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f73699l0 |= 512;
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

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f73623a0;
        int i10 = this.f73624b0;
        CollectionItemView collectionItemView = this.f73621Y;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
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
            ((Boolean) obj).getClass();
            return true;
        }
        if (13 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (336 == i10) {
            this.f73624b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73699l0 |= 8;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (45 == i10) {
            this.f73627e0 = (InterfaceC6171w0) obj;
            return true;
        }
        if (233 == i10) {
            this.f73622Z = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73699l0 |= 32;
            }
            notifyPropertyChanged(BR.isItemSelected);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f73621Y = collectionItemView;
            synchronized (this) {
                this.f73699l0 |= 1;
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
            this.f73699l0 |= 64;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int I10;
        boolean zIsExplicit;
        String str;
        String title;
        synchronized (this) {
            j10 = this.f73699l0;
            this.f73699l0 = 0L;
        }
        boolean z10 = this.f73622Z;
        CollectionItemView collectionItemView = this.f73621Y;
        long j11 = 1056 & j10;
        String imageUrl = null;
        if ((1921 & j10) != 0) {
            I10 = (j10 & 1025) != 0 ? I8.I(collectionItemView) : 0;
            if ((j10 & 1793) == 0 || collectionItemView == null) {
                zIsExplicit = false;
                title = null;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            if ((j10 & 1153) != 0 && collectionItemView != null) {
                imageUrl = collectionItemView.getImageUrl();
            }
            String str2 = title;
            str = imageUrl;
            imageUrl = str2;
        } else {
            I10 = 0;
            zIsExplicit = false;
            str = null;
        }
        if (j11 != 0) {
            I2.a.a(this.f73620X, z10);
        }
        if ((j10 & 1024) != 0) {
            this.f73620X.setOnCheckedChangeListener(this.f73697j0);
            this.f73693f0.setOnClickListener(this.f73698k0);
            this.f73693f0.setOnLongClickListener(this.f73696i0);
        }
        if ((1025 & j10) != 0) {
            this.f73694g0.setMaxLines(I10);
            G0.w(this.f73694g0, collectionItemView);
            ((InterfaceC6171w0) this.f73627e0).p().s(this.f73694g0, collectionItemView);
            G0.t(this.f73694g0, collectionItemView);
            ((InterfaceC6171w0) this.f73627e0).p().H(this.f73695h0, collectionItemView);
            G0.t(this.f73695h0, collectionItemView);
            ((InterfaceC6171w0) this.f73627e0).p().m(this.f73695h0, collectionItemView);
            ((InterfaceC6171w0) this.f73627e0).p().d(this.f73695h0, collectionItemView, false);
        }
        if ((1281 & j10) != 0) {
            e.a(this.f73694g0, imageUrl);
        }
        if ((j10 & 1793) != 0) {
            T1.b(this.f73694g0, zIsExplicit, imageUrl);
        }
        if ((j10 & 1153) != 0) {
            G0.m((InterfaceC6171w0) this.f73627e0, (CustomImageView) this.f73626d0, str, collectionItemView, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73699l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73699l0 = 1024L;
        }
        b0();
    }
}
