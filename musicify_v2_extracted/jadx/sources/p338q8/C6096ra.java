package p338q8;

import I2.e;
import U8.b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.F;
import kotlin.jvm.internal.l;
import p258m7.d;

/* JADX INFO: renamed from: q8.ra, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6096ra extends AbstractC6080qa implements b.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f73382f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f73383g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6096ra(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        super(fVar, view, (CustomImageView) objArrC[1], (CustomTextView) objArrC[2], (LinearLayout) objArrC[0]);
        this.f73383g0 = -1L;
        this.f73285X.setTag(null);
        this.f73286Y.setTag(null);
        this.f73287Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73382f0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        View.OnClickListener onClickListener = this.f73290c0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (26 == i10) {
            this.f73292e0 = (Integer) obj;
            synchronized (this) {
                this.f73383g0 |= 1;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (183 == i10) {
            this.f73289b0 = (Integer) obj;
            synchronized (this) {
                this.f73383g0 |= 2;
            }
            notifyPropertyChanged(BR.horizontalPaddingOverride);
            b0();
            return true;
        }
        if (114 == i10) {
            this.f73288a0 = (String) obj;
            synchronized (this) {
                this.f73383g0 |= 4;
            }
            notifyPropertyChanged(114);
            b0();
            return true;
        }
        if (79 == i10) {
            this.f73290c0 = (View.OnClickListener) obj;
            synchronized (this) {
                this.f73383g0 |= 8;
            }
            notifyPropertyChanged(79);
            b0();
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f73291d0 = (Boolean) obj;
        synchronized (this) {
            this.f73383g0 |= 16;
        }
        notifyPropertyChanged(BR.isDarkArtwork);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean z10;
        float dimension;
        int iA;
        synchronized (this) {
            j10 = this.f73383g0;
            this.f73383g0 = 0L;
        }
        Integer num = this.f73292e0;
        Integer num2 = this.f73289b0;
        String str = this.f73288a0;
        Boolean bool = this.f73291d0;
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
            dimension = z10 ? this.f73287Z.getResources().getDimension(R.dimen.playlist_item_margin_horizontal) : num2.intValue();
        } else {
            dimension = 0.0f;
        }
        if ((32 & j10) != 0) {
            this.f73285X.setDefaultBackgroundVisible(false);
            this.f73287Z.setOnClickListener(this.f73382f0);
        }
        if ((49 & j10) != 0) {
            CustomImageView view = this.f73285X;
            PathInterpolator pathInterpolator = T1.f71163a;
            l.g(view, "view");
            Context context = view.getContext();
            l.f(context, "getContext(...)");
            if (bool == null) {
                iA = context.getColor(R.color.label_color);
            } else {
                int[][] iArr = d.l;
                d it = d.b.a(bool.booleanValue());
                l.g(it, "it");
                int i10 = it.f65124a;
                iA = num != null ? F.a(num.intValue(), i10, bool.booleanValue()) : i10;
            }
            view.setImageTintList(ColorStateList.valueOf(iA));
        }
        if (j12 != 0) {
            e.a(this.f73286Y, str);
        }
        if ((j10 & 48) != 0) {
            T1.j(this.f73286Y, bool);
            T1.g(this.f73287Z, bool);
        }
        if (j13 != 0) {
            I2.f.d(this.f73287Z, dimension);
            I2.f.e(this.f73287Z, dimension);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73383g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73383g0 = 32L;
        }
        b0();
    }
}
