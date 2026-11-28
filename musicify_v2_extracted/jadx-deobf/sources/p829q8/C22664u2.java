package p829q8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13592E0;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p658gc.C18715d;
import p742l2.C20117a;

/* JADX INFO: renamed from: q8.u2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22664u2 extends AbstractC22647t2 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: E0 */
    public static final ViewDataBinding.C8869f f75303E0;

    /* JADX INFO: renamed from: F0 */
    public static final SparseIntArray f75304F0;

    /* JADX INFO: renamed from: A0 */
    public final ViewOnClickListenerC6669b f75305A0;

    /* JADX INFO: renamed from: B0 */
    public final ViewOnClickListenerC6669b f75306B0;

    /* JADX INFO: renamed from: C0 */
    public final ViewOnClickListenerC6669b f75307C0;

    /* JADX INFO: renamed from: D0 */
    public long f75308D0;

    /* JADX INFO: renamed from: y0 */
    public final ViewOnClickListenerC6669b f75309y0;

    /* JADX INFO: renamed from: z0 */
    public final ViewOnClickListenerC6669b f75310z0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(15);
        f75303E0 = c8869f;
        c8869f.m11700a(0, new String[]{"player_progress_seek_bar", "player_live_radio_seek_bar"}, new int[]{12, 13}, new int[]{R.layout.player_progress_seek_bar, R.layout.player_live_radio_seek_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75304F0 = sparseIntArray;
        sparseIntArray.put(R.id.shareplay_badge_icon, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22664u2(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 15, f75303E0, f75304F0);
        ImageView imageView = (ImageView) objArrM11671C[6];
        AbstractC22554nb abstractC22554nb = (AbstractC22554nb) objArrM11671C[13];
        CustomMediaRouteButton customMediaRouteButton = (CustomMediaRouteButton) objArrM11671C[8];
        TintableImageView tintableImageView = (TintableImageView) objArrM11671C[3];
        CustomTextView customTextView = (CustomTextView) objArrM11671C[10];
        ImageView imageView2 = (ImageView) objArrM11671C[1];
        ImageView imageView3 = (ImageView) objArrM11671C[4];
        ImageView imageView4 = (ImageView) objArrM11671C[5];
        TintableImageView tintableImageView2 = (TintableImageView) objArrM11671C[2];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[11];
        AbstractC22588pb abstractC22588pb = (AbstractC22588pb) objArrM11671C[12];
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[9];
        super(interfaceC8877f, view, imageView, abstractC22554nb, customMediaRouteButton, tintableImageView, customTextView, imageView2, imageView3, imageView4, tintableImageView2, customTextView2, abstractC22588pb, linearLayout, (ImageView) objArrM11671C[7]);
        this.f75308D0 = -1L;
        m11689k(InterfaceC22502kb.class);
        this.f75217X.setTag(null);
        AbstractC22554nb abstractC22554nb2 = this.f75218Y;
        if (abstractC22554nb2 != null) {
            abstractC22554nb2.f31024l = this;
        }
        ((ConstraintLayout) objArrM11671C[0]).setTag(null);
        this.f75219Z.setTag(null);
        this.f75220a0.setTag(null);
        this.f75221b0.setTag(null);
        this.f75222c0.setTag(null);
        this.f75223d0.setTag(null);
        this.f75224e0.setTag(null);
        this.f75225f0.setTag(null);
        this.f75226g0.setTag(null);
        AbstractC22588pb abstractC22588pb2 = this.f75227h0;
        if (abstractC22588pb2 != null) {
            abstractC22588pb2.f31024l = this;
        }
        this.f75228i0.setTag(null);
        this.f75229j0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f75309y0 = new ViewOnClickListenerC6669b(this, 2);
        this.f75310z0 = new ViewOnClickListenerC6669b(this, 5);
        this.f75305A0 = new ViewOnClickListenerC6669b(this, 3);
        this.f75306B0 = new ViewOnClickListenerC6669b(this, 1);
        this.f75307C0 = new ViewOnClickListenerC6669b(this, 4);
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
                this.f75308D0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 == 0) {
                synchronized (this) {
                    this.f75308D0 |= 2;
                }
                return true;
            }
            if (i11 == 275) {
                synchronized (this) {
                    this.f75308D0 |= 131072;
                }
                return true;
            }
            if (i11 != 326) {
                return false;
            }
            synchronized (this) {
                this.f75308D0 |= 262144;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75308D0 |= 4;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75308D0 |= 8;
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
            this.f75308D0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            C13655e1 c13655e1 = this.f75230k0;
            PlaybackItem playbackItem = this.f75231l0;
            if (c13655e1 != null) {
                c13655e1.m17302D0(playbackItem);
                return;
            }
            return;
        }
        if (i10 == 2) {
            C13655e1 c13655e2 = this.f75230k0;
            PlaybackItem playbackItem2 = this.f75231l0;
            if (c13655e2 != null) {
                c13655e2.m17303E0(playbackItem2);
                return;
            }
            return;
        }
        if (i10 == 3) {
            C13655e1 c13655e3 = this.f75230k0;
            PlaybackItem playbackItem3 = this.f75231l0;
            if (c13655e3 != null) {
                c13655e3.m17301C0(playbackItem3);
                return;
            }
            return;
        }
        View view2 = this.f31017d;
        if (i10 != 4) {
            if (i10 == 5 && this.f75230k0 != null) {
                C13655e1.m17294M0(view2.getContext());
                return;
            }
            return;
        }
        C13655e1 c13655e4 = this.f75230k0;
        View.OnClickListener onClickListener = this.f75239t0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        } else if (c13655e4 != null) {
            C13655e1.m17293L0(view2.getContext());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (42 == i10) {
            this.f75236q0 = (Integer) obj;
            synchronized (this) {
                this.f75308D0 |= 32;
            }
            notifyPropertyChanged(42);
            m11684b0();
            return true;
        }
        if (279 == i10) {
            mo29054s0((View.OnClickListener) obj);
            return true;
        }
        if (306 == i10) {
            mo29055t0((String) obj);
            return true;
        }
        if (307 == i10) {
            mo29056u0((String) obj);
            return true;
        }
        if (374 == i10) {
            mo29059x0((Float) obj);
            return true;
        }
        if (40 == i10) {
            this.f75237r0 = (Integer) obj;
            synchronized (this) {
                this.f75308D0 |= 1024;
            }
            notifyPropertyChanged(40);
            m11684b0();
            return true;
        }
        if (147 == i10) {
            mo29053r0((Boolean) obj);
            return true;
        }
        if (330 == i10) {
            mo29058w0((C13638Y0) obj);
            return true;
        }
        if (453 == i10) {
            this.f75234o0 = (ColorStateList) obj;
            synchronized (this) {
                this.f75308D0 |= 4096;
            }
            notifyPropertyChanged(C13449BR.transportButtonColorStates);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            mo29051p0((PlaybackItem) obj);
            return true;
        }
        if (325 == i10) {
            mo29057v0((String) obj);
            return true;
        }
        if (316 == i10) {
            this.f75235p0 = (ColorStateList) obj;
            synchronized (this) {
                this.f75308D0 |= 16384;
            }
            notifyPropertyChanged(316);
            m11684b0();
            return true;
        }
        if (91 == i10) {
            mo29050o0((CollectionItemView) obj);
            return true;
        }
        if (324 == i10) {
            return true;
        }
        if (95 != i10) {
            return false;
        }
        mo29052q0((C13655e1) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x019d  */
    /* JADX WARN: Code duplicated, block: B:173:0x02b0  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean z10;
        int i10;
        int i11;
        boolean z11;
        boolean z12;
        boolean zM11675f0;
        long j11;
        int i12;
        int i13;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        ColorStateList colorStateList;
        ColorStateList colorStateListM26662b;
        ColorStateList colorStateList2;
        ColorStateList colorStateListM26662b2;
        Integer numValueOf;
        boolean z17;
        boolean z18;
        float dimension;
        boolean z19;
        float f10;
        boolean zM24828c;
        ColorStateList colorStateList3;
        int i14;
        int i15;
        ColorStateList colorStateList4;
        ColorStateList colorStateListM26662b3;
        int i16;
        ColorStateList colorStateListM26662b4;
        int i17;
        boolean z20;
        synchronized (this) {
            j10 = this.f75308D0;
            this.f75308D0 = 0L;
        }
        Integer num = this.f75236q0;
        String str = this.f75240u0;
        String str2 = this.f75241v0;
        Float f11 = this.f75243x0;
        Integer num2 = this.f75237r0;
        Boolean bool = this.f75238s0;
        C13638Y0 c13638y0 = this.f75233n0;
        ColorStateList colorStateListM26662b5 = this.f75234o0;
        PlaybackItem playbackItem = this.f75231l0;
        String str3 = this.f75242w0;
        ColorStateList colorStateList5 = this.f75235p0;
        CollectionItemView collectionItemView = this.f75232m0;
        C13655e1 c13655e1 = this.f75230k0;
        long j12 = j10 & 524320;
        boolean z21 = false;
        if (j12 != 0) {
            z10 = ViewDataBinding.m11674e0(num) != 0;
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
            z12 = ViewDataBinding.m11674e0(num2) != 0;
            if (j15 != 0) {
                j10 |= z12 ? 536870912L : 268435456L;
            }
        } else {
            z12 = false;
        }
        long j16 = j10 & 526340;
        if (j16 != 0) {
            zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j16 != 0) {
                j10 = zM11675f0 ? j10 | 35184372088832L : j10 | 17592186044416L;
            }
        } else {
            zM11675f0 = false;
        }
        if ((j10 & 917526) == 0 || (j10 & 917506) == 0) {
            j11 = j10;
            i12 = 0;
            i13 = 0;
            z13 = false;
        } else {
            j11 = j10;
            if (c13638y0 != null) {
                i12 = c13638y0.f47577d;
                z20 = c13638y0.f47574a;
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
            z14 = colorStateListM26662b5 == null;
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
                Context context = this.f75220a0.getContext();
                i16 = R.color.player_button_selector_vibrant;
                colorStateListM26662b4 = C20117a.m26662b(context, R.color.player_button_selector_vibrant);
            } else {
                i16 = R.color.player_button_selector_vibrant;
                colorStateListM26662b4 = colorStateListM26662b5;
            }
            if (z14) {
                Context context2 = this.f75222c0.getContext();
                i17 = R.color.player_button_selector_vibrant;
                colorStateListM26662b = C20117a.m26662b(context2, R.color.player_button_selector_vibrant);
            } else {
                i17 = i16;
                colorStateListM26662b = colorStateListM26662b5;
            }
            if (z14) {
                colorStateListM26662b5 = C20117a.m26662b(this.f75225f0.getContext(), i17);
            }
            colorStateList = colorStateListM26662b4;
        } else {
            num2 = num2;
            colorStateList = null;
            colorStateListM26662b = null;
            colorStateListM26662b5 = null;
        }
        if ((j11 & 540672) != 0) {
            if (z16) {
                colorStateList4 = colorStateList5;
                colorStateListM26662b3 = C20117a.m26662b(this.f75224e0.getContext(), R.color.player_page_launcher_button_selector_light);
            } else {
                colorStateList4 = colorStateList5;
                colorStateListM26662b3 = colorStateList4;
            }
            colorStateListM26662b2 = z16 ? C20117a.m26662b(this.f75223d0.getContext(), R.color.player_page_launcher_button_selector_light) : colorStateList4;
            colorStateList2 = colorStateListM26662b3;
        } else {
            colorStateList2 = null;
            colorStateListM26662b2 = null;
        }
        if ((j11 & 524320) != 0) {
            numValueOf = Integer.valueOf(z10 ? num.intValue() : ViewDataBinding.m11677p(this.f75229j0, R.color.player_vibrant_primary));
        } else {
            c13655e1 = c13655e1;
            str3 = str3;
            numValueOf = null;
        }
        if ((j11 & 525312) != 0) {
            numValueOf2 = Integer.valueOf(z12 ? num2.intValue() : ViewDataBinding.m11677p(this.f75217X, R.color.tint_badge_platter_white));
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
            C18715d c18715dM24829d = C18715d.m24829d();
            z18 = z17;
            Context context3 = this.f31017d.getContext();
            c18715dM24829d.getClass();
            j11 = !C18715d.m24828c(context3) ? j11 | 2251799813685248L : j11 | 1125899906842624L;
        }
        if ((j11 & 524800) != 0) {
            dimension = z11 ? this.f31017d.getResources().getDimension(R.dimen.player_seekbar_padding_horizontal) : f11.floatValue();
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
            C18715d c18715dM24829d2 = C18715d.m24829d();
            f10 = dimension;
            Context context4 = this.f31017d.getContext();
            c18715dM24829d2.getClass();
            if (C18715d.m24828c(context4)) {
                zHasOfflineLyrics = false;
            }
            if (j21 != 0) {
                j11 |= zHasOfflineLyrics ? 549755813888L : 274877906944L;
            }
            if (zHasOfflineLyrics) {
                zM24828c = true;
            } else {
                C18715d c18715dM24829d3 = C18715d.m24829d();
                Context context5 = this.f31017d.getContext();
                c18715dM24829d3.getClass();
                zM24828c = C18715d.m24828c(context5);
            }
            if ((j11 & 17592186044416L) != 0) {
                j11 = zM24828c ? j11 | 137438953472L : j11 | 68719476736L;
            }
        } else {
            f10 = dimension;
            zM24828c = false;
        }
        boolean zM17316i = (j11 & 137438953472L) != 0 ? C13658f1.m17316i(playbackItem) : false;
        if ((j11 & 17592186044416L) == 0 || !zM24828c) {
            zM17316i = false;
        }
        long j22 = j11 & 526340;
        if (j22 != 0) {
            z21 = zM11675f0 ? true : zM17316i;
        }
        boolean z23 = z21;
        if ((j11 & 525312) != 0) {
            colorStateList3 = colorStateList2;
            if (ViewDataBinding.f31006L >= 21) {
                this.f75217X.setImageTintList(ColorStateList.valueOf(numValueOf2.intValue()));
            }
        } else {
            colorStateList3 = colorStateList2;
        }
        if ((j11 & 524800) != 0) {
            this.f75218Y.mo28997o0(Float.valueOf(f10));
            this.f75227h0.mo29020p0(Float.valueOf(f10));
        }
        if ((j11 & 524290) != 0) {
            this.f75218Y.mo28998p0(c13638y0);
            this.f75227h0.mo29021q0(c13638y0);
        }
        if ((j11 & 524416) != 0) {
            this.f75219Z.setVisibility(i10);
            this.f75226g0.setVisibility(i11);
            this.f75228i0.setVisibility(i11);
        }
        if ((j11 & 524288) != 0) {
            this.f75220a0.setOnClickListener(this.f75305A0);
            this.f75222c0.setOnClickListener(this.f75306B0);
            this.f75223d0.setOnClickListener(this.f75307C0);
            this.f75224e0.setOnClickListener(this.f75310z0);
            this.f75225f0.setOnClickListener(this.f75309y0);
        }
        if ((j11 & 528384) != 0 && ViewDataBinding.f31006L >= 21) {
            this.f75220a0.setImageTintList(colorStateList);
            this.f75222c0.setImageTintList(colorStateListM26662b);
            this.f75225f0.setImageTintList(colorStateListM26662b5);
        }
        if ((j11 & 655362) != 0) {
            this.f75220a0.setVisibility(i13);
            this.f75225f0.setVisibility(i13);
        }
        if ((j11 & 524310) != 0) {
            ((C13592E0) this.f31023k.mo11710o()).m17203Q(this.f75220a0, c13638y0, playbackItem, collectionItemView);
            ((C13592E0) this.f31023k.mo11710o()).m17203Q(this.f75225f0, c13638y0, playbackItem, collectionItemView);
        }
        if ((j11 & 524544) != 0) {
            C2177e.m3548a(this.f75221b0, str2);
        }
        if ((j11 & 524292) != 0) {
            this.f75222c0.setEnabled(z19);
        }
        if ((j11 & 917506) != 0) {
            ImageView imageView = this.f75222c0;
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
        if ((j11 & 540672) != 0 && ViewDataBinding.f31006L >= 21) {
            this.f75223d0.setImageTintList(colorStateListM26662b2);
            this.f75224e0.setImageTintList(colorStateList3);
        }
        if (j22 != 0) {
            this.f75223d0.setEnabled(z23);
        }
        if ((j11 & 532480) != 0) {
            C2177e.m3548a(this.f75226g0, str3);
        }
        if ((j11 & 589824) != 0) {
            this.f75227h0.mo29019o0(c13655e1);
        }
        if ((j11 & 524320) != 0 && ViewDataBinding.f31006L >= 21) {
            this.f75229j0.setImageTintList(ColorStateList.valueOf(numValueOf.intValue()));
        }
        this.f75227h0.m11692m();
        this.f75218Y.m11692m();
    }

    @Override // p829q8.AbstractC22647t2
    /* JADX INFO: renamed from: o0 */
    public final void mo29050o0(CollectionItemView collectionItemView) {
        m11695n0(4, collectionItemView);
        this.f75232m0 = collectionItemView;
        synchronized (this) {
            this.f75308D0 |= 16;
        }
        notifyPropertyChanged(91);
        m11684b0();
    }

    @Override // p829q8.AbstractC22647t2
    /* JADX INFO: renamed from: p0 */
    public final void mo29051p0(PlaybackItem playbackItem) {
        m11695n0(2, playbackItem);
        this.f75231l0 = playbackItem;
        synchronized (this) {
            this.f75308D0 |= 4;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22647t2
    /* JADX INFO: renamed from: q0 */
    public final void mo29052q0(C13655e1 c13655e1) {
        this.f75230k0 = c13655e1;
        synchronized (this) {
            this.f75308D0 |= 65536;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22647t2
    /* JADX INFO: renamed from: r0 */
    public final void mo29053r0(Boolean bool) {
        this.f75238s0 = bool;
        synchronized (this) {
            this.f75308D0 |= 2048;
        }
        notifyPropertyChanged(C13449BR.forceLyricsButtonEnabled);
        m11684b0();
    }

    @Override // p829q8.AbstractC22647t2
    /* JADX INFO: renamed from: s0 */
    public final void mo29054s0(View.OnClickListener onClickListener) {
        this.f75239t0 = onClickListener;
        synchronized (this) {
            this.f75308D0 |= 64;
        }
        notifyPropertyChanged(C13449BR.lyricsButtonOnClickListener);
        m11684b0();
    }

    @Override // p829q8.AbstractC22647t2
    /* JADX INFO: renamed from: t0 */
    public final void mo29055t0(String str) {
        this.f75240u0 = str;
        synchronized (this) {
            this.f75308D0 |= 128;
        }
        notifyPropertyChanged(C13449BR.nrPlayShareParticipants);
        m11684b0();
    }

    @Override // p829q8.AbstractC22647t2
    /* JADX INFO: renamed from: u0 */
    public final void mo29056u0(String str) {
        this.f75241v0 = str;
        synchronized (this) {
            this.f75308D0 |= 256;
        }
        notifyPropertyChanged(C13449BR.nrPlayShareParticipantsText);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75308D0 != 0) {
                    return true;
                }
                return this.f75227h0.mo11696v() || this.f75218Y.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p829q8.AbstractC22647t2
    /* JADX INFO: renamed from: v0 */
    public final void mo29057v0(String str) {
        this.f75242w0 = str;
        synchronized (this) {
            this.f75308D0 |= 8192;
        }
        notifyPropertyChanged(325);
        m11684b0();
    }

    @Override // p829q8.AbstractC22647t2
    /* JADX INFO: renamed from: w0 */
    public final void mo29058w0(C13638Y0 c13638y0) {
        m11695n0(1, c13638y0);
        this.f75233n0 = c13638y0;
        synchronized (this) {
            this.f75308D0 |= 2;
        }
        notifyPropertyChanged(330);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75308D0 = 524288L;
        }
        this.f75227h0.mo11697x();
        this.f75218Y.mo11697x();
        m11684b0();
    }

    @Override // p829q8.AbstractC22647t2
    /* JADX INFO: renamed from: x0 */
    public final void mo29059x0(Float f10) {
        this.f75243x0 = f10;
        synchronized (this) {
            this.f75308D0 |= 512;
        }
        notifyPropertyChanged(C13449BR.seekBarHorizontalPadding);
        m11684b0();
    }
}
