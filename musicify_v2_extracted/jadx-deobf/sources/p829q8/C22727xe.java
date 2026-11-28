package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.AbstractC11598a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15557f1;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.xe */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22727xe extends AbstractC22710we implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: r0 */
    public static final SparseIntArray f75590r0;

    /* JADX INFO: renamed from: k0 */
    public final LinearLayout f75591k0;

    /* JADX INFO: renamed from: l0 */
    public final RelativeLayout f75592l0;

    /* JADX INFO: renamed from: m0 */
    public final CustomTextView f75593m0;

    /* JADX INFO: renamed from: n0 */
    public final ViewOnLongClickListenerC6670c f75594n0;

    /* JADX INFO: renamed from: o0 */
    public final ViewOnClickListenerC6669b f75595o0;

    /* JADX INFO: renamed from: p0 */
    public final ViewOnClickListenerC6669b f75596p0;

    /* JADX INFO: renamed from: q0 */
    public long f75597q0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75590r0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 10);
        sparseIntArray.put(R.id.title_area, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22727xe(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 12, null, f75590r0);
        View view2 = (View) objArrM11671C[10];
        ContentArtDancingBarView contentArtDancingBarView = (ContentArtDancingBarView) objArrM11671C[3];
        ImageView imageView = (ImageView) objArrM11671C[1];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        TrackActionButton trackActionButton = (TrackActionButton) objArrM11671C[8];
        ImageView imageView2 = (ImageView) objArrM11671C[9];
        CustomTextView customTextView = (CustomTextView) objArrM11671C[5];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[7];
        super(interfaceC8877f, view, view2, contentArtDancingBarView, imageView, customImageView, trackActionButton, imageView2, customTextView, customTextView2);
        this.f75597q0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f75506Y.setTag(null);
        this.f75507Z.setTag(null);
        this.f75508a0.setTag(null);
        this.f75509b0.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f75591k0 = linearLayout;
        linearLayout.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[4];
        this.f75592l0 = relativeLayout;
        relativeLayout.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[6];
        this.f75593m0 = customTextView3;
        customTextView3.setTag(null);
        this.f75510c0.setTag(null);
        this.f75511d0.setTag(null);
        this.f75512e0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f75594n0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f75595o0 = new ViewOnClickListenerC6669b(this, 1);
        this.f75596p0 = new ViewOnClickListenerC6669b(this, 3);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f75597q0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f75597q0 |= 32;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f75597q0 |= 64;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f75597q0 |= 128;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f75514g0;
            int i11 = this.f75515h0;
            CollectionItemView collectionItemView = this.f75513f0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f75514g0;
        int i12 = this.f75515h0;
        CollectionItemView collectionItemView2 = this.f75513f0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo15846s(i12, view, collectionItemView2);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f75514g0;
        int i10 = this.f75515h0;
        CollectionItemView collectionItemView = this.f75513f0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f75516i0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75597q0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f75515h0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f75597q0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (240 == i10) {
            this.f75517j0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75597q0 |= 8;
            }
            notifyPropertyChanged(240);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f75513f0 = collectionItemView;
            synchronized (this) {
                this.f75597q0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f75514g0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f75597q0 |= 16;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0049 A[PHI: r2
      0x0049: PHI (r2v2 long) = (r2v1 long), (r2v9 long) binds: [B:15:0x0036, B:21:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        long j11;
        long j12;
        int i11;
        int positionInPlaylist;
        boolean zIsExplicit;
        int i12;
        String str;
        int iM28653I;
        String title;
        int likeState;
        synchronized (this) {
            j10 = this.f75597q0;
            this.f75597q0 = 0L;
        }
        boolean z10 = this.f75516i0;
        boolean z11 = this.f75517j0;
        CollectionItemView collectionItemView = this.f75513f0;
        InterfaceC11571R0 interfaceC11571R0 = this.f75514g0;
        long j13 = j10 & 256;
        if (j13 != 0 && j13 != 0) {
            j10 |= C15557f1.m19406j(this.f31017d.getContext()) ? 4096L : 2048L;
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
                iM28653I = C22014I8.m28653I(collectionItemView);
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
                iM28653I = 0;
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
            i12 = iM28653I;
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
            this.f75506Y.setVisibility(i10);
            this.f75506Y.setPlaying(z11);
        }
        if ((j10 & 257) != j11) {
            this.f75507Z.setVisibility(i11);
            this.f75593m0.setMaxLines(i12);
            C21972G0.m28632w(this.f75593m0, collectionItemView);
            C21972G0.m28629t(this.f75593m0, collectionItemView);
            C21972G0.m28629t(this.f75511d0, collectionItemView);
            this.f31023k.mo11711p().mo15250j(this.f75511d0, positionInPlaylist);
            this.f31023k.mo11711p().m28829H(this.f75512e0, collectionItemView);
            C21972G0.m28629t(this.f75512e0, collectionItemView);
            this.f31023k.mo11711p().mo18848d(this.f75512e0, collectionItemView, false);
        }
        if ((j10 & 289) != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f75508a0, str, null, null, null, null, null, null, 0.0f, null);
        }
        if ((275 & j10) != j11) {
            AbstractC11598a.m15881a(this.f75509b0, collectionItemView, null, interfaceC11571R0, z10, false, false, 0, false, false, false);
        }
        if ((j10 & 256) != j11) {
            this.f75591k0.setOnClickListener(this.f75595o0);
            this.f75591k0.setOnLongClickListener(this.f75594n0);
            C2178f.m3552d(this.f75592l0, C15557f1.m19406j(this.f31017d.getContext()) ? 0 : (int) this.f75592l0.getResources().getDimension(R.dimen.top_chart_right_margin));
            this.f75510c0.setOnClickListener(this.f75596p0);
        }
        if ((321 & j10) != j11) {
            C2177e.m3548a(this.f75593m0, imageUrl);
        }
        if ((j10 & 449) != j11) {
            C22193T1.m28764b(this.f75593m0, zIsExplicit, imageUrl);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75597q0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75597q0 = 256L;
        }
        m11684b0();
    }
}
