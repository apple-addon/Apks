package p829q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.J7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22030J7 extends AbstractC22013I7 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: c0 */
    public final LinearLayout f71972c0;

    /* JADX INFO: renamed from: d0 */
    public final ImageView f71973d0;

    /* JADX INFO: renamed from: e0 */
    public final CustomImageView f71974e0;

    /* JADX INFO: renamed from: f0 */
    public final CustomTextView f71975f0;

    /* JADX INFO: renamed from: g0 */
    public final ViewOnClickListenerC6669b f71976g0;

    /* JADX INFO: renamed from: h0 */
    public final ViewOnLongClickListenerC6670c f71977h0;

    /* JADX INFO: renamed from: i0 */
    public long f71978i0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22030J7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
        super(interfaceC8877f, view, (View) objArrM11671C[4]);
        this.f71978i0 = -1L;
        this.f71862X.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f71972c0 = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArrM11671C[1];
        this.f71973d0 = imageView;
        imageView.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        this.f71974e0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[3];
        this.f71975f0 = customTextView;
        customTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71976g0 = new ViewOnClickListenerC6669b(this, 2);
        this.f71977h0 = new ViewOnLongClickListenerC6670c(this, 1);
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
                this.f71978i0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71978i0 |= 16;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f71978i0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71864Z;
        int i11 = this.f71865a0;
        CollectionItemView collectionItemView = this.f71863Y;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71864Z;
        int i10 = this.f71865a0;
        CollectionItemView collectionItemView = this.f71863Y;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f71865a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71978i0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f71863Y = collectionItemView;
            synchronized (this) {
                this.f71978i0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f71864Z = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f71978i0 |= 4;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f71866b0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f71978i0 |= 8;
        }
        notifyPropertyChanged(C13449BR.hideSeparatorItemAtPosition);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002f A[PHI: r2
      0x002f: PHI (r2v1 long) = (r2v0 long), (r2v12 long) binds: [B:7:0x0019, B:16:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c8 A[PHI: r2
      0x00c8: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:49:0x00b0, B:56:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        long j11;
        String str;
        boolean zM15430a;
        float f10;
        float f11;
        int i11;
        float imageAspectRatio;
        int contentType;
        synchronized (this) {
            j10 = this.f71978i0;
            this.f71978i0 = 0L;
        }
        int i12 = this.f71865a0;
        CollectionItemView collectionItemView = this.f71863Y;
        int i13 = this.f71866b0;
        long j12 = j10 & 74;
        int i14 = 0;
        if (j12 == 0) {
            i10 = 0;
        } else {
            boolean z10 = i12 == i13;
            if (j12 != 0) {
                j10 |= z10 ? 256L : 128L;
            }
            if (z10) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        String imageUrl = null;
        float dimension = 0.0f;
        if ((113 & j10) != 0) {
            String title = ((j10 & 97) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            long j13 = j10 & 65;
            if (j13 != 0) {
                if (collectionItemView != null) {
                    contentType = collectionItemView.getContentType();
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                } else {
                    contentType = 0;
                    imageAspectRatio = 0.0f;
                }
                zM15430a = C10746b.c.m15430a(Integer.valueOf(contentType));
                if (j13 != 0) {
                    j10 |= zM15430a ? 5120L : 2560L;
                }
                j11 = 0;
                if (!zM15430a) {
                    dimension = this.f71972c0.getResources().getDimension(R.dimen.endMargin);
                }
            } else {
                j11 = 0;
                zM15430a = false;
                imageAspectRatio = 0.0f;
            }
            if ((j10 & 81) != j11 && collectionItemView != null) {
                imageUrl = collectionItemView.getImageUrl();
            }
            str = title;
            f10 = dimension;
            f11 = imageAspectRatio;
        } else {
            j11 = 0;
            str = null;
            zM15430a = false;
            f10 = 0.0f;
            f11 = 0.0f;
        }
        long j14 = j10 & 4096;
        if (j14 != j11) {
            boolean zM15414p = C10746b.m15414p(collectionItemView);
            if (j14 != j11) {
                j10 |= zM15414p ? 16384L : 8192L;
            }
            if (zM15414p) {
                i11 = 0;
            } else {
                i11 = 4;
            }
        } else {
            i11 = 0;
        }
        long j15 = 65 & j10;
        if (j15 != j11) {
            i14 = zM15430a ? i11 : 8;
        }
        if ((74 & j10) != j11) {
            this.f71862X.setVisibility(i10);
        }
        if ((64 & j10) != j11) {
            this.f71972c0.setOnLongClickListener(this.f71977h0);
            this.f71972c0.setOnClickListener(this.f71976g0);
        }
        if (j15 != j11) {
            C2178f.m3553e(this.f71972c0, f10);
            this.f71973d0.setVisibility(i14);
            this.f71974e0.setAspectRatio(f11);
        }
        if ((j10 & 81) != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f71974e0, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        }
        if ((j10 & 97) != j11) {
            C2177e.m3548a(this.f71975f0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71978i0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71978i0 = 64L;
        }
        m11684b0();
    }
}
