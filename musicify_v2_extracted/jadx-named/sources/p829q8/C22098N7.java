package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.N7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22098N7 extends AbstractC22081M7 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: k0 */
    public static final SparseIntArray f72357k0;

    /* JADX INFO: renamed from: g0 */
    public final ConstraintLayout f72358g0;

    /* JADX INFO: renamed from: h0 */
    public final ViewOnClickListenerC6669b f72359h0;

    /* JADX INFO: renamed from: i0 */
    public final ViewOnLongClickListenerC6670c f72360i0;

    /* JADX INFO: renamed from: j0 */
    public long f72361j0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72357k0 = sparseIntArray;
        sparseIntArray.put(R.id.top_guideline, 7);
        sparseIntArray.put(R.id.bottom_guideline, 8);
        sparseIntArray.put(R.id.height_calculation, 9);
        sparseIntArray.put(R.id.image_text_horizontal_space, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22098N7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 11, null, f72357k0);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[4];
        View view2 = (View) objArrM11671C[6];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[5];
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[3];
        super(view, view2, interfaceC8877f, customImageView, customTextView, customTextView2, customTextView3, customTextView4);
        this.f72361j0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f72235Y.setTag(null);
        ((CustomTextView) this.f72239c0).setTag(null);
        this.f72242f0.setTag(null);
        this.f72234X.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
        this.f72358g0 = constraintLayout;
        constraintLayout.setTag(null);
        ((CustomTextView) this.f72240d0).setTag(null);
        ((CustomTextView) this.f72241e0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72359h0 = new ViewOnClickListenerC6669b(this, 1);
        this.f72360i0 = new ViewOnLongClickListenerC6670c(this, 2);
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
                this.f72361j0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72361j0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72361j0 |= 16;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f72361j0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72237a0;
        int i11 = this.f72238b0;
        CollectionItemView collectionItemView = this.f72236Z;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72237a0;
        int i10 = this.f72238b0;
        CollectionItemView collectionItemView = this.f72236Z;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f72238b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72361j0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f72236Z = collectionItemView;
            synchronized (this) {
                this.f72361j0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72237a0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f72361j0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002d A[PHI: r2
      0x002d: PHI (r2v1 long) = (r2v0 long), (r2v10 long) binds: [B:7:0x0016, B:16:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        long j11;
        long j12;
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        String str;
        String strM28648M;
        String strM28650O;
        String imageUrl;
        Spanned spannedFromHtml;
        Spanned spanned;
        boolean z12;
        int iM28649N;
        int iM28647L;
        boolean z13;
        String title;
        synchronized (this) {
            j10 = this.f72361j0;
            this.f72361j0 = 0L;
        }
        int i13 = this.f72238b0;
        CollectionItemView collectionItemView = this.f72236Z;
        long j13 = j10 & 66;
        boolean zIsExplicit = false;
        if (j13 == 0) {
            i10 = 0;
        } else {
            boolean z14 = i13 == 0;
            if (j13 != 0) {
                j10 |= z14 ? 256L : 128L;
            }
            if (z14) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        if ((121 & j10) != 0) {
            long j14 = j10 & 65;
            j11 = 0;
            if (j14 != 0) {
                iM28649N = C21996H7.m28649N(this.f31017d.getContext(), collectionItemView);
                strM28648M = C21996H7.m28648M(this.f31017d.getContext(), collectionItemView);
                j12 = 66;
                this.f31017d.getContext();
                strM28650O = C21996H7.m28650O(collectionItemView);
                this.f31017d.getContext();
                iM28647L = C21996H7.m28647L(collectionItemView);
                z11 = strM28648M == null;
                z13 = strM28650O == null;
                if (j14 != 0) {
                    j10 |= z11 ? 4096L : 2048L;
                }
                if ((j10 & 65) != 0) {
                    j10 |= z13 ? 1024L : 512L;
                }
            } else {
                j12 = 66;
                iM28649N = 0;
                iM28647L = 0;
                z13 = false;
                z11 = false;
                strM28648M = null;
                strM28650O = null;
            }
            if ((j10 & 113) == 0 || collectionItemView == null) {
                title = null;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            if ((j10 & 73) == 0 || collectionItemView == null) {
                int i14 = iM28647L;
                i11 = iM28649N;
                str = title;
                i12 = i14;
                boolean z15 = zIsExplicit;
                zIsExplicit = z13;
                z10 = z15;
                imageUrl = null;
            } else {
                imageUrl = collectionItemView.getImageUrl();
                int i15 = iM28647L;
                i11 = iM28649N;
                str = title;
                i12 = i15;
                boolean z16 = zIsExplicit;
                zIsExplicit = z13;
                z10 = z16;
            }
        } else {
            j11 = 0;
            j12 = 66;
            i11 = 0;
            i12 = 0;
            z10 = false;
            z11 = false;
            str = null;
            strM28648M = null;
            strM28650O = null;
            imageUrl = null;
        }
        long j15 = 65 & j10;
        if (j15 != j11) {
            if (zIsExplicit) {
                strM28650O = "";
            }
            if (z11) {
                strM28648M = "";
            }
            Spanned spannedFromHtml2 = Html.fromHtml(strM28650O);
            spannedFromHtml = Html.fromHtml(strM28648M);
            spanned = spannedFromHtml2;
        } else {
            spannedFromHtml = null;
            spanned = null;
        }
        if (j15 != j11) {
            C2177e.m3548a(this.f72235Y, spannedFromHtml);
            this.f72235Y.setVisibility(i11);
            C2177e.m3548a((CustomTextView) this.f72239c0, spanned);
            ((CustomTextView) this.f72239c0).setVisibility(i12);
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            c22245w2Mo11711p.m28831J((CustomTextView) this.f72240d0, collectionItemView);
            C21972G0.m28632w((CustomTextView) this.f72241e0, collectionItemView);
            C21972G0.m28629t((CustomTextView) this.f72241e0, collectionItemView);
        }
        if ((j10 & j12) != j11) {
            this.f72242f0.setVisibility(i10);
        }
        if ((j10 & 73) != j11) {
            z12 = z10;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f72234X, imageUrl, collectionItemView, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        } else {
            z12 = z10;
        }
        if ((64 & j10) != j11) {
            this.f72358g0.setOnClickListener(this.f72359h0);
            this.f72358g0.setOnLongClickListener(this.f72360i0);
        }
        if ((81 & j10) != j11) {
            C2177e.m3548a((CustomTextView) this.f72241e0, str);
        }
        if ((j10 & 113) != j11) {
            C22193T1.m28764b((CustomTextView) this.f72241e0, z12, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72361j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72361j0 = 64L;
        }
        m11684b0();
    }
}
