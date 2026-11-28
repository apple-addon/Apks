package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13592E0;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.utils.C15493F;
import com.google.android.material.card.MaterialCardView;
import p041Bj.C0433a;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.ma */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22536ma extends AbstractC22519la implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: F0 */
    public static final ViewDataBinding.C8869f f74671F0;

    /* JADX INFO: renamed from: G0 */
    public static final SparseIntArray f74672G0;

    /* JADX INFO: renamed from: A0 */
    public final ViewOnClickListenerC6669b f74673A0;

    /* JADX INFO: renamed from: B0 */
    public final ViewOnClickListenerC6669b f74674B0;

    /* JADX INFO: renamed from: C0 */
    public final ViewOnClickListenerC6669b f74675C0;

    /* JADX INFO: renamed from: D0 */
    public final ViewOnClickListenerC6669b f74676D0;

    /* JADX INFO: renamed from: E0 */
    public long f74677E0;

    /* JADX INFO: renamed from: z0 */
    public final ViewOnClickListenerC6669b f74678z0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(25);
        f74671F0 = c8869f;
        c8869f.m11700a(0, new String[]{"nowplaying_emoji_button", "constraint_player_media_controls", "bubble_tip_empty"}, new int[]{12, 13, 14}, new int[]{R.layout.nowplaying_emoji_button, R.layout.constraint_player_media_controls, R.layout.bubble_tip_empty});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74672G0 = sparseIntArray;
        sparseIntArray.put(R.id.artwork_guideline_start, 15);
        sparseIntArray.put(R.id.artwork_guideline_end, 16);
        sparseIntArray.put(R.id.artwork_container, 17);
        sparseIntArray.put(R.id.video_surface, 18);
        sparseIntArray.put(R.id.enter_full_screen, 19);
        sparseIntArray.put(R.id.metadata_guideline_start, 20);
        sparseIntArray.put(R.id.metadata_guideline_end, 21);
        sparseIntArray.put(R.id.metadata_barrier_top, 22);
        sparseIntArray.put(R.id.profile_barrier_end, 23);
        sparseIntArray.put(R.id.emoji_container, 24);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22536ma(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 25, f74671F0, f74672G0);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[17];
        PlayerTransitionImageView playerTransitionImageView = (PlayerTransitionImageView) objArrM11671C[2];
        CustomTextView customTextView = (CustomTextView) objArrM11671C[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[6];
        View view2 = (View) objArrM11671C[5];
        AbstractC22158R0 abstractC22158R0 = (AbstractC22158R0) objArrM11671C[14];
        AbstractC21880Aa abstractC21880Aa = (AbstractC21880Aa) objArrM11671C[12];
        FrameLayout frameLayout2 = (FrameLayout) objArrM11671C[24];
        ImageButton imageButton = (ImageButton) objArrM11671C[19];
        MaterialCardView materialCardView = (MaterialCardView) objArrM11671C[1];
        ImageView imageView = (ImageView) objArrM11671C[4];
        ImageView imageView2 = (ImageView) objArrM11671C[3];
        Monogram monogram = (Monogram) objArrM11671C[7];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM11671C[0];
        AbstractC22647t2 abstractC22647t2 = (AbstractC22647t2) objArrM11671C[13];
        super(interfaceC8877f, view, frameLayout, playerTransitionImageView, customTextView, constraintLayout, view2, abstractC22158R0, abstractC21880Aa, frameLayout2, imageButton, materialCardView, imageView, imageView2, monogram, constraintLayout2, abstractC22647t2, (CustomImageView) objArrM11671C[8], (CustomTextView) objArrM11671C[11], (CustomTextView) objArrM11671C[10], (TextureView) objArrM11671C[18]);
        this.f74677E0 = -1L;
        m11689k(InterfaceC22502kb.class);
        this.f74586Y.setTag(null);
        this.f74587Z.setTag(null);
        this.f74588a0.setTag(null);
        this.f74589b0.setTag(null);
        AbstractC22158R0 abstractC22158R1 = this.f74590c0;
        if (abstractC22158R1 != null) {
            abstractC22158R1.f31024l = this;
        }
        AbstractC21880Aa abstractC21880Aa2 = this.f74591d0;
        if (abstractC21880Aa2 != null) {
            abstractC21880Aa2.f31024l = this;
        }
        this.f74594g0.setTag(null);
        this.f74595h0.setTag(null);
        this.f74596i0.setTag(null);
        this.f74597j0.setTag(null);
        this.f74598k0.setTag(null);
        AbstractC22647t2 abstractC22647t3 = this.f74599l0;
        if (abstractC22647t3 != null) {
            abstractC22647t3.f31024l = this;
        }
        this.f74600m0.setTag(null);
        this.f74601n0.setTag(null);
        this.f74602o0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74678z0 = new ViewOnClickListenerC6669b(this, 2);
        this.f74673A0 = new ViewOnClickListenerC6669b(this, 1);
        this.f74674B0 = new ViewOnClickListenerC6669b(this, 5);
        this.f74675C0 = new ViewOnClickListenerC6669b(this, 3);
        this.f74676D0 = new ViewOnClickListenerC6669b(this, 4);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        switch (i10) {
            case 0:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f74677E0 |= 1;
                    break;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f74677E0 |= 2;
                    break;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f74677E0 |= 4;
                    break;
                }
                return true;
            case 3:
                if (i11 == 0) {
                    synchronized (this) {
                        this.f74677E0 |= 8;
                        break;
                    }
                    return true;
                }
                if (i11 == 326) {
                    synchronized (this) {
                        this.f74677E0 |= 8192;
                        break;
                    }
                    return true;
                }
                if (i11 != 376) {
                    return false;
                }
                synchronized (this) {
                    this.f74677E0 |= 16384;
                    break;
                }
                return true;
            case 4:
                if (i11 == 0) {
                    synchronized (this) {
                        this.f74677E0 |= 16;
                        break;
                    }
                    return true;
                }
                if (i11 == 271) {
                    synchronized (this) {
                        this.f74677E0 |= 32768;
                        break;
                    }
                    return true;
                }
                if (i11 == 441) {
                    synchronized (this) {
                        this.f74677E0 |= 65536;
                        break;
                    }
                    return true;
                }
                if (i11 != 137) {
                    return false;
                }
                synchronized (this) {
                    this.f74677E0 |= 131072;
                    break;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f74677E0 |= 32;
                    break;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f74677E0 |= 64;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        View view2 = this.f31017d;
        if (i10 == 1) {
            C13655e1 c13655e1 = this.f74604q0;
            CollectionItemView collectionItemView = this.f74606s0;
            PlaybackItem playbackItem = this.f74605r0;
            if (c13655e1 != null) {
                c13655e1.m17300B0(view2.getContext(), playbackItem, collectionItemView);
                return;
            }
            return;
        }
        if (i10 == 2) {
            C13655e1 c13655e2 = this.f74604q0;
            PlaybackItem playbackItem2 = this.f74605r0;
            if (c13655e2 != null) {
                c13655e2.m17299A0(view2.getContext(), playbackItem2);
                return;
            }
            return;
        }
        if (i10 == 3) {
            C13655e1 c13655e3 = this.f74604q0;
            if (c13655e3 != null) {
                c13655e3.f47683g0.getShowEmojiBarLiveData().postValue(Boolean.TRUE);
                return;
            }
            return;
        }
        if (i10 == 4) {
            C13655e1 c13655e4 = this.f74604q0;
            CollectionItemView collectionItemView2 = this.f74606s0;
            PlaybackItem playbackItem3 = this.f74605r0;
            String str = this.f74608u0;
            if (c13655e4 != null) {
                c13655e4.m17305G0(playbackItem3, collectionItemView2, str, view2.getContext(), view);
                return;
            }
            return;
        }
        if (i10 != 5) {
            return;
        }
        C13655e1 c13655e5 = this.f74604q0;
        CollectionItemView collectionItemView3 = this.f74606s0;
        PlaybackItem playbackItem4 = this.f74605r0;
        String str2 = this.f74608u0;
        if (c13655e5 != null) {
            c13655e5.m17305G0(playbackItem4, collectionItemView3, str2, view2.getContext(), view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (356 == i10) {
            mo28978u0(((Integer) obj).intValue());
            return true;
        }
        if (355 == i10) {
            mo28977t0((String) obj);
            return true;
        }
        if (330 == i10) {
            mo28975r0((C13638Y0) obj);
            return true;
        }
        if (92 == i10) {
            mo28973p0((PlaybackItem) obj);
            return true;
        }
        if (450 == i10) {
            mo28979v0((String) obj);
            return true;
        }
        if (91 == i10) {
            mo28972o0((CollectionItemView) obj);
            return true;
        }
        if (341 == i10) {
            mo28976s0((String) obj);
            return true;
        }
        if (95 == i10) {
            mo28974q0((C13655e1) obj);
            return true;
        }
        if (21 != i10) {
            return false;
        }
        setArtistId((String) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0224 A[PHI: r35
      0x0224: PHI (r35v8 long) = (r35v2 long), (r35v14 long) binds: [B:106:0x0203, B:115:0x021e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:184:0x0317  */
    /* JADX WARN: Code duplicated, block: B:191:0x0329  */
    /* JADX WARN: Code duplicated, block: B:194:0x0350  */
    /* JADX WARN: Code duplicated, block: B:197:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:200:0x0403  */
    /* JADX WARN: Code duplicated, block: B:203:0x0411  */
    /* JADX WARN: Code duplicated, block: B:206:0x041c  */
    /* JADX WARN: Code duplicated, block: B:209:0x042f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0434  */
    /* JADX WARN: Code duplicated, block: B:215:0x0444  */
    /* JADX WARN: Code duplicated, block: B:216:0x0474  */
    /* JADX WARN: Code duplicated, block: B:218:0x047c  */
    /* JADX WARN: Code duplicated, block: B:221:0x048a  */
    /* JADX WARN: Code duplicated, block: B:224:0x0498  */
    /* JADX WARN: Code duplicated, block: B:227:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:230:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:232:0x04be  */
    /* JADX WARN: Code duplicated, block: B:235:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:236:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:239:0x04dc  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean z10;
        int i10;
        long j11;
        long j12;
        Drawable drawableM810f;
        String str;
        String title;
        float f10;
        int i11;
        boolean z11;
        int iM11677p;
        boolean z12;
        boolean zIsExplicit;
        int i12;
        int i13;
        int i14;
        boolean z13;
        int i15;
        int i16;
        int i17;
        long j13;
        long j14;
        int i18;
        String str2;
        int i19;
        String string;
        int i20;
        float f11;
        String artworkBGColor;
        int contentType;
        long j15;
        long j16;
        int contentType2;
        synchronized (this) {
            j10 = this.f74677E0;
            this.f74677E0 = 0L;
        }
        int i21 = this.f74612y0;
        String str3 = this.f74611x0;
        C13638Y0 c13638y0 = this.f74607t0;
        PlaybackItem playbackItem = this.f74605r0;
        String str4 = this.f74609v0;
        CollectionItemView collectionItemView = this.f74606s0;
        String str5 = this.f74610w0;
        C13655e1 c13655e1 = this.f74604q0;
        if ((j10 & 286728) == 0 || c13638y0 == null) {
            z10 = false;
            i10 = 0;
        } else {
            z10 = c13638y0.f47580g;
            i10 = c13638y0.f47577d;
        }
        int i22 = 8;
        String str6 = null;
        if ((j10 & 493616) != 0) {
            long j17 = j10 & 262192;
            if (j17 != 0) {
                if (playbackItem != null) {
                    contentType2 = playbackItem.getContentType();
                    j11 = 286728;
                } else {
                    j11 = 286728;
                    contentType2 = 0;
                }
                z11 = contentType2 == 30;
                if (j17 != 0) {
                    j10 = z11 ? j10 | 4194304 : j10 | 2097152;
                }
            } else {
                j11 = 286728;
                z11 = false;
            }
            long j18 = j10 & 294928;
            if (j18 != 0) {
                long j19 = j10;
                boolean z14 = (playbackItem != null ? playbackItem.getLikeState() : 0) == 2;
                if (j18 != 0) {
                    j16 = j19 | (z14 ? 68736253952L : 34368126976L);
                } else {
                    j16 = j19;
                }
                string = z14 ? this.f74595h0.getResources().getString(R.string.undo_favorite_button) : this.f74595h0.getResources().getString(R.string.favorite_button);
                drawableM810f = z14 ? C0433a.m810f(this.f74595h0.getContext(), R.drawable.ic_nowplaying_favorited) : C0433a.m810f(this.f74595h0.getContext(), R.drawable.ic_nowplaying_favorite);
                j10 = j16;
            } else {
                drawableM810f = null;
                string = null;
            }
            long j20 = j10 & 262160;
            if (j20 != 0) {
                if (playbackItem != null) {
                    contentType = playbackItem.getContentType();
                    artworkBGColor = playbackItem.getArtworkBGColor();
                } else {
                    artworkBGColor = null;
                    contentType = 0;
                }
                boolean zM15430a = C10746b.c.m15430a(Integer.valueOf(contentType));
                long j21 = j10;
                int iM19335o = C15493F.m19335o(artworkBGColor);
                if (j20 != 0) {
                    j15 = j21 | (zM15430a ? 17180917760L : 8590458880L);
                } else {
                    j15 = j21;
                }
                int i23 = zM15430a ? 0 : 8;
                float dimension = zM15430a ? this.f74596i0.getResources().getDimension(R.dimen.widget_padding_8) : this.f74596i0.getResources().getDimension(R.dimen.default_padding);
                boolean z15 = iM19335o != -1;
                if ((j15 & 262160) != 0) {
                    j15 |= z15 ? 1342177280L : 671088640L;
                }
                boolean z16 = z15;
                iM11677p = iM19335o;
                long j22 = j15;
                f11 = dimension;
                i20 = i23;
                j10 = j22;
                z12 = z16;
            } else {
                iM11677p = 0;
                i20 = 0;
                f11 = 0.0f;
                z12 = false;
            }
            if ((j10 & 458768) == 0 || playbackItem == null) {
                title = null;
                zIsExplicit = false;
            } else {
                zIsExplicit = playbackItem.isExplicit();
                title = playbackItem.getTitle();
            }
            str = string;
            long j23 = j10;
            i11 = i20;
            j12 = j23;
            f10 = f11;
        } else {
            j11 = 286728;
            j12 = j10;
            drawableM810f = null;
            str = null;
            title = null;
            f10 = 0.0f;
            i11 = 0;
            z11 = false;
            iM11677p = 0;
            z12 = false;
            zIsExplicit = false;
        }
        long j24 = j12 & 262656;
        if (j24 != 0) {
            boolean z17 = str4 == null;
            if (j24 != 0) {
                j12 |= z17 ? 1099511627776L : 549755813888L;
            }
            i12 = z17 ? 8 : 0;
        } else {
            i12 = 0;
        }
        if ((j12 & 263680) != 0) {
            long j25 = j12 & 263168;
            if (j25 == 0) {
                i19 = 0;
            } else {
                boolean z18 = str5 != 0;
                if (j25 != 0) {
                    j12 |= z18 ? 4294967296L : 2147483648L;
                }
                if (z18) {
                    i19 = 0;
                } else {
                    i19 = 8;
                }
            }
            z13 = str5 == 0;
            if ((j12 & 263168) != 0) {
                j12 |= z13 ? 274877906944L : 137438953472L;
            }
            if ((j12 & 263680) != 0) {
                j12 |= z13 ? 4398046511104L : 2199023255552L;
            }
            if ((j12 & 263168) != 0) {
                i13 = i19;
                i14 = z13 ? 0 : 8;
            } else {
                i13 = i19;
                i14 = 0;
            }
        } else {
            i13 = 0;
            i14 = 0;
            z13 = false;
        }
        String strM17298y0 = ((j12 & 264208) == 0 || c13655e1 == 0) ? null : C13655e1.m17298y0(playbackItem);
        if ((j12 & 262160) != 0) {
            int iM11677p2 = z12 ? iM11677p : ViewDataBinding.m11677p(this.f74594g0, R.color.artwork_background_color);
            if (!z12) {
                iM11677p = ViewDataBinding.m11677p(this.f74586Y, R.color.artwork_background_color);
            }
            i15 = iM11677p2;
            i16 = iM11677p;
        } else {
            i15 = 0;
            i16 = 0;
        }
        long j26 = j12 & 4194304;
        if (j26 != 0) {
            BaseShow baseShow = playbackItem != null ? (BaseShow) playbackItem : null;
            i17 = i14;
            m11695n0(5, baseShow);
            boolean z19 = (baseShow != null ? baseShow.getArtistId() : null) == null;
            if (j26 != 0) {
                j12 |= z19 ? 67108864L : 33554432L;
            }
            if (!z19) {
            }
            j13 = j12 & 262192;
            if (j13 != 0 || !z11) {
                i22 = 0;
            }
            j14 = j12 & 263680;
            if (j14 != 0 && z13) {
                str6 = str4;
            }
            if ((j12 & 262160) != 0) {
                this.f74586Y.setBackground(new ColorDrawable(i16));
                this.f74594g0.setCardBackgroundColor(i15);
                this.f74595h0.setVisibility(i11);
                C2178f.m3553e(this.f74596i0, f10);
                this.f74599l0.mo29051p0(playbackItem);
            }
            if ((j12 & 262144) != 0) {
                this.f74586Y.setDefaultBackgroundVisible(false);
                ConstraintLayout constraintLayout = this.f74588a0;
                C21972G0.m28635z(constraintLayout, constraintLayout.getResources().getDimension(R.dimen.now_playing_metadata_padding_horizontal) - this.f74588a0.getResources().getDimension(R.dimen.smaller_margin_2));
                this.f74590c0.mo28717o0(this.f31017d.getResources().getDimension(R.dimen.emoji_bar_radius));
                this.f74590c0.mo28719q0(this.f31017d.getResources().getDimension(R.dimen.tooltip_arrow_height));
                this.f74590c0.mo28718p0(-1.0f);
                this.f74590c0.mo28720r0(false);
                this.f74591d0.f31017d.setOnClickListener(this.f74675C0);
                this.f74595h0.setOnClickListener(this.f74678z0);
                this.f74596i0.setOnClickListener(this.f74673A0);
                this.f74599l0.mo29059x0(Float.valueOf(this.f31017d.getResources().getDimension(R.dimen.now_playing_seekbar_padding_horizontal)));
                this.f74601n0.setOnClickListener(this.f74674B0);
                this.f74602o0.setOnClickListener(this.f74676D0);
            }
            if ((j12 & 262656) != 0) {
                C2177e.m3548a(this.f74587Z, str4);
                this.f74587Z.setVisibility(i12);
                this.f74588a0.setVisibility(i12);
                this.f74589b0.setVisibility(i12);
            }
            if ((j12 & 262400) != 0) {
                this.f74591d0.mo28563o0(str3);
            }
            if ((j12 & 262272) != 0) {
                this.f74591d0.mo28564p0(i21);
            }
            if ((j12 & j11) != 0) {
                ((C13592E0) this.f31023k.mo11710o()).m17202P(this.f74594g0, i10, z10);
            }
            if ((j12 & 294928) != 0) {
                if (ViewDataBinding.f31006L >= 4) {
                    this.f74595h0.setContentDescription(str);
                }
                this.f74595h0.setImageDrawable(drawableM810f);
            }
            if ((j12 & 263168) != 0) {
                this.f74597j0.setVisibility(i17);
                this.f74600m0.setVisibility(i13);
                i18 = i22;
                C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74600m0, str5, null, null, null, null, null, null, 0.0f, null);
            } else {
                i18 = i22;
            }
            if (j14 != 0) {
                this.f74597j0.setUserName(str6);
            }
            if ((j12 & 264192) != 0) {
                this.f74599l0.mo29052q0(c13655e1);
            }
            if ((j12 & 262208) != 0) {
                this.f74599l0.mo29050o0(collectionItemView);
            }
            if ((j12 & 262152) != 0) {
                this.f74599l0.mo29058w0(c13638y0);
            }
            if ((j12 & 264208) != 0) {
                C2177e.m3548a(this.f74601n0, strM17298y0);
            }
            if (j13 != 0) {
                this.f74601n0.setVisibility(i18);
            }
            if ((j12 & 327696) != 0) {
                str2 = title;
                C2177e.m3548a(this.f74602o0, str2);
            } else {
                str2 = title;
            }
            if ((j12 & 458768) != 0) {
                C22193T1.m28764b(this.f74602o0, zIsExplicit, str2);
            }
            this.f74591d0.m11692m();
            this.f74599l0.m11692m();
            this.f74590c0.m11692m();
        }
        i13 = i13;
        i17 = i14;
        i22 = 0;
        j13 = j12 & 262192;
        if (j13 != 0) {
            i22 = 0;
        } else {
            i22 = 0;
        }
        j14 = j12 & 263680;
        if (j14 != 0) {
            str6 = str4;
        }
        if ((j12 & 262160) != 0) {
            this.f74586Y.setBackground(new ColorDrawable(i16));
            this.f74594g0.setCardBackgroundColor(i15);
            this.f74595h0.setVisibility(i11);
            C2178f.m3553e(this.f74596i0, f10);
            this.f74599l0.mo29051p0(playbackItem);
        }
        if ((j12 & 262144) != 0) {
            this.f74586Y.setDefaultBackgroundVisible(false);
            ConstraintLayout constraintLayout2 = this.f74588a0;
            C21972G0.m28635z(constraintLayout2, constraintLayout2.getResources().getDimension(R.dimen.now_playing_metadata_padding_horizontal) - this.f74588a0.getResources().getDimension(R.dimen.smaller_margin_2));
            this.f74590c0.mo28717o0(this.f31017d.getResources().getDimension(R.dimen.emoji_bar_radius));
            this.f74590c0.mo28719q0(this.f31017d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f74590c0.mo28718p0(-1.0f);
            this.f74590c0.mo28720r0(false);
            this.f74591d0.f31017d.setOnClickListener(this.f74675C0);
            this.f74595h0.setOnClickListener(this.f74678z0);
            this.f74596i0.setOnClickListener(this.f74673A0);
            this.f74599l0.mo29059x0(Float.valueOf(this.f31017d.getResources().getDimension(R.dimen.now_playing_seekbar_padding_horizontal)));
            this.f74601n0.setOnClickListener(this.f74674B0);
            this.f74602o0.setOnClickListener(this.f74676D0);
        }
        if ((j12 & 262656) != 0) {
            C2177e.m3548a(this.f74587Z, str4);
            this.f74587Z.setVisibility(i12);
            this.f74588a0.setVisibility(i12);
            this.f74589b0.setVisibility(i12);
        }
        if ((j12 & 262400) != 0) {
            this.f74591d0.mo28563o0(str3);
        }
        if ((j12 & 262272) != 0) {
            this.f74591d0.mo28564p0(i21);
        }
        if ((j12 & j11) != 0) {
            ((C13592E0) this.f31023k.mo11710o()).m17202P(this.f74594g0, i10, z10);
        }
        if ((j12 & 294928) != 0) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f74595h0.setContentDescription(str);
            }
            this.f74595h0.setImageDrawable(drawableM810f);
        }
        if ((j12 & 263168) != 0) {
            this.f74597j0.setVisibility(i17);
            this.f74600m0.setVisibility(i13);
            i18 = i22;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74600m0, str5, null, null, null, null, null, null, 0.0f, null);
        } else {
            i18 = i22;
        }
        if (j14 != 0) {
            this.f74597j0.setUserName(str6);
        }
        if ((j12 & 264192) != 0) {
            this.f74599l0.mo29052q0(c13655e1);
        }
        if ((j12 & 262208) != 0) {
            this.f74599l0.mo29050o0(collectionItemView);
        }
        if ((j12 & 262152) != 0) {
            this.f74599l0.mo29058w0(c13638y0);
        }
        if ((j12 & 264208) != 0) {
            C2177e.m3548a(this.f74601n0, strM17298y0);
        }
        if (j13 != 0) {
            this.f74601n0.setVisibility(i18);
        }
        if ((j12 & 327696) != 0) {
            str2 = title;
            C2177e.m3548a(this.f74602o0, str2);
        } else {
            str2 = title;
        }
        if ((j12 & 458768) != 0) {
            C22193T1.m28764b(this.f74602o0, zIsExplicit, str2);
        }
        this.f74591d0.m11692m();
        this.f74599l0.m11692m();
        this.f74590c0.m11692m();
    }

    @Override // p829q8.AbstractC22519la
    /* JADX INFO: renamed from: o0 */
    public final void mo28972o0(CollectionItemView collectionItemView) {
        m11695n0(6, collectionItemView);
        this.f74606s0 = collectionItemView;
        synchronized (this) {
            this.f74677E0 |= 64;
        }
        notifyPropertyChanged(91);
        m11684b0();
    }

    @Override // p829q8.AbstractC22519la
    /* JADX INFO: renamed from: p0 */
    public final void mo28973p0(PlaybackItem playbackItem) {
        m11695n0(4, playbackItem);
        this.f74605r0 = playbackItem;
        synchronized (this) {
            this.f74677E0 |= 16;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22519la
    /* JADX INFO: renamed from: q0 */
    public final void mo28974q0(C13655e1 c13655e1) {
        this.f74604q0 = c13655e1;
        synchronized (this) {
            this.f74677E0 |= 2048;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22519la
    /* JADX INFO: renamed from: r0 */
    public final void mo28975r0(C13638Y0 c13638y0) {
        m11695n0(3, c13638y0);
        this.f74607t0 = c13638y0;
        synchronized (this) {
            this.f74677E0 |= 8;
        }
        notifyPropertyChanged(330);
        m11684b0();
    }

    @Override // p829q8.AbstractC22519la
    /* JADX INFO: renamed from: s0 */
    public final void mo28976s0(String str) {
        this.f74610w0 = str;
        synchronized (this) {
            this.f74677E0 |= 1024;
        }
        notifyPropertyChanged(341);
        m11684b0();
    }

    @Override // p829q8.AbstractC22519la
    public final void setArtistId(String str) {
        this.f74608u0 = str;
        synchronized (this) {
            this.f74677E0 |= 4096;
        }
        notifyPropertyChanged(21);
        m11684b0();
    }

    @Override // p829q8.AbstractC22519la
    /* JADX INFO: renamed from: t0 */
    public final void mo28977t0(String str) {
        this.f74611x0 = str;
        synchronized (this) {
            this.f74677E0 |= 256;
        }
        notifyPropertyChanged(355);
        m11684b0();
    }

    @Override // p829q8.AbstractC22519la
    /* JADX INFO: renamed from: u0 */
    public final void mo28978u0(int i10) {
        this.f74612y0 = i10;
        synchronized (this) {
            this.f74677E0 |= 128;
        }
        notifyPropertyChanged(356);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74677E0 != 0) {
                    return true;
                }
                return this.f74591d0.mo11696v() || this.f74599l0.mo11696v() || this.f74590c0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p829q8.AbstractC22519la
    /* JADX INFO: renamed from: v0 */
    public final void mo28979v0(String str) {
        this.f74609v0 = str;
        synchronized (this) {
            this.f74677E0 |= 512;
        }
        notifyPropertyChanged(C13449BR.trackProfileOwner);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74677E0 = 262144L;
        }
        this.f74591d0.mo11697x();
        this.f74599l0.mo11697x();
        this.f74590c0.mo11697x();
        m11684b0();
    }
}
