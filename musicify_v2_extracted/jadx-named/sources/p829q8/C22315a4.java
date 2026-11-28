package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.a4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22315a4 extends AbstractC22330b1 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: a0 */
    public final LinearLayout f73519a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomImageView f73520b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f73521c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f73522d0;

    /* JADX INFO: renamed from: e0 */
    public final CustomTextView f73523e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f73524f0;

    /* JADX INFO: renamed from: g0 */
    public final ViewOnLongClickListenerC6670c f73525g0;

    /* JADX INFO: renamed from: h0 */
    public long f73526h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22315a4(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
        this.f73526h0 = -1L;
        m11689k(InterfaceC22696w0.class);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f73519a0 = linearLayout;
        linearLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f73520b0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f73521c0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        this.f73522d0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[4];
        this.f73523e0 = customTextView3;
        customTextView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73524f0 = new ViewOnClickListenerC6669b(this, 1);
        this.f73525g0 = new ViewOnLongClickListenerC6670c(this, 2);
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
                this.f73526h0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73526h0 |= 8;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f73526h0 |= 16;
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
        if (336 == i10) {
            this.f73594Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73526h0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f73592X = collectionItemView;
            synchronized (this) {
                this.f73526h0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f73593Y = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f73526h0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0145  */
    /* JADX WARN: Code duplicated, block: B:105:0x017c  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x0101  */
    /* JADX WARN: Code duplicated, block: B:95:0x0109  */
    /* JADX WARN: Code duplicated, block: B:98:0x011d  */
    /* JADX WARN: Code duplicated, block: B:99:0x013b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        int i10;
        boolean z10;
        boolean z11;
        int contentType;
        EnumC12444i0 enumC12444i0;
        long j12;
        boolean z12;
        long j13;
        int i11;
        String str;
        int i12;
        long j14;
        synchronized (this) {
            j10 = this.f73526h0;
            j11 = 0;
            this.f73526h0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73592X;
        long j15 = 41;
        String imageUrl = null;
        boolean z13 = true;
        float imageAspectRatio = 0.0f;
        if ((57 & j10) != 0) {
            long j16 = j10 & 33;
            if (j16 != 0 && collectionItemView != null) {
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
            String title = ((j10 & 49) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            if ((j10 & 41) != 0) {
                if (collectionItemView != null) {
                    imageUrl = collectionItemView.getImageUrl();
                    contentType = collectionItemView.getContentType();
                } else {
                    contentType = 0;
                }
                j11 = 0;
                if (j16 != 0) {
                    z10 = contentType == 33;
                    z11 = contentType == 30;
                    if (j16 != 0) {
                        j10 |= z10 ? 8192L : 4096L;
                    }
                    if ((j10 & 33) != 0) {
                        j10 |= z11 ? 32768L : 16384L;
                    }
                    i10 = z11 ? 0 : 8;
                } else {
                    i10 = 0;
                    z10 = false;
                    z11 = false;
                }
                boolean z14 = contentType == 6;
                if ((j10 & 41) != 0) {
                    j10 |= z14 ? 2048L : 1024L;
                }
                enumC12444i0 = z14 ? EnumC12444i0.CIRCLE : EnumC12444i0.SQUARE;
                j15 = 41;
                imageUrl = imageUrl;
                imageUrl = title;
                z13 = true;
            } else {
                i10 = 0;
                z10 = false;
                z11 = false;
                contentType = 0;
                imageUrl = title;
            }
            j12 = j10 & 33;
            if (j12 != j11) {
                if (z10) {
                    z11 = z13;
                }
                if (j12 != j11) {
                    if (z11) {
                        j10 |= 128;
                    } else {
                        j10 |= 64;
                    }
                }
            } else {
                z11 = false;
            }
            if ((j10 & 64) == j11 && contentType == 9) {
                z12 = z13;
            } else {
                z12 = false;
            }
            j13 = j10 & 33;
            if (j13 != j11) {
                if (z11) {
                    z12 = z13;
                }
                if (j13 != j11) {
                    if (z12) {
                        j14 = 512;
                    } else {
                        j14 = 256;
                    }
                    j10 |= j14;
                }
                if (z12) {
                    i12 = 8;
                } else {
                    i12 = 0;
                }
                i11 = i12;
            } else {
                i11 = 0;
            }
            if ((32 & j10) != j11) {
                this.f73519a0.setOnClickListener(this.f73524f0);
                this.f73519a0.setOnLongClickListener(this.f73525g0);
            }
            if ((j10 & j15) != j11) {
                str = imageUrl;
                C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73520b0, imageUrl, collectionItemView, null, enumC12444i0, null, null, null, 0.0f, null);
            } else {
                str = imageUrl;
            }
            if ((j10 & 33) != j11) {
                this.f31023k.mo11711p().mo16512v(this.f73520b0, imageAspectRatio, collectionItemView);
                this.f73522d0.setVisibility(i11);
                this.f31023k.mo11711p().mo18848d(this.f73522d0, collectionItemView, false);
                this.f73523e0.setVisibility(i10);
                this.f31023k.mo11711p().m28826E(this.f73523e0, collectionItemView);
                C21972G0.m28606D(this.f73523e0, collectionItemView);
            }
            if ((j10 & 49) != j11) {
                C2177e.m3548a(this.f73521c0, str);
            }
        }
        i10 = 0;
        z10 = false;
        z11 = false;
        contentType = 0;
        enumC12444i0 = imageUrl;
        j12 = j10 & 33;
        if (j12 != j11) {
            if (z10) {
                z11 = z13;
            }
            if (j12 != j11) {
                if (z11) {
                    j10 |= 128;
                } else {
                    j10 |= 64;
                }
            }
        } else {
            z11 = false;
        }
        if ((j10 & 64) == j11) {
            z12 = false;
        } else {
            z12 = false;
        }
        j13 = j10 & 33;
        if (j13 != j11) {
            if (z11) {
                z12 = z13;
            }
            if (j13 != j11) {
                if (z12) {
                    j14 = 512;
                } else {
                    j14 = 256;
                }
                j10 |= j14;
            }
            if (z12) {
                i12 = 8;
            } else {
                i12 = 0;
            }
            i11 = i12;
        } else {
            i11 = 0;
        }
        if ((32 & j10) != j11) {
            this.f73519a0.setOnClickListener(this.f73524f0);
            this.f73519a0.setOnLongClickListener(this.f73525g0);
        }
        if ((j10 & j15) != j11) {
            str = imageUrl;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73520b0, imageUrl, collectionItemView, null, enumC12444i0, null, null, null, 0.0f, null);
        } else {
            str = imageUrl;
        }
        if ((j10 & 33) != j11) {
            this.f31023k.mo11711p().mo16512v(this.f73520b0, imageAspectRatio, collectionItemView);
            this.f73522d0.setVisibility(i11);
            this.f31023k.mo11711p().mo18848d(this.f73522d0, collectionItemView, false);
            this.f73523e0.setVisibility(i10);
            this.f31023k.mo11711p().m28826E(this.f73523e0, collectionItemView);
            C21972G0.m28606D(this.f73523e0, collectionItemView);
        }
        if ((j10 & 49) != j11) {
            C2177e.m3548a(this.f73521c0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73526h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73526h0 = 32L;
        }
        m11684b0();
    }
}
