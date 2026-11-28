package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.E0;
import com.apple.android.music.player.NowPlayingContentView;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.apple.android.music.utils.F;
import p235l2.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X9 extends V9 implements c.a, b.a {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final SparseIntArray f71545C0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final b f71546A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public long f71547B0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final c f71548v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final b f71549w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final b f71550x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final b f71551y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final b f71552z0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71545C0 = sparseIntArray;
        sparseIntArray.put(R.id.buttons_container, 10);
        sparseIntArray.put(R.id.video_surface_container, 11);
        sparseIntArray.put(R.id.miniplayer_text_container, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public X9(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 13, null, f71545C0);
        CustomTextView customTextView = (CustomTextView) objArrC[8];
        ImageView imageView = (ImageView) objArrC[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[1];
        View view2 = (View) objArrC[4];
        View view3 = (View) objArrC[3];
        CustomTextView customTextView2 = (CustomTextView) objArrC[7];
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        CustomTextView customTextView3 = (CustomTextView) objArrC[6];
        super(fVar, view, null, null, null, customTextView, imageView, constraintLayout, view2, view3, customTextView2, frameLayout, customTextView3, (ImageView) objArrC[9], null, (NowPlayingContentView) objArrC[5], (CardView) objArrC[11]);
        this.f71547B0 = -1L;
        k(InterfaceC5979kb.class);
        this.f71357a0.setTag(null);
        this.f71358b0.setTag(null);
        this.f71359c0.setTag(null);
        this.f71360d0.setTag(null);
        this.f71361e0.setTag(null);
        this.f71362f0.setTag(null);
        this.f71363g0.setTag(null);
        this.f71364h0.setTag(null);
        this.f71365i0.setTag(null);
        this.f71367k0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71548v0 = new c(this, 2);
        this.f71549w0 = new b(this, 5);
        this.f71550x0 = new b(this, 1);
        this.f71551y0 = new b(this, 4);
        this.f71552z0 = new b(this, 6);
        this.f71546A0 = new b(this, 3);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 == 0) {
                synchronized (this) {
                    this.f71547B0 |= 1;
                }
                return true;
            }
            if (i11 == 275) {
                synchronized (this) {
                    this.f71547B0 |= 512;
                }
                return true;
            }
            if (i11 != 326) {
                return false;
            }
            synchronized (this) {
                this.f71547B0 |= 1024;
            }
            return true;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71547B0 |= 4;
            }
            return true;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71547B0 |= 2;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71547B0 |= 2048;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71547B0 |= 4096;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f71547B0 |= 8192;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            e1 e1Var = this.f71369m0;
            if (e1Var != null) {
                e1Var.z0();
                return;
            }
            return;
        }
        if (i10 == 3) {
            e1 e1Var2 = this.f71369m0;
            PlaybackItem playbackItem = this.f71370n0;
            if (e1Var2 != null) {
                e1Var2.E0(playbackItem);
                return;
            }
            return;
        }
        if (i10 == 4) {
            e1 e1Var3 = this.f71369m0;
            PlaybackItem playbackItem2 = this.f71370n0;
            if (e1Var3 != null) {
                e1Var3.D0(playbackItem2);
                return;
            }
            return;
        }
        if (i10 == 5) {
            e1 e1Var4 = this.f71369m0;
            PlaybackItem playbackItem3 = this.f71370n0;
            if (e1Var4 != null) {
                e1Var4.C0(playbackItem3);
                return;
            }
            return;
        }
        if (i10 != 6) {
            return;
        }
        e1 e1Var5 = this.f71369m0;
        PlaybackItem playbackItem4 = this.f71370n0;
        if (e1Var5 != null) {
            e1Var5.s(0, view, playbackItem4);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        e1 e1Var = this.f71369m0;
        PlaybackItem playbackItem = this.f71370n0;
        if (e1Var != null) {
            return e1Var.s(0, view, playbackItem);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (330 == i10) {
            u0((Y0) obj);
            return true;
        }
        if (453 == i10) {
            w0((ColorStateList) obj);
            return true;
        }
        if (92 == i10) {
            p0((PlaybackItem) obj);
            return true;
        }
        if (369 == i10) {
            v0((Integer) obj);
            return true;
        }
        if (306 == i10) {
            s0((String) obj);
            return true;
        }
        if (91 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (307 == i10) {
            t0((String) obj);
            return true;
        }
        if (95 == i10) {
            q0((e1) obj);
            return true;
        }
        if (267 != i10) {
            return false;
        }
        r0((Integer) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean z10;
        int i10;
        boolean z11;
        long j11;
        long j12;
        boolean zIsExplicit;
        boolean z12;
        boolean z13;
        String str;
        String str2;
        String imageUrl;
        String artworkBGColor;
        boolean z14;
        int i11;
        boolean zIsEmpty;
        boolean z15;
        ColorStateList colorStateListB;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        int iP;
        int i12;
        int iP2;
        char c10;
        ColorStateList colorStateListB2;
        String artistName;
        String title;
        synchronized (this) {
            j10 = this.f71547B0;
            this.f71547B0 = 0L;
        }
        Y0 y10 = this.f71372p0;
        ColorStateList colorStateList3 = this.f71377u0;
        PlaybackItem playbackItem = this.f71370n0;
        Integer num = this.f71376t0;
        String str3 = this.f71373q0;
        CollectionItemView collectionItemView = this.f71371o0;
        String str4 = this.f71374r0;
        Integer num2 = this.f71375s0;
        int i13 = 0;
        if ((17927 & j10) == 0 || (j10 & 17921) == 0 || y10 == null) {
            z10 = false;
            i10 = 0;
        } else {
            i10 = y10.f46307d;
            z10 = y10.f46304a;
        }
        long j13 = j10 & 16392;
        if (j13 != r4) {
            z11 = colorStateList3 == null;
            if (j13 != r4) {
                j10 |= z11 ? 17180983296L : 8590491648L;
            }
        } else {
            z11 = false;
        }
        String strJ = null;
        if ((j10 & 30759) != r4) {
            long j14 = j10 & 16418;
            if (j14 != r4) {
                artistName = playbackItem != null ? playbackItem.getArtistName() : null;
                boolean zIsEmpty2 = TextUtils.isEmpty(artistName);
                z13 = !zIsEmpty2;
                if (j14 != r4) {
                    j10 = !zIsEmpty2 ? j10 | 4294967296L : j10 | 2147483648L;
                }
            } else {
                z13 = false;
                artistName = null;
            }
            if ((j10 & 28674) == r4 || playbackItem == null) {
                zIsExplicit = false;
                title = null;
            } else {
                zIsExplicit = playbackItem.isExplicit();
                title = playbackItem.getTitle();
            }
            imageUrl = ((j10 & 18434) == r4 || playbackItem == null) ? null : playbackItem.getImageUrl();
            long j15 = j10 & 16386;
            if (j15 != 0) {
                artworkBGColor = playbackItem != null ? playbackItem.getArtworkBGColor() : null;
                j11 = 17921;
                z12 = F.o(artworkBGColor) != -1;
                if (j15 != 0) {
                    j10 |= z12 ? 268435456L : 134217728L;
                }
            } else {
                j11 = 17921;
                z12 = false;
                artworkBGColor = null;
            }
            str2 = artistName;
            long j16 = j10;
            str = title;
            j12 = j16;
        } else {
            j11 = 17921;
            j12 = j10;
            zIsExplicit = false;
            z12 = false;
            z13 = false;
            str = null;
            str2 = null;
            imageUrl = null;
            artworkBGColor = null;
        }
        long j17 = j12 & 16400;
        if (j17 != r4) {
            z14 = num == null;
            if (j17 != r4) {
                j12 |= z14 ? 67108864L : 33554432L;
            }
        } else {
            z14 = false;
        }
        long j18 = j12 & 16416;
        if (j18 != r4) {
            zIsEmpty = TextUtils.isEmpty(str3);
            if (j18 != r4) {
                j12 = zIsEmpty ? j12 | 4194304 : j12 | 2097152;
            }
            i11 = zIsEmpty ? 8 : 0;
        } else {
            i11 = 0;
            zIsEmpty = false;
        }
        long j19 = j12 & 16640;
        if (j19 != r4) {
            z15 = num2 == null;
            if (j19 != r4) {
                j12 |= z15 ? 1074003968L : 537001984L;
            }
        } else {
            z15 = false;
        }
        if ((j12 & 16392) != r4) {
            if (z11) {
                c10 = 962;
                colorStateListB2 = a.b(this.f71365i0.getContext(), R.color.player_button_selector);
            } else {
                c10 = 962;
                colorStateListB2 = colorStateList3;
            }
            ColorStateList colorStateListB3 = z11 ? a.b(this.f71358b0.getContext(), R.color.player_button_selector) : colorStateList3;
            colorStateListB = z11 ? a.b(this.f71360d0.getContext(), R.color.player_button_selector) : colorStateList3;
            colorStateList2 = colorStateListB3;
            colorStateList = colorStateListB2;
        } else {
            num = num;
            colorStateListB = null;
            colorStateList = null;
            colorStateList2 = null;
        }
        if ((j12 & 16640) != r4) {
            int iP3 = z15 ? ViewDataBinding.p(this.f71362f0, R.color.label_color) : num2.intValue();
            iP = z15 ? ViewDataBinding.p(this.f71361e0, R.color.label_color) : num2.intValue();
            i12 = iP3;
        } else {
            iP = 0;
            i12 = 0;
        }
        if ((j12 & 4294967296L) != r4) {
            zIsEmpty = TextUtils.isEmpty(str3);
            if ((j12 & 16416) != r4) {
                j12 = zIsEmpty ? j12 | 4194304 : j12 | 2097152;
            }
        }
        if ((j12 & 16400) != r4) {
            iP2 = z14 ? ViewDataBinding.p(this.f71357a0, R.color.secondary_label_color) : num.intValue();
        } else {
            iP2 = 0;
        }
        if ((j12 & 16386) != r4) {
            strJ = z12 ? artworkBGColor : F.j(ViewDataBinding.p(this.f71367k0, R.color.artwork_background_color));
        }
        String str5 = strJ;
        long j20 = j12 & 16418;
        if (j20 != r4) {
            if (!z13) {
                zIsEmpty = false;
            }
            if (j20 != r4) {
                j12 |= zIsEmpty ? 16777216L : 8388608L;
            }
            if (!zIsEmpty) {
                i13 = 8;
            }
        }
        int i14 = i13;
        if ((j12 & 16400) != r4) {
            this.f71357a0.setTextColor(iP2);
        }
        if ((j12 & 16386) != r4) {
            e.a(this.f71357a0, str2);
            this.f71367k0.setBackgroundColor(str5);
        }
        if ((j12 & 16418) != r4) {
            this.f71357a0.setVisibility(i14);
        }
        if ((j12 & 16384) != r4) {
            this.f71358b0.setOnClickListener(this.f71546A0);
            this.f71359c0.setOnClickListener(this.f71550x0);
            this.f71359c0.setOnLongClickListener(this.f71548v0);
            ((ImageView) this.f71360d0).setOnClickListener(this.f71549w0);
            ((ImageView) this.f71361e0).setOnClickListener(this.f71551y0);
            this.f71365i0.setOnClickListener(this.f71552z0);
        }
        if ((j12 & 16392) != r4 && ViewDataBinding.f30553L >= 21) {
            this.f71358b0.setImageTintList(colorStateList2);
            ((ImageView) this.f71360d0).setImageTintList(colorStateListB);
            this.f71365i0.setImageTintList(colorStateList);
        }
        if ((j12 & 16391) != r4) {
            ((E0) this.f30570k.o()).Q(this.f71358b0, y10, playbackItem, collectionItemView);
            ((E0) this.f30570k.o()).Q((ImageView) this.f71360d0, y10, playbackItem, collectionItemView);
        }
        if ((j12 & 16640) != r4) {
            if (ViewDataBinding.f30553L >= 21) {
                ((ImageView) this.f71361e0).setImageTintList(ColorStateList.valueOf(iP));
            }
            this.f71362f0.setTextColor(i12);
        }
        if ((j12 & j11) != r4) {
            e1.w0((ImageView) this.f71361e0, z10, i10);
        }
        if ((j12 & 20482) != r4) {
            e.a(this.f71362f0, str);
        }
        if ((j12 & 28674) != r4) {
            T1.b(this.f71362f0, zIsExplicit, str);
        }
        if ((j12 & 16448) != r4) {
            e.a(this.f71364h0, str4);
        }
        if ((j12 & 16416) != r4) {
            this.f71364h0.setVisibility(i11);
        }
        if ((j12 & 18434) != r4) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f71367k0, imageUrl, playbackItem, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // p338q8.V9
    public final void o0(CollectionItemView collectionItemView) {
        n0(2, collectionItemView);
        this.f71371o0 = collectionItemView;
        synchronized (this) {
            this.f71547B0 |= 4;
        }
        notifyPropertyChanged(91);
        b0();
    }

    @Override // p338q8.V9
    public final void p0(PlaybackItem playbackItem) {
        n0(1, playbackItem);
        this.f71370n0 = playbackItem;
        synchronized (this) {
            this.f71547B0 |= 2;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.V9
    public final void q0(e1 e1Var) {
        this.f71369m0 = e1Var;
        synchronized (this) {
            this.f71547B0 |= 128;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.V9
    public final void r0(Integer num) {
        this.f71375s0 = num;
        synchronized (this) {
            this.f71547B0 |= 256;
        }
        notifyPropertyChanged(BR.labelColor);
        b0();
    }

    @Override // p338q8.V9
    public final void s0(String str) {
        this.f71373q0 = str;
        synchronized (this) {
            this.f71547B0 |= 32;
        }
        notifyPropertyChanged(BR.nrPlayShareParticipants);
        b0();
    }

    @Override // p338q8.V9
    public final void t0(String str) {
        this.f71374r0 = str;
        synchronized (this) {
            this.f71547B0 |= 64;
        }
        notifyPropertyChanged(BR.nrPlayShareParticipantsText);
        b0();
    }

    @Override // p338q8.V9
    public final void u0(Y0 y10) {
        n0(0, y10);
        this.f71372p0 = y10;
        synchronized (this) {
            this.f71547B0 |= 1;
        }
        notifyPropertyChanged(330);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71547B0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p338q8.V9
    public final void v0(Integer num) {
        this.f71376t0 = num;
        synchronized (this) {
            this.f71547B0 |= 16;
        }
        notifyPropertyChanged(BR.secondaryLabelColor);
        b0();
    }

    @Override // p338q8.V9
    public final void w0(ColorStateList colorStateList) {
        this.f71377u0 = colorStateList;
        synchronized (this) {
            this.f71547B0 |= 8;
        }
        notifyPropertyChanged(BR.transportButtonColorStates);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71547B0 = 16384L;
        }
        b0();
    }
}
