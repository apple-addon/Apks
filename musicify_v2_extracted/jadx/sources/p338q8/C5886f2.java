package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.ConnectSharedContentImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5886f2 extends AbstractC5817b1 implements c.a, b.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final LinearLayout f72298a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ConnectSharedContentImageView f72299b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f72300c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomTextView f72301d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final c f72302e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f72303f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72304g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5886f2(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        this.f72304g0 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f72298a0 = linearLayout;
        linearLayout.setTag(null);
        ConnectSharedContentImageView connectSharedContentImageView = (ConnectSharedContentImageView) objArrC[1];
        this.f72299b0 = connectSharedContentImageView;
        connectSharedContentImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f72300c0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        this.f72301d0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72302e0 = new c(this, 2);
        this.f72303f0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72304g0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72304g0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72304g0 |= 16;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f72304g0 |= 32;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f72304g0 |= 64;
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
                this.f72304g0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f71885Y = (R0) obj;
            synchronized (this) {
                this.f72304g0 |= 4;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f71884X = collectionItemView;
        synchronized (this) {
            this.f72304g0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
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
        String strH;
        float imageAspectRatio;
        int backgroundColor;
        synchronized (this) {
            j10 = this.f72304g0;
            j11 = 0;
            this.f72304g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71884X;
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
                    strH = C6105s2.H(this.f30564d.getContext(), collectionItemView);
                } else {
                    strH = null;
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
                title = strH;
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
                strH = C6105s2.H(this.f30564d.getContext(), collectionItemView);
            } else {
                strH = null;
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
            title = strH;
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
            if (ViewDataBinding.f30553L >= 4) {
                this.f72298a0.setContentDescription(title);
            }
            this.f72299b0.setAspectRatio(f10);
            this.f72299b0.setBackground(new ColorDrawable(i13));
            G0.w(this.f72300c0, collectionItemView);
            G0.t(this.f72300c0, collectionItemView);
        }
        if ((128 & j10) != j11) {
            this.f72298a0.setOnClickListener(this.f72303f0);
            this.f72298a0.setOnLongClickListener(this.f72302e0);
        }
        if ((j10 & 137) != j11) {
            i11 = i10;
            G0.m((InterfaceC6171w0) this.f30570k, this.f72299b0, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        } else {
            i11 = i10;
        }
        if ((j10 & 145) != j11) {
            e.a(this.f72300c0, str);
        }
        if ((j10 & 177) != j11) {
            T1.b(this.f72300c0, z10, str);
        }
        if ((j10 & 193) != j11) {
            e.a(this.f72301d0, str2);
            this.f72301d0.setVisibility(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72304g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72304g0 = 128L;
        }
        b0();
    }
}
