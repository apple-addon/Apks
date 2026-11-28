package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.n6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22549n6 extends AbstractC22532m6 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f74751f0;

    /* JADX INFO: renamed from: g0 */
    public long f74752g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22549n6(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(interfaceC8877f, view, (CustomTextView) objArrM11671C[3], (ImageView) objArrM11671C[2], (RelativeLayout) objArrM11671C[0], (AutosizeTextView) objArrM11671C[1]);
        this.f74752g0 = -1L;
        this.f74655X.setTag(null);
        this.f74656Y.setTag(null);
        this.f74657Z.setTag(null);
        this.f74658a0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74751f0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f74752g0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f74752g0 |= 16;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f74752g0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        C11931r c11931r = this.f74661d0;
        CollectionItemView collectionItemView = this.f74659b0;
        if (c11931r != null) {
            c11931r.mo15846s(0, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 == i10) {
            mo28982o0((CollectionItemView) obj);
            return true;
        }
        if (168 == i10) {
            mo28984q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (95 == i10) {
            mo28983p0((C11931r) obj);
            return true;
        }
        if (359 != i10) {
            return false;
        }
        mo28985r0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:38:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087 A[PHI: r2
      0x0087: PHI (r2v3 long) = (r2v2 long), (r2v9 long) binds: [B:36:0x0074, B:42:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0090  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String title;
        String description;
        boolean z10;
        long j11;
        long j12;
        int i10;
        long j13;
        Spanned spannedFromHtml;
        boolean z11;
        long j14;
        boolean z12;
        long j15;
        long j16;
        synchronized (this) {
            j10 = this.f74752g0;
            this.f74752g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f74659b0;
        boolean z13 = this.f74662e0;
        boolean z14 = this.f74660c0;
        int i11 = 0;
        if ((113 & j10) != 0) {
            title = ((j10 & 81) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            long j17 = j10 & 97;
            if (j17 != 0) {
                description = collectionItemView != null ? collectionItemView.getDescription() : null;
                z10 = description == null;
                if (j17 != 0) {
                    j10 |= z10 ? 256L : 128L;
                }
            } else {
                description = null;
            }
            j11 = j10 & 67;
            if (j11 != 0 && j11 != 0) {
                if (z13) {
                    j10 |= 4096;
                } else {
                    j10 |= 2048;
                }
            }
            j12 = j10 & 72;
            if (j12 == 0) {
                i10 = 0;
            } else {
                if (j12 != 0) {
                    if (z14) {
                        j16 = 16384;
                    } else {
                        j16 = 8192;
                    }
                    j10 |= j16;
                }
                if (z14) {
                    i10 = 8;
                } else {
                    i10 = 0;
                }
            }
            if ((j10 & 97) != 0) {
                if (z10) {
                    description = "";
                }
                spannedFromHtml = Html.fromHtml(description);
                j13 = 0;
            } else {
                j13 = 0;
                spannedFromHtml = null;
            }
            if ((j10 & 2048) == j13) {
                z11 = false;
            } else {
                if ((collectionItemView != null ? collectionItemView.getShortDescription() : null) == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            j14 = j10 & 67;
            if (j14 != j13) {
                z12 = z13 ? true : z11;
                if (j14 != j13) {
                    if (z12) {
                        j15 = 1024;
                    } else {
                        j15 = 512;
                    }
                    j10 |= j15;
                }
                if (z12) {
                    i11 = 8;
                }
            }
            if ((j10 & 97) != j13) {
                C2177e.m3548a(this.f74655X, spannedFromHtml);
            }
            if ((j10 & 67) != j13) {
                this.f74655X.setVisibility(i11);
            }
            if ((64 & j10) != j13) {
                this.f74656Y.setOnClickListener(this.f74751f0);
            }
            if ((j10 & 72) != j13) {
                this.f74656Y.setVisibility(i10);
            }
            if ((j10 & 81) != j13) {
                C2177e.m3548a(this.f74658a0, title);
            }
        }
        title = null;
        description = null;
        z10 = false;
        j11 = j10 & 67;
        if (j11 != 0) {
            if (z13) {
                j10 |= 4096;
            } else {
                j10 |= 2048;
            }
        }
        j12 = j10 & 72;
        if (j12 == 0) {
            i10 = 0;
        } else {
            if (j12 != 0) {
                if (z14) {
                    j16 = 16384;
                } else {
                    j16 = 8192;
                }
                j10 |= j16;
            }
            if (z14) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        if ((j10 & 97) != 0) {
            if (z10) {
                description = "";
            }
            spannedFromHtml = Html.fromHtml(description);
            j13 = 0;
        } else {
            j13 = 0;
            spannedFromHtml = null;
        }
        if ((j10 & 2048) == j13) {
            z11 = false;
        } else {
            if ((collectionItemView != null ? collectionItemView.getShortDescription() : null) == null) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        j14 = j10 & 67;
        if (j14 != j13) {
            if (z13) {
            }
            if (j14 != j13) {
                if (z12) {
                    j15 = 1024;
                } else {
                    j15 = 512;
                }
                j10 |= j15;
            }
            if (z12) {
                i11 = 8;
            }
        }
        if ((j10 & 97) != j13) {
            C2177e.m3548a(this.f74655X, spannedFromHtml);
        }
        if ((j10 & 67) != j13) {
            this.f74655X.setVisibility(i11);
        }
        if ((64 & j10) != j13) {
            this.f74656Y.setOnClickListener(this.f74751f0);
        }
        if ((j10 & 72) != j13) {
            this.f74656Y.setVisibility(i10);
        }
        if ((j10 & 81) != j13) {
            C2177e.m3548a(this.f74658a0, title);
        }
    }

    @Override // p829q8.AbstractC22532m6
    /* JADX INFO: renamed from: o0 */
    public final void mo28982o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f74659b0 = collectionItemView;
        synchronized (this) {
            this.f74752g0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22532m6
    /* JADX INFO: renamed from: p0 */
    public final void mo28983p0(C11931r c11931r) {
        this.f74661d0 = c11931r;
        synchronized (this) {
            this.f74752g0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22532m6
    /* JADX INFO: renamed from: q0 */
    public final void mo28984q0(boolean z10) {
        this.f74662e0 = z10;
        synchronized (this) {
            this.f74752g0 |= 2;
        }
        notifyPropertyChanged(C13449BR.hideDescription);
        m11684b0();
    }

    @Override // p829q8.AbstractC22532m6
    /* JADX INFO: renamed from: r0 */
    public final void mo28985r0(boolean z10) {
        this.f74660c0 = z10;
        synchronized (this) {
            this.f74752g0 |= 8;
        }
        notifyPropertyChanged(C13449BR.removeThreeDotsIcon);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74752g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74752g0 = 64L;
        }
        m11684b0();
    }
}
