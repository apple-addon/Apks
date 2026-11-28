package p338q8;

import I2.e;
import U8.b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.E0;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.apple.android.music.player.f1;
import com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton;
import p144gc.d;
import p235l2.a;

/* JADX INFO: renamed from: q8.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6139u2 extends AbstractC6122t2 implements b.a {

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final ViewDataBinding.f f73595E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final SparseIntArray f73596F0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final b f73597A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final b f73598B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final b f73599C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public long f73600D0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final b f73601y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final b f73602z0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(15);
        f73595E0 = fVar;
        fVar.a(0, new String[]{"player_progress_seek_bar", "player_live_radio_seek_bar"}, new int[]{12, 13}, new int[]{R.layout.player_progress_seek_bar, R.layout.player_live_radio_seek_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73596F0 = sparseIntArray;
        sparseIntArray.put(R.id.shareplay_badge_icon, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6139u2(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 15, f73595E0, f73596F0);
        ImageView imageView = (ImageView) objArrC[6];
        AbstractC6030nb abstractC6030nb = (AbstractC6030nb) objArrC[13];
        CustomMediaRouteButton customMediaRouteButton = (CustomMediaRouteButton) objArrC[8];
        TintableImageView tintableImageView = (TintableImageView) objArrC[3];
        CustomTextView customTextView = (CustomTextView) objArrC[10];
        ImageView imageView2 = (ImageView) objArrC[1];
        ImageView imageView3 = (ImageView) objArrC[4];
        ImageView imageView4 = (ImageView) objArrC[5];
        TintableImageView tintableImageView2 = (TintableImageView) objArrC[2];
        CustomTextView customTextView2 = (CustomTextView) objArrC[11];
        AbstractC6064pb abstractC6064pb = (AbstractC6064pb) objArrC[12];
        LinearLayout linearLayout = (LinearLayout) objArrC[9];
        super(fVar, view, imageView, abstractC6030nb, customMediaRouteButton, tintableImageView, customTextView, imageView2, imageView3, imageView4, tintableImageView2, customTextView2, abstractC6064pb, linearLayout, (ImageView) objArrC[7]);
        this.f73600D0 = -1L;
        k(InterfaceC5979kb.class);
        this.f73509X.setTag(null);
        AbstractC6030nb abstractC6030nb2 = this.f73510Y;
        if (abstractC6030nb2 != null) {
            abstractC6030nb2.l = this;
        }
        ((ConstraintLayout) objArrC[0]).setTag(null);
        this.f73511Z.setTag(null);
        this.f73512a0.setTag(null);
        this.f73513b0.setTag(null);
        this.f73514c0.setTag(null);
        this.f73515d0.setTag(null);
        this.f73516e0.setTag(null);
        this.f73517f0.setTag(null);
        this.f73518g0.setTag(null);
        AbstractC6064pb abstractC6064pb2 = this.f73519h0;
        if (abstractC6064pb2 != null) {
            abstractC6064pb2.l = this;
        }
        this.f73520i0.setTag(null);
        this.f73521j0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73601y0 = new b(this, 2);
        this.f73602z0 = new b(this, 5);
        this.f73597A0 = new b(this, 3);
        this.f73598B0 = new b(this, 1);
        this.f73599C0 = new b(this, 4);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73600D0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 == 0) {
                synchronized (this) {
                    this.f73600D0 |= 2;
                }
                return true;
            }
            if (i11 == 275) {
                synchronized (this) {
                    this.f73600D0 |= 131072;
                }
                return true;
            }
            if (i11 != 326) {
                return false;
            }
            synchronized (this) {
                this.f73600D0 |= 262144;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73600D0 |= 4;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73600D0 |= 8;
            }
            return true;
        }
        if (i10 != 4) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73600D0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            e1 e1Var = this.f73522k0;
            PlaybackItem playbackItem = this.f73523l0;
            if (e1Var != null) {
                e1Var.D0(playbackItem);
                return;
            }
            return;
        }
        if (i10 == 2) {
            e1 e1Var2 = this.f73522k0;
            PlaybackItem playbackItem2 = this.f73523l0;
            if (e1Var2 != null) {
                e1Var2.E0(playbackItem2);
                return;
            }
            return;
        }
        if (i10 == 3) {
            e1 e1Var3 = this.f73522k0;
            PlaybackItem playbackItem3 = this.f73523l0;
            if (e1Var3 != null) {
                e1Var3.C0(playbackItem3);
                return;
            }
            return;
        }
        View view2 = this.f30564d;
        if (i10 != 4) {
            if (i10 == 5 && this.f73522k0 != null) {
                e1.M0(view2.getContext());
                return;
            }
            return;
        }
        e1 e1Var4 = this.f73522k0;
        View.OnClickListener onClickListener = this.f73531t0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        } else if (e1Var4 != null) {
            e1.L0(view2.getContext());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (42 == i10) {
            this.f73528q0 = (Integer) obj;
            synchronized (this) {
                this.f73600D0 |= 32;
            }
            notifyPropertyChanged(42);
            b0();
            return true;
        }
        if (279 == i10) {
            s0((View.OnClickListener) obj);
            return true;
        }
        if (306 == i10) {
            t0((String) obj);
            return true;
        }
        if (307 == i10) {
            u0((String) obj);
            return true;
        }
        if (374 == i10) {
            x0((Float) obj);
            return true;
        }
        if (40 == i10) {
            this.f73529r0 = (Integer) obj;
            synchronized (this) {
                this.f73600D0 |= 1024;
            }
            notifyPropertyChanged(40);
            b0();
            return true;
        }
        if (147 == i10) {
            r0((Boolean) obj);
            return true;
        }
        if (330 == i10) {
            w0((Y0) obj);
            return true;
        }
        if (453 == i10) {
            this.f73526o0 = (ColorStateList) obj;
            synchronized (this) {
                this.f73600D0 |= 4096;
            }
            notifyPropertyChanged(BR.transportButtonColorStates);
            b0();
            return true;
        }
        if (92 == i10) {
            p0((PlaybackItem) obj);
            return true;
        }
        if (325 == i10) {
            v0((String) obj);
            return true;
        }
        if (316 == i10) {
            this.f73527p0 = (ColorStateList) obj;
            synchronized (this) {
                this.f73600D0 |= 16384;
            }
            notifyPropertyChanged(316);
            b0();
            return true;
        }
        if (91 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (324 == i10) {
            return true;
        }
        if (95 != i10) {
            return false;
        }
        q0((e1) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x019d  */
    /* JADX WARN: Code duplicated, block: B:173:0x02b0  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean z10;
        int i10;
        int i11;
        boolean z11;
        boolean z12;
        boolean zF0;
        long j11;
        int i12;
        int i13;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        ColorStateList colorStateList;
        ColorStateList colorStateListB;
        ColorStateList colorStateList2;
        ColorStateList colorStateListB2;
        Integer numValueOf;
        boolean z17;
        boolean z18;
        float dimension;
        boolean z19;
        float f10;
        boolean zC;
        ColorStateList colorStateList3;
        int i14;
        int i15;
        ColorStateList colorStateList4;
        ColorStateList colorStateListB3;
        int i16;
        ColorStateList colorStateListB4;
        int i17;
        boolean z20;
        synchronized (this) {
            j10 = this.f73600D0;
            this.f73600D0 = 0L;
        }
        Integer num = this.f73528q0;
        String str = this.f73532u0;
        String str2 = this.f73533v0;
        Float f11 = this.f73535x0;
        Integer num2 = this.f73529r0;
        Boolean bool = this.f73530s0;
        Y0 y10 = this.f73525n0;
        ColorStateList colorStateListB5 = this.f73526o0;
        PlaybackItem playbackItem = this.f73523l0;
        String str3 = this.f73534w0;
        ColorStateList colorStateList5 = this.f73527p0;
        CollectionItemView collectionItemView = this.f73524m0;
        e1 e1Var = this.f73522k0;
        long j12 = j10 & 524320;
        boolean z21 = false;
        if (j12 != 0) {
            z10 = ViewDataBinding.e0(num) != 0;
            if (j12 != 0) {
                j10 |= z10 ? 134217728L : 67108864L;
            }
        } else {
            z10 = false;
        }
        long j13 = j10 & 524416;
        if (j13 != 0) {
            boolean z22 = str == null;
            if (j13 != 0) {
                j10 |= z22 ? 2199056809984L : 1099528404992L;
            }
            int i18 = z22 ? 0 : 8;
            i11 = z22 ? 8 : 0;
            i10 = i18;
        } else {
            i10 = 0;
            i11 = 0;
        }
        long j14 = j10 & 524800;
        if (j14 != 0) {
            z11 = f11 == null;
            if (j14 != 0) {
                j10 |= z11 ? 562949953421312L : 281474976710656L;
            }
        } else {
            z11 = false;
        }
        long j15 = j10 & 525312;
        if (j15 != 0) {
            z12 = ViewDataBinding.e0(num2) != 0;
            if (j15 != 0) {
                j10 |= z12 ? 536870912L : 268435456L;
            }
        } else {
            z12 = false;
        }
        long j16 = j10 & 526340;
        if (j16 != 0) {
            zF0 = ViewDataBinding.f0(bool);
            if (j16 != 0) {
                j10 = zF0 ? j10 | 35184372088832L : j10 | 17592186044416L;
            }
        } else {
            zF0 = false;
        }
        if ((j10 & 917526) == 0 || (j10 & 917506) == 0) {
            j11 = j10;
            i12 = 0;
            i13 = 0;
            z13 = false;
        } else {
            j11 = j10;
            if (y10 != null) {
                i12 = y10.f46307d;
                z20 = y10.f46304a;
            } else {
                i12 = 0;
                z20 = false;
            }
            if ((j11 & 655362) != 0) {
                j11 |= z20 ? 8796093022208L : 4398046511104L;
            }
            if ((j11 & 655362) != 0) {
                z13 = z20;
                i13 = z20 ? 4 : 0;
            } else {
                z13 = z20;
                i13 = 0;
            }
        }
        long j17 = j11 & 528384;
        if (j17 != 0) {
            z14 = colorStateListB5 == null;
            if (j17 != 0) {
                j11 |= z14 ? 42951770112L : 21475885056L;
            }
        } else {
            z14 = false;
        }
        Integer numValueOf2 = null;
        if ((j11 & 524310) != 0) {
            long j18 = j11 & 524292;
            if (j18 != 0) {
                z15 = (playbackItem != null ? playbackItem.getId() : null) != null;
                if (j18 != 0) {
                    j11 = z15 ? j11 | 140737488355328L : j11 | 70368744177664L;
                }
            } else {
                z15 = false;
            }
        } else {
            z15 = false;
        }
        long j19 = j11 & 540672;
        if (j19 != 0) {
            z16 = colorStateList5 == null;
            if (j19 != 0) {
                j11 |= z16 ? 2155872256L : 1077936128L;
            }
        } else {
            z16 = false;
        }
        if ((j11 & 528384) != 0) {
            if (z14) {
                Context context = this.f73512a0.getContext();
                i16 = R.color.player_button_selector_vibrant;
                colorStateListB4 = a.b(context, R.color.player_button_selector_vibrant);
            } else {
                i16 = R.color.player_button_selector_vibrant;
                colorStateListB4 = colorStateListB5;
            }
            if (z14) {
                Context context2 = this.f73514c0.getContext();
                i17 = R.color.player_button_selector_vibrant;
                colorStateListB = a.b(context2, R.color.player_button_selector_vibrant);
            } else {
                i17 = i16;
                colorStateListB = colorStateListB5;
            }
            if (z14) {
                colorStateListB5 = a.b(this.f73517f0.getContext(), i17);
            }
            colorStateList = colorStateListB4;
        } else {
            num2 = num2;
            colorStateList = null;
            colorStateListB = null;
            colorStateListB5 = null;
        }
        if ((j11 & 540672) != 0) {
            if (z16) {
                colorStateList4 = colorStateList5;
                colorStateListB3 = a.b(this.f73516e0.getContext(), R.color.player_page_launcher_button_selector_light);
            } else {
                colorStateList4 = colorStateList5;
                colorStateListB3 = colorStateList4;
            }
            colorStateListB2 = z16 ? a.b(this.f73515d0.getContext(), R.color.player_page_launcher_button_selector_light) : colorStateList4;
            colorStateList2 = colorStateListB3;
        } else {
            colorStateList2 = null;
            colorStateListB2 = null;
        }
        if ((j11 & 524320) != 0) {
            numValueOf = Integer.valueOf(z10 ? num.intValue() : ViewDataBinding.p(this.f73521j0, R.color.player_vibrant_primary));
        } else {
            e1Var = e1Var;
            str3 = str3;
            numValueOf = null;
        }
        if ((j11 & 525312) != 0) {
            numValueOf2 = Integer.valueOf(z12 ? num2.intValue() : ViewDataBinding.p(this.f73509X, R.color.tint_badge_platter_white));
        } else {
            numValueOf = numValueOf;
        }
        if ((j11 & 70368744177664L) == 0) {
            z17 = false;
        } else {
            if ((playbackItem != null ? playbackItem.getPersistentId() : 0L) != 0) {
                z17 = true;
            } else {
                z17 = false;
            }
        }
        long j20 = j11 & 17592186044416L;
        if (j20 == 0 || j20 == 0) {
            z18 = z17;
        } else {
            d dVarD = d.d();
            z18 = z17;
            Context context3 = this.f30564d.getContext();
            dVarD.getClass();
            j11 = !d.c(context3) ? j11 | 2251799813685248L : j11 | 1125899906842624L;
        }
        if ((j11 & 524800) != 0) {
            dimension = z11 ? this.f30564d.getResources().getDimension(R.dimen.player_seekbar_padding_horizontal) : f11.floatValue();
        } else {
            dimension = 0.0f;
        }
        if ((j11 & 524292) != 0) {
            if (z15) {
                z18 = true;
            }
            z19 = z18;
        } else {
            z19 = false;
        }
        boolean zHasOfflineLyrics = ((j11 & 2251799813685248L) == 0 || playbackItem == null) ? false : playbackItem.hasOfflineLyrics();
        long j21 = j11 & 17592186044416L;
        if (j21 != 0) {
            d dVarD2 = d.d();
            f10 = dimension;
            Context context4 = this.f30564d.getContext();
            dVarD2.getClass();
            if (d.c(context4)) {
                zHasOfflineLyrics = false;
            }
            if (j21 != 0) {
                j11 |= zHasOfflineLyrics ? 549755813888L : 274877906944L;
            }
            if (zHasOfflineLyrics) {
                zC = true;
            } else {
                d dVarD3 = d.d();
                Context context5 = this.f30564d.getContext();
                dVarD3.getClass();
                zC = d.c(context5);
            }
            if ((j11 & 17592186044416L) != 0) {
                j11 = zC ? j11 | 137438953472L : j11 | 68719476736L;
            }
        } else {
            f10 = dimension;
            zC = false;
        }
        boolean zI = (j11 & 137438953472L) != 0 ? f1.i(playbackItem) : false;
        if ((j11 & 17592186044416L) == 0 || !zC) {
            zI = false;
        }
        long j22 = j11 & 526340;
        if (j22 != 0) {
            z21 = zF0 ? true : zI;
        }
        boolean z23 = z21;
        if ((j11 & 525312) != 0) {
            colorStateList3 = colorStateList2;
            if (ViewDataBinding.f30553L >= 21) {
                this.f73509X.setImageTintList(ColorStateList.valueOf(numValueOf2.intValue()));
            }
        } else {
            colorStateList3 = colorStateList2;
        }
        if ((j11 & 524800) != 0) {
            this.f73510Y.o0(Float.valueOf(f10));
            this.f73519h0.p0(Float.valueOf(f10));
        }
        if ((j11 & 524290) != 0) {
            this.f73510Y.p0(y10);
            this.f73519h0.q0(y10);
        }
        if ((j11 & 524416) != 0) {
            this.f73511Z.setVisibility(i10);
            this.f73518g0.setVisibility(i11);
            this.f73520i0.setVisibility(i11);
        }
        if ((j11 & 524288) != 0) {
            this.f73512a0.setOnClickListener(this.f73597A0);
            this.f73514c0.setOnClickListener(this.f73598B0);
            this.f73515d0.setOnClickListener(this.f73599C0);
            this.f73516e0.setOnClickListener(this.f73602z0);
            this.f73517f0.setOnClickListener(this.f73601y0);
        }
        if ((j11 & 528384) != 0 && ViewDataBinding.f30553L >= 21) {
            this.f73512a0.setImageTintList(colorStateList);
            this.f73514c0.setImageTintList(colorStateListB);
            this.f73517f0.setImageTintList(colorStateListB5);
        }
        if ((j11 & 655362) != 0) {
            this.f73512a0.setVisibility(i13);
            this.f73517f0.setVisibility(i13);
        }
        if ((j11 & 524310) != 0) {
            ((E0) this.f30570k.o()).Q(this.f73512a0, y10, playbackItem, collectionItemView);
            ((E0) this.f30570k.o()).Q(this.f73517f0, y10, playbackItem, collectionItemView);
        }
        if ((j11 & 524544) != 0) {
            e.a(this.f73513b0, str2);
        }
        if ((j11 & 524292) != 0) {
            this.f73514c0.setEnabled(z19);
        }
        if ((j11 & 917506) != 0) {
            ImageView imageView = this.f73514c0;
            if (i12 != 0) {
                if (i12 != 1) {
                    i14 = R.drawable.ic_nowplaying_play;
                    i15 = R.string.play_button;
                } else if (z13) {
                    i14 = R.drawable.ic_nowplaying_stop;
                    i15 = R.string.stop_button;
                } else {
                    i14 = R.drawable.ic_nowplaying_pause;
                    i15 = R.string.pause_button;
                }
                imageView.setImageDrawable(imageView.getContext().getDrawable(i14));
                imageView.setContentDescription(imageView.getResources().getString(i15));
            }
        }
        if ((j11 & 540672) != 0 && ViewDataBinding.f30553L >= 21) {
            this.f73515d0.setImageTintList(colorStateListB2);
            this.f73516e0.setImageTintList(colorStateList3);
        }
        if (j22 != 0) {
            this.f73515d0.setEnabled(z23);
        }
        if ((j11 & 532480) != 0) {
            e.a(this.f73518g0, str3);
        }
        if ((j11 & 589824) != 0) {
            this.f73519h0.o0(e1Var);
        }
        if ((j11 & 524320) != 0 && ViewDataBinding.f30553L >= 21) {
            this.f73521j0.setImageTintList(ColorStateList.valueOf(numValueOf.intValue()));
        }
        this.f73519h0.m();
        this.f73510Y.m();
    }

    @Override // p338q8.AbstractC6122t2
    public final void o0(CollectionItemView collectionItemView) {
        n0(4, collectionItemView);
        this.f73524m0 = collectionItemView;
        synchronized (this) {
            this.f73600D0 |= 16;
        }
        notifyPropertyChanged(91);
        b0();
    }

    @Override // p338q8.AbstractC6122t2
    public final void p0(PlaybackItem playbackItem) {
        n0(2, playbackItem);
        this.f73523l0 = playbackItem;
        synchronized (this) {
            this.f73600D0 |= 4;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.AbstractC6122t2
    public final void q0(e1 e1Var) {
        this.f73522k0 = e1Var;
        synchronized (this) {
            this.f73600D0 |= 65536;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC6122t2
    public final void r0(Boolean bool) {
        this.f73530s0 = bool;
        synchronized (this) {
            this.f73600D0 |= 2048;
        }
        notifyPropertyChanged(BR.forceLyricsButtonEnabled);
        b0();
    }

    @Override // p338q8.AbstractC6122t2
    public final void s0(View.OnClickListener onClickListener) {
        this.f73531t0 = onClickListener;
        synchronized (this) {
            this.f73600D0 |= 64;
        }
        notifyPropertyChanged(BR.lyricsButtonOnClickListener);
        b0();
    }

    @Override // p338q8.AbstractC6122t2
    public final void t0(String str) {
        this.f73532u0 = str;
        synchronized (this) {
            this.f73600D0 |= 128;
        }
        notifyPropertyChanged(BR.nrPlayShareParticipants);
        b0();
    }

    @Override // p338q8.AbstractC6122t2
    public final void u0(String str) {
        this.f73533v0 = str;
        synchronized (this) {
            this.f73600D0 |= 256;
        }
        notifyPropertyChanged(BR.nrPlayShareParticipantsText);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73600D0 != 0) {
                    return true;
                }
                return this.f73519h0.v() || this.f73510Y.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p338q8.AbstractC6122t2
    public final void v0(String str) {
        this.f73534w0 = str;
        synchronized (this) {
            this.f73600D0 |= 8192;
        }
        notifyPropertyChanged(325);
        b0();
    }

    @Override // p338q8.AbstractC6122t2
    public final void w0(Y0 y10) {
        n0(1, y10);
        this.f73525n0 = y10;
        synchronized (this) {
            this.f73600D0 |= 2;
        }
        notifyPropertyChanged(330);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73600D0 = 524288L;
        }
        this.f73519h0.x();
        this.f73510Y.x();
        b0();
    }

    @Override // p338q8.AbstractC6122t2
    public final void x0(Float f10) {
        this.f73535x0 = f10;
        synchronized (this) {
            this.f73600D0 |= 512;
        }
        notifyPropertyChanged(BR.seekBarHorizontalPadding);
        b0();
    }
}
