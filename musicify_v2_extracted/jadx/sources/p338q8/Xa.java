package p338q8;

import I2.e;
import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Xa extends Wa {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f71553b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f71554c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Space f71555d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomTextView f71556e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CustomTextView f71557f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Space f71558g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final CustomTextView f71559h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final CustomTextView f71560i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f71561j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Xa(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 9, null, null);
        this.f71561j0 = -1L;
        ((LinearLayout) objArrC[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[1];
        this.f71553b0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[2];
        this.f71554c0 = customTextView2;
        customTextView2.setTag(null);
        Space space = (Space) objArrC[3];
        this.f71555d0 = space;
        space.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrC[4];
        this.f71556e0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrC[5];
        this.f71557f0 = customTextView4;
        customTextView4.setTag(null);
        Space space2 = (Space) objArrC[6];
        this.f71558g0 = space2;
        space2.setTag(null);
        CustomTextView customTextView5 = (CustomTextView) objArrC[7];
        this.f71559h0 = customTextView5;
        customTextView5.setTag(null);
        CustomTextView customTextView6 = (CustomTextView) objArrC[8];
        this.f71560i0 = customTextView6;
        customTextView6.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (170 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (229 == i10) {
            r0((Boolean) obj);
            return true;
        }
        if (179 == i10) {
            q0((String) obj);
            return true;
        }
        if (152 == i10) {
            p0((String) obj);
            return true;
        }
        if (47 == i10) {
            o0((String) obj);
            return true;
        }
        if (174 != i10) {
            return false;
        }
        ((Boolean) obj).getClass();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006a A[PHI: r2
      0x006a: PHI (r2v2 long) = (r2v1 long), (r2v12 long) binds: [B:20:0x0050, B:29:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4 A[PHI: r2
      0x00b4: PHI (r2v5 long) = (r2v4 long), (r2v8 long) binds: [B:49:0x009f, B:58:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String string;
        int i10;
        long j11;
        int i11;
        int i12;
        Resources resources;
        int i13;
        synchronized (this) {
            j10 = this.f71561j0;
            this.f71561j0 = 0L;
        }
        Boolean bool = this.f71447Y;
        String str = this.f71449a0;
        String str2 = this.f71446X;
        String str3 = this.f71448Z;
        long j12 = j10 & 132;
        if (j12 != 0) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j12 != 0) {
                j10 |= zF0 ? 32768L : 16384L;
            }
            if (zF0) {
                resources = this.f71556e0.getResources();
                i13 = R.string.formed;
            } else {
                resources = this.f71556e0.getResources();
                i13 = R.string.born;
            }
            string = resources.getString(i13);
        } else {
            string = null;
        }
        long j13 = j10 & 136;
        if (j13 == 0) {
            i10 = 0;
        } else {
            boolean z10 = str != null;
            if (j13 != 0) {
                j10 |= z10 ? 2048L : 1024L;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j14 = j10 & 144;
        if (j14 != 0) {
            boolean z11 = str2 != null;
            if (j14 != 0) {
                j10 |= z11 ? 512L : 256L;
            }
            i11 = z11 ? 0 : 8;
            j11 = 0;
        } else {
            j11 = 0;
            i11 = 0;
        }
        long j15 = j10 & 160;
        if (j15 != j11) {
            boolean z12 = str3 != null;
            if (j15 != j11) {
                j10 |= z12 ? 8192L : 4096L;
            }
            i12 = z12 ? 0 : 8;
        }
        if ((136 & j10) != j11) {
            this.f71553b0.setVisibility(i10);
            e.a(this.f71554c0, str);
            this.f71554c0.setVisibility(i10);
        }
        if ((j10 & 160) != j11) {
            this.f71555d0.setVisibility(i12);
            this.f71556e0.setVisibility(i12);
            e.a(this.f71557f0, str3);
            this.f71557f0.setVisibility(i12);
        }
        if ((j10 & 132) != j11) {
            e.a(this.f71556e0, string);
        }
        if ((j10 & 144) != j11) {
            this.f71558g0.setVisibility(i11);
            this.f71559h0.setVisibility(i11);
            e.a(this.f71560i0, str2);
            this.f71560i0.setVisibility(i11);
        }
    }

    @Override // p338q8.Wa
    public final void o0(String str) {
        this.f71448Z = str;
        synchronized (this) {
            this.f71561j0 |= 32;
        }
        notifyPropertyChanged(47);
        b0();
    }

    @Override // p338q8.Wa
    public final void p0(String str) {
        this.f71446X = str;
        synchronized (this) {
            this.f71561j0 |= 16;
        }
        notifyPropertyChanged(BR.genre);
        b0();
    }

    @Override // p338q8.Wa
    public final void q0(String str) {
        this.f71449a0 = str;
        synchronized (this) {
            this.f71561j0 |= 8;
        }
        notifyPropertyChanged(BR.hometown);
        b0();
    }

    @Override // p338q8.Wa
    public final void r0(Boolean bool) {
        this.f71447Y = bool;
        synchronized (this) {
            this.f71561j0 |= 4;
        }
        notifyPropertyChanged(BR.isGroup);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71561j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71561j0 = 128L;
        }
        b0();
    }
}
