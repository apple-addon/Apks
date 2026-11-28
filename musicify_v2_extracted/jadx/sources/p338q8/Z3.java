package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z3 extends E1 implements b.a, c.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final LinearLayout f71681c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomImageView f71682d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomTextView f71683e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f71684f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final c f71685g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71686h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Z3(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, null);
        super(fVar, view, (View) objArrC[3], (View) objArrC[4]);
        this.f71686h0 = -1L;
        k(InterfaceC6171w0.class);
        ((CustomTextView) this.f69831X).setTag(null);
        ((CustomTextView) this.f69834a0).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f71681c0 = linearLayout;
        linearLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        this.f71682d0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f71683e0 = customTextView;
        customTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71684f0 = new b(this, 1);
        this.f71685g0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71686h0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71686h0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71686h0 |= 16;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f71686h0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = (R0) this.f69832Y;
        int i11 = this.f69833Z;
        CollectionItemView collectionItemView = (CollectionItemView) this.f69835b0;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = (R0) this.f69832Y;
        int i10 = this.f69833Z;
        CollectionItemView collectionItemView = (CollectionItemView) this.f69835b0;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f69833Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71686h0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f69835b0 = collectionItemView;
            synchronized (this) {
                this.f71686h0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f69832Y = (R0) obj;
        synchronized (this) {
            this.f71686h0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        String str;
        long j12;
        boolean zIsExplicit;
        int i10;
        EnumC3607i0 enumC3607i0;
        String title;
        int contentType;
        synchronized (this) {
            j10 = this.f71686h0;
            j11 = 0;
            this.f71686h0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f69835b0;
        String imageUrl = null;
        float imageAspectRatio = 0.0f;
        if ((121 & j10) != 0) {
            if ((j10 & 65) != 0 && collectionItemView != null) {
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
            if ((j10 & 113) == 0 || collectionItemView == null) {
                title = null;
                zIsExplicit = false;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            long j13 = j10 & 73;
            if (j13 != 0) {
                if (collectionItemView != null) {
                    imageUrl = collectionItemView.getImageUrl();
                    contentType = collectionItemView.getContentType();
                } else {
                    contentType = 0;
                }
                boolean z10 = contentType == 6;
                if (j13 != 0) {
                    j10 |= z10 ? 256L : 128L;
                }
                if ((j10 & 65) != j11) {
                    j10 |= z10 ? 1024L : 512L;
                }
                EnumC3607i0 enumC3607i1 = z10 ? EnumC3607i0.CIRCLE : EnumC3607i0.SQUARE;
                if ((j10 & 65) != j11) {
                    i10 = z10 ? 8 : 0;
                    enumC3607i0 = enumC3607i1;
                    str = title;
                    j12 = 65;
                } else {
                    enumC3607i0 = enumC3607i1;
                    str = title;
                    j12 = 65;
                    i10 = 0;
                }
            } else {
                j11 = 0;
                i10 = 0;
                str = title;
                j12 = 65;
                enumC3607i0 = null;
            }
        } else {
            j11 = 0;
            str = null;
            j12 = 65;
            zIsExplicit = false;
            i10 = 0;
            enumC3607i0 = null;
        }
        if ((j12 & j10) != j11) {
            ((CustomTextView) this.f69831X).setVisibility(i10);
            this.f30570k.p().d((CustomTextView) this.f69831X, collectionItemView, false);
            this.f30570k.p().E((CustomTextView) this.f69834a0, collectionItemView);
            G0.D((CustomTextView) this.f69834a0, collectionItemView);
            this.f71682d0.setAspectRatio(imageAspectRatio);
            this.f71682d0.setBadgeContentItem(collectionItemView);
            G0.w(this.f71683e0, collectionItemView);
            G0.t(this.f71683e0, collectionItemView);
        }
        if ((64 & j10) != j11) {
            this.f71681c0.setOnClickListener(this.f71684f0);
            this.f71681c0.setOnLongClickListener(this.f71685g0);
        }
        if ((73 & j10) != j11) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f71682d0, imageUrl, collectionItemView, null, enumC3607i0, null, null, null, 0.0f, null);
        }
        if ((81 & j10) != j11) {
            e.a(this.f71683e0, str);
        }
        if ((j10 & 113) != j11) {
            T1.b(this.f71683e0, zIsExplicit, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71686h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71686h0 = 64L;
        }
        b0();
    }
}
