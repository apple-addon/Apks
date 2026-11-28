package p829q8;

import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import java.text.DateFormat;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.H1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21990H1 extends AbstractC21973G1 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: j0 */
    public static final SparseIntArray f71771j0;

    /* JADX INFO: renamed from: e0 */
    public final CustomTextView f71772e0;

    /* JADX INFO: renamed from: f0 */
    public final TintableImageView f71773f0;

    /* JADX INFO: renamed from: g0 */
    public final ViewOnClickListenerC6669b f71774g0;

    /* JADX INFO: renamed from: h0 */
    public final ViewOnLongClickListenerC6670c f71775h0;

    /* JADX INFO: renamed from: i0 */
    public long f71776i0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71771j0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21990H1(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, f71771j0);
        super(interfaceC8877f, view, (View) objArrM11671C[6], (LinearLayout) objArrM11671C[1], (TintableImageView) objArrM11671C[2], (CustomTextView) objArrM11671C[3]);
        this.f71776i0 = -1L;
        m11689k(InterfaceC22696w0.class);
        ((LinearLayout) this.f71693c0).setTag(null);
        ((TintableImageView) this.f71694d0).setTag(null);
        this.f71688X.setTag(null);
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[4];
        this.f71772e0 = customTextView;
        customTextView.setTag(null);
        TintableImageView tintableImageView = (TintableImageView) objArrM11671C[5];
        this.f71773f0 = tintableImageView;
        tintableImageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71774g0 = new ViewOnClickListenerC6669b(this, 1);
        this.f71775h0 = new ViewOnLongClickListenerC6670c(this, 2);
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
                this.f71776i0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71776i0 |= 8;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f71776i0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71691a0;
        int i11 = this.f71692b0;
        CollectionItemView collectionItemView = this.f71690Z;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71691a0;
        int i10 = this.f71692b0;
        CollectionItemView collectionItemView = this.f71690Z;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f71692b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71776i0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f71690Z = collectionItemView;
            synchronized (this) {
                this.f71776i0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f71691a0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f71776i0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        int i10;
        Drawable iconDrawable;
        String title;
        String subTitle;
        int i11;
        synchronized (this) {
            j10 = this.f71776i0;
            this.f71776i0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71690Z;
        int i12 = 0;
        Spanned spannedFromHtml = null;
        if ((57 & j10) != 0) {
            long j12 = j10 & 49;
            if (j12 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                boolean z10 = subTitle != null;
                i11 = subTitle != null ? 0 : 1;
                if (j12 != 0) {
                    j10 |= z10 ? 128L : 64L;
                }
                if ((j10 & 49) != 0) {
                    j10 |= i11 != 0 ? 512L : 256L;
                }
                i10 = z10 ? 0 : 8;
            } else {
                i10 = 0;
                i11 = 0;
                subTitle = null;
            }
            if ((j10 & 33) != 0) {
                int i13 = C22014I8.f71867b;
                j11 = 0;
                i12 = ((collectionItemView instanceof CommonHeaderCollectionItem) && ((CommonHeaderCollectionItem) collectionItemView).isShowCheckMark()) ? 0 : 8;
                if (collectionItemView != null) {
                    iconDrawable = collectionItemView.getIconDrawable();
                }
                if ((j10 & 41) != j11 || collectionItemView == null) {
                    title = null;
                } else {
                    title = collectionItemView.getTitle();
                }
                i12 = i11;
            } else {
                j11 = 0;
            }
            iconDrawable = null;
            if ((j10 & 41) != j11) {
                title = null;
            } else {
                title = null;
            }
            i12 = i11;
        } else {
            j11 = 0;
            i12 = 0;
            i10 = 0;
            iconDrawable = null;
            title = null;
            subTitle = null;
        }
        long j13 = 49 & j10;
        if (j13 != j11) {
            if (i12 != 0) {
                subTitle = "";
            }
            spannedFromHtml = Html.fromHtml(subTitle);
        }
        if ((j10 & 32) != j11) {
            ((LinearLayout) this.f71693c0).setOnClickListener(this.f71774g0);
            ((LinearLayout) this.f71693c0).setOnLongClickListener(this.f71775h0);
        }
        if ((33 & j10) != j11) {
            this.f31023k.mo11711p();
            ((TintableImageView) this.f71694d0).setImageDrawable(iconDrawable);
            this.f31023k.mo11711p();
            CustomTextView customTextView = this.f71688X;
            DateFormat dateFormat = C21972G0.f71679a;
            customTextView.setTextColor(((collectionItemView instanceof CommonHeaderCollectionItem) && ((CommonHeaderCollectionItem) collectionItemView).isShowCheckMark()) ? customTextView.getContext().getResources().getColor(R.color.color_primary) : customTextView.getContext().getResources().getColor(R.color.label_color));
            this.f71773f0.setVisibility(i12);
        }
        if ((j10 & 41) != j11) {
            C2177e.m3548a(this.f71688X, title);
        }
        if (j13 != j11) {
            C2177e.m3548a(this.f71772e0, spannedFromHtml);
            this.f71772e0.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71776i0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71776i0 = 32L;
        }
        m11684b0();
    }
}
