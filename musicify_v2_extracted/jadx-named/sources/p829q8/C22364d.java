package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22364d extends AbstractC22346c {

    /* JADX INFO: renamed from: l0 */
    public static final ViewDataBinding.C8869f f73802l0;

    /* JADX INFO: renamed from: i0 */
    public final AbstractC22253Wa f73803i0;

    /* JADX INFO: renamed from: j0 */
    public final Space f73804j0;

    /* JADX INFO: renamed from: k0 */
    public long f73805k0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(5);
        f73802l0 = c8869f;
        c8869f.m11700a(0, new String[]{"paragraph_a2_body", "paragraph_a2_description"}, new int[]{3, 4}, new int[]{R.layout.paragraph_a2_body, R.layout.paragraph_a2_description});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22364d(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, f73802l0, null);
        super(interfaceC8877f, view, (AbstractC22168Ra) objArrM11671C[3], (CustomTextView) objArrM11671C[1]);
        this.f73805k0 = -1L;
        AbstractC22168Ra abstractC22168Ra = this.f73658X;
        if (abstractC22168Ra != null) {
            abstractC22168Ra.f31024l = this;
        }
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        AbstractC22253Wa abstractC22253Wa = (AbstractC22253Wa) objArrM11671C[4];
        this.f73803i0 = abstractC22253Wa;
        if (abstractC22253Wa != null) {
            abstractC22253Wa.f31024l = this;
        }
        Space space = (Space) objArrM11671C[2];
        this.f73804j0 = space;
        space.setTag(null);
        this.f73659Y.setTag(null);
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
            this.f73805k0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (170 == i10) {
            this.f73662b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73805k0 |= 2;
            }
            notifyPropertyChanged(C13449BR.hideEllipse);
            m11684b0();
            return true;
        }
        if (134 == i10) {
            this.f73668h0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f73805k0 |= 4;
            }
            notifyPropertyChanged(134);
            m11684b0();
            return true;
        }
        if (229 == i10) {
            this.f73664d0 = (Boolean) obj;
            synchronized (this) {
                this.f73805k0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isGroup);
            m11684b0();
            return true;
        }
        if (221 == i10) {
            this.f73667g0 = (Boolean) obj;
            synchronized (this) {
                this.f73805k0 |= 16;
            }
            notifyPropertyChanged(C13449BR.isExpanded);
            m11684b0();
            return true;
        }
        if (179 == i10) {
            this.f73663c0 = (String) obj;
            synchronized (this) {
                this.f73805k0 |= 32;
            }
            notifyPropertyChanged(C13449BR.hometown);
            m11684b0();
            return true;
        }
        if (47 == i10) {
            this.f73665e0 = (String) obj;
            synchronized (this) {
                this.f73805k0 |= 64;
            }
            notifyPropertyChanged(47);
            m11684b0();
            return true;
        }
        if (152 == i10) {
            this.f73666f0 = (String) obj;
            synchronized (this) {
                this.f73805k0 |= 128;
            }
            notifyPropertyChanged(C13449BR.genre);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f73660Z = (String) obj;
            synchronized (this) {
                this.f73805k0 |= 256;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (108 != i10) {
            return false;
        }
        this.f73661a0 = (String) obj;
        synchronized (this) {
            this.f73805k0 |= 512;
        }
        notifyPropertyChanged(108);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f73805k0;
            this.f73805k0 = 0L;
        }
        boolean z10 = this.f73662b0;
        View.OnClickListener onClickListener = this.f73668h0;
        Boolean bool = this.f73664d0;
        Boolean bool2 = this.f73667g0;
        String str = this.f73663c0;
        String str2 = this.f73665e0;
        String str3 = this.f73666f0;
        String str4 = this.f73660Z;
        String str5 = this.f73661a0;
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
            this.f73658X.mo28731o0(onClickListener);
        }
        if ((1026 & j10) != 0) {
            this.f73658X.mo28732p0(z10);
            this.f73803i0.getClass();
        }
        if ((1040 & j10) != 0) {
            this.f73658X.mo28733q0(bool2);
        }
        if (j15 != 0) {
            this.f73658X.setText(str5);
        }
        if ((1032 & j10) != 0) {
            this.f73803i0.mo28839r0(bool);
        }
        if (j12 != 0) {
            this.f73803i0.mo28836o0(str2);
        }
        if (j13 != 0) {
            this.f73803i0.mo28837p0(str3);
        }
        if ((j10 & 1056) != 0) {
            this.f73803i0.mo28838q0(str);
            this.f73804j0.setVisibility(i11);
        }
        if (j14 != 0) {
            C2177e.m3548a(this.f73659Y, str4);
        }
        this.f73658X.m11692m();
        this.f73803i0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73805k0 != 0) {
                    return true;
                }
                return this.f73658X.mo11696v() || this.f73803i0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73805k0 = 1024L;
        }
        this.f73658X.mo11697x();
        this.f73803i0.mo11697x();
        m11684b0();
    }
}
