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
import com.apple.android.music.common.AbstractC3407a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.PageHeaderActionButton;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q5 extends AbstractC6069q implements b.a, c.a {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomImageView f70879e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final PageHeaderActionButton f70880f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f70881g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final b f70882h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final c f70883i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f70884j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Q5(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, null);
        super(fVar, view, (LinearLayout) objArrC[0], (CustomTextView) objArrC[2], (CustomTextView) objArrC[4], (CustomTextView) objArrC[3]);
        this.f70884j0 = -1L;
        k(InterfaceC6171w0.class);
        ((LinearLayout) this.f73226X).setTag(null);
        ((CustomTextView) this.f73229a0).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        this.f70879e0 = customImageView;
        customImageView.setTag(null);
        PageHeaderActionButton pageHeaderActionButton = (PageHeaderActionButton) objArrC[5];
        this.f70880f0 = pageHeaderActionButton;
        pageHeaderActionButton.setTag(null);
        ((CustomTextView) this.f73230b0).setTag(null);
        ((CustomTextView) this.f73231c0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70881g0 = new b(this, 2);
        this.f70882h0 = new b(this, 3);
        this.f70883i0 = new c(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70884j0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f70884j0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f70884j0 |= 16;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f70884j0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 2) {
            R0 r10 = (R0) this.f73228Z;
            CollectionItemView collectionItemView = (CollectionItemView) this.f73227Y;
            if (r10 != null) {
                r10.z(0, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        R0 r11 = (R0) this.f73228Z;
        CollectionItemView collectionItemView2 = (CollectionItemView) this.f73227Y;
        if (r11 != null) {
            r11.t(view, collectionItemView2);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = (R0) this.f73228Z;
        CollectionItemView collectionItemView = (CollectionItemView) this.f73227Y;
        if (r10 != null) {
            return r10.s(0, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (45 == i10) {
            this.f73232d0 = (InterfaceC6171w0) obj;
            synchronized (this) {
                this.f70884j0 |= 2;
            }
            notifyPropertyChanged(45);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f73227Y = collectionItemView;
            synchronized (this) {
                this.f70884j0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f73228Z = (R0) obj;
        synchronized (this) {
            this.f70884j0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        boolean zIsExplicit;
        String str;
        float f10;
        EnumC3607i0 enumC3607i0;
        String title;
        int contentType;
        Object imageUrl;
        synchronized (this) {
            j10 = this.f70884j0;
            j11 = 0;
            this.f70884j0 = 0L;
        }
        InterfaceC6171w0 interfaceC6171w0 = (InterfaceC6171w0) this.f73232d0;
        CollectionItemView collectionItemView = (CollectionItemView) this.f73227Y;
        Object obj = null;
        float imageAspectRatio = 0.0f;
        if ((123 & j10) != 0) {
            if ((j10 & 113) == 0 || collectionItemView == null) {
                zIsExplicit = false;
                title = null;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            if ((j10 & 65) != 0 && collectionItemView != null) {
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
            long j12 = j10 & 73;
            if (j12 != 0) {
                if (collectionItemView != null) {
                    imageUrl = collectionItemView.getImageUrl();
                    contentType = collectionItemView.getContentType();
                } else {
                    contentType = 0;
                    imageUrl = null;
                }
                boolean z10 = contentType == 12;
                if (j12 != 0) {
                    j10 |= z10 ? 256L : 128L;
                }
                obj = z10 ? EnumC3607i0.SQUARE : null;
                f10 = imageAspectRatio;
                str = title;
                enumC3607i0 = obj;
                obj = imageUrl;
            } else {
                j11 = 0;
                f10 = imageAspectRatio;
                str = title;
                enumC3607i0 = 0;
            }
        } else {
            j11 = 0;
            zIsExplicit = false;
            str = null;
            f10 = 0.0f;
            enumC3607i0 = 0;
        }
        if ((64 & j10) != j11) {
            ((LinearLayout) this.f73226X).setOnLongClickListener(this.f70883i0);
            ((LinearLayout) this.f73226X).setOnClickListener(this.f70881g0);
            this.f70880f0.setOnClickListener(this.f70882h0);
        }
        if ((j10 & 65) != j11) {
            ((InterfaceC6171w0) this.f73232d0).p().L((CustomTextView) this.f73229a0, collectionItemView);
            this.f70879e0.setAspectRatio(f10);
            G0.t((CustomTextView) this.f73230b0, collectionItemView);
            ((InterfaceC6171w0) this.f73232d0).p();
            ((InterfaceC6171w0) this.f73232d0).p().d((CustomTextView) this.f73230b0, collectionItemView, false);
            G0.w((CustomTextView) this.f73231c0, collectionItemView);
            G0.t((CustomTextView) this.f73231c0, collectionItemView);
        }
        if ((j10 & 73) != j11) {
            G0.m((InterfaceC6171w0) this.f73232d0, this.f70879e0, obj, collectionItemView, null, enumC3607i0, null, null, null, 0.0f, null);
        }
        if ((67 & j10) != j11) {
            AbstractC3407a.a(this.f70880f0, collectionItemView, interfaceC6171w0, null, false, false, false, 0, false, false, false);
        }
        if ((81 & j10) != j11) {
            e.a((CustomTextView) this.f73231c0, str);
        }
        if ((j10 & 113) != j11) {
            T1.b((CustomTextView) this.f73231c0, zIsExplicit, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70884j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70884j0 = 64L;
        }
        b0();
    }
}
