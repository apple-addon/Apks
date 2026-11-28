package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.a4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5803a4 extends AbstractC5817b1 implements b.a, c.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final LinearLayout f71811a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomImageView f71812b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f71813c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomTextView f71814d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomTextView f71815e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f71816f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final c f71817g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71818h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5803a4(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, null);
        this.f71818h0 = -1L;
        k(InterfaceC6171w0.class);
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f71811a0 = linearLayout;
        linearLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        this.f71812b0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f71813c0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        this.f71814d0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrC[4];
        this.f71815e0 = customTextView3;
        customTextView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71816f0 = new b(this, 1);
        this.f71817g0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71818h0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71818h0 |= 8;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f71818h0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f71885Y;
        int i11 = this.f71886Z;
        CollectionItemView collectionItemView = this.f71884X;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f71885Y;
        int i10 = this.f71886Z;
        CollectionItemView collectionItemView = this.f71884X;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f71886Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71818h0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f71884X = collectionItemView;
            synchronized (this) {
                this.f71818h0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f71885Y = (R0) obj;
        synchronized (this) {
            this.f71818h0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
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
    public final void l() {
        long j10;
        long j11;
        int i10;
        boolean z10;
        boolean z11;
        int contentType;
        EnumC3607i0 enumC3607i0;
        long j12;
        boolean z12;
        long j13;
        int i11;
        String str;
        int i12;
        long j14;
        synchronized (this) {
            j10 = this.f71818h0;
            j11 = 0;
            this.f71818h0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71884X;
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
                enumC3607i0 = z14 ? EnumC3607i0.CIRCLE : EnumC3607i0.SQUARE;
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
                this.f71811a0.setOnClickListener(this.f71816f0);
                this.f71811a0.setOnLongClickListener(this.f71817g0);
            }
            if ((j10 & j15) != j11) {
                str = imageUrl;
                G0.m((InterfaceC6171w0) this.f30570k, this.f71812b0, imageUrl, collectionItemView, null, enumC3607i0, null, null, null, 0.0f, null);
            } else {
                str = imageUrl;
            }
            if ((j10 & 33) != j11) {
                this.f30570k.p().v(this.f71812b0, imageAspectRatio, collectionItemView);
                this.f71814d0.setVisibility(i11);
                this.f30570k.p().d(this.f71814d0, collectionItemView, false);
                this.f71815e0.setVisibility(i10);
                this.f30570k.p().E(this.f71815e0, collectionItemView);
                G0.D(this.f71815e0, collectionItemView);
            }
            if ((j10 & 49) != j11) {
                e.a(this.f71813c0, str);
            }
        }
        i10 = 0;
        z10 = false;
        z11 = false;
        contentType = 0;
        enumC3607i0 = imageUrl;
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
            this.f71811a0.setOnClickListener(this.f71816f0);
            this.f71811a0.setOnLongClickListener(this.f71817g0);
        }
        if ((j10 & j15) != j11) {
            str = imageUrl;
            G0.m((InterfaceC6171w0) this.f30570k, this.f71812b0, imageUrl, collectionItemView, null, enumC3607i0, null, null, null, 0.0f, null);
        } else {
            str = imageUrl;
        }
        if ((j10 & 33) != j11) {
            this.f30570k.p().v(this.f71812b0, imageAspectRatio, collectionItemView);
            this.f71814d0.setVisibility(i11);
            this.f30570k.p().d(this.f71814d0, collectionItemView, false);
            this.f71815e0.setVisibility(i10);
            this.f30570k.p().E(this.f71815e0, collectionItemView);
            G0.D(this.f71815e0, collectionItemView);
        }
        if ((j10 & 49) != j11) {
            e.a(this.f71813c0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71818h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71818h0 = 32L;
        }
        b0();
    }
}
