package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.SocialProfile;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Jb extends Ib {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final ViewDataBinding.f f70283c0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Gb f70284a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f70285b0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(2);
        f70283c0 = fVar;
        fVar.a(0, new String[]{"profile_list_item"}, new int[]{1}, new int[]{R.layout.profile_list_item});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jb(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, f70283c0, null);
        this.f70285b0 = -1L;
        Gb gb2 = (Gb) objArrC[1];
        this.f70284a0 = gb2;
        if (gb2 != null) {
            gb2.l = this;
        }
        ((FrameLayout) objArrC[0]).setTag(null);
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
            this.f70285b0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f70169X = (R0) obj;
            synchronized (this) {
                this.f70285b0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (196 == i10) {
            ((Float) obj).getClass();
            return true;
        }
        if (336 == i10) {
            this.f70170Y = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70285b0 |= 8;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        SocialProfile socialProfile = (SocialProfile) obj;
        n0(0, socialProfile);
        this.f70171Z = socialProfile;
        synchronized (this) {
            this.f70285b0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70285b0;
            this.f70285b0 = 0L;
        }
        R0 r10 = this.f70169X;
        int i10 = this.f70170Y;
        SocialProfile socialProfile = (SocialProfile) this.f70171Z;
        long j11 = 24 & j10;
        long j12 = 17 & j10;
        if ((18 & j10) != 0) {
            this.f70284a0.p0(r10);
        }
        if (j11 != 0) {
            this.f70284a0.setPosition(i10);
        }
        if ((j10 & 16) != 0) {
            this.f70284a0.getClass();
            this.f70284a0.q0(this.f30564d.getResources().getDimension(R.dimen.margin_24));
        }
        if (j12 != 0) {
            this.f70284a0.o0(socialProfile);
        }
        this.f70284a0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70285b0 != 0) {
                    return true;
                }
                return this.f70284a0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70285b0 = 16L;
        }
        this.f70284a0.x();
        b0();
    }
}
