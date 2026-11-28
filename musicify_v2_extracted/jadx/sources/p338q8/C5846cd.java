package p338q8;

import I2.e;
import U8.a;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.cd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5846cd extends AbstractC5987l2 implements a.InterfaceC0232a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final SparseIntArray f72051h0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomImageView f72052d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomTextView f72053e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final a f72054f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72055g0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72051h0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 5);
        sparseIntArray.put(R.id.title_area, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5846cd(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 7, null, f72051h0);
        CustomCheckBox customCheckBox = (CustomCheckBox) objArrC[1];
        View view2 = (View) objArrC[5];
        ImageView imageView = (ImageView) objArrC[4];
        super(fVar, view, customCheckBox, view2, imageView);
        this.f72055g0 = -1L;
        ((CustomCheckBox) this.f72836X).setTag(null);
        ((ImageView) this.f72840b0).setTag(null);
        ((LinearLayout) objArrC[0]).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[2];
        this.f72052d0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[3];
        this.f72053e0 = customTextView;
        customTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72054f0 = new a(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72055g0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72055g0 |= 8;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f72055g0 |= 16;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f72055g0 |= 32;
        }
        return true;
    }

    @Override // U8.a.InterfaceC0232a
    public final void i(int i10, CompoundButton compoundButton, boolean z10) {
        R0 r10 = this.f72837Y;
        int i11 = this.f72838Z;
        CollectionItemView collectionItemView = this.f72841c0;
        if (r10 != null) {
            r10.e(compoundButton, z10, collectionItemView, i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f72838Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72055g0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f72837Y = (R0) obj;
            synchronized (this) {
                this.f72055g0 |= 4;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f72841c0 = collectionItemView;
        synchronized (this) {
            this.f72055g0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String str;
        String string;
        String[] strArr;
        String imageUrl;
        String[] imageUrls;
        synchronized (this) {
            j10 = this.f72055g0;
            this.f72055g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72841c0;
        String title = null;
        boolean zIsSharedPlaylist = false;
        float imageAspectRatio = 0.0f;
        if ((121 & j10) != 0) {
            if ((j10 & 89) == 0 || collectionItemView == null) {
                imageUrl = null;
                imageUrls = null;
            } else {
                imageUrl = collectionItemView.getImageUrl();
                imageUrls = collectionItemView.getImageUrls();
            }
            if ((j10 & 65) != 0 && collectionItemView != null) {
                zIsSharedPlaylist = collectionItemView.isSharedPlaylist();
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
            if ((j10 & 97) != 0) {
                title = collectionItemView != null ? collectionItemView.getTitle() : null;
                string = ((ImageView) this.f72840b0).getResources().getString(R.string.ax_drag_instructions_with_title, title);
                String str2 = title;
                title = imageUrl;
                str = str2;
                strArr = imageUrls;
            } else {
                string = null;
                strArr = imageUrls;
                title = imageUrl;
                str = null;
            }
        } else {
            str = null;
            string = null;
            strArr = null;
        }
        if ((65 & j10) != r4) {
            I2.a.a((CustomCheckBox) this.f72836X, zIsSharedPlaylist);
            this.f72052d0.setAspectRatio(imageAspectRatio);
        }
        if ((64 & j10) != r4) {
            ((CustomCheckBox) this.f72836X).setOnCheckedChangeListener(this.f72054f0);
        }
        if ((j10 & 97) != r4) {
            if (ViewDataBinding.f30553L >= 4) {
                ((ImageView) this.f72840b0).setContentDescription(string);
            }
            e.a(this.f72053e0, str);
        }
        if ((j10 & 89) != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f72052d0, title, collectionItemView, null, null, strArr, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72055g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72055g0 = 64L;
        }
        b0();
    }
}
