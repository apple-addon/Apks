package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p199j7.a;

/* JADX INFO: renamed from: q8.c2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5835c2 extends AbstractC5934i implements c.a, b.a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final FrameLayout f71969b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f71970c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomTextView f71971d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final c f71972e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f71973f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71974g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5835c2(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(fVar, view, (CustomImageView) objArrC[1]);
        this.f71974g0 = -1L;
        this.f72570X.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f71969b0 = frameLayout;
        frameLayout.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f71970c0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        this.f71971d0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71972e0 = new c(this, 2);
        this.f71973f0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71974g0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71974g0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71974g0 |= 16;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f71974g0 |= 32;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f71974g0 |= 64;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f72572Z;
        int i11 = this.f72573a0;
        CollectionItemView collectionItemView = this.f72571Y;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f72572Z;
        int i10 = this.f72573a0;
        CollectionItemView collectionItemView = this.f72571Y;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f72573a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71974g0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f72571Y = collectionItemView;
            synchronized (this) {
                this.f71974g0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72572Z = (R0) obj;
        synchronized (this) {
            this.f71974g0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int i10;
        String str;
        String str2;
        String str3;
        String str4;
        float f10;
        long j12;
        long j13;
        String subTitle;
        String title;
        synchronized (this) {
            j10 = this.f71974g0;
            this.f71974g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72571Y;
        boolean zIsExplicit = false;
        String strH = null;
        float imageAspectRatio = 0.0f;
        if ((249 & j10) != 0) {
            long j14 = j10 & 193;
            if (j14 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                boolean z10 = subTitle != null;
                if (j14 != 0) {
                    j10 |= z10 ? 512L : 256L;
                }
                i10 = z10 ? 0 : 8;
            } else {
                i10 = 0;
                subTitle = null;
            }
            if ((j10 & 177) == 0 || collectionItemView == null) {
                title = null;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            String imageUrl = ((j10 & 137) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            if ((j10 & 129) != 0) {
                j11 = 0;
                strH = C6105s2.H(this.f30564d.getContext(), collectionItemView);
                if (collectionItemView != null) {
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                }
            } else {
                j11 = 0;
            }
            str = strH;
            str2 = title;
            str3 = imageUrl;
            f10 = imageAspectRatio;
            j12 = 129;
            str4 = subTitle;
        } else {
            j11 = 0;
            i10 = 0;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            f10 = 0.0f;
            j12 = 129;
        }
        if ((j10 & j12) != j11) {
            j13 = 137;
            this.f72570X.setAspectRatio(f10);
            G0.w(this.f71970c0, collectionItemView);
            G0.t(this.f71970c0, collectionItemView);
            if (ViewDataBinding.f30553L >= 4) {
                this.f71969b0.setContentDescription(str);
            }
        } else {
            j13 = 137;
        }
        if ((j10 & j13) != j11) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f72570X, str3, null, a.BOUNDED_BOX, null, null, null, null, 0.0f, null);
        }
        if ((128 & j10) != j11) {
            this.f71969b0.setOnClickListener(this.f71973f0);
            this.f71969b0.setOnLongClickListener(this.f71972e0);
        }
        if ((145 & j10) != j11) {
            e.a(this.f71970c0, str2);
        }
        if ((j10 & 177) != j11) {
            T1.b(this.f71970c0, zIsExplicit, str2);
        }
        if ((j10 & 193) != j11) {
            e.a(this.f71971d0, str4);
            this.f71971d0.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71974g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71974g0 = 128L;
        }
        b0();
    }
}
