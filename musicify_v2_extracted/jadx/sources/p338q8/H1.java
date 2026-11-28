package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import java.text.DateFormat;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H1 extends G1 implements b.a, c.a {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final SparseIntArray f70063j0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomTextView f70064e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final TintableImageView f70065f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f70066g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final c f70067h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f70068i0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70063j0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public H1(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 7, null, f70063j0);
        super(fVar, view, (View) objArrC[6], (LinearLayout) objArrC[1], (TintableImageView) objArrC[2], (CustomTextView) objArrC[3]);
        this.f70068i0 = -1L;
        k(InterfaceC6171w0.class);
        ((LinearLayout) this.f69985c0).setTag(null);
        ((TintableImageView) this.f69986d0).setTag(null);
        this.f69980X.setTag(null);
        ((FrameLayout) objArrC[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[4];
        this.f70064e0 = customTextView;
        customTextView.setTag(null);
        TintableImageView tintableImageView = (TintableImageView) objArrC[5];
        this.f70065f0 = tintableImageView;
        tintableImageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70066g0 = new b(this, 1);
        this.f70067h0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70068i0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f70068i0 |= 8;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f70068i0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f69983a0;
        int i11 = this.f69984b0;
        CollectionItemView collectionItemView = this.f69982Z;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f69983a0;
        int i10 = this.f69984b0;
        CollectionItemView collectionItemView = this.f69982Z;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f69984b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70068i0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f69982Z = collectionItemView;
            synchronized (this) {
                this.f70068i0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f69983a0 = (R0) obj;
        synchronized (this) {
            this.f70068i0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int i10;
        Drawable iconDrawable;
        String title;
        String subTitle;
        int i11;
        synchronized (this) {
            j10 = this.f70068i0;
            this.f70068i0 = 0L;
        }
        CollectionItemView collectionItemView = this.f69982Z;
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
                int i13 = I8.f70159b;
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
            ((LinearLayout) this.f69985c0).setOnClickListener(this.f70066g0);
            ((LinearLayout) this.f69985c0).setOnLongClickListener(this.f70067h0);
        }
        if ((33 & j10) != j11) {
            this.f30570k.p();
            ((TintableImageView) this.f69986d0).setImageDrawable(iconDrawable);
            this.f30570k.p();
            CustomTextView customTextView = this.f69980X;
            DateFormat dateFormat = G0.f69971a;
            customTextView.setTextColor(((collectionItemView instanceof CommonHeaderCollectionItem) && ((CommonHeaderCollectionItem) collectionItemView).isShowCheckMark()) ? customTextView.getContext().getResources().getColor(R.color.color_primary) : customTextView.getContext().getResources().getColor(R.color.label_color));
            this.f70065f0.setVisibility(i12);
        }
        if ((j10 & 41) != j11) {
            e.a(this.f69980X, title);
        }
        if (j13 != j11) {
            e.a(this.f70064e0, spannedFromHtml);
            this.f70064e0.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70068i0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70068i0 = 32L;
        }
        b0();
    }
}
