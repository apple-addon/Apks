package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.AbstractC3407a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.TrackDownloadButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.md, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6015md extends AbstractC5998ld implements b.a, c.a {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final SparseIntArray f72974o0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final CustomTextView f72975j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final b f72976k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final b f72977l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final c f72978m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f72979n0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72974o0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 5);
        sparseIntArray.put(R.id.image_view_container, 6);
        sparseIntArray.put(R.id.text_layout, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6015md(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 8, null, f72974o0);
        View view2 = (View) objArrC[5];
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        TrackDownloadButton trackDownloadButton = (TrackDownloadButton) objArrC[4];
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        super(fVar, view, view2, customImageView, trackDownloadButton, frameLayout, (CustomTextView) objArrC[2]);
        this.f72979n0 = -1L;
        k(InterfaceC6171w0.class);
        this.f72914Y.setTag(null);
        this.f72915Z.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[3];
        this.f72975j0 = customTextView;
        customTextView.setTag(null);
        this.f72916a0.setTag(null);
        this.f72917b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72976k0 = new b(this, 3);
        this.f72977l0 = new b(this, 1);
        this.f72978m0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72979n0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72979n0 |= 128;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f72979n0 |= 256;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72979n0 |= 512;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f72979n0 |= 1024;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f72979n0 |= 2048;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f72919d0;
            int i11 = this.f72920e0;
            CollectionItemView collectionItemView = this.f72918c0;
            if (r10 != null) {
                r10.z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        R0 r11 = this.f72919d0;
        CollectionItemView collectionItemView2 = this.f72918c0;
        if (r11 != null) {
            r11.t(view, collectionItemView2);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f72919d0;
        int i10 = this.f72920e0;
        CollectionItemView collectionItemView = this.f72918c0;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f72922g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72979n0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (13 == i10) {
            this.f72923h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72979n0 |= 4;
            }
            notifyPropertyChanged(13);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f72920e0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72979n0 |= 8;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (45 == i10) {
            this.f72924i0 = (InterfaceC6171w0) obj;
            synchronized (this) {
                this.f72979n0 |= 16;
            }
            notifyPropertyChanged(45);
            b0();
            return true;
        }
        if (233 == i10) {
            this.f72921f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72979n0 |= 32;
            }
            notifyPropertyChanged(BR.isItemSelected);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f72918c0 = collectionItemView;
            synchronized (this) {
                this.f72979n0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72919d0 = (R0) obj;
        synchronized (this) {
            this.f72979n0 |= 64;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0052 A[PHI: r2
      0x0052: PHI (r2v25 long) = (r2v0 long), (r2v27 long) binds: [B:9:0x002f, B:21:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String[] imageUrls;
        String title;
        long j11;
        int i10;
        int i11;
        boolean z10;
        CollectionItemView collectionItemView;
        boolean z11;
        String str;
        int I10;
        boolean zIsExplicit;
        synchronized (this) {
            j10 = this.f72979n0;
            this.f72979n0 = 0L;
        }
        boolean z12 = this.f72922g0;
        boolean z13 = this.f72923h0;
        int i12 = this.f72920e0;
        InterfaceC6171w0 interfaceC6171w0 = this.f72924i0;
        boolean z14 = this.f72921f0;
        CollectionItemView collectionItemView2 = this.f72918c0;
        R0 r10 = this.f72919d0;
        String imageUrl = null;
        float imageAspectRatio = 0.0f;
        if ((8191 & j10) != 0) {
            long j12 = j10 & 6145;
            if (j12 == 0) {
                i10 = 0;
            } else {
                boolean z15 = (collectionItemView2 != null ? collectionItemView2.getSubTitle() : null) == null;
                if (j12 != 0) {
                    j10 |= z15 ? 16384L : 8192L;
                }
                if (z15) {
                    i10 = 8;
                } else {
                    i10 = 0;
                }
            }
            if ((j10 & 4097) != 0) {
                I10 = I8.I(collectionItemView2);
                if (collectionItemView2 != null) {
                    imageAspectRatio = collectionItemView2.getImageAspectRatio();
                }
            } else {
                I10 = 0;
            }
            if ((j10 & 5633) == 0 || collectionItemView2 == null) {
                title = null;
                zIsExplicit = false;
            } else {
                zIsExplicit = collectionItemView2.isExplicit();
                title = collectionItemView2.getTitle();
            }
            if ((j10 & 4481) == 0 || collectionItemView2 == null) {
                imageUrls = null;
            } else {
                imageUrl = collectionItemView2.getImageUrl();
                imageUrls = collectionItemView2.getImageUrls();
            }
            i11 = I10;
            z10 = zIsExplicit;
            j11 = 4481;
        } else {
            imageUrls = null;
            title = null;
            j11 = 4481;
            i10 = 0;
            i11 = 0;
            z10 = false;
        }
        if ((j10 & 4097) != 0) {
            this.f72914Y.setAspectRatio(imageAspectRatio);
            this.f72924i0.p().m(this.f72975j0, collectionItemView2);
            this.f72924i0.p().d(this.f72975j0, collectionItemView2, false);
            this.f72917b0.setMaxLines(i11);
            G0.w(this.f72917b0, collectionItemView2);
            this.f72924i0.p().s(this.f72917b0, collectionItemView2);
            G0.t(this.f72917b0, collectionItemView2);
        }
        if ((j10 & j11) != 0) {
            z11 = z10;
            collectionItemView = collectionItemView2;
            G0.m(this.f72924i0, this.f72914Y, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
        } else {
            collectionItemView = collectionItemView2;
            z11 = z10;
        }
        if ((j10 & 4096) != 0) {
            this.f72915Z.setOnClickListener(this.f72976k0);
            this.f72916a0.setOnClickListener(this.f72977l0);
            this.f72916a0.setOnLongClickListener(this.f72978m0);
        }
        if ((j10 & 4223) != 0) {
            AbstractC3407a.a(this.f72915Z, collectionItemView, interfaceC6171w0, r10, z12, z13, z14, i12, false, false, false);
        }
        if ((j10 & 6145) != 0) {
            this.f72975j0.setVisibility(i10);
        }
        if ((j10 & 4609) != 0) {
            str = title;
            e.a(this.f72917b0, str);
        } else {
            str = title;
        }
        if ((j10 & 5633) != 0) {
            T1.b(this.f72917b0, z11, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72979n0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72979n0 = 4096L;
        }
        b0();
    }
}
