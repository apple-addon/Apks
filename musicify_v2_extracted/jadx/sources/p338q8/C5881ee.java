package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.TvEpisode;
import p199j7.a;

/* JADX INFO: renamed from: q8.ee, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5881ee extends AbstractC5864de implements c.a, b.a {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final ViewDataBinding.f f72252n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final SparseIntArray f72253o0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final Oc f72254i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final c f72255j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final b f72256k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final b f72257l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f72258m0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(10);
        f72252n0 = fVar;
        fVar.a(2, new String[]{"shows_bookmark_bar"}, new int[]{8}, new int[]{R.layout.shows_bookmark_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72253o0 = sparseIntArray;
        sparseIntArray.put(R.id.brick_chevron, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5881ee(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 10, f72252n0, f72253o0);
        super(fVar, view, (View) objArrC[1], (CustomTextView) objArrC[7], (CustomTextView) objArrC[6], (CustomTextView) objArrC[5], (FrameLayout) objArrC[2], (ImageView) objArrC[4], (CustomImageView) objArrC[3], (LinearLayout) objArrC[0]);
        this.f72258m0 = -1L;
        k(InterfaceC6171w0.class);
        this.f72173X.setTag(null);
        this.f72174Y.setTag(null);
        this.f72175Z.setTag(null);
        this.f72176a0.setTag(null);
        this.f72177b0.setTag(null);
        this.f72178c0.setTag(null);
        this.f72179d0.setTag(null);
        Oc oc2 = (Oc) objArrC[8];
        this.f72254i0 = oc2;
        if (oc2 != null) {
            oc2.l = this;
        }
        this.f72180e0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72255j0 = new c(this, 2);
        this.f72256k0 = new b(this, 1);
        this.f72257l0 = new b(this, 3);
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
            this.f72258m0 |= 1;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f72181f0;
            int i11 = this.f72183h0;
            TvEpisode tvEpisode = this.f72182g0;
            if (r10 != null) {
                r10.z(i11, view, tvEpisode);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        R0 r11 = this.f72181f0;
        TvEpisode tvEpisode2 = this.f72182g0;
        if (r11 != null) {
            r11.b(view, tvEpisode2);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f72181f0;
        int i10 = this.f72183h0;
        TvEpisode tvEpisode = this.f72182g0;
        if (r10 != null) {
            return r10.s(i10, view, tvEpisode);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f72183h0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72258m0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            TvEpisode tvEpisode = (TvEpisode) obj;
            n0(0, tvEpisode);
            this.f72182g0 = tvEpisode;
            synchronized (this) {
                this.f72258m0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72181f0 = (R0) obj;
        synchronized (this) {
            this.f72258m0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean z10;
        String description;
        String title;
        String secondarySubTitle;
        String str;
        Spanned spannedFromHtml;
        String imageUrl;
        synchronized (this) {
            j10 = this.f72258m0;
            this.f72258m0 = 0L;
        }
        int i10 = this.f72183h0;
        TvEpisode tvEpisode = this.f72182g0;
        boolean z11 = false;
        Spanned spannedFromHtml2 = null;
        if ((j10 & 11) != 0) {
            long j11 = j10 & 9;
            if (j11 != 0) {
                if (tvEpisode != null) {
                    description = tvEpisode.getDescription();
                    title = tvEpisode.getTitle();
                    secondarySubTitle = tvEpisode.getSecondarySubTitle();
                    imageUrl = tvEpisode.getImageUrl();
                } else {
                    description = null;
                    title = null;
                    secondarySubTitle = null;
                    imageUrl = null;
                }
                boolean z12 = description == null;
                z11 = secondarySubTitle == null;
                if (j11 != 0) {
                    j10 |= z12 ? 32L : 16L;
                }
                if ((j10 & 9) != 0) {
                    j10 |= z11 ? 128L : 64L;
                }
                z10 = z11;
                z11 = z12;
                str = imageUrl;
            } else {
                z10 = false;
                description = null;
                title = null;
                secondarySubTitle = null;
                str = null;
            }
        } else {
            z10 = false;
            description = null;
            title = null;
            secondarySubTitle = null;
            str = null;
        }
        long j12 = 9 & j10;
        if (j12 != 0) {
            if (z11) {
                description = "";
            }
            if (z10) {
                secondarySubTitle = "";
            }
            spannedFromHtml2 = Html.fromHtml(description);
            spannedFromHtml = Html.fromHtml(secondarySubTitle);
        } else {
            spannedFromHtml = null;
        }
        if ((11 & j10) != 0) {
            this.f30570k.p().a(i10, this.f72173X, tvEpisode);
        }
        if (j12 != 0) {
            e.a(this.f72174Y, spannedFromHtml2);
            e.a(this.f72175Z, title);
            e.a(this.f72176a0, spannedFromHtml);
            G0.m((InterfaceC6171w0) this.f30570k, this.f72179d0, str, null, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
            this.f72254i0.o0(tvEpisode);
        }
        if ((j10 & 8) != 0) {
            this.f72178c0.setOnClickListener(this.f72257l0);
            this.f72180e0.setOnClickListener(this.f72256k0);
            this.f72180e0.setOnLongClickListener(this.f72255j0);
            W2 w2P = this.f30570k.p();
            LinearLayout linearLayout = this.f72180e0;
            w2P.u(linearLayout, linearLayout.getResources().getDimension(R.dimen.endMargin), this.f72180e0.getResources().getDimension(R.dimen.endMargin), null, 0);
        }
        this.f72254i0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72258m0 != 0) {
                    return true;
                }
                return this.f72254i0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72258m0 = 8L;
        }
        this.f72254i0.x();
        b0();
    }
}
