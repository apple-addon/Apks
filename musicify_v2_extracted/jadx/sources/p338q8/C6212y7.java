package p338q8;

import A.c;
import I2.e;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import java.text.DateFormat;
import p010a8.a;
import p010a8.d;

/* JADX INFO: renamed from: q8.y7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6212y7 extends AbstractC6195x7 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final FrameLayout f73934f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final ConstraintLayout f73935g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f73936h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6212y7(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 8, null, null);
        super(view, (ImageView) objArrC[5], fVar, (CustomImageView) objArrC[7], (CustomTextView) objArrC[6], (CustomTextView) objArrC[1], (CustomTextView) objArrC[3]);
        this.f73936h0 = -1L;
        this.f73841X.setTag(null);
        this.f73842Y.setTag(null);
        ((FrameLayout) objArrC[0]).setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[2];
        this.f73934f0 = frameLayout;
        frameLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[4];
        this.f73935g0 = constraintLayout;
        constraintLayout.setTag(null);
        this.f73843Z.setTag(null);
        this.f73844a0.setTag(null);
        this.f73845b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (311 == i10) {
            this.f73847d0 = (d.a) obj;
            return true;
        }
        if (290 != i10) {
            return false;
        }
        o0((a) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        String str;
        int i10;
        boolean z10;
        boolean z11;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z12;
        synchronized (this) {
            j10 = this.f73936h0;
            j11 = 0;
            this.f73936h0 = 0L;
        }
        a aVar = this.f73846c0;
        long j12 = 6;
        long j13 = j10 & 6;
        String str2 = null;
        int i15 = 0;
        if (j13 != 0) {
            if (aVar != null) {
                str2 = aVar.f28849b;
                i10 = aVar.f28851d;
                z10 = aVar.f28850c != null;
                z11 = aVar.f28853f;
                z12 = aVar.f28848a;
            } else {
                i10 = 0;
                z10 = false;
                z11 = false;
                z12 = false;
            }
            if (j13 != 0) {
                j10 |= z10 ? 1130496L : 565248L;
            }
            if ((j10 & j12) != j11) {
                j10 |= z11 ? 1024L : 512L;
            }
            if ((j10 & 8192) != j11) {
                j10 |= z11 ? 4096L : 2048L;
            }
            if ((j10 & j12) != j11) {
                j10 |= z12 ? 16L : 8L;
            }
            String strD = c.d(str2, " ");
            boolean z13 = i10 > 0;
            int i16 = z10 ? 0 : 8;
            int i17 = z11 ? 0 : 8;
            String string = this.f73845b0.getResources().getString(z12 ? R.string.selected : R.string.unselected);
            if ((j10 & j12) != j11) {
                j10 |= z13 ? 64L : 32L;
            }
            if ((j10 & j12) != j11) {
                j10 |= !z12 ? 256L : 128L;
            }
            i13 = z13 ? 0 : 4;
            String str3 = String.format(string, new Object[0]);
            i11 = !z12 ? 4 : 0;
            String strD2 = c.d(strD, str3);
            String str4 = str2;
            str2 = strD2;
            str = str4;
            i12 = i16;
            i14 = i17;
        } else {
            j11 = 0;
            j12 = 6;
            str = null;
            i10 = 0;
            z10 = false;
            z11 = false;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        int i18 = ((j10 & 8192) == j11 || !z11) ? 0 : 8;
        boolean z14 = ((j10 & 32768) == j11 || aVar == null) ? false : aVar.f28854g;
        long j14 = j10 & j12;
        if (j14 != j11) {
            if (z10) {
                i18 = 8;
            }
            if (z10) {
                z14 = true;
            }
            if (j14 != j11) {
                j10 |= z14 ? 262144L : 131072L;
            }
            i15 = z14 ? 0 : 8;
        } else {
            i18 = 0;
        }
        if ((j10 & j12) != j11) {
            this.f73841X.setVisibility(i11);
            CustomImageView customImageView = this.f73842Y;
            DateFormat dateFormat = G0.f69971a;
            customImageView.setImageResource(i10);
            this.f73842Y.setVisibility(i13);
            this.f73934f0.setVisibility(i15);
            this.f73935g0.setVisibility(i14);
            e.a(this.f73843Z, str);
            e.a(this.f73844a0, str);
            this.f73844a0.setVisibility(i18);
            e.a(this.f73845b0, str);
            this.f73845b0.setVisibility(i12);
            if (ViewDataBinding.f30553L >= 4) {
                this.f73844a0.setContentDescription(str);
                this.f73845b0.setContentDescription(str2);
            }
        }
    }

    @Override // p338q8.AbstractC6195x7
    public final void o0(a aVar) {
        this.f73846c0 = aVar;
        synchronized (this) {
            this.f73936h0 |= 2;
        }
        notifyPropertyChanged(BR.menuItem);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73936h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73936h0 = 4L;
        }
        b0();
    }
}
