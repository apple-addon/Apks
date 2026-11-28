package p338q8;

import I2.e;
import U8.b;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ye extends AbstractC5987l2 implements b.a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final SparseIntArray f71656h0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final LinearLayout f71657d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final b f71658e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f71659f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71660g0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71656h0 = sparseIntArray;
        sparseIntArray.put(R.id.header_main_layout, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Ye(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, f71656h0);
        super(fVar, view, (ImageView) objArrC[2], (CustomImageView) objArrC[1], (CustomTextView) objArrC[3]);
        this.f71660g0 = -1L;
        ((ImageView) this.f72836X).setTag(null);
        ((CustomImageView) this.f72839a0).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f71657d0 = linearLayout;
        linearLayout.setTag(null);
        ((CustomTextView) this.f72840b0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71658e0 = new b(this, 1);
        this.f71659f0 = new b(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71660g0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71660g0 |= 8;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f71660g0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f72837Y;
            int i11 = this.f72838Z;
            CollectionItemView collectionItemView = this.f72841c0;
            if (r10 != null) {
                r10.z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        R0 r11 = this.f72837Y;
        CollectionItemView collectionItemView2 = this.f72841c0;
        if (r11 != null) {
            r11.b(view, collectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f72838Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71660g0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f72837Y = (R0) obj;
            synchronized (this) {
                this.f71660g0 |= 4;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f72841c0 = collectionItemView;
        synchronized (this) {
            this.f71660g0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.f71660g0;
            this.f71660g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72841c0;
        String title = null;
        float imageAspectRatio = 0.0f;
        if ((57 & j10) != 0) {
            String imageUrl = ((j10 & 41) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            if ((j10 & 49) != 0 && collectionItemView != null) {
                title = collectionItemView.getTitle();
            }
            if ((j10 & 33) != 0 && collectionItemView != null) {
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
            str = imageUrl;
        } else {
            str = null;
        }
        if ((32 & j10) != 0) {
            ((ImageView) this.f72836X).setOnClickListener(this.f71659f0);
            this.f71657d0.setOnClickListener(this.f71658e0);
        }
        if ((j10 & 33) != 0) {
            ((CustomImageView) this.f72839a0).setAspectRatio(imageAspectRatio);
        }
        if ((j10 & 41) != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, (CustomImageView) this.f72839a0, str, null, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
        if ((j10 & 49) != 0) {
            e.a((CustomTextView) this.f72840b0, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71660g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71660g0 = 32L;
        }
        b0();
    }
}
