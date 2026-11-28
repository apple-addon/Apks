package p338q8;

import I2.e;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Za extends Ya {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f71733Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f71734a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Space f71735b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f71736c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomTextView f71737d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final Space f71738e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CustomTextView f71739f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final CustomTextView f71740g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71741h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Za(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 9, null, null);
        this.f71741h0 = -1L;
        ((LinearLayout) objArrC[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[1];
        this.f71733Z = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[2];
        this.f71734a0 = customTextView2;
        customTextView2.setTag(null);
        Space space = (Space) objArrC[3];
        this.f71735b0 = space;
        space.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrC[4];
        this.f71736c0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrC[5];
        this.f71737d0 = customTextView4;
        customTextView4.setTag(null);
        Space space2 = (Space) objArrC[6];
        this.f71738e0 = space2;
        space2.setTag(null);
        CustomTextView customTextView5 = (CustomTextView) objArrC[7];
        this.f71739f0 = customTextView5;
        customTextView5.setTag(null);
        CustomTextView customTextView6 = (CustomTextView) objArrC[8];
        this.f71740g0 = customTextView6;
        customTextView6.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71741h0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (170 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f71647Y = (R0) obj;
            return true;
        }
        if (174 != i10) {
            return false;
        }
        ((Boolean) obj).getClass();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        String str;
        String str2;
        String contentTitle3;
        String contentTitle2;
        String contentBody2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        String contentBody3;
        String contentTitle1;
        synchronized (this) {
            j10 = this.f71741h0;
            this.f71741h0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71646X;
        long j12 = j10 & 33;
        String contentBody1 = null;
        int i15 = 0;
        if (j12 != 0) {
            if (collectionItemView != null) {
                contentBody1 = collectionItemView.getContentBody1();
                contentTitle1 = collectionItemView.getContentTitle1();
                contentTitle3 = collectionItemView.getContentTitle3();
                contentTitle2 = collectionItemView.getContentTitle2();
                contentBody2 = collectionItemView.getContentBody2();
                contentBody3 = collectionItemView.getContentBody3();
            } else {
                contentBody3 = null;
                contentTitle1 = null;
                contentTitle3 = null;
                contentTitle2 = null;
                contentBody2 = null;
            }
            boolean z10 = contentBody1 != null;
            boolean z11 = contentTitle1 != null;
            boolean z12 = contentTitle3 != null;
            boolean z13 = contentTitle2 != null;
            boolean z14 = contentBody2 != null;
            boolean z15 = contentBody3 != null;
            if (j12 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
            if ((j10 & 33) != 0) {
                j10 |= z11 ? 512L : 256L;
            }
            if ((j10 & 33) != 0) {
                j10 |= z12 ? 131072L : 65536L;
            }
            if ((j10 & 33) != 0) {
                j10 |= z13 ? 8192L : 4096L;
            }
            if ((j10 & 33) != 0) {
                j10 |= z14 ? 2048L : 1024L;
            }
            if ((j10 & 33) != 0) {
                j10 |= z15 ? 32768L : 16384L;
            }
            int i16 = z10 ? 0 : 8;
            int i17 = z11 ? 0 : 8;
            int i18 = z12 ? 0 : 8;
            int i19 = z13 ? 0 : 8;
            int i20 = z14 ? 0 : 8;
            i15 = z15 ? 0 : 8;
            str2 = contentBody3;
            str = contentBody1;
            contentBody1 = contentTitle1;
            i13 = i16;
            i14 = i19;
            i12 = i15;
            i15 = i17;
            i11 = i18;
            i10 = i20;
            j11 = 33;
        } else {
            j11 = 33;
            str = null;
            str2 = null;
            contentTitle3 = null;
            contentTitle2 = null;
            contentBody2 = null;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        if ((j10 & j11) != 0) {
            e.a(this.f71733Z, contentBody1);
            this.f71733Z.setVisibility(i15);
            e.a(this.f71734a0, str);
            this.f71734a0.setVisibility(i13);
            this.f71735b0.setVisibility(i14);
            e.a(this.f71736c0, contentTitle2);
            this.f71736c0.setVisibility(i14);
            e.a(this.f71737d0, contentBody2);
            this.f71737d0.setVisibility(i10);
            this.f71738e0.setVisibility(i11);
            e.a(this.f71739f0, contentTitle3);
            this.f71739f0.setVisibility(i11);
            e.a(this.f71740g0, str2);
            this.f71740g0.setVisibility(i12);
        }
    }

    @Override // p338q8.Ya
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f71646X = collectionItemView;
        synchronized (this) {
            this.f71741h0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.Ya
    public final void p0(R0 r10) {
        this.f71647Y = r10;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71741h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71741h0 = 32L;
        }
        b0();
    }
}
