package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.SocialProfile;

/* JADX INFO: renamed from: q8.Jb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22034Jb extends AbstractC22017Ib {

    /* JADX INFO: renamed from: c0 */
    public static final ViewDataBinding.C8869f f71991c0;

    /* JADX INFO: renamed from: a0 */
    public final AbstractC21983Gb f71992a0;

    /* JADX INFO: renamed from: b0 */
    public long f71993b0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(2);
        f71991c0 = c8869f;
        c8869f.m11700a(0, new String[]{"profile_list_item"}, new int[]{1}, new int[]{R.layout.profile_list_item});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22034Jb(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, f71991c0, null);
        this.f71993b0 = -1L;
        AbstractC21983Gb abstractC21983Gb = (AbstractC21983Gb) objArrM11671C[1];
        this.f71992a0 = abstractC21983Gb;
        if (abstractC21983Gb != null) {
            abstractC21983Gb.f31024l = this;
        }
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71993b0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f71877X = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f71993b0 |= 2;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (196 == i10) {
            ((Float) obj).getClass();
            return true;
        }
        if (336 == i10) {
            this.f71878Y = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71993b0 |= 8;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        SocialProfile socialProfile = (SocialProfile) obj;
        m11695n0(0, socialProfile);
        this.f71879Z = socialProfile;
        synchronized (this) {
            this.f71993b0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71993b0;
            this.f71993b0 = 0L;
        }
        InterfaceC11571R0 interfaceC11571R0 = this.f71877X;
        int i10 = this.f71878Y;
        SocialProfile socialProfile = (SocialProfile) this.f71879Z;
        long j11 = 24 & j10;
        long j12 = 17 & j10;
        if ((18 & j10) != 0) {
            this.f71992a0.mo28637p0(interfaceC11571R0);
        }
        if (j11 != 0) {
            this.f71992a0.setPosition(i10);
        }
        if ((j10 & 16) != 0) {
            this.f71992a0.getClass();
            this.f71992a0.mo28638q0(this.f31017d.getResources().getDimension(R.dimen.margin_24));
        }
        if (j12 != 0) {
            this.f71992a0.mo28636o0(socialProfile);
        }
        this.f71992a0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f71993b0 != 0) {
                    return true;
                }
                return this.f71992a0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71993b0 = 16L;
        }
        this.f71992a0.mo11697x();
        m11684b0();
    }
}
