package p829q8;

import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13592E0;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.NowPlayingContentView;
import com.apple.android.music.utils.C15493F;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;
import p742l2.C20117a;

/* JADX INFO: renamed from: q8.X9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22269X9 extends AbstractC22235V9 implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: C0 */
    public static final SparseIntArray f73253C0;

    /* JADX INFO: renamed from: A0 */
    public final ViewOnClickListenerC6669b f73254A0;

    /* JADX INFO: renamed from: B0 */
    public long f73255B0;

    /* JADX INFO: renamed from: v0 */
    public final ViewOnLongClickListenerC6670c f73256v0;

    /* JADX INFO: renamed from: w0 */
    public final ViewOnClickListenerC6669b f73257w0;

    /* JADX INFO: renamed from: x0 */
    public final ViewOnClickListenerC6669b f73258x0;

    /* JADX INFO: renamed from: y0 */
    public final ViewOnClickListenerC6669b f73259y0;

    /* JADX INFO: renamed from: z0 */
    public final ViewOnClickListenerC6669b f73260z0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73253C0 = sparseIntArray;
        sparseIntArray.put(R.id.buttons_container, 10);
        sparseIntArray.put(R.id.video_surface_container, 11);
        sparseIntArray.put(R.id.miniplayer_text_container, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22269X9(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 13, null, f73253C0);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[8];
        ImageView imageView = (ImageView) objArrM11671C[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[1];
        View view2 = (View) objArrM11671C[4];
        View view3 = (View) objArrM11671C[3];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[7];
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[6];
        super(interfaceC8877f, view, null, null, null, customTextView, imageView, constraintLayout, view2, view3, customTextView2, frameLayout, customTextView3, (ImageView) objArrM11671C[9], null, (NowPlayingContentView) objArrM11671C[5], (CardView) objArrM11671C[11]);
        this.f73255B0 = -1L;
        m11689k(InterfaceC22502kb.class);
        this.f73065a0.setTag(null);
        this.f73066b0.setTag(null);
        this.f73067c0.setTag(null);
        this.f73068d0.setTag(null);
        this.f73069e0.setTag(null);
        this.f73070f0.setTag(null);
        this.f73071g0.setTag(null);
        this.f73072h0.setTag(null);
        this.f73073i0.setTag(null);
        this.f73075k0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73256v0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f73257w0 = new ViewOnClickListenerC6669b(this, 5);
        this.f73258x0 = new ViewOnClickListenerC6669b(this, 1);
        this.f73259y0 = new ViewOnClickListenerC6669b(this, 4);
        this.f73260z0 = new ViewOnClickListenerC6669b(this, 6);
        this.f73254A0 = new ViewOnClickListenerC6669b(this, 3);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 == 0) {
                synchronized (this) {
                    this.f73255B0 |= 1;
                }
                return true;
            }
            if (i11 == 275) {
                synchronized (this) {
                    this.f73255B0 |= 512;
                }
                return true;
            }
            if (i11 != 326) {
                return false;
            }
            synchronized (this) {
                this.f73255B0 |= 1024;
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
                this.f73255B0 |= 4;
            }
            return true;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73255B0 |= 2;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73255B0 |= 2048;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73255B0 |= 4096;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f73255B0 |= 8192;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            C13655e1 c13655e1 = this.f73077m0;
            if (c13655e1 != null) {
                c13655e1.m17307z0();
                return;
            }
            return;
        }
        if (i10 == 3) {
            C13655e1 c13655e2 = this.f73077m0;
            PlaybackItem playbackItem = this.f73078n0;
            if (c13655e2 != null) {
                c13655e2.m17303E0(playbackItem);
                return;
            }
            return;
        }
        if (i10 == 4) {
            C13655e1 c13655e3 = this.f73077m0;
            PlaybackItem playbackItem2 = this.f73078n0;
            if (c13655e3 != null) {
                c13655e3.m17302D0(playbackItem2);
                return;
            }
            return;
        }
        if (i10 == 5) {
            C13655e1 c13655e4 = this.f73077m0;
            PlaybackItem playbackItem3 = this.f73078n0;
            if (c13655e4 != null) {
                c13655e4.m17301C0(playbackItem3);
                return;
            }
            return;
        }
        if (i10 != 6) {
            return;
        }
        C13655e1 c13655e5 = this.f73077m0;
        PlaybackItem playbackItem4 = this.f73078n0;
        if (c13655e5 != null) {
            c13655e5.mo15846s(0, view, playbackItem4);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        C13655e1 c13655e1 = this.f73077m0;
        PlaybackItem playbackItem = this.f73078n0;
        if (c13655e1 != null) {
            return c13655e1.mo15846s(0, view, playbackItem);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (330 == i10) {
            mo28814u0((C13638Y0) obj);
            return true;
        }
        if (453 == i10) {
            mo28816w0((ColorStateList) obj);
            return true;
        }
        if (92 == i10) {
            mo28809p0((PlaybackItem) obj);
            return true;
        }
        if (369 == i10) {
            mo28815v0((Integer) obj);
            return true;
        }
        if (306 == i10) {
            mo28812s0((String) obj);
            return true;
        }
        if (91 == i10) {
            mo28808o0((CollectionItemView) obj);
            return true;
        }
        if (307 == i10) {
            mo28813t0((String) obj);
            return true;
        }
        if (95 == i10) {
            mo28810q0((C13655e1) obj);
            return true;
        }
        if (267 != i10) {
            return false;
        }
        mo28811r0((Integer) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
        ColorStateList colorStateListM26662b;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        int iM11677p;
        int i12;
        int iM11677p2;
        char c10;
        ColorStateList colorStateListM26662b2;
        String artistName;
        String title;
        synchronized (this) {
            j10 = this.f73255B0;
            this.f73255B0 = 0L;
        }
        C13638Y0 c13638y0 = this.f73080p0;
        ColorStateList colorStateList3 = this.f73085u0;
        PlaybackItem playbackItem = this.f73078n0;
        Integer num = this.f73084t0;
        String str3 = this.f73081q0;
        CollectionItemView collectionItemView = this.f73079o0;
        String str4 = this.f73082r0;
        Integer num2 = this.f73083s0;
        int i13 = 0;
        if ((17927 & j10) == 0 || (j10 & 17921) == 0 || c13638y0 == null) {
            z10 = false;
            i10 = 0;
        } else {
            i10 = c13638y0.f47577d;
            z10 = c13638y0.f47574a;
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
        String strM19330j = null;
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
                z12 = C15493F.m19335o(artworkBGColor) != -1;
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
                colorStateListM26662b2 = C20117a.m26662b(this.f73073i0.getContext(), R.color.player_button_selector);
            } else {
                c10 = 962;
                colorStateListM26662b2 = colorStateList3;
            }
            ColorStateList colorStateListM26662b3 = z11 ? C20117a.m26662b(this.f73066b0.getContext(), R.color.player_button_selector) : colorStateList3;
            colorStateListM26662b = z11 ? C20117a.m26662b(this.f73068d0.getContext(), R.color.player_button_selector) : colorStateList3;
            colorStateList2 = colorStateListM26662b3;
            colorStateList = colorStateListM26662b2;
        } else {
            num = num;
            colorStateListM26662b = null;
            colorStateList = null;
            colorStateList2 = null;
        }
        if ((j12 & 16640) != r4) {
            int iM11677p3 = z15 ? ViewDataBinding.m11677p(this.f73070f0, R.color.label_color) : num2.intValue();
            iM11677p = z15 ? ViewDataBinding.m11677p(this.f73069e0, R.color.label_color) : num2.intValue();
            i12 = iM11677p3;
        } else {
            iM11677p = 0;
            i12 = 0;
        }
        if ((j12 & 4294967296L) != r4) {
            zIsEmpty = TextUtils.isEmpty(str3);
            if ((j12 & 16416) != r4) {
                j12 = zIsEmpty ? j12 | 4194304 : j12 | 2097152;
            }
        }
        if ((j12 & 16400) != r4) {
            iM11677p2 = z14 ? ViewDataBinding.m11677p(this.f73065a0, R.color.secondary_label_color) : num.intValue();
        } else {
            iM11677p2 = 0;
        }
        if ((j12 & 16386) != r4) {
            strM19330j = z12 ? artworkBGColor : C15493F.m19330j(ViewDataBinding.m11677p(this.f73075k0, R.color.artwork_background_color));
        }
        String str5 = strM19330j;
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
            this.f73065a0.setTextColor(iM11677p2);
        }
        if ((j12 & 16386) != r4) {
            C2177e.m3548a(this.f73065a0, str2);
            this.f73075k0.setBackgroundColor(str5);
        }
        if ((j12 & 16418) != r4) {
            this.f73065a0.setVisibility(i14);
        }
        if ((j12 & 16384) != r4) {
            this.f73066b0.setOnClickListener(this.f73254A0);
            this.f73067c0.setOnClickListener(this.f73258x0);
            this.f73067c0.setOnLongClickListener(this.f73256v0);
            ((ImageView) this.f73068d0).setOnClickListener(this.f73257w0);
            ((ImageView) this.f73069e0).setOnClickListener(this.f73259y0);
            this.f73073i0.setOnClickListener(this.f73260z0);
        }
        if ((j12 & 16392) != r4 && ViewDataBinding.f31006L >= 21) {
            this.f73066b0.setImageTintList(colorStateList2);
            ((ImageView) this.f73068d0).setImageTintList(colorStateListM26662b);
            this.f73073i0.setImageTintList(colorStateList);
        }
        if ((j12 & 16391) != r4) {
            ((C13592E0) this.f31023k.mo11710o()).m17203Q(this.f73066b0, c13638y0, playbackItem, collectionItemView);
            ((C13592E0) this.f31023k.mo11710o()).m17203Q((ImageView) this.f73068d0, c13638y0, playbackItem, collectionItemView);
        }
        if ((j12 & 16640) != r4) {
            if (ViewDataBinding.f31006L >= 21) {
                ((ImageView) this.f73069e0).setImageTintList(ColorStateList.valueOf(iM11677p));
            }
            this.f73070f0.setTextColor(i12);
        }
        if ((j12 & j11) != r4) {
            C13655e1.m17296w0((ImageView) this.f73069e0, z10, i10);
        }
        if ((j12 & 20482) != r4) {
            C2177e.m3548a(this.f73070f0, str);
        }
        if ((j12 & 28674) != r4) {
            C22193T1.m28764b(this.f73070f0, zIsExplicit, str);
        }
        if ((j12 & 16448) != r4) {
            C2177e.m3548a(this.f73072h0, str4);
        }
        if ((j12 & 16416) != r4) {
            this.f73072h0.setVisibility(i11);
        }
        if ((j12 & 18434) != r4) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73075k0, imageUrl, playbackItem, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: o0 */
    public final void mo28808o0(CollectionItemView collectionItemView) {
        m11695n0(2, collectionItemView);
        this.f73079o0 = collectionItemView;
        synchronized (this) {
            this.f73255B0 |= 4;
        }
        notifyPropertyChanged(91);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: p0 */
    public final void mo28809p0(PlaybackItem playbackItem) {
        m11695n0(1, playbackItem);
        this.f73078n0 = playbackItem;
        synchronized (this) {
            this.f73255B0 |= 2;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: q0 */
    public final void mo28810q0(C13655e1 c13655e1) {
        this.f73077m0 = c13655e1;
        synchronized (this) {
            this.f73255B0 |= 128;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: r0 */
    public final void mo28811r0(Integer num) {
        this.f73083s0 = num;
        synchronized (this) {
            this.f73255B0 |= 256;
        }
        notifyPropertyChanged(C13449BR.labelColor);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: s0 */
    public final void mo28812s0(String str) {
        this.f73081q0 = str;
        synchronized (this) {
            this.f73255B0 |= 32;
        }
        notifyPropertyChanged(C13449BR.nrPlayShareParticipants);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: t0 */
    public final void mo28813t0(String str) {
        this.f73082r0 = str;
        synchronized (this) {
            this.f73255B0 |= 64;
        }
        notifyPropertyChanged(C13449BR.nrPlayShareParticipantsText);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: u0 */
    public final void mo28814u0(C13638Y0 c13638y0) {
        m11695n0(0, c13638y0);
        this.f73080p0 = c13638y0;
        synchronized (this) {
            this.f73255B0 |= 1;
        }
        notifyPropertyChanged(330);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73255B0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: v0 */
    public final void mo28815v0(Integer num) {
        this.f73084t0 = num;
        synchronized (this) {
            this.f73255B0 |= 16;
        }
        notifyPropertyChanged(C13449BR.secondaryLabelColor);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: w0 */
    public final void mo28816w0(ColorStateList colorStateList) {
        this.f73085u0 = colorStateList;
        synchronized (this) {
            this.f73255B0 |= 8;
        }
        notifyPropertyChanged(C13449BR.transportButtonColorStates);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73255B0 = 16384L;
        }
        m11684b0();
    }
}
