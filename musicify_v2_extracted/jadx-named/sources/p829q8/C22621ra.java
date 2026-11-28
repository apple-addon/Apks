package p829q8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import kotlin.jvm.internal.C19981l;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;
import p763m7.C20585d;

/* JADX INFO: renamed from: q8.ra */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22621ra extends AbstractC22604qa implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f75090f0;

    /* JADX INFO: renamed from: g0 */
    public long f75091g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22621ra(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        super(interfaceC8877f, view, (CustomImageView) objArrM11671C[1], (CustomTextView) objArrM11671C[2], (LinearLayout) objArrM11671C[0]);
        this.f75091g0 = -1L;
        this.f74993X.setTag(null);
        this.f74994Y.setTag(null);
        this.f74995Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f75090f0 = new ViewOnClickListenerC6669b(this, 1);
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
        View.OnClickListener onClickListener = this.f74998c0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (26 == i10) {
            this.f75000e0 = (Integer) obj;
            synchronized (this) {
                this.f75091g0 |= 1;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (183 == i10) {
            this.f74997b0 = (Integer) obj;
            synchronized (this) {
                this.f75091g0 |= 2;
            }
            notifyPropertyChanged(C13449BR.horizontalPaddingOverride);
            m11684b0();
            return true;
        }
        if (114 == i10) {
            this.f74996a0 = (String) obj;
            synchronized (this) {
                this.f75091g0 |= 4;
            }
            notifyPropertyChanged(114);
            m11684b0();
            return true;
        }
        if (79 == i10) {
            this.f74998c0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f75091g0 |= 8;
            }
            notifyPropertyChanged(79);
            m11684b0();
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f74999d0 = (Boolean) obj;
        synchronized (this) {
            this.f75091g0 |= 16;
        }
        notifyPropertyChanged(C13449BR.isDarkArtwork);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean z10;
        float dimension;
        int iM19321a;
        synchronized (this) {
            j10 = this.f75091g0;
            this.f75091g0 = 0L;
        }
        Integer num = this.f75000e0;
        Integer num2 = this.f74997b0;
        String str = this.f74996a0;
        Boolean bool = this.f74999d0;
        long j11 = j10 & 34;
        if (j11 != 0) {
            z10 = num2 == null;
            if (j11 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
        } else {
            z10 = false;
        }
        long j12 = 36 & j10;
        long j13 = 34 & j10;
        if (j13 != 0) {
            dimension = z10 ? this.f74995Z.getResources().getDimension(R.dimen.playlist_item_margin_horizontal) : num2.intValue();
        } else {
            dimension = 0.0f;
        }
        if ((32 & j10) != 0) {
            this.f74993X.setDefaultBackgroundVisible(false);
            this.f74995Z.setOnClickListener(this.f75090f0);
        }
        if ((49 & j10) != 0) {
            CustomImageView view = this.f74993X;
            PathInterpolator pathInterpolator = C22193T1.f72871a;
            C19981l.m26525g(view, "view");
            Context context = view.getContext();
            C19981l.m26524f(context, "getContext(...)");
            if (bool == null) {
                iM19321a = context.getColor(R.color.label_color);
            } else {
                int[][] iArr = C20585d.f66773l;
                C20585d it = C20585d.b.m27131a(bool.booleanValue());
                C19981l.m26525g(it, "it");
                int i10 = it.f66776a;
                iM19321a = num != null ? C15493F.m19321a(num.intValue(), i10, bool.booleanValue()) : i10;
            }
            view.setImageTintList(ColorStateList.valueOf(iM19321a));
        }
        if (j12 != 0) {
            C2177e.m3548a(this.f74994Y, str);
        }
        if ((j10 & 48) != 0) {
            C22193T1.m28772j(this.f74994Y, bool);
            C22193T1.m28769g(this.f74995Z, bool);
        }
        if (j13 != 0) {
            C2178f.m3552d(this.f74995Z, dimension);
            C2178f.m3553e(this.f74995Z, dimension);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75091g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75091g0 = 32L;
        }
        m11684b0();
    }
}
