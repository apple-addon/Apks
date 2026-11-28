package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V7 extends U7 implements b.a, c.a {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final RelativeLayout f71339d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomTextView f71340e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CustomTextView f71341f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final CustomTextView f71342g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final CustomTextView f71343h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final b f71344i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final c f71345j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f71346k0;

    /* JADX WARN: Illegal instructions before constructor call */
    public V7(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 7, null, null);
        super(view, (View) objArrC[6], fVar, (CustomImageView) objArrC[1]);
        this.f71346k0 = -1L;
        k(InterfaceC6171w0.class);
        this.f71243X.setTag(null);
        this.f71244Y.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrC[0];
        this.f71339d0 = relativeLayout;
        relativeLayout.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f71340e0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        this.f71341f0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrC[4];
        this.f71342g0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrC[5];
        this.f71343h0 = customTextView4;
        customTextView4.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71344i0 = new b(this, 1);
        this.f71345j0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71346k0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71346k0 |= 16;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71346k0 |= 32;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f71346k0 |= 64;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f71246a0;
        int i11 = this.f71247b0;
        CollectionItemView collectionItemView = this.f71245Z;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f71246a0;
        int i10 = this.f71247b0;
        CollectionItemView collectionItemView = this.f71245Z;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (92 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (402 == i10) {
            q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (95 != i10) {
            return false;
        }
        p0((R0) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0135  */
    /* JADX WARN: Code duplicated, block: B:139:0x0195 A[PHI: r2
      0x0195: PHI (r2v7 long) = (r2v6 long), (r2v10 long) binds: [B:128:0x017c, B:137:0x0190] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c7 A[PHI: r5
      0x00c7: PHI (r5v2 int) = (r5v1 int), (r5v25 int) binds: [B:52:0x00ba, B:56:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f4 A[PHI: r5
      0x00f4: PHI (r5v4 int) = (r5v3 int), (r5v23 int) binds: [B:69:0x00e6, B:73:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String title;
        String imageUrl;
        long j11;
        float f10;
        int contentType;
        boolean z10;
        boolean z11;
        String subTitle;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i10;
        Spanned spannedFromHtml;
        Spanned spanned;
        String subTitle2;
        boolean z16;
        synchronized (this) {
            j10 = this.f71346k0;
            this.f71346k0 = 0L;
        }
        int i11 = this.f71247b0;
        CollectionItemView collectionItemView = this.f71245Z;
        boolean z17 = this.f71248c0;
        float imageAspectRatio = 0.0f;
        if ((245 & j10) != 0) {
            long j12 = j10 & 193;
            if (j12 != 0) {
                subTitle2 = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                z16 = subTitle2 == null;
                if (j12 != 0) {
                    j10 = z16 ? j10 | 8192 : j10 | 4096;
                }
            } else {
                subTitle2 = null;
                z16 = false;
            }
            title = ((j10 & 161) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            imageUrl = ((j10 & 145) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            long j13 = j10 & 197;
            if (j13 != 0) {
                contentType = collectionItemView != null ? collectionItemView.getContentType() : 0;
                z10 = contentType == 33;
                if (j13 != 0) {
                    j10 = z10 ? j10 | 2097152 : j10 | 1048576;
                }
            } else {
                contentType = 0;
                z10 = false;
            }
            if ((j10 & 129) != 0 && collectionItemView != null) {
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
            f10 = imageAspectRatio;
            subTitle = subTitle2;
            z11 = z16;
            j11 = 129;
        } else {
            title = null;
            imageUrl = null;
            j11 = 129;
            f10 = 0.0f;
            contentType = 0;
            z10 = false;
            z11 = false;
            subTitle = null;
        }
        if ((1048576 & j10) == 0) {
            z12 = false;
        } else {
            if (collectionItemView != null) {
                contentType = collectionItemView.getContentType();
            }
            if (contentType == 6) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        long j14 = j10 & 197;
        if (j14 != 0) {
            if (z10) {
                z12 = true;
            }
            if (j14 != 0) {
                j10 = z12 ? j10 | 131072 : j10 | 65536;
            }
        } else {
            z12 = false;
        }
        if ((j10 & 65536) == 0) {
            z13 = false;
        } else {
            if (collectionItemView != null) {
                contentType = collectionItemView.getContentType();
            }
            if (contentType == 30) {
                z13 = true;
            } else {
                z13 = false;
            }
        }
        long j15 = j10 & 197;
        if (j15 != 0) {
            if (z12) {
                z13 = true;
            }
            if (j15 != 0) {
                j10 = z13 ? j10 | 2048 : j10 | 1024;
            }
        } else {
            z13 = false;
        }
        long j16 = j10 & 1024;
        if (j16 != 0) {
            z14 = !z17;
            if (j16 != 0) {
                j10 = !z17 ? j10 | 512 : j10 | 256;
            }
        } else {
            z14 = false;
        }
        if ((j10 & 512) == 0) {
            z15 = false;
        } else {
            if (collectionItemView != null) {
                contentType = collectionItemView.getContentType();
            }
            if (contentType == 9) {
                z15 = true;
            } else {
                z15 = false;
            }
        }
        if ((j10 & 1024) == 0 || !z14) {
            z15 = false;
        }
        long j17 = j10 & 197;
        if (j17 != 0) {
            if (z13) {
                z15 = true;
            }
            if (j17 != 0) {
                j10 = z15 ? j10 | 524288 : j10 | 262144;
            }
        } else {
            z15 = false;
        }
        if ((262144 & j10) != 0) {
            if (collectionItemView != null) {
                subTitle = collectionItemView.getSubTitle();
            }
            z11 = subTitle == null;
            if ((j10 & 193) != 0) {
                j10 = z11 ? j10 | 8192 : j10 | 4096;
            }
        }
        long j18 = j10 & 197;
        if (j18 == 0) {
            i10 = 0;
        } else {
            boolean z18 = z15 ? true : z11;
            if (j18 != 0) {
                j10 |= z18 ? 32768L : 16384L;
            }
            if (z18) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        long j19 = j10 & 193;
        if (j19 != 0) {
            if (z11) {
                subTitle = "";
            }
            spannedFromHtml = Html.fromHtml(subTitle);
        } else {
            spannedFromHtml = null;
        }
        if ((130 & j10) != 0) {
            this.f30570k.p().a(i11, this.f71243X, null);
        }
        if ((j10 & j11) != 0) {
            W2 w2P = this.f30570k.p();
            CustomImageView customImageView = this.f71244Y;
            if (f1.j(customImageView.getContext())) {
                int iO = f1.o(customImageView.getContext().getResources().getInteger(R.integer.grid_b_column_count), w2P.z());
                ViewGroup.LayoutParams layoutParams = customImageView.getLayoutParams();
                layoutParams.width = iO;
                layoutParams.height = (int) (iO / collectionItemView.getImageAspectRatio());
                customImageView.setLayoutParams(layoutParams);
            }
            this.f30570k.p().v(this.f71244Y, f10, collectionItemView);
            this.f30570k.p().E(this.f71342g0, collectionItemView);
            W2 w2P2 = this.f30570k.p();
            w2P2.J(this.f71343h0, collectionItemView);
        }
        if ((j10 & 145) != 0) {
            spanned = spannedFromHtml;
            G0.m((InterfaceC6171w0) this.f30570k, this.f71244Y, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        } else {
            spanned = spannedFromHtml;
        }
        if ((128 & j10) != 0) {
            this.f71339d0.setOnClickListener(this.f71344i0);
            this.f71339d0.setOnLongClickListener(this.f71345j0);
        }
        if ((j10 & 161) != 0) {
            e.a(this.f71340e0, title);
        }
        if (j19 != 0) {
            e.a(this.f71341f0, spanned);
        }
        if ((j10 & 197) != 0) {
            this.f71341f0.setVisibility(i10);
        }
    }

    @Override // p338q8.U7
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f71245Z = collectionItemView;
        synchronized (this) {
            this.f71346k0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.U7
    public final void p0(R0 r10) {
        this.f71246a0 = r10;
        synchronized (this) {
            this.f71346k0 |= 8;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.U7
    public final void q0(boolean z10) {
        this.f71248c0 = z10;
        synchronized (this) {
            this.f71346k0 |= 4;
        }
        notifyPropertyChanged(402);
        b0();
    }

    @Override // p338q8.U7
    public final void setPosition(int i10) {
        this.f71247b0 = i10;
        synchronized (this) {
            this.f71346k0 |= 2;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71346k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71346k0 = 128L;
        }
        b0();
    }
}
