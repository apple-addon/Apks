package p338q8;

import Bj.a;
import I2.e;
import U8.b;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U9 extends T9 implements b.a {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final b f71251d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f71252e0;

    public U9(f fVar, View view) {
        super(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
        this.f71252e0 = -1L;
        this.f71185X.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71251d0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        l<View, Unit> lVar = this.f71190c0;
        if (lVar != null) {
            lVar.invoke(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (184 == i10) {
            o0((Drawable) obj);
            return true;
        }
        if (220 == i10) {
            q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (311 == i10) {
            r0((l) obj);
            return true;
        }
        if (217 != i10) {
            return false;
        }
        p0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float fAlpha;
        synchronized (this) {
            j10 = this.f71252e0;
            this.f71252e0 = 0L;
        }
        Drawable drawable = this.f71187Z;
        boolean z10 = this.f71189b0;
        String str = this.f71186Y;
        boolean z11 = this.f71188a0;
        long j11 = j10 & 34;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
            fAlpha = z10 ? 1.0f : Color.valueOf(ViewDataBinding.p(this.f71185X, R.color.white_alpha_40)).alpha();
        } else {
            fAlpha = 0.0f;
        }
        long j12 = j10 & 48;
        Drawable drawableF = null;
        if (j12 != 0) {
            if (j12 != 0) {
                j10 |= z11 ? 512L : 256L;
            }
            if (z11) {
                drawableF = a.f(this.f71185X.getContext(), R.drawable.bg_menu_item_lyrics_translations);
            }
        }
        if ((48 & j10) != 0) {
            this.f71185X.setBackground(drawableF);
        }
        if ((j10 & 34) != 0) {
            if (ViewDataBinding.f30553L >= 11) {
                this.f71185X.setAlpha(fAlpha);
            }
            this.f71185X.setEnabled(z10);
        }
        if ((36 & j10) != 0) {
            e.a(this.f71185X, str);
        }
        if ((33 & j10) != 0) {
            CustomTextView customTextView = this.f71185X;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            }
            Drawable[] compoundDrawablesRelative = customTextView.getCompoundDrawablesRelative();
            customTextView.setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[1], drawable, compoundDrawablesRelative[3]);
        }
        if ((j10 & 32) != 0) {
            this.f71185X.setOnClickListener(this.f71251d0);
        }
    }

    @Override // p338q8.T9
    public final void o0(Drawable drawable) {
        this.f71187Z = drawable;
        synchronized (this) {
            this.f71252e0 |= 1;
        }
        notifyPropertyChanged(BR.icon);
        b0();
    }

    @Override // p338q8.T9
    public final void p0(boolean z10) {
        this.f71188a0 = z10;
        synchronized (this) {
            this.f71252e0 |= 16;
        }
        notifyPropertyChanged(BR.isDividerVisible);
        b0();
    }

    @Override // p338q8.T9
    public final void q0(boolean z10) {
        this.f71189b0 = z10;
        synchronized (this) {
            this.f71252e0 |= 2;
        }
        notifyPropertyChanged(BR.isEnabled);
        b0();
    }

    @Override // p338q8.T9
    public final void r0(l<View, Unit> lVar) {
        this.f71190c0 = lVar;
        synchronized (this) {
            this.f71252e0 |= 8;
        }
        notifyPropertyChanged(BR.onClickListener);
        b0();
    }

    @Override // p338q8.T9
    public final void setTitle(String str) {
        this.f71186Y = str;
        synchronized (this) {
            this.f71252e0 |= 4;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71252e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71252e0 = 32L;
        }
        b0();
    }
}
