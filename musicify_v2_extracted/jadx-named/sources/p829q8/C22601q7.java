package p829q8;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.CollectionItemView;
import java.text.DateFormat;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.q7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22601q7 extends AbstractC22330b1 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: a0 */
    public final LinearLayout f74980a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomImageView f74981b0;

    /* JADX INFO: renamed from: c0 */
    public final Monogram f74982c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f74983d0;

    /* JADX INFO: renamed from: e0 */
    public final CustomTextView f74984e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f74985f0;

    /* JADX INFO: renamed from: g0 */
    public long f74986g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22601q7(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
        this.f74986g0 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f74980a0 = linearLayout;
        linearLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f74981b0 = customImageView;
        customImageView.setTag(null);
        Monogram monogram = (Monogram) objArrM11671C[2];
        this.f74982c0 = monogram;
        monogram.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[3];
        this.f74983d0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[4];
        this.f74984e0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74985f0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f74986g0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f74986g0 |= 8;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f74986g0 |= 16;
            }
            return true;
        }
        if (i11 != 191) {
            return false;
        }
        synchronized (this) {
            this.f74986g0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73593Y;
        int i11 = this.f73594Z;
        CollectionItemView collectionItemView = this.f73592X;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f73594Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74986g0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f73592X = collectionItemView;
            synchronized (this) {
                this.f74986g0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f73593Y = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f74986g0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x019e  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:73:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x012d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0131 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0133  */
    /* JADX WARN: Code duplicated, block: B:80:0x0137  */
    /* JADX WARN: Code duplicated, block: B:83:0x013d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0145  */
    /* JADX WARN: Code duplicated, block: B:88:0x0149  */
    /* JADX WARN: Code duplicated, block: B:92:0x015f  */
    /* JADX WARN: Code duplicated, block: B:95:0x016c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0181  */
    /* JADX WARN: Code duplicated, block: B:99:0x0196  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        String str;
        String[] imageUrls;
        String string;
        String imageUrl;
        String str2;
        boolean z10;
        boolean z11;
        float f10;
        long j12;
        long j13;
        String title;
        Context context;
        int contentType;
        synchronized (this) {
            j10 = this.f74986g0;
            this.f74986g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73592X;
        long j14 = 256;
        long j15 = 113;
        boolean z12 = true;
        Spanned spannedFromHtml = null;
        int i10 = 0;
        float imageAspectRatio = 0.0f;
        if ((121 & j10) != 0) {
            long j16 = j10 & 73;
            if (j16 != 0) {
                title = collectionItemView != null ? collectionItemView.getTitle() : null;
                z10 = title == null;
                j11 = 0;
                str = String.format(this.f74980a0.getResources().getString(R.string.show_action_sheet), title);
                if (j16 != 0) {
                    j10 |= z10 ? 1024L : 512L;
                }
            } else {
                j11 = 0;
                str = null;
                title = null;
                z10 = false;
            }
            if ((j10 & 113) != j11) {
                if (collectionItemView != null) {
                    imageUrl = collectionItemView.getImageUrl();
                    imageUrls = collectionItemView.getImageUrls();
                } else {
                    imageUrl = null;
                    imageUrls = null;
                }
                long j17 = j10 & 81;
                if (j17 != j11) {
                    z11 = imageUrl == null;
                    if (j17 != j11) {
                        j10 = z11 ? j10 | 256 : j10 | 128;
                    }
                }
                if ((j10 & 65) != j11) {
                    context = this.f31017d.getContext();
                    DateFormat dateFormat = C21972G0.f71679a;
                    contentType = collectionItemView.getContentType();
                    if (contentType != 3) {
                        string = context.getString(R.string.player_go_to_album);
                    } else if (contentType != 4) {
                        string = context.getString(R.string.player_go_to_playlist);
                    } else if (contentType != 6) {
                        string = "";
                    } else {
                        string = context.getString(R.string.player_go_to_artist);
                    }
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                } else {
                    string = null;
                }
                f10 = imageAspectRatio;
                str2 = title;
            } else {
                imageUrl = null;
                imageUrls = null;
            }
            z11 = false;
            if ((j10 & 65) != j11) {
                context = this.f31017d.getContext();
                DateFormat dateFormat2 = C21972G0.f71679a;
                contentType = collectionItemView.getContentType();
                if (contentType != 3) {
                    string = context.getString(R.string.player_go_to_album);
                } else if (contentType != 4) {
                    string = context.getString(R.string.player_go_to_playlist);
                } else if (contentType != 6) {
                    string = "";
                } else {
                    string = context.getString(R.string.player_go_to_artist);
                }
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            } else {
                string = null;
            }
            f10 = imageAspectRatio;
            str2 = title;
        } else {
            j11 = 0;
            j14 = 256;
            str = null;
            imageUrls = null;
            string = null;
            imageUrl = null;
            str2 = null;
            z10 = false;
            z11 = false;
            f10 = 0.0f;
        }
        if ((j10 & 73) != j11) {
            spannedFromHtml = Html.fromHtml(z10 ? "" : str2);
        }
        Spanned spanned = spannedFromHtml;
        if ((j10 & j14) != j11) {
            if ((collectionItemView != null ? collectionItemView.getContentType() : 0) != 37) {
            }
            j12 = j10 & 81;
            if (j12 != j11) {
                if (!z11) {
                    z12 = false;
                }
                if (j12 != j11) {
                    if (z12) {
                        j13 = 4096;
                    } else {
                        j13 = 2048;
                    }
                    j10 |= j13;
                }
                if (!z12) {
                    i10 = 8;
                }
            }
            if ((j10 & 73) != j11) {
                if (ViewDataBinding.f31006L >= 4) {
                    this.f74980a0.setContentDescription(str);
                }
                this.f74982c0.setUserName(str2);
                C2177e.m3548a(this.f74984e0, spanned);
            }
            if ((64 & j10) != j11) {
                this.f74980a0.setOnClickListener(this.f74985f0);
            }
            if ((j10 & 65) != j11) {
                this.f74981b0.setAspectRatio(f10);
                C2177e.m3548a(this.f74983d0, string);
                C21972G0.m28629t(this.f74984e0, collectionItemView);
            }
            if ((j10 & j15) != j11) {
                C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74981b0, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
            }
            if ((j10 & 81) != j11) {
                this.f74982c0.setVisibility(i10);
            }
        }
        j15 = 113;
        z12 = false;
        j12 = j10 & 81;
        if (j12 != j11) {
            if (!z11) {
                z12 = false;
            }
            if (j12 != j11) {
                if (z12) {
                    j13 = 4096;
                } else {
                    j13 = 2048;
                }
                j10 |= j13;
            }
            if (!z12) {
                i10 = 8;
            }
        }
        if ((j10 & 73) != j11) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f74980a0.setContentDescription(str);
            }
            this.f74982c0.setUserName(str2);
            C2177e.m3548a(this.f74984e0, spanned);
        }
        if ((64 & j10) != j11) {
            this.f74980a0.setOnClickListener(this.f74985f0);
        }
        if ((j10 & 65) != j11) {
            this.f74981b0.setAspectRatio(f10);
            C2177e.m3548a(this.f74983d0, string);
            C21972G0.m28629t(this.f74984e0, collectionItemView);
        }
        if ((j10 & j15) != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74981b0, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
        }
        if ((j10 & 81) != j11) {
            this.f74982c0.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74986g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74986g0 = 64L;
        }
        m11684b0();
    }
}
