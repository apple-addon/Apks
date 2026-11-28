package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.t7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22652t7 extends AbstractC21973G1 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: i0 */
    public static final SparseIntArray f75259i0;

    /* JADX INFO: renamed from: e0 */
    public final RelativeLayout f75260e0;

    /* JADX INFO: renamed from: f0 */
    public final Monogram f75261f0;

    /* JADX INFO: renamed from: g0 */
    public final ViewOnClickListenerC6669b f75262g0;

    /* JADX INFO: renamed from: h0 */
    public long f75263h0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75259i0 = sparseIntArray;
        sparseIntArray.put(R.id.user_profile_image_container, 5);
        sparseIntArray.put(R.id.text_view_container, 6);
        sparseIntArray.put(R.id.divider, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22652t7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, f75259i0);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[4];
        View view2 = (View) objArrM11671C[7];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        super(interfaceC8877f, view, customTextView, view2, customImageView, customTextView2);
        this.f75263h0 = -1L;
        this.f71688X.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[0];
        this.f75260e0 = relativeLayout;
        relativeLayout.setTag(null);
        Monogram monogram = (Monogram) objArrM11671C[1];
        this.f75261f0 = monogram;
        monogram.setTag(null);
        ((CustomImageView) this.f71693c0).setTag(null);
        ((CustomTextView) this.f71694d0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f75262g0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f75263h0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f75263h0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f75263h0 |= 16;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f75263h0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71691a0;
        int i11 = this.f71692b0;
        CollectionItemView collectionItemView = this.f71690Z;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f71692b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f75263h0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f71690Z = collectionItemView;
            synchronized (this) {
                this.f75263h0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f71691a0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f75263h0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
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
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0095  */
    /* JADX WARN: Code duplicated, block: B:61:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bf  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String str;
        String str2;
        int i10;
        int i11;
        int i12;
        String title;
        int i13;
        long j11;
        String description;
        int i14;
        long j12;
        boolean z10;
        boolean z11;
        int i15;
        long j13;
        long j14;
        boolean z12;
        long j15;
        synchronized (this) {
            j10 = this.f75263h0;
            this.f75263h0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71690Z;
        String imageUrl = null;
        int i16 = 0;
        if ((121 & j10) != 0) {
            long j16 = j10 & 81;
            if (j16 != 0) {
                title = collectionItemView != null ? collectionItemView.getTitle() : null;
                boolean z13 = title != null;
                if (j16 != 0) {
                    j10 |= z13 ? 4096L : 2048L;
                }
                if (!z13) {
                    i13 = 8;
                }
                j11 = j10 & 97;
                if (j11 != 0) {
                    if (collectionItemView != null) {
                        description = collectionItemView.getDescription();
                    } else {
                        description = null;
                    }
                    if (description != null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (j11 != 0) {
                        if (z12) {
                            j15 = 256;
                        } else {
                            j15 = 128;
                        }
                        j10 |= j15;
                    }
                    if (z12) {
                        i14 = 8;
                    }
                    j12 = j10 & 73;
                    if (j12 != 0) {
                        imageUrl = collectionItemView != null ? collectionItemView.getImageUrl() : null;
                        if (imageUrl == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = imageUrl != null;
                        if (j12 != 0) {
                            if (z10) {
                                j14 = 16384;
                            } else {
                                j14 = 8192;
                            }
                            j10 |= j14;
                        }
                        if ((j10 & 73) != 0) {
                            if (z11) {
                                j13 = 1024;
                            } else {
                                j13 = 512;
                            }
                            j10 |= j13;
                        }
                        if (z10) {
                            i15 = 0;
                        } else {
                            i15 = 8;
                        }
                        i16 = z11 ? 0 : 8;
                        i10 = i13;
                        str2 = imageUrl;
                        i12 = i16;
                        i16 = i14;
                        imageUrl = description;
                        i11 = i15;
                        str = title;
                    } else {
                        i10 = i13;
                        str2 = null;
                        i11 = 0;
                        i12 = 0;
                        str = title;
                        i16 = i14;
                        imageUrl = description;
                    }
                } else {
                    description = null;
                }
                i14 = 0;
                j12 = j10 & 73;
                if (j12 != 0) {
                    if (collectionItemView != null) {
                    }
                    if (imageUrl == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (imageUrl != null) {
                    }
                    if (j12 != 0) {
                        if (z10) {
                            j14 = 16384;
                        } else {
                            j14 = 8192;
                        }
                        j10 |= j14;
                    }
                    if ((j10 & 73) != 0) {
                        if (z11) {
                            j13 = 1024;
                        } else {
                            j13 = 512;
                        }
                        j10 |= j13;
                    }
                    if (z10) {
                        i15 = 0;
                    } else {
                        i15 = 8;
                    }
                    if (z11) {
                    }
                    i10 = i13;
                    str2 = imageUrl;
                    i12 = i16;
                    i16 = i14;
                    imageUrl = description;
                    i11 = i15;
                    str = title;
                } else {
                    i10 = i13;
                    str2 = null;
                    i11 = 0;
                    i12 = 0;
                    str = title;
                    i16 = i14;
                    imageUrl = description;
                }
            } else {
                title = null;
            }
            i13 = 0;
            j11 = j10 & 97;
            if (j11 != 0) {
                if (collectionItemView != null) {
                    description = collectionItemView.getDescription();
                } else {
                    description = null;
                }
                if (description != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (j11 != 0) {
                    if (z12) {
                        j15 = 256;
                    } else {
                        j15 = 128;
                    }
                    j10 |= j15;
                }
                if (z12) {
                    i14 = 8;
                }
                j12 = j10 & 73;
                if (j12 != 0) {
                    if (collectionItemView != null) {
                    }
                    if (imageUrl == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (imageUrl != null) {
                    }
                    if (j12 != 0) {
                        if (z10) {
                            j14 = 16384;
                        } else {
                            j14 = 8192;
                        }
                        j10 |= j14;
                    }
                    if ((j10 & 73) != 0) {
                        if (z11) {
                            j13 = 1024;
                        } else {
                            j13 = 512;
                        }
                        j10 |= j13;
                    }
                    if (z10) {
                        i15 = 0;
                    } else {
                        i15 = 8;
                    }
                    if (z11) {
                    }
                    i10 = i13;
                    str2 = imageUrl;
                    i12 = i16;
                    i16 = i14;
                    imageUrl = description;
                    i11 = i15;
                    str = title;
                } else {
                    i10 = i13;
                    str2 = null;
                    i11 = 0;
                    i12 = 0;
                    str = title;
                    i16 = i14;
                    imageUrl = description;
                }
            } else {
                description = null;
            }
            i14 = 0;
            j12 = j10 & 73;
            if (j12 != 0) {
                if (collectionItemView != null) {
                }
                if (imageUrl == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (imageUrl != null) {
                }
                if (j12 != 0) {
                    if (z10) {
                        j14 = 16384;
                    } else {
                        j14 = 8192;
                    }
                    j10 |= j14;
                }
                if ((j10 & 73) != 0) {
                    if (z11) {
                        j13 = 1024;
                    } else {
                        j13 = 512;
                    }
                    j10 |= j13;
                }
                if (z10) {
                    i15 = 0;
                } else {
                    i15 = 8;
                }
                if (z11) {
                }
                i10 = i13;
                str2 = imageUrl;
                i12 = i16;
                i16 = i14;
                imageUrl = description;
                i11 = i15;
                str = title;
            } else {
                i10 = i13;
                str2 = null;
                i11 = 0;
                i12 = 0;
                str = title;
                i16 = i14;
                imageUrl = description;
            }
        } else {
            str = null;
            str2 = null;
            i10 = 0;
            i11 = 0;
            i12 = 0;
        }
        if ((97 & j10) != r4) {
            C2177e.m3548a(this.f71688X, imageUrl);
            this.f71688X.setVisibility(i16);
        }
        if ((64 & j10) != r4) {
            this.f75260e0.setOnClickListener(this.f75262g0);
        }
        if ((j10 & 73) != r4) {
            this.f75261f0.setVisibility(i11);
            ((CustomImageView) this.f71693c0).setVisibility(i12);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, (CustomImageView) this.f71693c0, str2, null, null, null, null, null, null, 0.0f, null);
        }
        if ((j10 & 81) != 0) {
            this.f75261f0.setUserName(str);
            C2177e.m3548a((CustomTextView) this.f71694d0, str);
            ((CustomTextView) this.f71694d0).setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75263h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75263h0 = 64L;
        }
        m11684b0();
    }
}
