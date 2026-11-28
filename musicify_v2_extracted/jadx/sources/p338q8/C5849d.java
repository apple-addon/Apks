package p338q8;

import I2.e;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5849d extends AbstractC5832c {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final ViewDataBinding.f f72094l0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final Wa f72095i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final Space f72096j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f72097k0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(5);
        f72094l0 = fVar;
        fVar.a(0, new String[]{"paragraph_a2_body", "paragraph_a2_description"}, new int[]{3, 4}, new int[]{R.layout.paragraph_a2_body, R.layout.paragraph_a2_description});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5849d(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, f72094l0, null);
        super(fVar, view, (Ra) objArrC[3], (CustomTextView) objArrC[1]);
        this.f72097k0 = -1L;
        Ra ra2 = this.f71950X;
        if (ra2 != null) {
            ra2.l = this;
        }
        ((LinearLayout) objArrC[0]).setTag(null);
        Wa wa2 = (Wa) objArrC[4];
        this.f72095i0 = wa2;
        if (wa2 != null) {
            wa2.l = this;
        }
        Space space = (Space) objArrC[2];
        this.f72096j0 = space;
        space.setTag(null);
        this.f71951Y.setTag(null);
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
            this.f72097k0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (170 == i10) {
            this.f71954b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72097k0 |= 2;
            }
            notifyPropertyChanged(BR.hideEllipse);
            b0();
            return true;
        }
        if (134 == i10) {
            this.f71960h0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f72097k0 |= 4;
            }
            notifyPropertyChanged(134);
            b0();
            return true;
        }
        if (229 == i10) {
            this.f71956d0 = (Boolean) obj;
            synchronized (this) {
                this.f72097k0 |= 8;
            }
            notifyPropertyChanged(BR.isGroup);
            b0();
            return true;
        }
        if (221 == i10) {
            this.f71959g0 = (Boolean) obj;
            synchronized (this) {
                this.f72097k0 |= 16;
            }
            notifyPropertyChanged(BR.isExpanded);
            b0();
            return true;
        }
        if (179 == i10) {
            this.f71955c0 = (String) obj;
            synchronized (this) {
                this.f72097k0 |= 32;
            }
            notifyPropertyChanged(BR.hometown);
            b0();
            return true;
        }
        if (47 == i10) {
            this.f71957e0 = (String) obj;
            synchronized (this) {
                this.f72097k0 |= 64;
            }
            notifyPropertyChanged(47);
            b0();
            return true;
        }
        if (152 == i10) {
            this.f71958f0 = (String) obj;
            synchronized (this) {
                this.f72097k0 |= 128;
            }
            notifyPropertyChanged(BR.genre);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f71952Z = (String) obj;
            synchronized (this) {
                this.f72097k0 |= 256;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (108 != i10) {
            return false;
        }
        this.f71953a0 = (String) obj;
        synchronized (this) {
            this.f72097k0 |= 512;
        }
        notifyPropertyChanged(108);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72097k0;
            this.f72097k0 = 0L;
        }
        boolean z10 = this.f71954b0;
        View.OnClickListener onClickListener = this.f71960h0;
        Boolean bool = this.f71956d0;
        Boolean bool2 = this.f71959g0;
        String str = this.f71955c0;
        String str2 = this.f71957e0;
        String str3 = this.f71958f0;
        String str4 = this.f71952Z;
        String str5 = this.f71953a0;
        long j11 = j10 & 1056;
        int i10 = 0;
        if (j11 != 0) {
            boolean z11 = str != null;
            if (j11 != 0) {
                j10 |= z11 ? 4096L : 2048L;
            }
            if (!z11) {
                i10 = 8;
            }
        }
        int i11 = i10;
        long j12 = j10 & 1088;
        long j13 = j10 & 1152;
        long j14 = j10 & 1280;
        long j15 = j10 & 1536;
        if ((j10 & 1028) != 0) {
            this.f71950X.o0(onClickListener);
        }
        if ((1026 & j10) != 0) {
            this.f71950X.p0(z10);
            this.f72095i0.getClass();
        }
        if ((1040 & j10) != 0) {
            this.f71950X.q0(bool2);
        }
        if (j15 != 0) {
            this.f71950X.setText(str5);
        }
        if ((1032 & j10) != 0) {
            this.f72095i0.r0(bool);
        }
        if (j12 != 0) {
            this.f72095i0.o0(str2);
        }
        if (j13 != 0) {
            this.f72095i0.p0(str3);
        }
        if ((j10 & 1056) != 0) {
            this.f72095i0.q0(str);
            this.f72096j0.setVisibility(i11);
        }
        if (j14 != 0) {
            e.a(this.f71951Y, str4);
        }
        this.f71950X.m();
        this.f72095i0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72097k0 != 0) {
                    return true;
                }
                return this.f71950X.v() || this.f72095i0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72097k0 = 1024L;
        }
        this.f71950X.x();
        this.f72095i0.x();
        b0();
    }
}
