package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.s7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22635s7 extends AbstractC22618r7 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: j0 */
    public static final SparseIntArray f75141j0;

    /* JADX INFO: renamed from: g0 */
    public final LinearLayout f75142g0;

    /* JADX INFO: renamed from: h0 */
    public final ViewOnClickListenerC6669b f75143h0;

    /* JADX INFO: renamed from: i0 */
    public long f75144i0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75141j0 = sparseIntArray;
        sparseIntArray.put(R.id.text_view_container, 6);
        sparseIntArray.put(R.id.title_complex_layout, 7);
        sparseIntArray.put(R.id.title_right_image, 8);
        sparseIntArray.put(R.id.preference_value, 9);
        sparseIntArray.put(R.id.divider, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22635s7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 11, null, f75141j0);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[4];
        View view2 = (View) objArrM11671C[10];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[2];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[3];
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[5];
        CustomTextView customTextView5 = (CustomTextView) objArrM11671C[1];
        super(interfaceC8877f, view, customTextView, view2, customTextView2, customTextView3, customTextView4, customTextView5);
        this.f75144i0 = -1L;
        this.f75076X.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f75142g0 = linearLayout;
        linearLayout.setTag(null);
        this.f75078Z.setTag(null);
        this.f75079a0.setTag(null);
        this.f75080b0.setTag(null);
        this.f75081c0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f75143h0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f75144i0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f75144i0 |= 32;
            }
            return true;
        }
        if (i11 == 423) {
            synchronized (this) {
                this.f75144i0 |= 64;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f75144i0 |= 128;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f75083e0;
        int i11 = this.f75084f0;
        CollectionItemView collectionItemView = this.f75082d0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f75084f0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f75144i0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f75082d0 = collectionItemView;
            synchronized (this) {
                this.f75144i0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f75083e0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f75144i0 |= 4;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            return true;
        }
        if (169 != i10) {
            return false;
        }
        ((Boolean) obj).getClass();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0095  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        String str;
        String str2;
        int i10;
        int i11;
        String subTitle;
        int i12;
        long j12;
        String title;
        int i13;
        long j13;
        boolean z10;
        long j14;
        boolean z11;
        long j15;
        synchronized (this) {
            j10 = this.f75144i0;
            this.f75144i0 = 0L;
        }
        CollectionItemView collectionItemView = this.f75082d0;
        String description = null;
        int i14 = 0;
        if ((481 & j10) != 0) {
            long j16 = j10 & 321;
            if (j16 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                boolean z12 = subTitle != null;
                if (j16 != 0) {
                    j10 |= z12 ? 4096L : 2048L;
                }
                if (!z12) {
                    i12 = 8;
                }
                j12 = j10 & 289;
                if (j12 != 0) {
                    if (collectionItemView != null) {
                        title = collectionItemView.getTitle();
                    } else {
                        title = null;
                    }
                    if (title != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (j12 != 0) {
                        if (z11) {
                            j15 = 16384;
                        } else {
                            j15 = 8192;
                        }
                        j10 |= j15;
                    }
                    if (z11) {
                        i13 = 8;
                    }
                    j13 = j10 & 385;
                    if (j13 != 0) {
                        description = collectionItemView != null ? collectionItemView.getDescription() : null;
                        z10 = description != null;
                        if (j13 != 0) {
                            if (z10) {
                                j14 = 1024;
                            } else {
                                j14 = 512;
                            }
                            j10 |= j14;
                        }
                        if (!z10) {
                            i14 = 8;
                        }
                    }
                    i10 = i12;
                    str2 = subTitle;
                    j11 = 0;
                    i11 = i13;
                    str = title;
                } else {
                    title = null;
                }
                i13 = 0;
                j13 = j10 & 385;
                if (j13 != 0) {
                    if (collectionItemView != null) {
                    }
                    if (description != null) {
                    }
                    if (j13 != 0) {
                        if (z10) {
                            j14 = 1024;
                        } else {
                            j14 = 512;
                        }
                        j10 |= j14;
                    }
                    if (!z10) {
                        i14 = 8;
                    }
                }
                i10 = i12;
                str2 = subTitle;
                j11 = 0;
                i11 = i13;
                str = title;
            } else {
                subTitle = null;
            }
            i12 = 0;
            j12 = j10 & 289;
            if (j12 != 0) {
                if (collectionItemView != null) {
                    title = collectionItemView.getTitle();
                } else {
                    title = null;
                }
                if (title != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (j12 != 0) {
                    if (z11) {
                        j15 = 16384;
                    } else {
                        j15 = 8192;
                    }
                    j10 |= j15;
                }
                if (z11) {
                    i13 = 8;
                }
                j13 = j10 & 385;
                if (j13 != 0) {
                    if (collectionItemView != null) {
                    }
                    if (description != null) {
                    }
                    if (j13 != 0) {
                        if (z10) {
                            j14 = 1024;
                        } else {
                            j14 = 512;
                        }
                        j10 |= j14;
                    }
                    if (!z10) {
                        i14 = 8;
                    }
                }
                i10 = i12;
                str2 = subTitle;
                j11 = 0;
                i11 = i13;
                str = title;
            } else {
                title = null;
            }
            i13 = 0;
            j13 = j10 & 385;
            if (j13 != 0) {
                if (collectionItemView != null) {
                }
                if (description != null) {
                }
                if (j13 != 0) {
                    if (z10) {
                        j14 = 1024;
                    } else {
                        j14 = 512;
                    }
                    j10 |= j14;
                }
                if (!z10) {
                    i14 = 8;
                }
            }
            i10 = i12;
            str2 = subTitle;
            j11 = 0;
            i11 = i13;
            str = title;
        } else {
            j11 = 0;
            str = null;
            str2 = null;
            i10 = 0;
            i11 = 0;
        }
        if ((385 & j10) != j11) {
            C2177e.m3548a(this.f75076X, description);
            this.f75076X.setVisibility(i14);
            C2177e.m3548a(this.f75080b0, description);
            this.f75080b0.setVisibility(i14);
        }
        if ((256 & j10) != j11) {
            this.f75142g0.setOnClickListener(this.f75143h0);
        }
        if ((j10 & 289) != j11) {
            C2177e.m3548a(this.f75078Z, str);
            C2177e.m3548a(this.f75081c0, str);
            this.f75081c0.setVisibility(i11);
        }
        if ((j10 & 321) != j11) {
            C2177e.m3548a(this.f75079a0, str2);
            this.f75079a0.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75144i0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75144i0 = 256L;
        }
        m11684b0();
    }
}
