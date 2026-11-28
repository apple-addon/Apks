package p338q8;

import I2.e;
import U8.b;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.EditorialImageType;
import com.apple.android.music.model.Show;
import p199j7.a;

/* JADX INFO: renamed from: q8.u6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6143u6 extends AbstractC6109s6 implements b.a {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final ViewDataBinding.f f73614j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final SparseIntArray f73615k0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Qc f73616f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f73617g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final b f73618h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f73619i0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(10);
        f73614j0 = fVar;
        fVar.a(2, new String[]{"shows_header_page_bottom"}, new int[]{7}, new int[]{R.layout.shows_header_page_bottom});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73615k0 = sparseIntArray;
        sparseIntArray.put(R.id.header_page_e_tile_placeholder, 8);
        sparseIntArray.put(R.id.header_page_bottom_layout, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6143u6(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 10, f73614j0, f73615k0);
        TintableImageView tintableImageView = (TintableImageView) objArrC[6];
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        CustomTextView customTextView = (CustomTextView) objArrC[5];
        ExpandCollapseTextView expandCollapseTextView = (ExpandCollapseTextView) objArrC[3];
        super(fVar, view, tintableImageView, linearLayout, customTextView, expandCollapseTextView, (CustomImageView) objArrC[1], (ImageView) objArrC[4]);
        this.f73619i0 = -1L;
        ((TintableImageView) this.f73426Y).setTag(null);
        ((LinearLayout) this.f73427Z).setTag(null);
        this.f73425X.setTag(null);
        ((ExpandCollapseTextView) this.f73428a0).setTag(null);
        ((CustomImageView) this.f73429b0).setTag(null);
        ((ImageView) this.f73430c0).setTag(null);
        ((LinearLayout) objArrC[2]).setTag(null);
        Qc qc2 = (Qc) objArrC[7];
        this.f73616f0 = qc2;
        if (qc2 != null) {
            qc2.l = this;
        }
        view.setTag(R.id.dataBinding, this);
        this.f73617g0 = new b(this, 1);
        this.f73618h0 = new b(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73619i0 |= 1;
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
            this.f73619i0 |= 2;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = (R0) this.f73431d0;
            Show show = (Show) this.f73432e0;
            if (r10 == null || show == null) {
                return;
            }
            r10.b(view, show.getBookmarkEpisodeToPlay());
            return;
        }
        if (i10 != 2) {
            return;
        }
        R0 r11 = (R0) this.f73431d0;
        Show show2 = (Show) this.f73432e0;
        if (r11 == null || show2 == null) {
            return;
        }
        r11.f(view, show2.getBookmarkEpisodeToPlay());
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 == i10) {
            Show show = (Show) obj;
            n0(1, show);
            this.f73432e0 = show;
            synchronized (this) {
                this.f73619i0 |= 2;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f73431d0 = (R0) obj;
        synchronized (this) {
            this.f73619i0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f A[PHI: r2 r12
      0x005f: PHI (r2v1 long) = (r2v0 long), (r2v4 long), (r2v4 long) binds: [B:7:0x0019, B:23:0x003e, B:24:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x005f: PHI (r12v1 int) = (r12v0 int), (r12v3 int), (r12v3 int) binds: [B:7:0x0019, B:23:0x003e, B:24:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String str;
        String description;
        String str2;
        synchronized (this) {
            j10 = this.f73619i0;
            this.f73619i0 = 0L;
        }
        Show show = (Show) this.f73432e0;
        long j11 = j10 & 11;
        int i10 = 0;
        String str3 = null;
        if (j11 == 0) {
            str = null;
            description = null;
            str2 = null;
        } else {
            CollectionItemView bookmarkEpisodeToPlay = show != null ? show.getBookmarkEpisodeToPlay() : null;
            n0(0, bookmarkEpisodeToPlay);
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
            ((TintableImageView) this.f73426Y).setOnClickListener(this.f73618h0);
            ((CustomImageView) this.f73429b0).setGradientMask(true);
            ((ImageView) this.f73430c0).setOnClickListener(this.f73617g0);
        }
        if ((j10 & 10) != r4) {
            if (ViewDataBinding.f30553L >= 4) {
                ((LinearLayout) this.f73427Z).setContentDescription(str3);
            }
            e.a(this.f73425X, str);
            e.a((ExpandCollapseTextView) this.f73428a0, description);
            G0.m((InterfaceC6171w0) this.f30570k, (CustomImageView) this.f73429b0, str2, null, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
            this.f73616f0.o0(show);
        }
        if ((j10 & 11) != 0) {
            ((ImageView) this.f73430c0).setVisibility(i10);
        }
        this.f73616f0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73619i0 != 0) {
                    return true;
                }
                return this.f73616f0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73619i0 = 8L;
        }
        this.f73616f0.x();
        b0();
    }
}
