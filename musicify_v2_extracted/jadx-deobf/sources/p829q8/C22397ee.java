package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.TvEpisode;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.ee */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22397ee extends AbstractC22379de implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: n0 */
    public static final ViewDataBinding.C8869f f73960n0;

    /* JADX INFO: renamed from: o0 */
    public static final SparseIntArray f73961o0;

    /* JADX INFO: renamed from: i0 */
    public final AbstractC22120Oc f73962i0;

    /* JADX INFO: renamed from: j0 */
    public final ViewOnLongClickListenerC6670c f73963j0;

    /* JADX INFO: renamed from: k0 */
    public final ViewOnClickListenerC6669b f73964k0;

    /* JADX INFO: renamed from: l0 */
    public final ViewOnClickListenerC6669b f73965l0;

    /* JADX INFO: renamed from: m0 */
    public long f73966m0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(10);
        f73960n0 = c8869f;
        c8869f.m11700a(2, new String[]{"shows_bookmark_bar"}, new int[]{8}, new int[]{R.layout.shows_bookmark_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73961o0 = sparseIntArray;
        sparseIntArray.put(R.id.brick_chevron, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22397ee(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 10, f73960n0, f73961o0);
        super(interfaceC8877f, view, (View) objArrM11671C[1], (CustomTextView) objArrM11671C[7], (CustomTextView) objArrM11671C[6], (CustomTextView) objArrM11671C[5], (FrameLayout) objArrM11671C[2], (ImageView) objArrM11671C[4], (CustomImageView) objArrM11671C[3], (LinearLayout) objArrM11671C[0]);
        this.f73966m0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f73881X.setTag(null);
        this.f73882Y.setTag(null);
        this.f73883Z.setTag(null);
        this.f73884a0.setTag(null);
        this.f73885b0.setTag(null);
        this.f73886c0.setTag(null);
        this.f73887d0.setTag(null);
        AbstractC22120Oc abstractC22120Oc = (AbstractC22120Oc) objArrM11671C[8];
        this.f73962i0 = abstractC22120Oc;
        if (abstractC22120Oc != null) {
            abstractC22120Oc.f31024l = this;
        }
        this.f73888e0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73963j0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f73964k0 = new ViewOnClickListenerC6669b(this, 1);
        this.f73965l0 = new ViewOnClickListenerC6669b(this, 3);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73966m0 |= 1;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f73889f0;
            int i11 = this.f73891h0;
            TvEpisode tvEpisode = this.f73890g0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, tvEpisode);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f73889f0;
        TvEpisode tvEpisode2 = this.f73890g0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo15840b(view, tvEpisode2);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73889f0;
        int i10 = this.f73891h0;
        TvEpisode tvEpisode = this.f73890g0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, tvEpisode);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f73891h0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73966m0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            TvEpisode tvEpisode = (TvEpisode) obj;
            m11695n0(0, tvEpisode);
            this.f73890g0 = tvEpisode;
            synchronized (this) {
                this.f73966m0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f73889f0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f73966m0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean z10;
        String description;
        String title;
        String secondarySubTitle;
        String str;
        Spanned spannedFromHtml;
        String imageUrl;
        synchronized (this) {
            j10 = this.f73966m0;
            this.f73966m0 = 0L;
        }
        int i10 = this.f73891h0;
        TvEpisode tvEpisode = this.f73890g0;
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
            this.f31023k.mo11711p().mo16523a(i10, this.f73881X, tvEpisode);
        }
        if (j12 != 0) {
            C2177e.m3548a(this.f73882Y, spannedFromHtml2);
            C2177e.m3548a(this.f73883Z, title);
            C2177e.m3548a(this.f73884a0, spannedFromHtml);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73887d0, str, null, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
            this.f73962i0.mo28707o0(tvEpisode);
        }
        if ((j10 & 8) != 0) {
            this.f73886c0.setOnClickListener(this.f73965l0);
            this.f73888e0.setOnClickListener(this.f73964k0);
            this.f73888e0.setOnLongClickListener(this.f73963j0);
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            LinearLayout linearLayout = this.f73888e0;
            c22245w2Mo11711p.mo17205u(linearLayout, linearLayout.getResources().getDimension(R.dimen.endMargin), this.f73888e0.getResources().getDimension(R.dimen.endMargin), null, 0);
        }
        this.f73962i0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73966m0 != 0) {
                    return true;
                }
                return this.f73962i0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73966m0 = 8L;
        }
        this.f73962i0.mo11697x();
        m11684b0();
    }
}
