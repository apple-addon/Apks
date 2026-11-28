package p829q8;

import ai.C8544u;
import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.se */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22642se extends AbstractC22625re {

    /* JADX INFO: renamed from: q0 */
    public static final ViewDataBinding.C8869f f75196q0;

    /* JADX INFO: renamed from: r0 */
    public static final SparseIntArray f75197r0;

    /* JADX INFO: renamed from: o0 */
    public final AbstractC22171Rd f75198o0;

    /* JADX INFO: renamed from: p0 */
    public long f75199p0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(11);
        f75196q0 = c8869f;
        c8869f.m11700a(1, new String[]{"social_badges", "entitled_upcoming_badge"}, new int[]{7, 8}, new int[]{R.layout.social_badges, R.layout.entitled_upcoming_badge});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75197r0 = sparseIntArray;
        sparseIntArray.put(R.id.live_badge, 6);
        sparseIntArray.put(R.id.live_badge_top, 9);
        sparseIntArray.put(R.id.live_badge_left, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22642se(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 11, f75196q0, f75197r0);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[1];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        View view2 = (View) objArrM11671C[4];
        View view3 = (View) objArrM11671C[6];
        super(interfaceC8877f, view, constraintLayout, customImageView, view2, view3, (CustomTextView) objArrM11671C[5], (MaterialCardView) objArrM11671C[0], (AbstractC21924D3) objArrM11671C[8], (TextureView) objArrM11671C[3]);
        this.f75199p0 = -1L;
        this.f75099X.setTag(null);
        this.f75100Y.setTag(null);
        this.f75101Z.setTag(null);
        AbstractC22171Rd abstractC22171Rd = (AbstractC22171Rd) objArrM11671C[7];
        this.f75198o0 = abstractC22171Rd;
        if (abstractC22171Rd != null) {
            abstractC22171Rd.f31024l = this;
        }
        this.f75103b0.setTag(null);
        this.f75104c0.setTag(null);
        AbstractC21924D3 abstractC21924D3 = this.f75105d0;
        if (abstractC21924D3 != null) {
            abstractC21924D3.f31024l = this;
        }
        this.f75106e0.setTag(null);
        view.setTag(R.id.dataBinding, this);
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
            this.f75199p0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (460 == i10) {
            this.f75109h0 = (String) obj;
            synchronized (this) {
                this.f75199p0 |= 2;
            }
            notifyPropertyChanged(C13449BR.videoAssetUrl);
            m11684b0();
            return true;
        }
        if (41 == i10) {
            this.f75115n0 = (List) obj;
            synchronized (this) {
                this.f75199p0 |= 4;
            }
            notifyPropertyChanged(41);
            m11684b0();
            return true;
        }
        if (113 == i10) {
            this.f75112k0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75199p0 |= 8;
            }
            notifyPropertyChanged(113);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f75108g0 = (String) obj;
            synchronized (this) {
                this.f75199p0 |= 16;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (454 == i10) {
            this.f75114m0 = (String) obj;
            synchronized (this) {
                this.f75199p0 |= 32;
            }
            notifyPropertyChanged(C13449BR.upcomingTime);
            m11684b0();
            return true;
        }
        if (236 == i10) {
            this.f75113l0 = (Boolean) obj;
            synchronized (this) {
                this.f75199p0 |= 64;
            }
            notifyPropertyChanged(C13449BR.isLive);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f75107f0 = (String) obj;
            synchronized (this) {
                this.f75199p0 |= 128;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (305 == i10) {
            this.f75110i0 = (String) obj;
            synchronized (this) {
                this.f75199p0 |= 256;
            }
            notifyPropertyChanged(C13449BR.notes);
            m11684b0();
            return true;
        }
        if (131 != i10) {
            return false;
        }
        this.f75111j0 = (Integer) obj;
        synchronized (this) {
            this.f75199p0 |= 512;
        }
        notifyPropertyChanged(131);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d A[PHI: r2
      0x003d: PHI (r2v1 long) = (r2v0 long), (r2v32 long) binds: [B:7:0x0024, B:14:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x0080 A[PHI: r2
      0x0080: PHI (r2v4 long) = (r2v3 long), (r2v28 long) binds: [B:28:0x0069, B:35:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c4 A[PHI: r2
      0x00c4: PHI (r2v7 long) = (r2v6 long), (r2v25 long) binds: [B:47:0x00aa, B:54:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z10;
        boolean z11;
        int i14;
        Spanned spannedFromHtml;
        int i15;
        synchronized (this) {
            j10 = this.f75199p0;
            this.f75199p0 = 0L;
        }
        String str = this.f75109h0;
        List<C8544u<String, String, String>> list = this.f75115n0;
        boolean z12 = this.f75112k0;
        String str2 = this.f75108g0;
        String str3 = this.f75114m0;
        Boolean bool = this.f75113l0;
        String str4 = this.f75107f0;
        String str5 = this.f75110i0;
        Integer num = this.f75111j0;
        long j11 = j10 & 1026;
        if (j11 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            if (j11 != 0) {
                j10 |= zIsEmpty ? 65536L : 32768L;
            }
            if (zIsEmpty) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        long j12 = j10 & 1288;
        if (j12 != 0 && j12 != 0) {
            j10 = z12 ? j10 | 1048576 : j10 | 524288;
        }
        int iM19335o = (j10 & 1040) != 0 ? C15493F.m19335o(str2) : 0;
        long j13 = j10 & 1056;
        if (j13 != 0) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str3);
            if (j13 != 0) {
                j10 |= zIsEmpty2 ? 4096L : 2048L;
            }
            if (zIsEmpty2) {
                i11 = 8;
            } else {
                i11 = 0;
            }
        } else {
            i11 = 0;
        }
        long j14 = j10 & 1024;
        if (j14 != 0) {
            boolean z13 = this.f31017d.getResources().getBoolean(R.bool.listen_now_is_super_hero_tall);
            if (j14 != 0) {
                j10 |= z13 ? 4210688L : 2105344L;
            }
        }
        long j15 = j10 & 1088;
        if (j15 != 0) {
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j15 != 0) {
                j10 |= zM11675f0 ? 262144L : 131072L;
            }
            if (zM11675f0) {
                i12 = 0;
            } else {
                i12 = 8;
            }
        } else {
            i12 = 0;
        }
        int iM11674e0 = (j10 & 1664) != 0 ? ViewDataBinding.m11674e0(num) : 0;
        long j16 = j10 & 1280;
        if (j16 != 0) {
            z10 = str5 == null;
            boolean zIsEmpty3 = TextUtils.isEmpty(str5);
            if (j16 != 0) {
                j10 |= z10 ? 16777216L : 8388608L;
            }
            if ((j10 & 1280) != 0) {
                j10 = zIsEmpty3 ? j10 | 268435456 : j10 | 134217728;
            }
            i13 = zIsEmpty3 ? 8 : 0;
        } else {
            i13 = 0;
            z10 = false;
        }
        if ((j10 & 9437184) == 0 || (j10 & 1048576) == 0) {
            z11 = false;
        } else {
            boolean zIsEmpty4 = TextUtils.isEmpty(str5);
            if ((j10 & 1280) != 0) {
                j10 = zIsEmpty4 ? j10 | 268435456 : j10 | 134217728;
            }
            z11 = !zIsEmpty4;
        }
        long j17 = j10 & 1288;
        if (j17 != 0) {
            if (!z12) {
                z11 = false;
            }
            if (j17 != 0) {
                j10 |= z11 ? 67108864L : 33554432L;
            }
            i14 = z11 ? 0 : 8;
        } else {
            i14 = 0;
        }
        long j18 = j10 & 1280;
        if (j18 != 0) {
            if (z10) {
                str5 = "";
            }
            spannedFromHtml = Html.fromHtml(str5);
        } else {
            spannedFromHtml = null;
        }
        if ((j10 & 1040) != 0) {
            this.f75100Y.setBackground(new ColorDrawable(iM19335o));
        }
        if ((j10 & 1024) != 0) {
            this.f75100Y.setDefaultBackgroundVisible(false);
            this.f75198o0.mo28735p0(Integer.valueOf(this.f31017d.getResources().getBoolean(R.bool.listen_now_is_super_hero_tall) ? R.id.notesView : -1));
            this.f75198o0.mo28734o0(Integer.valueOf(this.f31017d.getResources().getBoolean(R.bool.listen_now_is_super_hero_tall) ? -1 : 0));
        }
        if ((j10 & 1664) != 0) {
            i15 = i13;
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f75100Y, str4, null, null, false, EnumC19326a.SPECIFIC_RECTANGLE, EnumC12444i0.SQUARE, null, iM11674e0, false);
        } else {
            i15 = i13;
        }
        if ((j10 & 1288) != 0) {
            this.f75101Z.setVisibility(i14);
        }
        if ((j10 & 1088) != 0) {
            this.f75102a0.setVisibility(i12);
        }
        if ((1028 & j10) != 0) {
            this.f75198o0.mo28736q0(list);
        }
        if (j18 != 0) {
            C2177e.m3548a(this.f75103b0, spannedFromHtml);
            this.f75103b0.setVisibility(i15);
        }
        if ((j10 & 1056) != 0) {
            this.f75105d0.mo28585o0(str3);
            this.f75105d0.f31017d.setVisibility(i11);
        }
        if ((j10 & 1026) != 0) {
            this.f75106e0.setVisibility(i10);
        }
        this.f75198o0.m11692m();
        this.f75105d0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75199p0 != 0) {
                    return true;
                }
                return this.f75198o0.mo11696v() || this.f75105d0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75199p0 = 1024L;
        }
        this.f75198o0.mo11697x();
        this.f75105d0.mo11697x();
        m11684b0();
    }
}
