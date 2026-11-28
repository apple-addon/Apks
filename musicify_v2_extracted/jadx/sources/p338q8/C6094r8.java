package p338q8;

import I2.e;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CommonHeaderCollectionItem;

/* JADX INFO: renamed from: q8.r8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6094r8 extends E1 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final ViewDataBinding.f f73377f0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final AbstractC6054p1 f73378c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomTextView f73379d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f73380e0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(5);
        f73377f0 = fVar;
        fVar.a(1, new String[]{"button_group_play_shuffle"}, new int[]{4}, new int[]{R.layout.button_group_play_shuffle});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6094r8(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, f73377f0, null);
        super(fVar, view, (LinearLayout) objArrC[0], (View) objArrC[3]);
        this.f73380e0 = -1L;
        k(InterfaceC6171w0.class);
        ((LinearLayout) this.f69831X).setTag(null);
        ((FrameLayout) objArrC[1]).setTag(null);
        AbstractC6054p1 abstractC6054p1 = (AbstractC6054p1) objArrC[4];
        this.f73378c0 = abstractC6054p1;
        if (abstractC6054p1 != null) {
            abstractC6054p1.l = this;
        }
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f73379d0 = customTextView;
        customTextView.setTag(null);
        this.f69834a0.setTag(null);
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
            this.f73380e0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f69833Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73380e0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f69832Y = (R0) obj;
            synchronized (this) {
                this.f73380e0 |= 4;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CommonHeaderCollectionItem commonHeaderCollectionItem = (CommonHeaderCollectionItem) obj;
        n0(0, commonHeaderCollectionItem);
        this.f69835b0 = commonHeaderCollectionItem;
        synchronized (this) {
            this.f73380e0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String subTitle;
        boolean zIsShowPlayShuffle;
        synchronized (this) {
            j10 = this.f73380e0;
            this.f73380e0 = 0L;
        }
        int i10 = this.f69833Z;
        R0 r10 = (R0) this.f69832Y;
        CommonHeaderCollectionItem commonHeaderCollectionItem = (CommonHeaderCollectionItem) this.f69835b0;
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
            this.f73378c0.o0(r10);
        }
        if ((10 & j10) != 0) {
            this.f73378c0.setPosition(i10);
        }
        if ((j10 & 9) != 0) {
            this.f73378c0.f30564d.setVisibility(i11);
            e.a(this.f73379d0, str);
            if (ViewDataBinding.f30553L >= 4) {
                this.f73379d0.setContentDescription(str);
            }
        }
        if ((j10 & 11) != 0) {
            this.f30570k.p().a(i10, this.f69834a0, commonHeaderCollectionItem);
        }
        this.f73378c0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73380e0 != 0) {
                    return true;
                }
                return this.f73378c0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73380e0 = 8L;
        }
        this.f73378c0.x();
        b0();
    }
}
