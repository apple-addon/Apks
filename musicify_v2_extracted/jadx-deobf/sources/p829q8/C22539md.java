package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.AbstractC11598a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.TrackDownloadButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.md */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22539md extends AbstractC22522ld implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: o0 */
    public static final SparseIntArray f74682o0;

    /* JADX INFO: renamed from: j0 */
    public final CustomTextView f74683j0;

    /* JADX INFO: renamed from: k0 */
    public final ViewOnClickListenerC6669b f74684k0;

    /* JADX INFO: renamed from: l0 */
    public final ViewOnClickListenerC6669b f74685l0;

    /* JADX INFO: renamed from: m0 */
    public final ViewOnLongClickListenerC6670c f74686m0;

    /* JADX INFO: renamed from: n0 */
    public long f74687n0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74682o0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 5);
        sparseIntArray.put(R.id.image_view_container, 6);
        sparseIntArray.put(R.id.text_layout, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22539md(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, f74682o0);
        View view2 = (View) objArrM11671C[5];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        TrackDownloadButton trackDownloadButton = (TrackDownloadButton) objArrM11671C[4];
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        super(interfaceC8877f, view, view2, customImageView, trackDownloadButton, frameLayout, (CustomTextView) objArrM11671C[2]);
        this.f74687n0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f74622Y.setTag(null);
        this.f74623Z.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[3];
        this.f74683j0 = customTextView;
        customTextView.setTag(null);
        this.f74624a0.setTag(null);
        this.f74625b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74684k0 = new ViewOnClickListenerC6669b(this, 3);
        this.f74685l0 = new ViewOnClickListenerC6669b(this, 1);
        this.f74686m0 = new ViewOnLongClickListenerC6670c(this, 2);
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
                this.f74687n0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f74687n0 |= 128;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f74687n0 |= 256;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f74687n0 |= 512;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f74687n0 |= 1024;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f74687n0 |= 2048;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f74627d0;
            int i11 = this.f74628e0;
            CollectionItemView collectionItemView = this.f74626c0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f74627d0;
        CollectionItemView collectionItemView2 = this.f74626c0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo15847t(view, collectionItemView2);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74627d0;
        int i10 = this.f74628e0;
        CollectionItemView collectionItemView = this.f74626c0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f74630g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74687n0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (13 == i10) {
            this.f74631h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74687n0 |= 4;
            }
            notifyPropertyChanged(13);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f74628e0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74687n0 |= 8;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (45 == i10) {
            this.f74632i0 = (InterfaceC22696w0) obj;
            synchronized (this) {
                this.f74687n0 |= 16;
            }
            notifyPropertyChanged(45);
            m11684b0();
            return true;
        }
        if (233 == i10) {
            this.f74629f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74687n0 |= 32;
            }
            notifyPropertyChanged(C13449BR.isItemSelected);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f74626c0 = collectionItemView;
            synchronized (this) {
                this.f74687n0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f74627d0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f74687n0 |= 64;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0052 A[PHI: r2
      0x0052: PHI (r2v25 long) = (r2v0 long), (r2v27 long) binds: [B:9:0x002f, B:21:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
        int iM28653I;
        boolean zIsExplicit;
        synchronized (this) {
            j10 = this.f74687n0;
            this.f74687n0 = 0L;
        }
        boolean z12 = this.f74630g0;
        boolean z13 = this.f74631h0;
        int i12 = this.f74628e0;
        InterfaceC22696w0 interfaceC22696w0 = this.f74632i0;
        boolean z14 = this.f74629f0;
        CollectionItemView collectionItemView2 = this.f74626c0;
        InterfaceC11571R0 interfaceC11571R0 = this.f74627d0;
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
                iM28653I = C22014I8.m28653I(collectionItemView2);
                if (collectionItemView2 != null) {
                    imageAspectRatio = collectionItemView2.getImageAspectRatio();
                }
            } else {
                iM28653I = 0;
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
            i11 = iM28653I;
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
            this.f74622Y.setAspectRatio(imageAspectRatio);
            this.f74632i0.mo11711p().mo24262m(this.f74683j0, collectionItemView2);
            this.f74632i0.mo11711p().mo18848d(this.f74683j0, collectionItemView2, false);
            this.f74625b0.setMaxLines(i11);
            C21972G0.m28632w(this.f74625b0, collectionItemView2);
            this.f74632i0.mo11711p().mo15909s(this.f74625b0, collectionItemView2);
            C21972G0.m28629t(this.f74625b0, collectionItemView2);
        }
        if ((j10 & j11) != 0) {
            z11 = z10;
            collectionItemView = collectionItemView2;
            C21972G0.m28622m(this.f74632i0, this.f74622Y, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
        } else {
            collectionItemView = collectionItemView2;
            z11 = z10;
        }
        if ((j10 & 4096) != 0) {
            this.f74623Z.setOnClickListener(this.f74684k0);
            this.f74624a0.setOnClickListener(this.f74685l0);
            this.f74624a0.setOnLongClickListener(this.f74686m0);
        }
        if ((j10 & 4223) != 0) {
            AbstractC11598a.m15881a(this.f74623Z, collectionItemView, interfaceC22696w0, interfaceC11571R0, z12, z13, z14, i12, false, false, false);
        }
        if ((j10 & 6145) != 0) {
            this.f74683j0.setVisibility(i10);
        }
        if ((j10 & 4609) != 0) {
            str = title;
            C2177e.m3548a(this.f74625b0, str);
        } else {
            str = title;
        }
        if ((j10 & 5633) != 0) {
            C22193T1.m28764b(this.f74625b0, z11, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74687n0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74687n0 = 4096L;
        }
        m11684b0();
    }
}
