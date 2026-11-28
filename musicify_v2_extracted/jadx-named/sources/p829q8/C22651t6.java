package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.EditorialImageType;
import com.apple.android.music.model.Show;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.t6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22651t6 extends AbstractC22634s6 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: j0 */
    public static final ViewDataBinding.C8869f f75253j0;

    /* JADX INFO: renamed from: k0 */
    public static final SparseIntArray f75254k0;

    /* JADX INFO: renamed from: f0 */
    public final AbstractC22154Qc f75255f0;

    /* JADX INFO: renamed from: g0 */
    public final ViewOnClickListenerC6669b f75256g0;

    /* JADX INFO: renamed from: h0 */
    public final ViewOnClickListenerC6669b f75257h0;

    /* JADX INFO: renamed from: i0 */
    public long f75258i0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(10);
        f75253j0 = c8869f;
        c8869f.m11700a(2, new String[]{"shows_header_page_bottom"}, new int[]{7}, new int[]{R.layout.shows_header_page_bottom});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75254k0 = sparseIntArray;
        sparseIntArray.put(R.id.header_page_e_tile_placeholder, 8);
        sparseIntArray.put(R.id.header_page_bottom_layout, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22651t6(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 10, f75253j0, f75254k0);
        TintableImageView tintableImageView = (TintableImageView) objArrM11671C[6];
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        CustomTextView customTextView = (CustomTextView) objArrM11671C[5];
        ExpandCollapseTextView expandCollapseTextView = (ExpandCollapseTextView) objArrM11671C[3];
        super(interfaceC8877f, view, tintableImageView, linearLayout, customTextView, expandCollapseTextView, (CustomImageView) objArrM11671C[1], (ImageView) objArrM11671C[4]);
        this.f75258i0 = -1L;
        ((TintableImageView) this.f75134Y).setTag(null);
        ((LinearLayout) this.f75135Z).setTag(null);
        this.f75133X.setTag(null);
        ((ExpandCollapseTextView) this.f75136a0).setTag(null);
        ((CustomImageView) this.f75137b0).setTag(null);
        ((ImageView) this.f75138c0).setTag(null);
        ((LinearLayout) objArrM11671C[2]).setTag(null);
        AbstractC22154Qc abstractC22154Qc = (AbstractC22154Qc) objArrM11671C[7];
        this.f75255f0 = abstractC22154Qc;
        if (abstractC22154Qc != null) {
            abstractC22154Qc.f31024l = this;
        }
        view.setTag(R.id.dataBinding, this);
        this.f75256g0 = new ViewOnClickListenerC6669b(this, 2);
        this.f75257h0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75258i0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f75258i0 |= 2;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = (InterfaceC11571R0) this.f75139d0;
            Show show = (Show) this.f75140e0;
            if (interfaceC11571R0 == null || show == null) {
                return;
            }
            interfaceC11571R0.mo15840b(view, show.getBookmarkEpisodeToPlay());
            return;
        }
        if (i10 != 2) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = (InterfaceC11571R0) this.f75139d0;
        Show show2 = (Show) this.f75140e0;
        if (interfaceC11571R1 == null || show2 == null) {
            return;
        }
        interfaceC11571R1.mo15841f(view, show2.getBookmarkEpisodeToPlay());
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 == i10) {
            Show show = (Show) obj;
            m11695n0(1, show);
            this.f75140e0 = show;
            synchronized (this) {
                this.f75258i0 |= 2;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f75139d0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f75258i0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005d A[PHI: r2 r11
      0x005d: PHI (r2v1 long) = (r2v0 long), (r2v4 long), (r2v4 long) binds: [B:7:0x0018, B:23:0x003d, B:24:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x005d: PHI (r11v1 int) = (r11v0 int), (r11v3 int), (r11v3 int) binds: [B:7:0x0018, B:23:0x003d, B:24:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String str;
        String description;
        String str2;
        synchronized (this) {
            j10 = this.f75258i0;
            this.f75258i0 = 0L;
        }
        Show show = (Show) this.f75140e0;
        long j11 = j10 & 11;
        int i10 = 0;
        String str3 = null;
        if (j11 == 0) {
            str = null;
            description = null;
            str2 = null;
        } else {
            CollectionItemView bookmarkEpisodeToPlay = show != null ? show.getBookmarkEpisodeToPlay() : null;
            m11695n0(0, bookmarkEpisodeToPlay);
            boolean z10 = bookmarkEpisodeToPlay == null;
            if (j11 != 0) {
                j10 |= z10 ? 32L : 16L;
            }
            i10 = z10 ? 8 : 0;
            if ((j10 & 10) == 0 || show == null) {
                str = null;
                description = null;
                str2 = null;
            } else {
                String titleEpisodeBookmark = show.getTitleEpisodeBookmark();
                String imageUrlWithEditorialType = show.getImageUrlWithEditorialType(EditorialImageType.SUBSCRIPTION_COVER, EditorialImageType.SUBSCRIPTION_HERO);
                String title = show.getTitle();
                description = show.getDescription();
                str2 = imageUrlWithEditorialType;
                str = titleEpisodeBookmark;
                str3 = title;
            }
        }
        if ((j10 & 8) != 0) {
            ((TintableImageView) this.f75134Y).setOnClickListener(this.f75256g0);
            ((ImageView) this.f75138c0).setOnClickListener(this.f75257h0);
        }
        if ((j10 & 10) != r4) {
            if (ViewDataBinding.f31006L >= 4) {
                ((LinearLayout) this.f75135Z).setContentDescription(str3);
            }
            C2177e.m3548a(this.f75133X, str);
            C2177e.m3548a((ExpandCollapseTextView) this.f75136a0, description);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, (CustomImageView) this.f75137b0, str2, null, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
            this.f75255f0.mo28716o0(show);
        }
        if ((j10 & 11) != 0) {
            ((ImageView) this.f75138c0).setVisibility(i10);
        }
        this.f75255f0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75258i0 != 0) {
                    return true;
                }
                return this.f75255f0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75258i0 = 8L;
        }
        this.f75255f0.mo11697x();
        m11684b0();
    }
}
