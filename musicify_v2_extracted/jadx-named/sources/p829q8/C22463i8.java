package p829q8;

import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.MaskingView;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.i8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22463i8 extends AbstractC22445h8 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: g0 */
    public static final ViewDataBinding.C8869f f74312g0;

    /* JADX INFO: renamed from: c0 */
    public final ViewOnClickListenerC6669b f74313c0;

    /* JADX INFO: renamed from: d0 */
    public final ViewOnClickListenerC6669b f74314d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnClickListenerC6669b f74315e0;

    /* JADX INFO: renamed from: f0 */
    public long f74316f0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(4);
        f74312g0 = c8869f;
        c8869f.m11700a(0, new String[]{"layout_player_button", "layout_player_button", "layout_player_button"}, new int[]{1, 2, 3}, new int[]{R.layout.layout_player_button, R.layout.layout_player_button, R.layout.layout_player_button});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22463i8(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, f74312g0, null);
        super(interfaceC8877f, view, (AbstractC22409f8) objArrM11671C[3], (AbstractC22409f8) objArrM11671C[2], (AbstractC22409f8) objArrM11671C[1]);
        this.f74316f0 = -1L;
        AbstractC22409f8 abstractC22409f8 = this.f74246X;
        if (abstractC22409f8 != null) {
            abstractC22409f8.f31024l = this;
        }
        AbstractC22409f8 abstractC22409f9 = this.f74247Y;
        if (abstractC22409f9 != null) {
            abstractC22409f9.f31024l = this;
        }
        AbstractC22409f8 abstractC22409f10 = this.f74248Z;
        if (abstractC22409f10 != null) {
            abstractC22409f10.f31024l = this;
        }
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74313c0 = new ViewOnClickListenerC6669b(this, 3);
        this.f74314d0 = new ViewOnClickListenerC6669b(this, 1);
        this.f74315e0 = new ViewOnClickListenerC6669b(this, 2);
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
                this.f74316f0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74316f0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74316f0 |= 4;
            }
            return true;
        }
        if (i10 != 3) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74316f0 |= 8;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        C13655e1 c13655e1;
        if (i10 == 1) {
            C13655e1 c13655e2 = this.f74249a0;
            if (c13655e2 != null) {
                c13655e2.mo15842h(view);
                return;
            }
            return;
        }
        if (i10 != 2) {
            if (i10 == 3 && (c13655e1 = this.f74249a0) != null) {
                c13655e1.mo15842h(view);
                return;
            }
            return;
        }
        C13655e1 c13655e3 = this.f74249a0;
        if (c13655e3 != null) {
            c13655e3.mo15842h(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            mo28928o0((C13655e1) obj);
            return true;
        }
        if (330 != i10) {
            return false;
        }
        mo28929p0((C13638Y0) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01df  */
    /* JADX WARN: Code duplicated, block: B:67:0x01fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:69:0x020f  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String string;
        boolean z10;
        String string2;
        View view;
        ImageView imageView;
        MaskingView maskingView;
        boolean z11;
        String string3;
        int i10;
        synchronized (this) {
            j10 = this.f74316f0;
            this.f74316f0 = 0L;
        }
        C13638Y0 c13638y0 = this.f74250b0;
        long j11 = 33 & j10;
        if ((j10 & 32) != 0) {
            this.f74246X.f31017d.setOnClickListener(this.f74313c0);
            this.f74247Y.f31017d.setOnClickListener(this.f74315e0);
            this.f74248Z.f31017d.setOnClickListener(this.f74314d0);
        }
        if (j11 != 0) {
            View view2 = this.f74246X.f31017d;
            ImageView imageView2 = (ImageView) view2.findViewById(R.id.button_off);
            MaskingView maskingView2 = (MaskingView) view2.findViewById(R.id.button_on);
            int i11 = c13638y0.f47564L;
            boolean z12 = i11 == 2;
            boolean z13 = !c13638y0.f47566Q || i11 == 3 || (i10 = c13638y0.f47563H) == 1 || i10 == 2;
            view2.setSelected(z12);
            view2.setEnabled(!z13);
            imageView2.setImageResource(R.drawable.nowplaying_autoplay);
            maskingView2.setMask(R.drawable.nowplaying_autoplay);
            if (z13) {
                imageView2.setColorFilter(view2.getContext().getColor(R.color.player_vibrant_quarternary), PorterDuff.Mode.SRC_IN);
                imageView2.setVisibility(0);
                maskingView2.setVisibility(4);
                string = view2.getResources().getString(R.string.disabled);
            } else if (z12) {
                maskingView2.setVisibility(0);
                imageView2.setVisibility(4);
                string = view2.getResources().getString(R.string.on);
            } else {
                imageView2.setColorFilter(view2.getContext().getColor(R.color.white), PorterDuff.Mode.SRC_IN);
                imageView2.setVisibility(0);
                maskingView2.setVisibility(4);
                string = view2.getResources().getString(R.string.off);
            }
            view2.setContentDescription(view2.getResources().getString(R.string.autoplay) + " " + string);
            View view3 = this.f74247Y.f31017d;
            ImageView imageView3 = (ImageView) view3.findViewById(R.id.button_off);
            MaskingView maskingView3 = (MaskingView) view3.findViewById(R.id.button_on);
            int i12 = c13638y0.f47563H;
            boolean z14 = c13638y0.f47565M || !c13638y0.f47586y;
            int i13 = i12 == 1 ? R.drawable.nowplaying_repeatone : R.drawable.nowplaying_repeat;
            imageView3.setImageResource(i13);
            maskingView3.setMask(i13);
            view3.setSelected(i12 != 0);
            if (z14) {
                imageView3.setVisibility(0);
                maskingView3.setVisibility(4);
                imageView3.setColorFilter(view3.getContext().getColor(R.color.player_vibrant_quarternary), PorterDuff.Mode.SRC_IN);
                string2 = view3.getResources().getString(R.string.disabled);
            } else {
                if (i12 == 0) {
                    imageView3.setColorFilter(view3.getContext().getColor(R.color.white), PorterDuff.Mode.SRC_IN);
                    imageView3.setVisibility(0);
                    maskingView3.setVisibility(4);
                    string2 = view3.getResources().getString(R.string.off);
                } else {
                    z10 = true;
                    if (i12 == 1) {
                        maskingView3.setVisibility(0);
                        imageView3.setVisibility(4);
                        string2 = view3.getResources().getString(R.string.repeat_once);
                    } else if (i12 == 2) {
                        maskingView3.setVisibility(0);
                        imageView3.setVisibility(4);
                        string2 = view3.getResources().getString(R.string.repeat_all);
                    } else {
                        string2 = "";
                    }
                }
                view3.setContentDescription(view3.getResources().getString(R.string.repeat) + " " + string2);
                view = this.f74248Z.f31017d;
                imageView = (ImageView) view.findViewById(R.id.button_off);
                maskingView = (MaskingView) view.findViewById(R.id.button_on);
                z11 = c13638y0.f47585x;
                if (!c13638y0.f47565M && c13638y0.f47584l) {
                    z10 = false;
                }
                view.setSelected(z11);
                imageView.setImageResource(R.drawable.nowplaying_shuffle);
                maskingView.setMask(R.drawable.nowplaying_shuffle);
                if (z10) {
                    imageView.setColorFilter(view.getContext().getColor(R.color.player_vibrant_quarternary), PorterDuff.Mode.SRC_IN);
                    imageView.setVisibility(0);
                    maskingView.setVisibility(4);
                    string3 = view.getResources().getString(R.string.disabled);
                } else if (z11) {
                    maskingView.setVisibility(0);
                    imageView.setVisibility(4);
                    string3 = view.getResources().getString(R.string.on);
                } else {
                    imageView.setColorFilter(view.getContext().getColor(R.color.white), PorterDuff.Mode.SRC_IN);
                    imageView.setVisibility(0);
                    maskingView.setVisibility(4);
                    string3 = view.getResources().getString(R.string.off);
                }
                view.setContentDescription(view.getResources().getString(R.string.shuffle) + " " + string3);
            }
            z10 = true;
            view3.setContentDescription(view3.getResources().getString(R.string.repeat) + " " + string2);
            view = this.f74248Z.f31017d;
            imageView = (ImageView) view.findViewById(R.id.button_off);
            maskingView = (MaskingView) view.findViewById(R.id.button_on);
            z11 = c13638y0.f47585x;
            if (!c13638y0.f47565M) {
                z10 = false;
            }
            view.setSelected(z11);
            imageView.setImageResource(R.drawable.nowplaying_shuffle);
            maskingView.setMask(R.drawable.nowplaying_shuffle);
            if (z10) {
                imageView.setColorFilter(view.getContext().getColor(R.color.player_vibrant_quarternary), PorterDuff.Mode.SRC_IN);
                imageView.setVisibility(0);
                maskingView.setVisibility(4);
                string3 = view.getResources().getString(R.string.disabled);
            } else if (z11) {
                maskingView.setVisibility(0);
                imageView.setVisibility(4);
                string3 = view.getResources().getString(R.string.on);
            } else {
                imageView.setColorFilter(view.getContext().getColor(R.color.white), PorterDuff.Mode.SRC_IN);
                imageView.setVisibility(0);
                maskingView.setVisibility(4);
                string3 = view.getResources().getString(R.string.off);
            }
            view.setContentDescription(view.getResources().getString(R.string.shuffle) + " " + string3);
        }
        this.f74248Z.m11692m();
        this.f74247Y.m11692m();
        this.f74246X.m11692m();
    }

    @Override // p829q8.AbstractC22445h8
    /* JADX INFO: renamed from: o0 */
    public final void mo28928o0(C13655e1 c13655e1) {
        this.f74249a0 = c13655e1;
        synchronized (this) {
            this.f74316f0 |= 16;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22445h8
    /* JADX INFO: renamed from: p0 */
    public final void mo28929p0(C13638Y0 c13638y0) {
        m11695n0(0, c13638y0);
        this.f74250b0 = c13638y0;
        synchronized (this) {
            this.f74316f0 |= 1;
        }
        notifyPropertyChanged(330);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74316f0 != 0) {
                    return true;
                }
                return this.f74248Z.mo11696v() || this.f74247Y.mo11696v() || this.f74246X.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74316f0 = 32L;
        }
        this.f74248Z.mo11697x();
        this.f74247Y.mo11697x();
        this.f74246X.mo11697x();
        m11684b0();
    }
}
