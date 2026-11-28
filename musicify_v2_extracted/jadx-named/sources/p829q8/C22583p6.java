package p829q8;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.p6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22583p6 extends AbstractC22566o6 {

    /* JADX INFO: renamed from: h0 */
    public static final SparseIntArray f74892h0;

    /* JADX INFO: renamed from: f0 */
    public final RelativeLayout f74893f0;

    /* JADX INFO: renamed from: g0 */
    public long f74894g0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74892h0 = sparseIntArray;
        sparseIntArray.put(R.id.platter_more, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22583p6(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, f74892h0);
        super(interfaceC8877f, view, (FrameLayout) objArrM11671C[0], (AutosizeTextView) objArrM11671C[2], (View) objArrM11671C[4], (CustomTextView) objArrM11671C[3]);
        this.f74894g0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f74822X.setTag(null);
        this.f74823Y.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[1];
        this.f74893f0 = relativeLayout;
        relativeLayout.setTag(null);
        this.f74825a0.setTag(null);
        view.setTag(R.id.dataBinding, this);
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
                this.f74894g0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f74894g0 |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (17 == i10) {
            this.f74827c0 = (String) obj;
            synchronized (this) {
                this.f74894g0 |= 2;
            }
            notifyPropertyChanged(17);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f74826b0 = collectionItemView;
            synchronized (this) {
                this.f74894g0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (390 == i10) {
            this.f74829e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74894g0 |= 4;
            }
            notifyPropertyChanged(C13449BR.showMoreOptionsButton);
            m11684b0();
            return true;
        }
        if (16 != i10) {
            return false;
        }
        this.f74828d0 = (String) obj;
        synchronized (this) {
            this.f74894g0 |= 8;
        }
        notifyPropertyChanged(16);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0139  */
    /* JADX WARN: Code duplicated, block: B:103:0x0149  */
    /* JADX WARN: Code duplicated, block: B:106:0x0159  */
    /* JADX WARN: Code duplicated, block: B:109:0x0165  */
    /* JADX WARN: Code duplicated, block: B:112:0x0177  */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0094  */
    /* JADX WARN: Code duplicated, block: B:48:0x009a  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0101  */
    /* JADX WARN: Code duplicated, block: B:79:0x0106  */
    /* JADX WARN: Code duplicated, block: B:81:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x010e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0112  */
    /* JADX WARN: Code duplicated, block: B:87:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x011d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0123  */
    /* JADX WARN: Code duplicated, block: B:94:0x0128  */
    /* JADX WARN: Code duplicated, block: B:97:0x012f  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        long j11;
        long j12;
        float dimension;
        int i10;
        boolean z13;
        boolean z14;
        long j13;
        int i11;
        long j14;
        int i12;
        boolean z15;
        long j15;
        long j16;
        long j17;
        synchronized (this) {
            j10 = this.f74894g0;
            this.f74894g0 = 0L;
        }
        String str = this.f74827c0;
        CollectionItemView collectionItemView = this.f74826b0;
        boolean z16 = this.f74829e0;
        String str2 = this.f74828d0;
        String title = null;
        int i13 = 0;
        if ((59 & j10) != 0) {
            long j18 = j10 & 41;
            if (j18 != 0) {
                z10 = collectionItemView != null;
                if (j18 != 0) {
                    j10 = z10 ? j10 | 2048 : j10 | 1024;
                }
            } else {
                z10 = false;
            }
            long j19 = j10 & 51;
            if (j19 != 0) {
                title = collectionItemView != null ? collectionItemView.getTitle() : null;
                z11 = title == null;
                z12 = title != null;
                if (j19 != 0) {
                    j10 |= z11 ? 128L : 64L;
                }
                if ((j10 & 51) != 0) {
                    j10 = z12 ? j10 | 512 : j10 | 256;
                }
            } else {
                z11 = false;
            }
            j11 = j10 & 36;
            if (j11 != 0) {
                if (j11 != 0) {
                    if (z16) {
                        j17 = 532480;
                    } else {
                        j17 = 266240;
                    }
                    j10 |= j17;
                }
                if (z16) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
                j12 = 0;
                dimension = this.f74893f0.getResources().getDimension(R.dimen.endMargin);
                if (z16) {
                    dimension -= this.f74893f0.getResources().getDimension(R.dimen.floating_view_elevation);
                }
            } else {
                j12 = 0;
                dimension = 0.0f;
                i10 = 0;
            }
            if ((j10 & 384) != j12 || (256 & j10) == j12 || str == null) {
                z13 = false;
            } else {
                z13 = true;
            }
            if ((j10 & 1024) != j12) {
                z14 = !TextUtils.isEmpty(str2);
            } else {
                z14 = false;
            }
            j13 = j10 & 51;
            if (j13 != j12) {
                if (!z11) {
                    str = title;
                }
                if (z12) {
                    z13 = true;
                }
                if (j13 != j12) {
                    if (z13) {
                        j16 = 32768;
                    } else {
                        j16 = 16384;
                    }
                    j10 |= j16;
                }
                if (z13) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                title = str;
            } else {
                i11 = 0;
            }
            j14 = j10 & 41;
            if (j14 != j12) {
                z15 = z10 ? true : z14;
                if (j14 != j12) {
                    if (z15) {
                        j15 = 131072;
                    } else {
                        j15 = 65536;
                    }
                    j10 |= j15;
                }
                if (!z15) {
                    i13 = 8;
                }
            }
            i12 = i13;
            if ((j10 & 51) != j12) {
                C2177e.m3548a(this.f74823Y, title);
                this.f74893f0.setVisibility(i11);
            }
            if ((j10 & 36) != j12) {
                C21972G0.m28634y(this.f74893f0, dimension);
                this.f74824Z.setVisibility(i10);
            }
            if ((j10 & 41) != j12) {
                this.f74825a0.setVisibility(i12);
            }
            if ((33 & j10) != j12) {
                this.f31023k.mo11711p().mo16511l(this.f74825a0, collectionItemView);
            }
            if ((j10 & 40) != j12) {
                C2177e.m3548a(this.f74825a0, str2);
            }
        }
        z10 = false;
        z11 = false;
        z12 = z11;
        j11 = j10 & 36;
        if (j11 != 0) {
            if (j11 != 0) {
                if (z16) {
                    j17 = 532480;
                } else {
                    j17 = 266240;
                }
                j10 |= j17;
            }
            if (z16) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            j12 = 0;
            dimension = this.f74893f0.getResources().getDimension(R.dimen.endMargin);
            if (z16) {
                dimension -= this.f74893f0.getResources().getDimension(R.dimen.floating_view_elevation);
            }
        } else {
            j12 = 0;
            dimension = 0.0f;
            i10 = 0;
        }
        if ((j10 & 384) != j12) {
            z13 = false;
        } else {
            z13 = false;
        }
        if ((j10 & 1024) != j12) {
            z14 = !TextUtils.isEmpty(str2);
        } else {
            z14 = false;
        }
        j13 = j10 & 51;
        if (j13 != j12) {
            if (!z11) {
                str = title;
            }
            if (z12) {
                z13 = true;
            }
            if (j13 != j12) {
                if (z13) {
                    j16 = 32768;
                } else {
                    j16 = 16384;
                }
                j10 |= j16;
            }
            if (z13) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            title = str;
        } else {
            i11 = 0;
        }
        j14 = j10 & 41;
        if (j14 != j12) {
            if (z10) {
            }
            if (j14 != j12) {
                if (z15) {
                    j15 = 131072;
                } else {
                    j15 = 65536;
                }
                j10 |= j15;
            }
            if (!z15) {
                i13 = 8;
            }
        }
        i12 = i13;
        if ((j10 & 51) != j12) {
            C2177e.m3548a(this.f74823Y, title);
            this.f74893f0.setVisibility(i11);
        }
        if ((j10 & 36) != j12) {
            C21972G0.m28634y(this.f74893f0, dimension);
            this.f74824Z.setVisibility(i10);
        }
        if ((j10 & 41) != j12) {
            this.f74825a0.setVisibility(i12);
        }
        if ((33 & j10) != j12) {
            this.f31023k.mo11711p().mo16511l(this.f74825a0, collectionItemView);
        }
        if ((j10 & 40) != j12) {
            C2177e.m3548a(this.f74825a0, str2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74894g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74894g0 = 32L;
        }
        m11684b0();
    }
}
