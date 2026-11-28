package p829q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.CollectionItemView;
import java.text.DateFormat;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.O5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22113O5 extends AbstractC22330b1 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: a0 */
    public final LinearLayout f72425a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomImageView f72426b0;

    /* JADX INFO: renamed from: c0 */
    public final Monogram f72427c0;

    /* JADX INFO: renamed from: d0 */
    public final ImageView f72428d0;

    /* JADX INFO: renamed from: e0 */
    public final ImageView f72429e0;

    /* JADX INFO: renamed from: f0 */
    public final CustomTextView f72430f0;

    /* JADX INFO: renamed from: g0 */
    public final CustomTextView f72431g0;

    /* JADX INFO: renamed from: h0 */
    public final CustomTextView f72432h0;

    /* JADX INFO: renamed from: i0 */
    public final ViewOnClickListenerC6669b f72433i0;

    /* JADX INFO: renamed from: j0 */
    public final ViewOnLongClickListenerC6670c f72434j0;

    /* JADX INFO: renamed from: k0 */
    public long f72435k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22113O5(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, null);
        this.f72435k0 = -1L;
        m11689k(InterfaceC22696w0.class);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f72425a0 = linearLayout;
        linearLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f72426b0 = customImageView;
        customImageView.setTag(null);
        Monogram monogram = (Monogram) objArrM11671C[2];
        this.f72427c0 = monogram;
        monogram.setTag(null);
        ImageView imageView = (ImageView) objArrM11671C[3];
        this.f72428d0 = imageView;
        imageView.setTag(null);
        ImageView imageView2 = (ImageView) objArrM11671C[4];
        this.f72429e0 = imageView2;
        imageView2.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[5];
        this.f72430f0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[6];
        this.f72431g0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[7];
        this.f72432h0 = customTextView3;
        customTextView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72433i0 = new ViewOnClickListenerC6669b(this, 1);
        this.f72434j0 = new ViewOnLongClickListenerC6670c(this, 2);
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
                this.f72435k0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72435k0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72435k0 |= 16;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f72435k0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73593Y;
        int i11 = this.f73594Z;
        CollectionItemView collectionItemView = this.f73592X;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73593Y;
        int i10 = this.f73594Z;
        CollectionItemView collectionItemView = this.f73592X;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f73592X = collectionItemView;
            synchronized (this) {
                this.f72435k0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f73594Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72435k0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f73593Y = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f72435k0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0196 A[PHI: r2
      0x0196: PHI (r2v2 long) = (r2v1 long), (r2v8 long) binds: [B:104:0x017e, B:113:0x0191] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x0118  */
    /* JADX WARN: Code duplicated, block: B:89:0x011b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0124  */
    /* JADX WARN: Code duplicated, block: B:95:0x013c  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        float f10;
        EnumC12444i0 enumC12444i0;
        String title;
        long j13;
        int i10;
        int i11;
        boolean z10;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z11;
        boolean z12;
        int i16;
        float imageAspectRatio;
        int i17;
        int i18;
        int iM28614e;
        boolean zIsExplicit;
        boolean zM15414p;
        int contentType;
        boolean z13;
        boolean zIsHiddenOnSocialProfile;
        int position;
        synchronized (this) {
            j10 = this.f72435k0;
            this.f72435k0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73592X;
        int i19 = this.f73594Z;
        String imageUrl = null;
        if ((123 & j10) != 0) {
            long j14 = j10 & 65;
            int i20 = 2;
            if (j14 != 0) {
                boolean zM28609G = C21972G0.m28609G(collectionItemView);
                iM28614e = C21972G0.m28614e(collectionItemView);
                if (j14 != 0) {
                    j10 |= zM28609G ? 1048576L : 524288L;
                }
                if (collectionItemView != null) {
                    zIsHiddenOnSocialProfile = collectionItemView.isHiddenOnSocialProfile();
                    position = collectionItemView.getPosition();
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                } else {
                    imageAspectRatio = 0.0f;
                    zIsHiddenOnSocialProfile = false;
                    position = 0;
                }
                if ((j10 & 65) != 0) {
                    j10 |= zIsHiddenOnSocialProfile ? 1024L : 512L;
                }
                i18 = zM28609G ? 0 : 8;
                i10 = zIsHiddenOnSocialProfile ? 0 : 4;
                boolean z14 = position > 0;
                if ((j10 & 65) != 0) {
                    j10 |= z14 ? 256L : 128L;
                }
                i17 = z14 ? 1 : 2;
            } else {
                imageAspectRatio = 0.0f;
                i10 = 0;
                i17 = 0;
                i18 = 0;
                iM28614e = 0;
            }
            if ((j10 & 113) != 0) {
                if (collectionItemView != null) {
                    zIsExplicit = collectionItemView.isExplicit();
                    title = collectionItemView.getTitle();
                } else {
                    title = null;
                    zIsExplicit = false;
                }
                zM15414p = C10746b.m15414p(collectionItemView);
            } else {
                title = null;
                zIsExplicit = false;
                zM15414p = false;
            }
            if ((j10 & 73) != 0) {
                if (collectionItemView != null) {
                    imageUrl = collectionItemView.getImageUrl();
                    contentType = collectionItemView.getContentType();
                } else {
                    contentType = 0;
                }
                j12 = 32768;
                EnumC12444i0 enumC12444i0M16368e = EnumC12444i0.m16368e(collectionItemView);
                long j15 = j10 & 65;
                if (j15 != 0) {
                    boolean z15 = contentType == 11;
                    j11 = 73;
                    boolean z16 = contentType == 6;
                    if (j15 != 0) {
                        j10 |= z15 ? 16384L : 8192L;
                    }
                    if ((j10 & 65) != 0) {
                        j10 |= z16 ? 262144L : 131072L;
                    }
                    i12 = z15 ? 2 : 0;
                    if (!z16) {
                    }
                    if (contentType != 37) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((j10 & j11) != 0) {
                        if (z13) {
                            j10 |= 65536;
                        } else {
                            j10 |= 32768;
                        }
                    }
                    enumC12444i0 = enumC12444i0M16368e;
                    i13 = i20;
                    z11 = zIsExplicit;
                    z12 = zM15414p;
                    z10 = z13;
                    i11 = i17;
                    f10 = imageAspectRatio;
                    i14 = i18;
                    j13 = 65;
                    i15 = iM28614e;
                } else {
                    j11 = 73;
                    i12 = 0;
                }
                i20 = 0;
                if (contentType != 37) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((j10 & j11) != 0) {
                    if (z13) {
                        j10 |= 65536;
                    } else {
                        j10 |= 32768;
                    }
                }
                enumC12444i0 = enumC12444i0M16368e;
                i13 = i20;
                z11 = zIsExplicit;
                z12 = zM15414p;
                z10 = z13;
                i11 = i17;
                f10 = imageAspectRatio;
                i14 = i18;
                j13 = 65;
                i15 = iM28614e;
            } else {
                j11 = 73;
                j12 = 32768;
                i14 = i18;
                j13 = 65;
                i11 = i17;
                enumC12444i0 = null;
                i15 = iM28614e;
                f10 = imageAspectRatio;
                z11 = zIsExplicit;
                z12 = zM15414p;
                z10 = false;
                i12 = 0;
                i13 = 0;
            }
        } else {
            j11 = 73;
            j12 = 32768;
            f10 = 0.0f;
            enumC12444i0 = null;
            title = null;
            j13 = 65;
            i10 = 0;
            i11 = 0;
            z10 = false;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            z11 = false;
            z12 = false;
        }
        boolean z17 = ((j10 & j12) == 0 || imageUrl == null) ? false : true;
        long j16 = j10 & j11;
        if (j16 == 0) {
            i16 = 0;
        } else {
            boolean z18 = z10 ? true : z17;
            if (j16 != 0) {
                j10 |= z18 ? 4096L : 2048L;
            }
            if (z18) {
                i16 = 8;
            } else {
                i16 = 0;
            }
        }
        if ((j10 & 64) != 0) {
            this.f72425a0.setOnClickListener(this.f72433i0);
            this.f72425a0.setOnLongClickListener(this.f72434j0);
        }
        if ((j10 & j13) != 0) {
            this.f72426b0.setAspectRatio(f10);
            this.f72426b0.setBadgeContentItem(collectionItemView);
            this.f72428d0.setVisibility(i10);
            ImageView imageView = this.f72429e0;
            DateFormat dateFormat = C21972G0.f71679a;
            imageView.setImageResource(i15);
            this.f72429e0.setVisibility(i14);
            this.f72430f0.setMaxLines(i11);
            this.f72430f0.setMinLines(i12);
            C21972G0.m28629t(this.f72430f0, collectionItemView);
            C21972G0.m28632w(this.f72430f0, collectionItemView);
            C21972G0.m28606D(this.f72430f0, collectionItemView);
            this.f72431g0.setMinLines(i13);
            C21972G0.m28606D(this.f72431g0, collectionItemView);
            this.f31023k.mo11711p().mo18848d(this.f72431g0, collectionItemView, false);
            this.f31023k.mo11711p().m28826E(this.f72432h0, collectionItemView);
            C21972G0.m28606D(this.f72432h0, collectionItemView);
        }
        if ((j10 & j11) != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f72426b0, imageUrl, collectionItemView, null, enumC12444i0, null, null, null, 0.0f, null);
            this.f72427c0.setVisibility(i16);
        }
        if ((81 & j10) != 0) {
            this.f72427c0.setUserName(title);
            C2177e.m3548a(this.f72430f0, title);
        }
        if ((j10 & 113) != 0) {
            C22193T1.m28763a(this.f72430f0, z11, z12, title);
        }
        if ((j10 & 67) != 0) {
            this.f31023k.mo11711p().mo16523a(i19, this.f72431g0, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72435k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72435k0 = 64L;
        }
        m11684b0();
    }
}
