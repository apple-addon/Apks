package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.ConnectSharedContentImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.f2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22403f2 extends AbstractC22330b1 implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: a0 */
    public final LinearLayout f74006a0;

    /* JADX INFO: renamed from: b0 */
    public final ConnectSharedContentImageView f74007b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f74008c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f74009d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnLongClickListenerC6670c f74010e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f74011f0;

    /* JADX INFO: renamed from: g0 */
    public long f74012g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22403f2(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        this.f74012g0 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f74006a0 = linearLayout;
        linearLayout.setTag(null);
        ConnectSharedContentImageView connectSharedContentImageView = (ConnectSharedContentImageView) objArrM11671C[1];
        this.f74007b0 = connectSharedContentImageView;
        connectSharedContentImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f74008c0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        this.f74009d0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74010e0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f74011f0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f74012g0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f74012g0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f74012g0 |= 16;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f74012g0 |= 32;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f74012g0 |= 64;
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
                this.f74012g0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f73593Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74012g0 |= 4;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f73592X = collectionItemView;
        synchronized (this) {
            this.f74012g0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        String str;
        String str2;
        String imageUrl;
        boolean z10;
        float f10;
        int i10;
        int i11;
        String subTitle;
        int i12;
        String strM29034H;
        float imageAspectRatio;
        int backgroundColor;
        synchronized (this) {
            j10 = this.f74012g0;
            j11 = 0;
            this.f74012g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73592X;
        String title = null;
        int i13 = 0;
        zIsExplicit = false;
        boolean zIsExplicit = false;
        if ((249 & j10) != 0) {
            long j12 = j10 & 193;
            if (j12 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                boolean z11 = subTitle != null;
                if (j12 != 0) {
                    j10 |= z11 ? 512L : 256L;
                }
                if (!z11) {
                    i12 = 8;
                }
                if ((j10 & 137) != 0 || collectionItemView == null) {
                    imageUrl = null;
                } else {
                    imageUrl = collectionItemView.getImageUrl();
                }
                if ((j10 & 129) != 0) {
                    if (collectionItemView != null) {
                        backgroundColor = collectionItemView.getBackgroundColor();
                        imageAspectRatio = collectionItemView.getImageAspectRatio();
                    } else {
                        imageAspectRatio = 0.0f;
                        backgroundColor = 0;
                    }
                    strM29034H = C22630s2.m29034H(this.f31017d.getContext(), collectionItemView);
                } else {
                    strM29034H = null;
                    imageAspectRatio = 0.0f;
                    backgroundColor = 0;
                }
                if ((j10 & 177) != j11 && collectionItemView != null) {
                    zIsExplicit = collectionItemView.isExplicit();
                    title = collectionItemView.getTitle();
                }
                z10 = zIsExplicit;
                i13 = backgroundColor;
                i10 = i12;
                str = title;
                title = strM29034H;
                str2 = subTitle;
                f10 = imageAspectRatio;
            } else {
                subTitle = null;
            }
            i12 = 0;
            if ((j10 & 137) != 0) {
                imageUrl = null;
            } else {
                imageUrl = null;
            }
            if ((j10 & 129) != 0) {
                if (collectionItemView != null) {
                    backgroundColor = collectionItemView.getBackgroundColor();
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                } else {
                    imageAspectRatio = 0.0f;
                    backgroundColor = 0;
                }
                strM29034H = C22630s2.m29034H(this.f31017d.getContext(), collectionItemView);
            } else {
                strM29034H = null;
                imageAspectRatio = 0.0f;
                backgroundColor = 0;
            }
            if ((j10 & 177) != j11) {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            z10 = zIsExplicit;
            i13 = backgroundColor;
            i10 = i12;
            str = title;
            title = strM29034H;
            str2 = subTitle;
            f10 = imageAspectRatio;
        } else {
            j11 = 0;
            str = null;
            str2 = null;
            imageUrl = null;
            z10 = false;
            f10 = 0.0f;
            i10 = 0;
        }
        if ((129 & j10) != j11) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f74006a0.setContentDescription(title);
            }
            this.f74007b0.setAspectRatio(f10);
            this.f74007b0.setBackground(new ColorDrawable(i13));
            C21972G0.m28632w(this.f74008c0, collectionItemView);
            C21972G0.m28629t(this.f74008c0, collectionItemView);
        }
        if ((128 & j10) != j11) {
            this.f74006a0.setOnClickListener(this.f74011f0);
            this.f74006a0.setOnLongClickListener(this.f74010e0);
        }
        if ((j10 & 137) != j11) {
            i11 = i10;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74007b0, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        } else {
            i11 = i10;
        }
        if ((j10 & 145) != j11) {
            C2177e.m3548a(this.f74008c0, str);
        }
        if ((j10 & 177) != j11) {
            C22193T1.m28764b(this.f74008c0, z10, str);
        }
        if ((j10 & 193) != j11) {
            C2177e.m3548a(this.f74009d0, str2);
            this.f74009d0.setVisibility(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74012g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74012g0 = 128L;
        }
        m11684b0();
    }
}
