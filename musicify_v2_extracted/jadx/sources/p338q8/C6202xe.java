package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.AbstractC3407a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.f1;

/* JADX INFO: renamed from: q8.xe, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6202xe extends AbstractC6185we implements c.a, b.a {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final SparseIntArray f73882r0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final LinearLayout f73883k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final RelativeLayout f73884l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final CustomTextView f73885m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final c f73886n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final b f73887o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final b f73888p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f73889q0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73882r0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 10);
        sparseIntArray.put(R.id.title_area, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6202xe(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 12, null, f73882r0);
        View view2 = (View) objArrC[10];
        ContentArtDancingBarView contentArtDancingBarView = (ContentArtDancingBarView) objArrC[3];
        ImageView imageView = (ImageView) objArrC[1];
        CustomImageView customImageView = (CustomImageView) objArrC[2];
        TrackActionButton trackActionButton = (TrackActionButton) objArrC[8];
        ImageView imageView2 = (ImageView) objArrC[9];
        CustomTextView customTextView = (CustomTextView) objArrC[5];
        CustomTextView customTextView2 = (CustomTextView) objArrC[7];
        super(fVar, view, view2, contentArtDancingBarView, imageView, customImageView, trackActionButton, imageView2, customTextView, customTextView2);
        this.f73889q0 = -1L;
        k(InterfaceC6171w0.class);
        this.f73798Y.setTag(null);
        this.f73799Z.setTag(null);
        this.f73800a0.setTag(null);
        this.f73801b0.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f73883k0 = linearLayout;
        linearLayout.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrC[4];
        this.f73884l0 = relativeLayout;
        relativeLayout.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrC[6];
        this.f73885m0 = customTextView3;
        customTextView3.setTag(null);
        this.f73802c0.setTag(null);
        this.f73803d0.setTag(null);
        this.f73804e0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73886n0 = new c(this, 2);
        this.f73887o0 = new b(this, 1);
        this.f73888p0 = new b(this, 3);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73889q0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73889q0 |= 32;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73889q0 |= 64;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f73889q0 |= 128;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f73806g0;
            int i11 = this.f73807h0;
            CollectionItemView collectionItemView = this.f73805f0;
            if (r10 != null) {
                r10.z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        R0 r11 = this.f73806g0;
        int i12 = this.f73807h0;
        CollectionItemView collectionItemView2 = this.f73805f0;
        if (r11 != null) {
            r11.s(i12, view, collectionItemView2);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f73806g0;
        int i10 = this.f73807h0;
        CollectionItemView collectionItemView = this.f73805f0;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f73808i0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73889q0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f73807h0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73889q0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (240 == i10) {
            this.f73809j0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73889q0 |= 8;
            }
            notifyPropertyChanged(240);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f73805f0 = collectionItemView;
            synchronized (this) {
                this.f73889q0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f73806g0 = (R0) obj;
        synchronized (this) {
            this.f73889q0 |= 16;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0049 A[PHI: r2
      0x0049: PHI (r2v2 long) = (r2v1 long), (r2v9 long) binds: [B:15:0x0036, B:21:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        long j11;
        long j12;
        int i11;
        int positionInPlaylist;
        boolean zIsExplicit;
        int i12;
        String str;
        int I10;
        String title;
        int likeState;
        synchronized (this) {
            j10 = this.f73889q0;
            this.f73889q0 = 0L;
        }
        boolean z10 = this.f73808i0;
        boolean z11 = this.f73809j0;
        CollectionItemView collectionItemView = this.f73805f0;
        R0 r10 = this.f73806g0;
        long j13 = j10 & 256;
        if (j13 != 0 && j13 != 0) {
            j10 |= f1.j(this.f30564d.getContext()) ? 4096L : 2048L;
        }
        long j14 = j10 & 264;
        if (j14 == 0) {
            i10 = 0;
        } else {
            if (j14 != 0) {
                j10 |= z11 ? 16384L : 8192L;
            }
            if (z11) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        String imageUrl = null;
        if ((499 & j10) != 0) {
            long j15 = j10 & 257;
            if (j15 != 0) {
                I10 = I8.I(collectionItemView);
                if (collectionItemView != null) {
                    likeState = collectionItemView.getLikeState();
                    positionInPlaylist = collectionItemView.getPositionInPlaylist();
                    j11 = 0;
                } else {
                    j11 = 0;
                    likeState = 0;
                    positionInPlaylist = 0;
                }
                j12 = 264;
                boolean z12 = likeState == 2;
                if (j15 != 0) {
                    j10 |= z12 ? 1024L : 512L;
                }
                i11 = z12 ? 0 : 4;
            } else {
                j11 = 0;
                j12 = 264;
                i11 = 0;
                positionInPlaylist = 0;
                I10 = 0;
            }
            if ((j10 & 449) == j11 || collectionItemView == null) {
                zIsExplicit = false;
                title = null;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            if ((j10 & 289) != j11 && collectionItemView != null) {
                imageUrl = collectionItemView.getImageUrl();
            }
            str = imageUrl;
            imageUrl = title;
            i12 = I10;
        } else {
            j11 = 0;
            j12 = 264;
            i11 = 0;
            positionInPlaylist = 0;
            zIsExplicit = false;
            i12 = 0;
            str = null;
        }
        if ((j10 & j12) != j11) {
            this.f73798Y.setVisibility(i10);
            this.f73798Y.setPlaying(z11);
        }
        if ((j10 & 257) != j11) {
            this.f73799Z.setVisibility(i11);
            this.f73885m0.setMaxLines(i12);
            G0.w(this.f73885m0, collectionItemView);
            G0.t(this.f73885m0, collectionItemView);
            G0.t(this.f73803d0, collectionItemView);
            this.f30570k.p().j(this.f73803d0, positionInPlaylist);
            this.f30570k.p().H(this.f73804e0, collectionItemView);
            G0.t(this.f73804e0, collectionItemView);
            this.f30570k.p().d(this.f73804e0, collectionItemView, false);
        }
        if ((j10 & 289) != j11) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f73800a0, str, null, null, null, null, null, null, 0.0f, null);
        }
        if ((275 & j10) != j11) {
            AbstractC3407a.a(this.f73801b0, collectionItemView, null, r10, z10, false, false, 0, false, false, false);
        }
        if ((j10 & 256) != j11) {
            this.f73883k0.setOnClickListener(this.f73887o0);
            this.f73883k0.setOnLongClickListener(this.f73886n0);
            I2.f.d(this.f73884l0, f1.j(this.f30564d.getContext()) ? 0 : (int) this.f73884l0.getResources().getDimension(R.dimen.top_chart_right_margin));
            this.f73802c0.setOnClickListener(this.f73888p0);
        }
        if ((321 & j10) != j11) {
            e.a(this.f73885m0, imageUrl);
        }
        if ((j10 & 449) != j11) {
            T1.b(this.f73885m0, zIsExplicit, imageUrl);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73889q0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73889q0 = 256L;
        }
        b0();
    }
}
