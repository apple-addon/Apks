package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2173a;
import p173I2.C2177e;
import p427U8.C6668a;

/* JADX INFO: renamed from: q8.cd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22360cd extends AbstractC22511l2 implements C6668a.a {

    /* JADX INFO: renamed from: h0 */
    public static final SparseIntArray f73759h0;

    /* JADX INFO: renamed from: d0 */
    public final CustomImageView f73760d0;

    /* JADX INFO: renamed from: e0 */
    public final CustomTextView f73761e0;

    /* JADX INFO: renamed from: f0 */
    public final C6668a f73762f0;

    /* JADX INFO: renamed from: g0 */
    public long f73763g0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73759h0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 5);
        sparseIntArray.put(R.id.title_area, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22360cd(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, f73759h0);
        CustomCheckBox customCheckBox = (CustomCheckBox) objArrM11671C[1];
        View view2 = (View) objArrM11671C[5];
        ImageView imageView = (ImageView) objArrM11671C[4];
        super(interfaceC8877f, view, customCheckBox, view2, imageView);
        this.f73763g0 = -1L;
        ((CustomCheckBox) this.f74544X).setTag(null);
        ((ImageView) this.f74548b0).setTag(null);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        this.f73760d0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[3];
        this.f73761e0 = customTextView;
        customTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73762f0 = new C6668a(this, 1);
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
                this.f73763g0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73763g0 |= 8;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f73763g0 |= 16;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f73763g0 |= 32;
        }
        return true;
    }

    @Override // p427U8.C6668a.a
    /* JADX INFO: renamed from: i */
    public final void mo9029i(int i10, CompoundButton compoundButton, boolean z10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74545Y;
        int i11 = this.f74546Z;
        CollectionItemView collectionItemView = this.f74549c0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2727e(compoundButton, z10, collectionItemView, i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f74546Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73763g0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f74545Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f73763g0 |= 4;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f74549c0 = collectionItemView;
        synchronized (this) {
            this.f73763g0 |= 1;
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
        String string;
        String[] strArr;
        String imageUrl;
        String[] imageUrls;
        synchronized (this) {
            j10 = this.f73763g0;
            this.f73763g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f74549c0;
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
                string = ((ImageView) this.f74548b0).getResources().getString(R.string.ax_drag_instructions_with_title, title);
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
            C2173a.m3547a((CustomCheckBox) this.f74544X, zIsSharedPlaylist);
            this.f73760d0.setAspectRatio(imageAspectRatio);
        }
        if ((64 & j10) != r4) {
            ((CustomCheckBox) this.f74544X).setOnCheckedChangeListener(this.f73762f0);
        }
        if ((j10 & 97) != r4) {
            if (ViewDataBinding.f31006L >= 4) {
                ((ImageView) this.f74548b0).setContentDescription(string);
            }
            C2177e.m3548a(this.f73761e0, str);
        }
        if ((j10 & 89) != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73760d0, title, collectionItemView, null, null, strArr, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73763g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73763g0 = 64L;
        }
        m11684b0();
    }
}
