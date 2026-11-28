package p338q8;

import I2.e;
import U8.b;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.r;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.n6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6025n6 extends AbstractC6008m6 implements b.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f73043f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f73044g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6025n6(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(fVar, view, (CustomTextView) objArrC[3], (ImageView) objArrC[2], (RelativeLayout) objArrC[0], (AutosizeTextView) objArrC[1]);
        this.f73044g0 = -1L;
        this.f72947X.setTag(null);
        this.f72948Y.setTag(null);
        this.f72949Z.setTag(null);
        this.f72950a0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73043f0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73044g0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73044g0 |= 16;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f73044g0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        r rVar = this.f72953d0;
        CollectionItemView collectionItemView = this.f72951b0;
        if (rVar != null) {
            rVar.s(0, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (168 == i10) {
            q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (95 == i10) {
            p0((r) obj);
            return true;
        }
        if (359 != i10) {
            return false;
        }
        r0(((Boolean) obj).booleanValue());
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
    public final void l() {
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
            j10 = this.f73044g0;
            this.f73044g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72951b0;
        boolean z13 = this.f72954e0;
        boolean z14 = this.f72952c0;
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
                e.a(this.f72947X, spannedFromHtml);
            }
            if ((j10 & 67) != j13) {
                this.f72947X.setVisibility(i11);
            }
            if ((64 & j10) != j13) {
                this.f72948Y.setOnClickListener(this.f73043f0);
            }
            if ((j10 & 72) != j13) {
                this.f72948Y.setVisibility(i10);
            }
            if ((j10 & 81) != j13) {
                e.a(this.f72950a0, title);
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
            e.a(this.f72947X, spannedFromHtml);
        }
        if ((j10 & 67) != j13) {
            this.f72947X.setVisibility(i11);
        }
        if ((64 & j10) != j13) {
            this.f72948Y.setOnClickListener(this.f73043f0);
        }
        if ((j10 & 72) != j13) {
            this.f72948Y.setVisibility(i10);
        }
        if ((j10 & 81) != j13) {
            e.a(this.f72950a0, title);
        }
    }

    @Override // p338q8.AbstractC6008m6
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f72951b0 = collectionItemView;
        synchronized (this) {
            this.f73044g0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.AbstractC6008m6
    public final void p0(r rVar) {
        this.f72953d0 = rVar;
        synchronized (this) {
            this.f73044g0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC6008m6
    public final void q0(boolean z10) {
        this.f72954e0 = z10;
        synchronized (this) {
            this.f73044g0 |= 2;
        }
        notifyPropertyChanged(BR.hideDescription);
        b0();
    }

    @Override // p338q8.AbstractC6008m6
    public final void r0(boolean z10) {
        this.f72952c0 = z10;
        synchronized (this) {
            this.f73044g0 |= 8;
        }
        notifyPropertyChanged(BR.removeThreeDotsIcon);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73044g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73044g0 = 64L;
        }
        b0();
    }
}
