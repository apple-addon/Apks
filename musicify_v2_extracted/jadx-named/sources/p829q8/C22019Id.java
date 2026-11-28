package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Id */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22019Id extends AbstractC22455i0 {

    /* JADX INFO: renamed from: a0 */
    public final View f71899a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f71900b0;

    /* JADX INFO: renamed from: c0 */
    public final LinearLayout f71901c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f71902d0;

    /* JADX INFO: renamed from: e0 */
    public final CustomTextView f71903e0;

    /* JADX INFO: renamed from: f0 */
    public final CustomTextView f71904f0;

    /* JADX INFO: renamed from: g0 */
    public long f71905g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22019Id(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, null);
        super(interfaceC8877f, view, (LinearLayout) objArrM11671C[0], (CustomTextView) objArrM11671C[2]);
        this.f71905g0 = -1L;
        m11689k(InterfaceC22696w0.class);
        View view2 = (View) objArrM11671C[1];
        this.f71899a0 = view2;
        view2.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[3];
        this.f71900b0 = customTextView;
        customTextView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[4];
        this.f71901c0 = linearLayout;
        linearLayout.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[5];
        this.f71902d0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[6];
        this.f71903e0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[7];
        this.f71904f0 = customTextView4;
        customTextView4.setTag(null);
        ((LinearLayout) this.f74282X).setTag(null);
        ((CustomTextView) this.f74283Y).setTag(null);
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
                this.f71905g0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71905g0 |= 2;
            }
            return true;
        }
        if (i11 == 370) {
            synchronized (this) {
                this.f71905g0 |= 12;
            }
            return true;
        }
        if (i11 == 423) {
            synchronized (this) {
                this.f71905g0 |= 16;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f71905g0 |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f74284Z = collectionItemView;
        synchronized (this) {
            this.f71905g0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0136  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051 A[PHI: r2
      0x0051: PHI (r2v20 long) = (r2v0 long), (r2v35 long) binds: [B:9:0x002d, B:21:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00be  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0102  */
    /* JADX WARN: Code duplicated, block: B:91:0x0107  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:95:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    /* JADX WARN: Code duplicated, block: B:99:0x0132  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        long j13;
        String str;
        String str2;
        String description;
        String secondarySubTitle;
        int i10;
        int i11;
        boolean z10;
        int i12;
        int i13;
        boolean z11;
        Spanned spannedFromHtml;
        long j14;
        Spanned spannedFromHtml2;
        int i14;
        String title;
        int i15;
        long j15;
        String subTitle;
        boolean z12;
        int position;
        long j16;
        long j17;
        long j18;
        boolean z13;
        long j19;
        long j20;
        long j21;
        synchronized (this) {
            j10 = this.f71905g0;
            this.f71905g0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f74284Z;
        Spanned spannedFromHtml3 = null;
        boolean z14 = false;
        if ((127 & j10) != 0) {
            long j22 = j10 & 69;
            int i16 = 8;
            if (j22 == 0) {
                i14 = 0;
            } else {
                boolean z15 = (collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null) != null;
                if (j22 != 0) {
                    j10 |= z15 ? 4096L : 2048L;
                }
                if (z15) {
                    i14 = 0;
                } else {
                    i14 = 8;
                }
            }
            long j23 = j10 & 67;
            if (j23 != 0) {
                title = collectionItemView != null ? collectionItemView.getTitle() : null;
                boolean z16 = title != null;
                if (j23 != 0) {
                    j10 |= z16 ? 262144L : 131072L;
                }
                if (!z16) {
                    i15 = 8;
                }
                j15 = j10 & 81;
                if (j15 != 0) {
                    if (collectionItemView != null) {
                        subTitle = collectionItemView.getSubTitle();
                    } else {
                        subTitle = null;
                    }
                    if (subTitle == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (j15 != 0) {
                        if (z12) {
                            j21 = 256;
                        } else {
                            j21 = 128;
                        }
                        j10 |= j21;
                    }
                } else {
                    subTitle = null;
                    z12 = false;
                }
                if ((j10 & 65) != 0 || collectionItemView == null) {
                    position = 0;
                } else {
                    position = collectionItemView.getPosition();
                }
                j16 = j10 & 97;
                if (j16 != 0) {
                    if (collectionItemView != null) {
                        description = collectionItemView.getDescription();
                    } else {
                        description = null;
                    }
                    if (description != null) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (description == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (j16 != 0) {
                        if (z13) {
                            j20 = 16384;
                        } else {
                            j20 = 8192;
                        }
                        j10 |= j20;
                    }
                    if ((j10 & 97) != 0) {
                        if (z11) {
                            j19 = 1024;
                        } else {
                            j19 = 512;
                        }
                        j10 |= j19;
                    }
                    if (z13) {
                        i16 = 0;
                    }
                } else {
                    description = null;
                    i16 = 0;
                    z11 = false;
                }
                j17 = j10 & 73;
                if (j17 != 0) {
                    if (collectionItemView != null) {
                        secondarySubTitle = collectionItemView.getSecondarySubTitle();
                    } else {
                        secondarySubTitle = null;
                    }
                    z14 = secondarySubTitle == null;
                    if (j17 != 0) {
                        if (z14) {
                            j18 = 65536;
                        } else {
                            j18 = 32768;
                        }
                        j10 |= j18;
                    }
                } else {
                    secondarySubTitle = null;
                }
                i11 = i14;
                z10 = z14;
                i10 = i15;
                z14 = z12;
                i13 = i16;
                j11 = 0;
                i12 = position;
                str = title;
                j12 = 73;
                str2 = subTitle;
                j13 = 65;
            } else {
                title = null;
            }
            i15 = 0;
            j15 = j10 & 81;
            if (j15 != 0) {
                if (collectionItemView != null) {
                    subTitle = collectionItemView.getSubTitle();
                } else {
                    subTitle = null;
                }
                if (subTitle == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (j15 != 0) {
                    if (z12) {
                        j21 = 256;
                    } else {
                        j21 = 128;
                    }
                    j10 |= j21;
                }
            } else {
                subTitle = null;
                z12 = false;
            }
            if ((j10 & 65) != 0) {
                position = 0;
            } else {
                position = 0;
            }
            j16 = j10 & 97;
            if (j16 != 0) {
                if (collectionItemView != null) {
                    description = collectionItemView.getDescription();
                } else {
                    description = null;
                }
                if (description != null) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (description == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (j16 != 0) {
                    if (z13) {
                        j20 = 16384;
                    } else {
                        j20 = 8192;
                    }
                    j10 |= j20;
                }
                if ((j10 & 97) != 0) {
                    if (z11) {
                        j19 = 1024;
                    } else {
                        j19 = 512;
                    }
                    j10 |= j19;
                }
                if (z13) {
                    i16 = 0;
                }
            } else {
                description = null;
                i16 = 0;
                z11 = false;
            }
            j17 = j10 & 73;
            if (j17 != 0) {
                if (collectionItemView != null) {
                    secondarySubTitle = collectionItemView.getSecondarySubTitle();
                } else {
                    secondarySubTitle = null;
                }
                if (secondarySubTitle == null) {
                }
                if (j17 != 0) {
                    if (z14) {
                        j18 = 65536;
                    } else {
                        j18 = 32768;
                    }
                    j10 |= j18;
                }
            } else {
                secondarySubTitle = null;
            }
            i11 = i14;
            z10 = z14;
            i10 = i15;
            z14 = z12;
            i13 = i16;
            j11 = 0;
            i12 = position;
            str = title;
            j12 = 73;
            str2 = subTitle;
            j13 = 65;
        } else {
            j11 = 0;
            j12 = 73;
            j13 = 65;
            str = null;
            str2 = null;
            description = null;
            secondarySubTitle = null;
            i10 = 0;
            i11 = 0;
            z10 = false;
            i12 = 0;
            i13 = 0;
            z11 = false;
        }
        long j24 = 81 & j10;
        if (j24 != j11) {
            if (z14) {
                str2 = "";
            }
            spannedFromHtml = Html.fromHtml(str2);
        } else {
            spannedFromHtml = null;
        }
        long j25 = j10 & 97;
        if (j25 != j11) {
            if (z11) {
                description = "";
            }
            spannedFromHtml2 = Html.fromHtml(description);
            j14 = 67;
        } else {
            j14 = 67;
            spannedFromHtml2 = null;
        }
        long j26 = j10 & j12;
        if (j26 != j11) {
            if (z10) {
                secondarySubTitle = "";
            }
            spannedFromHtml3 = Html.fromHtml(secondarySubTitle);
        }
        Spanned spanned = spannedFromHtml3;
        if ((j10 & 64) != j11) {
            this.f31023k.mo11711p().mo24260x(this.f71899a0);
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            LinearLayout linearLayout = (LinearLayout) this.f74282X;
            c22245w2Mo11711p.mo17205u(linearLayout, linearLayout.getResources().getDimension(R.dimen.endMargin), 0.0f, null, 0);
        }
        if ((j10 & j14) != j11) {
            C2177e.m3548a(this.f71900b0, str);
            this.f71900b0.setVisibility(i10);
        }
        if ((j10 & 69) != j11) {
            this.f71901c0.setVisibility(i11);
        }
        if (j26 != j11) {
            C2177e.m3548a(this.f71902d0, spanned);
        }
        if ((j10 & j13) != j11) {
            this.f31023k.mo11711p().m28829H(this.f71903e0, collectionItemView);
            this.f31023k.mo11711p().mo15250j((CustomTextView) this.f74283Y, i12);
        }
        if (j24 != j11) {
            C2177e.m3548a(this.f71903e0, spannedFromHtml);
        }
        if (j25 != j11) {
            C2177e.m3548a(this.f71904f0, spannedFromHtml2);
            this.f71904f0.setVisibility(i13);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71905g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71905g0 = 64L;
        }
        m11684b0();
    }
}
