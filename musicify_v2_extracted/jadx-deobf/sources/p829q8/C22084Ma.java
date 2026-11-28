package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.C6668a;

/* JADX INFO: renamed from: q8.Ma */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22084Ma extends AbstractC21973G1 implements C6668a.a {

    /* JADX INFO: renamed from: g0 */
    public static final SparseIntArray f72270g0;

    /* JADX INFO: renamed from: e0 */
    public final C6668a f72271e0;

    /* JADX INFO: renamed from: f0 */
    public long f72272f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72270g0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22084Ma(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, f72270g0);
        super(interfaceC8877f, view, (View) objArrM11671C[4], (CustomTextView) objArrM11671C[3], (SwitchCompat) objArrM11671C[1], (CustomTextView) objArrM11671C[2]);
        this.f72272f0 = -1L;
        ((RelativeLayout) objArrM11671C[0]).setTag(null);
        this.f71688X.setTag(null);
        ((SwitchCompat) this.f71693c0).setTag(null);
        ((CustomTextView) this.f71694d0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72271e0 = new C6668a(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72272f0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72272f0 |= 8;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f72272f0 |= 16;
        }
        return true;
    }

    @Override // p427U8.C6668a.a
    /* JADX INFO: renamed from: i */
    public final void mo9029i(int i10, CompoundButton compoundButton, boolean z10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71691a0;
        int i11 = this.f71692b0;
        CollectionItemView collectionItemView = this.f71690Z;
        if (interfaceC11571R0 == null || compoundButton == null) {
            return;
        }
        interfaceC11571R0.mo2727e(compoundButton, compoundButton.isChecked(), collectionItemView, i11);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f71691a0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f72272f0 |= 2;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f71692b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72272f0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f71690Z = collectionItemView;
        synchronized (this) {
            this.f72272f0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.f72272f0;
            this.f72272f0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71690Z;
        String title = null;
        if ((57 & j10) != 0) {
            String subTitle = ((j10 & 49) == 0 || collectionItemView == null) ? null : collectionItemView.getSubTitle();
            if ((j10 & 41) != 0 && collectionItemView != null) {
                title = collectionItemView.getTitle();
            }
            str = title;
            title = subTitle;
        } else {
            str = null;
        }
        if ((49 & j10) != 0) {
            C2177e.m3548a(this.f71688X, title);
        }
        if ((32 & j10) != 0) {
            ((SwitchCompat) this.f71693c0).setOnCheckedChangeListener(this.f72271e0);
        }
        if ((j10 & 41) != 0) {
            C2177e.m3548a((CustomTextView) this.f71694d0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72272f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72272f0 = 32L;
        }
        m11684b0();
    }
}
