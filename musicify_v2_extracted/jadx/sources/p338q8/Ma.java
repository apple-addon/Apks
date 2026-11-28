package p338q8;

import I2.e;
import U8.a;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ma extends G1 implements a.InterfaceC0232a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final SparseIntArray f70562g0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final a f70563e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f70564f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70562g0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Ma(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, f70562g0);
        super(fVar, view, (View) objArrC[4], (CustomTextView) objArrC[3], (SwitchCompat) objArrC[1], (CustomTextView) objArrC[2]);
        this.f70564f0 = -1L;
        ((RelativeLayout) objArrC[0]).setTag(null);
        this.f69980X.setTag(null);
        ((SwitchCompat) this.f69985c0).setTag(null);
        ((CustomTextView) this.f69986d0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70563e0 = new a(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70564f0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f70564f0 |= 8;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f70564f0 |= 16;
        }
        return true;
    }

    @Override // U8.a.InterfaceC0232a
    public final void i(int i10, CompoundButton compoundButton, boolean z10) {
        R0 r10 = this.f69983a0;
        int i11 = this.f69984b0;
        CollectionItemView collectionItemView = this.f69982Z;
        if (r10 == null || compoundButton == null) {
            return;
        }
        r10.e(compoundButton, compoundButton.isChecked(), collectionItemView, i11);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f69983a0 = (R0) obj;
            synchronized (this) {
                this.f70564f0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f69984b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70564f0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f69982Z = collectionItemView;
        synchronized (this) {
            this.f70564f0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.f70564f0;
            this.f70564f0 = 0L;
        }
        CollectionItemView collectionItemView = this.f69982Z;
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
            e.a(this.f69980X, title);
        }
        if ((32 & j10) != 0) {
            ((SwitchCompat) this.f69985c0).setOnCheckedChangeListener(this.f70563e0);
        }
        if ((j10 & 41) != 0) {
            e.a((CustomTextView) this.f69986d0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70564f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70564f0 = 32L;
        }
        b0();
    }
}
