package p338q8;

import Bj.a;
import I2.e;
import U8.b;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.E0;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.apple.android.music.utils.F;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.ma, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6012ma extends AbstractC5995la implements b.a {

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final ViewDataBinding.f f72963F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final SparseIntArray f72964G0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final b f72965A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final b f72966B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final b f72967C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final b f72968D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public long f72969E0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final b f72970z0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(25);
        f72963F0 = fVar;
        fVar.a(0, new String[]{"nowplaying_emoji_button", "constraint_player_media_controls", "bubble_tip_empty"}, new int[]{12, 13, 14}, new int[]{R.layout.nowplaying_emoji_button, R.layout.constraint_player_media_controls, R.layout.bubble_tip_empty});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72964G0 = sparseIntArray;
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
    public C6012ma(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 25, f72963F0, f72964G0);
        FrameLayout frameLayout = (FrameLayout) objArrC[17];
        PlayerTransitionImageView playerTransitionImageView = (PlayerTransitionImageView) objArrC[2];
        CustomTextView customTextView = (CustomTextView) objArrC[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[6];
        View view2 = (View) objArrC[5];
        R0 r10 = (R0) objArrC[14];
        Aa aa2 = (Aa) objArrC[12];
        FrameLayout frameLayout2 = (FrameLayout) objArrC[24];
        ImageButton imageButton = (ImageButton) objArrC[19];
        MaterialCardView materialCardView = (MaterialCardView) objArrC[1];
        ImageView imageView = (ImageView) objArrC[4];
        ImageView imageView2 = (ImageView) objArrC[3];
        Monogram monogram = (Monogram) objArrC[7];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrC[0];
        AbstractC6122t2 abstractC6122t2 = (AbstractC6122t2) objArrC[13];
        super(fVar, view, frameLayout, playerTransitionImageView, customTextView, constraintLayout, view2, r10, aa2, frameLayout2, imageButton, materialCardView, imageView, imageView2, monogram, constraintLayout2, abstractC6122t2, (CustomImageView) objArrC[8], (CustomTextView) objArrC[11], (CustomTextView) objArrC[10], (TextureView) objArrC[18]);
        this.f72969E0 = -1L;
        k(InterfaceC5979kb.class);
        this.f72878Y.setTag(null);
        this.f72879Z.setTag(null);
        this.f72880a0.setTag(null);
        this.f72881b0.setTag(null);
        R0 r11 = this.f72882c0;
        if (r11 != null) {
            r11.l = this;
        }
        Aa aa3 = this.f72883d0;
        if (aa3 != null) {
            aa3.l = this;
        }
        this.f72886g0.setTag(null);
        this.f72887h0.setTag(null);
        this.f72888i0.setTag(null);
        this.f72889j0.setTag(null);
        this.f72890k0.setTag(null);
        AbstractC6122t2 abstractC6122t3 = this.f72891l0;
        if (abstractC6122t3 != null) {
            abstractC6122t3.l = this;
        }
        this.f72892m0.setTag(null);
        this.f72893n0.setTag(null);
        this.f72894o0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72970z0 = new b(this, 2);
        this.f72965A0 = new b(this, 1);
        this.f72966B0 = new b(this, 5);
        this.f72967C0 = new b(this, 3);
        this.f72968D0 = new b(this, 4);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        switch (i10) {
            case 0:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f72969E0 |= 1;
                    break;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f72969E0 |= 2;
                    break;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f72969E0 |= 4;
                    break;
                }
                return true;
            case 3:
                if (i11 == 0) {
                    synchronized (this) {
                        this.f72969E0 |= 8;
                        break;
                    }
                    return true;
                }
                if (i11 == 326) {
                    synchronized (this) {
                        this.f72969E0 |= 8192;
                        break;
                    }
                    return true;
                }
                if (i11 != 376) {
                    return false;
                }
                synchronized (this) {
                    this.f72969E0 |= 16384;
                    break;
                }
                return true;
            case 4:
                if (i11 == 0) {
                    synchronized (this) {
                        this.f72969E0 |= 16;
                        break;
                    }
                    return true;
                }
                if (i11 == 271) {
                    synchronized (this) {
                        this.f72969E0 |= 32768;
                        break;
                    }
                    return true;
                }
                if (i11 == 441) {
                    synchronized (this) {
                        this.f72969E0 |= 65536;
                        break;
                    }
                    return true;
                }
                if (i11 != 137) {
                    return false;
                }
                synchronized (this) {
                    this.f72969E0 |= 131072;
                    break;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f72969E0 |= 32;
                    break;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f72969E0 |= 64;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        View view2 = this.f30564d;
        if (i10 == 1) {
            e1 e1Var = this.f72896q0;
            CollectionItemView collectionItemView = this.f72898s0;
            PlaybackItem playbackItem = this.f72897r0;
            if (e1Var != null) {
                e1Var.B0(view2.getContext(), playbackItem, collectionItemView);
                return;
            }
            return;
        }
        if (i10 == 2) {
            e1 e1Var2 = this.f72896q0;
            PlaybackItem playbackItem2 = this.f72897r0;
            if (e1Var2 != null) {
                e1Var2.A0(view2.getContext(), playbackItem2);
                return;
            }
            return;
        }
        if (i10 == 3) {
            e1 e1Var3 = this.f72896q0;
            if (e1Var3 != null) {
                e1Var3.f46412g0.getShowEmojiBarLiveData().postValue(Boolean.TRUE);
                return;
            }
            return;
        }
        if (i10 == 4) {
            e1 e1Var4 = this.f72896q0;
            CollectionItemView collectionItemView2 = this.f72898s0;
            PlaybackItem playbackItem3 = this.f72897r0;
            String str = this.f72900u0;
            if (e1Var4 != null) {
                e1Var4.G0(playbackItem3, collectionItemView2, str, view2.getContext(), view);
                return;
            }
            return;
        }
        if (i10 != 5) {
            return;
        }
        e1 e1Var5 = this.f72896q0;
        CollectionItemView collectionItemView3 = this.f72898s0;
        PlaybackItem playbackItem4 = this.f72897r0;
        String str2 = this.f72900u0;
        if (e1Var5 != null) {
            e1Var5.G0(playbackItem4, collectionItemView3, str2, view2.getContext(), view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (356 == i10) {
            u0(((Integer) obj).intValue());
            return true;
        }
        if (355 == i10) {
            t0((String) obj);
            return true;
        }
        if (330 == i10) {
            r0((Y0) obj);
            return true;
        }
        if (92 == i10) {
            p0((PlaybackItem) obj);
            return true;
        }
        if (450 == i10) {
            v0((String) obj);
            return true;
        }
        if (91 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (341 == i10) {
            s0((String) obj);
            return true;
        }
        if (95 == i10) {
            q0((e1) obj);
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
    public final void l() {
        long j10;
        boolean z10;
        int i10;
        long j11;
        long j12;
        Drawable drawableF;
        String str;
        String title;
        float f10;
        int i11;
        boolean z11;
        int iP;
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
            j10 = this.f72969E0;
            this.f72969E0 = 0L;
        }
        int i21 = this.f72904y0;
        String str3 = this.f72903x0;
        Y0 y10 = this.f72899t0;
        PlaybackItem playbackItem = this.f72897r0;
        String str4 = this.f72901v0;
        CollectionItemView collectionItemView = this.f72898s0;
        String str5 = this.f72902w0;
        e1 e1Var = this.f72896q0;
        if ((j10 & 286728) == 0 || y10 == null) {
            z10 = false;
            i10 = 0;
        } else {
            z10 = y10.f46310g;
            i10 = y10.f46307d;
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
                string = z14 ? this.f72887h0.getResources().getString(R.string.undo_favorite_button) : this.f72887h0.getResources().getString(R.string.favorite_button);
                drawableF = z14 ? a.f(this.f72887h0.getContext(), R.drawable.ic_nowplaying_favorited) : a.f(this.f72887h0.getContext(), R.drawable.ic_nowplaying_favorite);
                j10 = j16;
            } else {
                drawableF = null;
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
                boolean zA = com.apple.android.music.collection.mediaapi.controller.b.c.a(Integer.valueOf(contentType));
                long j21 = j10;
                int iO = F.o(artworkBGColor);
                if (j20 != 0) {
                    j15 = j21 | (zA ? 17180917760L : 8590458880L);
                } else {
                    j15 = j21;
                }
                int i23 = zA ? 0 : 8;
                float dimension = zA ? this.f72888i0.getResources().getDimension(R.dimen.widget_padding_8) : this.f72888i0.getResources().getDimension(R.dimen.default_padding);
                boolean z15 = iO != -1;
                if ((j15 & 262160) != 0) {
                    j15 |= z15 ? 1342177280L : 671088640L;
                }
                boolean z16 = z15;
                iP = iO;
                long j22 = j15;
                f11 = dimension;
                i20 = i23;
                j10 = j22;
                z12 = z16;
            } else {
                iP = 0;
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
            drawableF = null;
            str = null;
            title = null;
            f10 = 0.0f;
            i11 = 0;
            z11 = false;
            iP = 0;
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
        String strY0 = ((j12 & 264208) == 0 || e1Var == 0) ? null : e1.y0(playbackItem);
        if ((j12 & 262160) != 0) {
            int iP2 = z12 ? iP : ViewDataBinding.p(this.f72886g0, R.color.artwork_background_color);
            if (!z12) {
                iP = ViewDataBinding.p(this.f72878Y, R.color.artwork_background_color);
            }
            i15 = iP2;
            i16 = iP;
        } else {
            i15 = 0;
            i16 = 0;
        }
        long j26 = j12 & 4194304;
        if (j26 != 0) {
            BaseShow baseShow = playbackItem != null ? (BaseShow) playbackItem : null;
            i17 = i14;
            n0(5, baseShow);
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
                this.f72878Y.setBackground(new ColorDrawable(i16));
                this.f72886g0.setCardBackgroundColor(i15);
                this.f72887h0.setVisibility(i11);
                I2.f.e(this.f72888i0, f10);
                this.f72891l0.p0(playbackItem);
            }
            if ((j12 & 262144) != 0) {
                this.f72878Y.setDefaultBackgroundVisible(false);
                ConstraintLayout constraintLayout = this.f72880a0;
                G0.z(constraintLayout, constraintLayout.getResources().getDimension(R.dimen.now_playing_metadata_padding_horizontal) - this.f72880a0.getResources().getDimension(R.dimen.smaller_margin_2));
                this.f72882c0.o0(this.f30564d.getResources().getDimension(R.dimen.emoji_bar_radius));
                this.f72882c0.q0(this.f30564d.getResources().getDimension(R.dimen.tooltip_arrow_height));
                this.f72882c0.p0(-1.0f);
                this.f72882c0.r0(false);
                this.f72883d0.f30564d.setOnClickListener(this.f72967C0);
                this.f72887h0.setOnClickListener(this.f72970z0);
                this.f72888i0.setOnClickListener(this.f72965A0);
                this.f72891l0.x0(Float.valueOf(this.f30564d.getResources().getDimension(R.dimen.now_playing_seekbar_padding_horizontal)));
                this.f72893n0.setOnClickListener(this.f72966B0);
                this.f72894o0.setOnClickListener(this.f72968D0);
            }
            if ((j12 & 262656) != 0) {
                e.a(this.f72879Z, str4);
                this.f72879Z.setVisibility(i12);
                this.f72880a0.setVisibility(i12);
                this.f72881b0.setVisibility(i12);
            }
            if ((j12 & 262400) != 0) {
                this.f72883d0.o0(str3);
            }
            if ((j12 & 262272) != 0) {
                this.f72883d0.p0(i21);
            }
            if ((j12 & j11) != 0) {
                ((E0) this.f30570k.o()).P(this.f72886g0, i10, z10);
            }
            if ((j12 & 294928) != 0) {
                if (ViewDataBinding.f30553L >= 4) {
                    this.f72887h0.setContentDescription(str);
                }
                this.f72887h0.setImageDrawable(drawableF);
            }
            if ((j12 & 263168) != 0) {
                this.f72889j0.setVisibility(i17);
                this.f72892m0.setVisibility(i13);
                i18 = i22;
                G0.m((InterfaceC6171w0) this.f30570k, this.f72892m0, str5, null, null, null, null, null, null, 0.0f, null);
            } else {
                i18 = i22;
            }
            if (j14 != 0) {
                this.f72889j0.setUserName(str6);
            }
            if ((j12 & 264192) != 0) {
                this.f72891l0.q0(e1Var);
            }
            if ((j12 & 262208) != 0) {
                this.f72891l0.o0(collectionItemView);
            }
            if ((j12 & 262152) != 0) {
                this.f72891l0.w0(y10);
            }
            if ((j12 & 264208) != 0) {
                e.a(this.f72893n0, strY0);
            }
            if (j13 != 0) {
                this.f72893n0.setVisibility(i18);
            }
            if ((j12 & 327696) != 0) {
                str2 = title;
                e.a(this.f72894o0, str2);
            } else {
                str2 = title;
            }
            if ((j12 & 458768) != 0) {
                T1.b(this.f72894o0, zIsExplicit, str2);
            }
            this.f72883d0.m();
            this.f72891l0.m();
            this.f72882c0.m();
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
            this.f72878Y.setBackground(new ColorDrawable(i16));
            this.f72886g0.setCardBackgroundColor(i15);
            this.f72887h0.setVisibility(i11);
            I2.f.e(this.f72888i0, f10);
            this.f72891l0.p0(playbackItem);
        }
        if ((j12 & 262144) != 0) {
            this.f72878Y.setDefaultBackgroundVisible(false);
            ConstraintLayout constraintLayout2 = this.f72880a0;
            G0.z(constraintLayout2, constraintLayout2.getResources().getDimension(R.dimen.now_playing_metadata_padding_horizontal) - this.f72880a0.getResources().getDimension(R.dimen.smaller_margin_2));
            this.f72882c0.o0(this.f30564d.getResources().getDimension(R.dimen.emoji_bar_radius));
            this.f72882c0.q0(this.f30564d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f72882c0.p0(-1.0f);
            this.f72882c0.r0(false);
            this.f72883d0.f30564d.setOnClickListener(this.f72967C0);
            this.f72887h0.setOnClickListener(this.f72970z0);
            this.f72888i0.setOnClickListener(this.f72965A0);
            this.f72891l0.x0(Float.valueOf(this.f30564d.getResources().getDimension(R.dimen.now_playing_seekbar_padding_horizontal)));
            this.f72893n0.setOnClickListener(this.f72966B0);
            this.f72894o0.setOnClickListener(this.f72968D0);
        }
        if ((j12 & 262656) != 0) {
            e.a(this.f72879Z, str4);
            this.f72879Z.setVisibility(i12);
            this.f72880a0.setVisibility(i12);
            this.f72881b0.setVisibility(i12);
        }
        if ((j12 & 262400) != 0) {
            this.f72883d0.o0(str3);
        }
        if ((j12 & 262272) != 0) {
            this.f72883d0.p0(i21);
        }
        if ((j12 & j11) != 0) {
            ((E0) this.f30570k.o()).P(this.f72886g0, i10, z10);
        }
        if ((j12 & 294928) != 0) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f72887h0.setContentDescription(str);
            }
            this.f72887h0.setImageDrawable(drawableF);
        }
        if ((j12 & 263168) != 0) {
            this.f72889j0.setVisibility(i17);
            this.f72892m0.setVisibility(i13);
            i18 = i22;
            G0.m((InterfaceC6171w0) this.f30570k, this.f72892m0, str5, null, null, null, null, null, null, 0.0f, null);
        } else {
            i18 = i22;
        }
        if (j14 != 0) {
            this.f72889j0.setUserName(str6);
        }
        if ((j12 & 264192) != 0) {
            this.f72891l0.q0(e1Var);
        }
        if ((j12 & 262208) != 0) {
            this.f72891l0.o0(collectionItemView);
        }
        if ((j12 & 262152) != 0) {
            this.f72891l0.w0(y10);
        }
        if ((j12 & 264208) != 0) {
            e.a(this.f72893n0, strY0);
        }
        if (j13 != 0) {
            this.f72893n0.setVisibility(i18);
        }
        if ((j12 & 327696) != 0) {
            str2 = title;
            e.a(this.f72894o0, str2);
        } else {
            str2 = title;
        }
        if ((j12 & 458768) != 0) {
            T1.b(this.f72894o0, zIsExplicit, str2);
        }
        this.f72883d0.m();
        this.f72891l0.m();
        this.f72882c0.m();
    }

    @Override // p338q8.AbstractC5995la
    public final void o0(CollectionItemView collectionItemView) {
        n0(6, collectionItemView);
        this.f72898s0 = collectionItemView;
        synchronized (this) {
            this.f72969E0 |= 64;
        }
        notifyPropertyChanged(91);
        b0();
    }

    @Override // p338q8.AbstractC5995la
    public final void p0(PlaybackItem playbackItem) {
        n0(4, playbackItem);
        this.f72897r0 = playbackItem;
        synchronized (this) {
            this.f72969E0 |= 16;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.AbstractC5995la
    public final void q0(e1 e1Var) {
        this.f72896q0 = e1Var;
        synchronized (this) {
            this.f72969E0 |= 2048;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC5995la
    public final void r0(Y0 y10) {
        n0(3, y10);
        this.f72899t0 = y10;
        synchronized (this) {
            this.f72969E0 |= 8;
        }
        notifyPropertyChanged(330);
        b0();
    }

    @Override // p338q8.AbstractC5995la
    public final void s0(String str) {
        this.f72902w0 = str;
        synchronized (this) {
            this.f72969E0 |= 1024;
        }
        notifyPropertyChanged(341);
        b0();
    }

    @Override // p338q8.AbstractC5995la
    public final void setArtistId(String str) {
        this.f72900u0 = str;
        synchronized (this) {
            this.f72969E0 |= 4096;
        }
        notifyPropertyChanged(21);
        b0();
    }

    @Override // p338q8.AbstractC5995la
    public final void t0(String str) {
        this.f72903x0 = str;
        synchronized (this) {
            this.f72969E0 |= 256;
        }
        notifyPropertyChanged(355);
        b0();
    }

    @Override // p338q8.AbstractC5995la
    public final void u0(int i10) {
        this.f72904y0 = i10;
        synchronized (this) {
            this.f72969E0 |= 128;
        }
        notifyPropertyChanged(356);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72969E0 != 0) {
                    return true;
                }
                return this.f72883d0.v() || this.f72891l0.v() || this.f72882c0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p338q8.AbstractC5995la
    public final void v0(String str) {
        this.f72901v0 = str;
        synchronized (this) {
            this.f72969E0 |= 512;
        }
        notifyPropertyChanged(BR.trackProfileOwner);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72969E0 = 262144L;
        }
        this.f72883d0.x();
        this.f72891l0.x();
        this.f72882c0.x();
        b0();
    }
}
