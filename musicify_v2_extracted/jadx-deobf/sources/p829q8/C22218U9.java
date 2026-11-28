package p829q8;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p041Bj.C0433a;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: q8.U9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22218U9 extends AbstractC22201T9 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: d0 */
    public final ViewOnClickListenerC6669b f72959d0;

    /* JADX INFO: renamed from: e0 */
    public long f72960e0;

    public C22218U9(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
        this.f72960e0 = -1L;
        this.f72893X.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72959d0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC21233l<View, Unit> interfaceC21233l = this.f72898c0;
        if (interfaceC21233l != null) {
            interfaceC21233l.invoke(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (184 == i10) {
            mo28782o0((Drawable) obj);
            return true;
        }
        if (220 == i10) {
            mo28784q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (311 == i10) {
            mo28785r0((InterfaceC21233l) obj);
            return true;
        }
        if (217 != i10) {
            return false;
        }
        mo28783p0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float fAlpha;
        synchronized (this) {
            j10 = this.f72960e0;
            this.f72960e0 = 0L;
        }
        Drawable drawable = this.f72895Z;
        boolean z10 = this.f72897b0;
        String str = this.f72894Y;
        boolean z11 = this.f72896a0;
        long j11 = j10 & 34;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
            fAlpha = z10 ? 1.0f : Color.valueOf(ViewDataBinding.m11677p(this.f72893X, R.color.white_alpha_40)).alpha();
        } else {
            fAlpha = 0.0f;
        }
        long j12 = j10 & 48;
        Drawable drawableM810f = null;
        if (j12 != 0) {
            if (j12 != 0) {
                j10 |= z11 ? 512L : 256L;
            }
            if (z11) {
                drawableM810f = C0433a.m810f(this.f72893X.getContext(), R.drawable.bg_menu_item_lyrics_translations);
            }
        }
        if ((48 & j10) != 0) {
            this.f72893X.setBackground(drawableM810f);
        }
        if ((j10 & 34) != 0) {
            if (ViewDataBinding.f31006L >= 11) {
                this.f72893X.setAlpha(fAlpha);
            }
            this.f72893X.setEnabled(z10);
        }
        if ((36 & j10) != 0) {
            C2177e.m3548a(this.f72893X, str);
        }
        if ((33 & j10) != 0) {
            CustomTextView customTextView = this.f72893X;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            }
            Drawable[] compoundDrawablesRelative = customTextView.getCompoundDrawablesRelative();
            customTextView.setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[1], drawable, compoundDrawablesRelative[3]);
        }
        if ((j10 & 32) != 0) {
            this.f72893X.setOnClickListener(this.f72959d0);
        }
    }

    @Override // p829q8.AbstractC22201T9
    /* JADX INFO: renamed from: o0 */
    public final void mo28782o0(Drawable drawable) {
        this.f72895Z = drawable;
        synchronized (this) {
            this.f72960e0 |= 1;
        }
        notifyPropertyChanged(C13449BR.icon);
        m11684b0();
    }

    @Override // p829q8.AbstractC22201T9
    /* JADX INFO: renamed from: p0 */
    public final void mo28783p0(boolean z10) {
        this.f72896a0 = z10;
        synchronized (this) {
            this.f72960e0 |= 16;
        }
        notifyPropertyChanged(C13449BR.isDividerVisible);
        m11684b0();
    }

    @Override // p829q8.AbstractC22201T9
    /* JADX INFO: renamed from: q0 */
    public final void mo28784q0(boolean z10) {
        this.f72897b0 = z10;
        synchronized (this) {
            this.f72960e0 |= 2;
        }
        notifyPropertyChanged(C13449BR.isEnabled);
        m11684b0();
    }

    @Override // p829q8.AbstractC22201T9
    /* JADX INFO: renamed from: r0 */
    public final void mo28785r0(InterfaceC21233l<View, Unit> interfaceC21233l) {
        this.f72898c0 = interfaceC21233l;
        synchronized (this) {
            this.f72960e0 |= 8;
        }
        notifyPropertyChanged(C13449BR.onClickListener);
        m11684b0();
    }

    @Override // p829q8.AbstractC22201T9
    public final void setTitle(String str) {
        this.f72894Y = str;
        synchronized (this) {
            this.f72960e0 |= 4;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72960e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72960e0 = 32L;
        }
        m11684b0();
    }
}
