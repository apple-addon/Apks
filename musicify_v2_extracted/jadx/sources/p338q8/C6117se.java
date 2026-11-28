package p338q8;

import I2.e;
import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.F;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import p020ai.u;
import p199j7.a;

/* JADX INFO: renamed from: q8.se, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6117se extends AbstractC6100re {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final ViewDataBinding.f f73488q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final SparseIntArray f73489r0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final Rd f73490o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f73491p0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(11);
        f73488q0 = fVar;
        fVar.a(1, new String[]{"social_badges", "entitled_upcoming_badge"}, new int[]{7, 8}, new int[]{R.layout.social_badges, R.layout.entitled_upcoming_badge});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73489r0 = sparseIntArray;
        sparseIntArray.put(R.id.live_badge, 6);
        sparseIntArray.put(R.id.live_badge_top, 9);
        sparseIntArray.put(R.id.live_badge_left, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6117se(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 11, f73488q0, f73489r0);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[1];
        CustomImageView customImageView = (CustomImageView) objArrC[2];
        View view2 = (View) objArrC[4];
        View view3 = (View) objArrC[6];
        super(fVar, view, constraintLayout, customImageView, view2, view3, (CustomTextView) objArrC[5], (MaterialCardView) objArrC[0], (D3) objArrC[8], (TextureView) objArrC[3]);
        this.f73491p0 = -1L;
        this.f73391X.setTag(null);
        this.f73392Y.setTag(null);
        this.f73393Z.setTag(null);
        Rd rd2 = (Rd) objArrC[7];
        this.f73490o0 = rd2;
        if (rd2 != null) {
            rd2.l = this;
        }
        this.f73395b0.setTag(null);
        this.f73396c0.setTag(null);
        D3 d10 = this.f73397d0;
        if (d10 != null) {
            d10.l = this;
        }
        this.f73398e0.setTag(null);
        view.setTag(R.id.dataBinding, this);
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
            this.f73491p0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (460 == i10) {
            this.f73401h0 = (String) obj;
            synchronized (this) {
                this.f73491p0 |= 2;
            }
            notifyPropertyChanged(BR.videoAssetUrl);
            b0();
            return true;
        }
        if (41 == i10) {
            this.f73407n0 = (List) obj;
            synchronized (this) {
                this.f73491p0 |= 4;
            }
            notifyPropertyChanged(41);
            b0();
            return true;
        }
        if (113 == i10) {
            this.f73404k0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73491p0 |= 8;
            }
            notifyPropertyChanged(113);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f73400g0 = (String) obj;
            synchronized (this) {
                this.f73491p0 |= 16;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (454 == i10) {
            this.f73406m0 = (String) obj;
            synchronized (this) {
                this.f73491p0 |= 32;
            }
            notifyPropertyChanged(BR.upcomingTime);
            b0();
            return true;
        }
        if (236 == i10) {
            this.f73405l0 = (Boolean) obj;
            synchronized (this) {
                this.f73491p0 |= 64;
            }
            notifyPropertyChanged(BR.isLive);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f73399f0 = (String) obj;
            synchronized (this) {
                this.f73491p0 |= 128;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (305 == i10) {
            this.f73402i0 = (String) obj;
            synchronized (this) {
                this.f73491p0 |= 256;
            }
            notifyPropertyChanged(BR.notes);
            b0();
            return true;
        }
        if (131 != i10) {
            return false;
        }
        this.f73403j0 = (Integer) obj;
        synchronized (this) {
            this.f73491p0 |= 512;
        }
        notifyPropertyChanged(131);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d A[PHI: r2
      0x003d: PHI (r2v1 long) = (r2v0 long), (r2v32 long) binds: [B:7:0x0024, B:14:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x0080 A[PHI: r2
      0x0080: PHI (r2v4 long) = (r2v3 long), (r2v28 long) binds: [B:28:0x0069, B:35:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c4 A[PHI: r2
      0x00c4: PHI (r2v7 long) = (r2v6 long), (r2v25 long) binds: [B:47:0x00aa, B:54:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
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
            j10 = this.f73491p0;
            this.f73491p0 = 0L;
        }
        String str = this.f73401h0;
        List<u<String, String, String>> list = this.f73407n0;
        boolean z12 = this.f73404k0;
        String str2 = this.f73400g0;
        String str3 = this.f73406m0;
        Boolean bool = this.f73405l0;
        String str4 = this.f73399f0;
        String str5 = this.f73402i0;
        Integer num = this.f73403j0;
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
        int iO = (j10 & 1040) != 0 ? F.o(str2) : 0;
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
            boolean z13 = this.f30564d.getResources().getBoolean(R.bool.listen_now_is_super_hero_tall);
            if (j14 != 0) {
                j10 |= z13 ? 4210688L : 2105344L;
            }
        }
        long j15 = j10 & 1088;
        if (j15 != 0) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j15 != 0) {
                j10 |= zF0 ? 262144L : 131072L;
            }
            if (zF0) {
                i12 = 0;
            } else {
                i12 = 8;
            }
        } else {
            i12 = 0;
        }
        int iE0 = (j10 & 1664) != 0 ? ViewDataBinding.e0(num) : 0;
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
            this.f73392Y.setBackground(new ColorDrawable(iO));
        }
        if ((j10 & 1024) != 0) {
            this.f73392Y.setDefaultBackgroundVisible(false);
            this.f73490o0.p0(Integer.valueOf(this.f30564d.getResources().getBoolean(R.bool.listen_now_is_super_hero_tall) ? R.id.notesView : -1));
            this.f73490o0.o0(Integer.valueOf(this.f30564d.getResources().getBoolean(R.bool.listen_now_is_super_hero_tall) ? -1 : 0));
        }
        if ((j10 & 1664) != 0) {
            i15 = i13;
            G0.n((InterfaceC6171w0) this.f30570k, this.f73392Y, str4, null, null, false, a.SPECIFIC_RECTANGLE, EnumC3607i0.SQUARE, null, iE0, false);
        } else {
            i15 = i13;
        }
        if ((j10 & 1288) != 0) {
            this.f73393Z.setVisibility(i14);
        }
        if ((j10 & 1088) != 0) {
            this.f73394a0.setVisibility(i12);
        }
        if ((1028 & j10) != 0) {
            this.f73490o0.q0(list);
        }
        if (j18 != 0) {
            e.a(this.f73395b0, spannedFromHtml);
            this.f73395b0.setVisibility(i15);
        }
        if ((j10 & 1056) != 0) {
            this.f73397d0.o0(str3);
            this.f73397d0.f30564d.setVisibility(i11);
        }
        if ((j10 & 1026) != 0) {
            this.f73398e0.setVisibility(i10);
        }
        this.f73490o0.m();
        this.f73397d0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73491p0 != 0) {
                    return true;
                }
                return this.f73490o0.v() || this.f73397d0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73491p0 = 1024L;
        }
        this.f73490o0.x();
        this.f73397d0.x();
        b0();
    }
}
