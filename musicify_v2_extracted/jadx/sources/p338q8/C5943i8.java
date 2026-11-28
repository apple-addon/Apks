package p338q8;

import U8.b;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.MaskingView;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;

/* JADX INFO: renamed from: q8.i8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5943i8 extends AbstractC5926h8 implements b.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final ViewDataBinding.f f72604g0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final b f72605c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final b f72606d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final b f72607e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f72608f0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(4);
        f72604g0 = fVar;
        fVar.a(0, new String[]{"layout_player_button", "layout_player_button", "layout_player_button"}, new int[]{1, 2, 3}, new int[]{R.layout.layout_player_button, R.layout.layout_player_button, R.layout.layout_player_button});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5943i8(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, f72604g0, null);
        super(fVar, view, (AbstractC5892f8) objArrC[3], (AbstractC5892f8) objArrC[2], (AbstractC5892f8) objArrC[1]);
        this.f72608f0 = -1L;
        AbstractC5892f8 abstractC5892f8 = this.f72538X;
        if (abstractC5892f8 != null) {
            abstractC5892f8.l = this;
        }
        AbstractC5892f8 abstractC5892f9 = this.f72539Y;
        if (abstractC5892f9 != null) {
            abstractC5892f9.l = this;
        }
        AbstractC5892f8 abstractC5892f10 = this.f72540Z;
        if (abstractC5892f10 != null) {
            abstractC5892f10.l = this;
        }
        ((LinearLayout) objArrC[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72605c0 = new b(this, 3);
        this.f72606d0 = new b(this, 1);
        this.f72607e0 = new b(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72608f0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72608f0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72608f0 |= 4;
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
            this.f72608f0 |= 8;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        e1 e1Var;
        if (i10 == 1) {
            e1 e1Var2 = this.f72541a0;
            if (e1Var2 != null) {
                e1Var2.h(view);
                return;
            }
            return;
        }
        if (i10 != 2) {
            if (i10 == 3 && (e1Var = this.f72541a0) != null) {
                e1Var.h(view);
                return;
            }
            return;
        }
        e1 e1Var3 = this.f72541a0;
        if (e1Var3 != null) {
            e1Var3.h(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            o0((e1) obj);
            return true;
        }
        if (330 != i10) {
            return false;
        }
        p0((Y0) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01df  */
    /* JADX WARN: Code duplicated, block: B:67:0x01fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:69:0x020f  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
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
            j10 = this.f72608f0;
            this.f72608f0 = 0L;
        }
        Y0 y10 = this.f72542b0;
        long j11 = 33 & j10;
        if ((j10 & 32) != 0) {
            this.f72538X.f30564d.setOnClickListener(this.f72605c0);
            this.f72539Y.f30564d.setOnClickListener(this.f72607e0);
            this.f72540Z.f30564d.setOnClickListener(this.f72606d0);
        }
        if (j11 != 0) {
            View view2 = this.f72538X.f30564d;
            ImageView imageView2 = (ImageView) view2.findViewById(R.id.button_off);
            MaskingView maskingView2 = (MaskingView) view2.findViewById(R.id.button_on);
            int i11 = y10.f46294L;
            boolean z12 = i11 == 2;
            boolean z13 = !y10.f46296Q || i11 == 3 || (i10 = y10.f46293H) == 1 || i10 == 2;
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
            View view3 = this.f72539Y.f30564d;
            ImageView imageView3 = (ImageView) view3.findViewById(R.id.button_off);
            MaskingView maskingView3 = (MaskingView) view3.findViewById(R.id.button_on);
            int i12 = y10.f46293H;
            boolean z14 = y10.f46295M || !y10.f46315y;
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
                view = this.f72540Z.f30564d;
                imageView = (ImageView) view.findViewById(R.id.button_off);
                maskingView = (MaskingView) view.findViewById(R.id.button_on);
                z11 = y10.f46314x;
                if (!y10.f46295M && y10.l) {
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
            view = this.f72540Z.f30564d;
            imageView = (ImageView) view.findViewById(R.id.button_off);
            maskingView = (MaskingView) view.findViewById(R.id.button_on);
            z11 = y10.f46314x;
            if (!y10.f46295M) {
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
        this.f72540Z.m();
        this.f72539Y.m();
        this.f72538X.m();
    }

    @Override // p338q8.AbstractC5926h8
    public final void o0(e1 e1Var) {
        this.f72541a0 = e1Var;
        synchronized (this) {
            this.f72608f0 |= 16;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC5926h8
    public final void p0(Y0 y10) {
        n0(0, y10);
        this.f72542b0 = y10;
        synchronized (this) {
            this.f72608f0 |= 1;
        }
        notifyPropertyChanged(330);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72608f0 != 0) {
                    return true;
                }
                return this.f72540Z.v() || this.f72539Y.v() || this.f72538X.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72608f0 = 32L;
        }
        this.f72540Z.x();
        this.f72539Y.x();
        this.f72538X.x();
        b0();
    }
}
