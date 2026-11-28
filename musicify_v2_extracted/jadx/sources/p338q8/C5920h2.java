package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5920h2 extends AbstractC5817b1 implements b.a, c.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final LinearLayout f72506a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomImageView f72507b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f72508c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomTextView f72509d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final b f72510e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final c f72511f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72512g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5920h2(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        this.f72512g0 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f72506a0 = linearLayout;
        linearLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        this.f72507b0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f72508c0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        this.f72509d0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72510e0 = new b(this, 1);
        this.f72511f0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72512g0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72512g0 |= 8;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f72512g0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f71885Y;
        int i11 = this.f71886Z;
        CollectionItemView collectionItemView = this.f71884X;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f71885Y;
        int i10 = this.f71886Z;
        CollectionItemView collectionItemView = this.f71884X;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f71886Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72512g0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f71885Y = (R0) obj;
            synchronized (this) {
                this.f72512g0 |= 4;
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
        this.f71884X = collectionItemView;
        synchronized (this) {
            this.f72512g0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String str;
        String str2;
        float f10;
        String imageUrl;
        String str3;
        String strH;
        float imageAspectRatio;
        synchronized (this) {
            j10 = this.f72512g0;
            this.f72512g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71884X;
        String title = null;
        if ((57 & j10) != 0) {
            String subTitle = ((j10 & 49) == 0 || collectionItemView == null) ? null : collectionItemView.getSubTitle();
            if ((j10 & 33) != 0) {
                if (collectionItemView != null) {
                    imageUrl = collectionItemView.getImageUrl();
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                } else {
                    imageAspectRatio = 0.0f;
                    imageUrl = null;
                }
                strH = C6105s2.H(this.f30564d.getContext(), collectionItemView);
            } else {
                strH = null;
                imageAspectRatio = 0.0f;
                imageUrl = null;
            }
            if ((j10 & 41) != 0 && collectionItemView != null) {
                title = collectionItemView.getTitle();
            }
            float f11 = imageAspectRatio;
            str2 = subTitle;
            str = title;
            title = strH;
            f10 = f11;
        } else {
            str = null;
            str2 = null;
            f10 = 0.0f;
            imageUrl = null;
        }
        if ((33 & j10) != 0) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f72506a0.setContentDescription(title);
            }
            this.f72507b0.setAspectRatio(f10);
            str3 = str2;
            G0.m((InterfaceC6171w0) this.f30570k, this.f72507b0, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        } else {
            str3 = str2;
        }
        if ((32 & j10) != r4) {
            this.f72506a0.setOnClickListener(this.f72510e0);
            this.f72506a0.setOnLongClickListener(this.f72511f0);
        }
        if ((j10 & 41) != r4) {
            e.a(this.f72508c0, str);
        }
        if ((j10 & 49) != 0) {
            e.a(this.f72509d0, str3);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72512g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72512g0 = 32L;
        }
        b0();
    }
}
