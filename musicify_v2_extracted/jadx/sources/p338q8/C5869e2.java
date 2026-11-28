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

/* JADX INFO: renamed from: q8.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5869e2 extends AbstractC5852d2 implements c.a, b.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final FrameLayout f72215c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomTextView f72216d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final c f72217e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f72218f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72219g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5869e2(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(fVar, view, (CustomImageView) objArrC[1], (CustomTextView) objArrC[2]);
        this.f72219g0 = -1L;
        this.f72107X.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f72215c0 = frameLayout;
        frameLayout.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[3];
        this.f72216d0 = customTextView;
        customTextView.setTag(null);
        this.f72108Y.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72217e0 = new c(this, 2);
        this.f72218f0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72219g0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72219g0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72219g0 |= 16;
            }
            return true;
        }
        if (i11 == 423) {
            synchronized (this) {
                this.f72219g0 |= 32;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f72219g0 |= 64;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f72110a0;
        int i11 = this.f72111b0;
        CollectionItemView collectionItemView = this.f72109Z;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f72110a0;
        int i10 = this.f72111b0;
        CollectionItemView collectionItemView = this.f72109Z;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f72111b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72219g0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f72110a0 = (R0) obj;
            synchronized (this) {
                this.f72219g0 |= 4;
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
        this.f72109Z = collectionItemView;
        synchronized (this) {
            this.f72219g0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        String strH;
        String str;
        String subTitle;
        String imageUrl;
        float f10;
        synchronized (this) {
            j10 = this.f72219g0;
            j11 = 0;
            this.f72219g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72109Z;
        boolean z10 = false;
        String str2 = null;
        float imageAspectRatio = 0.0f;
        if ((249 & j10) != 0) {
            long j12 = j10 & 225;
            if (j12 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                z10 = subTitle == null;
                if (j12 != 0) {
                    j10 = z10 ? j10 | 512 : j10 | 256;
                }
            } else {
                subTitle = null;
            }
            imageUrl = ((j10 & 137) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            String title = ((j10 & 145) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            if ((j10 & 129) != 0) {
                strH = C6105s2.H(this.f30564d.getContext(), collectionItemView);
                imageAspectRatio = collectionItemView != null ? collectionItemView.getImageAspectRatio() : 0.0f;
            } else {
                strH = null;
            }
            f10 = imageAspectRatio;
            str = title;
        } else {
            j11 = 0;
            strH = null;
            str = null;
            subTitle = null;
            imageUrl = null;
            f10 = 0.0f;
        }
        String description = ((512 & j10) == j11 || collectionItemView == null) ? null : collectionItemView.getDescription();
        long j13 = j10 & 225;
        if (j13 != j11) {
            str2 = z10 ? description : subTitle;
        }
        String str3 = str2;
        if ((129 & j10) != j11) {
            this.f72107X.setAspectRatio(f10);
            if (ViewDataBinding.f30553L >= 4) {
                this.f72215c0.setContentDescription(strH);
            }
        }
        if ((j10 & 137) != j11) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f72107X, imageUrl, null, null, null, null, null, null, 0.0f, null);
        }
        if ((128 & j10) != j11) {
            this.f72215c0.setOnClickListener(this.f72218f0);
            this.f72215c0.setOnLongClickListener(this.f72217e0);
        }
        if (j13 != j11) {
            e.a(this.f72216d0, str3);
        }
        if ((j10 & 145) != j11) {
            e.a(this.f72108Y, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72219g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72219g0 = 128L;
        }
        b0();
    }
}
