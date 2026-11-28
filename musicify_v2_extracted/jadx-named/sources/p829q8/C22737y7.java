package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import p000A.C0002c;
import p173I2.C2177e;
import p547a8.C8440a;
import p547a8.C8443d;

/* JADX INFO: renamed from: q8.y7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22737y7 extends AbstractC22720x7 {

    /* JADX INFO: renamed from: f0 */
    public final FrameLayout f75642f0;

    /* JADX INFO: renamed from: g0 */
    public final ConstraintLayout f75643g0;

    /* JADX INFO: renamed from: h0 */
    public long f75644h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22737y7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, null);
        super(view, (ImageView) objArrM11671C[5], interfaceC8877f, (CustomImageView) objArrM11671C[7], (CustomTextView) objArrM11671C[6], (CustomTextView) objArrM11671C[1], (CustomTextView) objArrM11671C[3]);
        this.f75644h0 = -1L;
        this.f75549X.setTag(null);
        this.f75550Y.setTag(null);
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[2];
        this.f75642f0 = frameLayout;
        frameLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[4];
        this.f75643g0 = constraintLayout;
        constraintLayout.setTag(null);
        this.f75551Z.setTag(null);
        this.f75552a0.setTag(null);
        this.f75553b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (311 == i10) {
            this.f75555d0 = (C8443d.a) obj;
            return true;
        }
        if (290 != i10) {
            return false;
        }
        mo29082o0((C8440a) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f75644h0;
            j11 = 0;
            this.f75644h0 = 0L;
        }
        C8440a c8440a = this.f75554c0;
        long j12 = 6;
        long j13 = j10 & 6;
        String str2 = null;
        int i15 = 0;
        if (j13 != 0) {
            if (c8440a != null) {
                str2 = c8440a.f29259b;
                i10 = c8440a.f29261d;
                z10 = c8440a.f29260c != null;
                z11 = c8440a.f29263f;
                z12 = c8440a.f29258a;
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
            String strM10d = C0002c.m10d(str2, " ");
            boolean z13 = i10 > 0;
            int i16 = z10 ? 0 : 8;
            int i17 = z11 ? 0 : 8;
            String string = this.f75553b0.getResources().getString(z12 ? R.string.selected : R.string.unselected);
            if ((j10 & j12) != j11) {
                j10 |= z13 ? 64L : 32L;
            }
            if ((j10 & j12) != j11) {
                j10 |= !z12 ? 256L : 128L;
            }
            i13 = z13 ? 0 : 4;
            String str3 = String.format(string, new Object[0]);
            i11 = !z12 ? 4 : 0;
            String strM10d2 = C0002c.m10d(strM10d, str3);
            String str4 = str2;
            str2 = strM10d2;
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
        boolean z14 = ((j10 & 32768) == j11 || c8440a == null) ? false : c8440a.f29264g;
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
            this.f75549X.setVisibility(i11);
            CustomImageView customImageView = this.f75550Y;
            DateFormat dateFormat = C21972G0.f71679a;
            customImageView.setImageResource(i10);
            this.f75550Y.setVisibility(i13);
            this.f75642f0.setVisibility(i15);
            this.f75643g0.setVisibility(i14);
            C2177e.m3548a(this.f75551Z, str);
            C2177e.m3548a(this.f75552a0, str);
            this.f75552a0.setVisibility(i18);
            C2177e.m3548a(this.f75553b0, str);
            this.f75553b0.setVisibility(i12);
            if (ViewDataBinding.f31006L >= 4) {
                this.f75552a0.setContentDescription(str);
                this.f75553b0.setContentDescription(str2);
            }
        }
    }

    @Override // p829q8.AbstractC22720x7
    /* JADX INFO: renamed from: o0 */
    public final void mo29082o0(C8440a c8440a) {
        this.f75554c0 = c8440a;
        synchronized (this) {
            this.f75644h0 |= 2;
        }
        notifyPropertyChanged(C13449BR.menuItem);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75644h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75644h0 = 4L;
        }
        m11684b0();
    }
}
