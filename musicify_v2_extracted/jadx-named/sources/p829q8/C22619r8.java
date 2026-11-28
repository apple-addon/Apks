package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.r8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22619r8 extends AbstractC21939E1 {

    /* JADX INFO: renamed from: f0 */
    public static final ViewDataBinding.C8869f f75085f0;

    /* JADX INFO: renamed from: c0 */
    public final AbstractC22578p1 f75086c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f75087d0;

    /* JADX INFO: renamed from: e0 */
    public long f75088e0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(5);
        f75085f0 = c8869f;
        c8869f.m11700a(1, new String[]{"button_group_play_shuffle"}, new int[]{4}, new int[]{R.layout.button_group_play_shuffle});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22619r8(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, f75085f0, null);
        super(interfaceC8877f, view, (LinearLayout) objArrM11671C[0], (View) objArrM11671C[3]);
        this.f75088e0 = -1L;
        m11689k(InterfaceC22696w0.class);
        ((LinearLayout) this.f71539X).setTag(null);
        ((FrameLayout) objArrM11671C[1]).setTag(null);
        AbstractC22578p1 abstractC22578p1 = (AbstractC22578p1) objArrM11671C[4];
        this.f75086c0 = abstractC22578p1;
        if (abstractC22578p1 != null) {
            abstractC22578p1.f31024l = this;
        }
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f75087d0 = customTextView;
        customTextView.setTag(null);
        this.f71542a0.setTag(null);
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
            this.f75088e0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f71541Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f75088e0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f71540Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f75088e0 |= 4;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CommonHeaderCollectionItem commonHeaderCollectionItem = (CommonHeaderCollectionItem) obj;
        m11695n0(0, commonHeaderCollectionItem);
        this.f71543b0 = commonHeaderCollectionItem;
        synchronized (this) {
            this.f75088e0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String subTitle;
        boolean zIsShowPlayShuffle;
        synchronized (this) {
            j10 = this.f75088e0;
            this.f75088e0 = 0L;
        }
        int i10 = this.f71541Z;
        InterfaceC11571R0 interfaceC11571R0 = (InterfaceC11571R0) this.f71540Y;
        CommonHeaderCollectionItem commonHeaderCollectionItem = (CommonHeaderCollectionItem) this.f71543b0;
        int i11 = 0;
        String str = null;
        if ((j10 & 11) != 0) {
            long j11 = j10 & 9;
            if (j11 != 0) {
                if (commonHeaderCollectionItem != null) {
                    zIsShowPlayShuffle = commonHeaderCollectionItem.isShowPlayShuffle();
                    subTitle = commonHeaderCollectionItem.getSubTitle();
                } else {
                    subTitle = null;
                    zIsShowPlayShuffle = false;
                }
                if (j11 != 0) {
                    j10 |= zIsShowPlayShuffle ? 32L : 16L;
                }
                i11 = zIsShowPlayShuffle ? 0 : 8;
                str = subTitle;
            }
        }
        if ((12 & j10) != 0) {
            this.f75086c0.mo29017o0(interfaceC11571R0);
        }
        if ((10 & j10) != 0) {
            this.f75086c0.setPosition(i10);
        }
        if ((j10 & 9) != 0) {
            this.f75086c0.f31017d.setVisibility(i11);
            C2177e.m3548a(this.f75087d0, str);
            if (ViewDataBinding.f31006L >= 4) {
                this.f75087d0.setContentDescription(str);
            }
        }
        if ((j10 & 11) != 0) {
            this.f31023k.mo11711p().mo16523a(i10, this.f71542a0, commonHeaderCollectionItem);
        }
        this.f75086c0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75088e0 != 0) {
                    return true;
                }
                return this.f75086c0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75088e0 = 8L;
        }
        this.f75086c0.mo11697x();
        m11684b0();
    }
}
