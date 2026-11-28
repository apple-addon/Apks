package p338q8;

import Bj.a;
import I2.e;
import I2.f;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S1 extends R1 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f71066f0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (366 == i10) {
            q0((String) obj);
            return true;
        }
        if (231 == i10) {
            o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (281 != i10) {
            return false;
        }
        p0(((Integer) obj).intValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean z10;
        int iP;
        float dimension;
        Drawable drawableMutate;
        String str;
        String str2;
        synchronized (this) {
            j10 = this.f71066f0;
            this.f71066f0 = 0L;
        }
        String string = this.f70984e0;
        boolean z11 = this.f70982c0;
        int i10 = this.f70983d0;
        long j11 = 9;
        long j12 = j10 & 9;
        int i11 = 0;
        if (j12 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(string);
            z10 = !zIsEmpty;
            if (j12 != 0) {
                j10 |= !zIsEmpty ? 34816L : 17408L;
            }
        } else {
            z10 = false;
        }
        long j13 = 10;
        long j14 = j10 & 10;
        if (j14 != 0) {
            if (j14 != 0) {
                j10 |= z11 ? 8864L : 4432L;
            }
            dimension = this.f70980a0.getResources().getDimension(z11 ? R.dimen.default_padding : R.dimen.search_filter_margin_bottom);
            ImageView imageView = this.f70979Z;
            int iP2 = z11 ? ViewDataBinding.p(imageView, R.color.white) : ViewDataBinding.p(imageView, R.color.label_color);
            drawableMutate = z11 ? a.f(this.f70977X.getContext(), R.drawable.collection_search_filter_bg_dark).getConstantState().newDrawable().mutate() : a.f(this.f70977X.getContext(), R.drawable.collection_search_filter_bg);
            i11 = iP2;
            iP = z11 ? ViewDataBinding.p(this.f70978Y, R.color.white) : ViewDataBinding.p(this.f70978Y, R.color.tertiary_label_color);
        } else {
            j11 = 9;
            iP = 0;
            dimension = 0.0f;
            drawableMutate = null;
        }
        long j15 = 12 & j10;
        long j16 = j10 & j11;
        if (j16 != r4) {
            String string2 = z10 ? string : this.f70978Y.getResources().getString(R.string.search);
            if (!z10) {
                string = this.f70981b0.getResources().getString(R.string.search);
            }
            str2 = string;
            str = string2;
        } else {
            j13 = 10;
            str = null;
            str2 = null;
        }
        if ((j10 & j13) != 0) {
            this.f70977X.setBackground(drawableMutate);
            this.f70978Y.setTextColor(iP);
            G0.A(this.f70980a0, 0.0f, dimension);
            if (ViewDataBinding.f30553L >= 21) {
                this.f70979Z.setImageTintList(ColorStateList.valueOf(i11));
            }
        }
        if (j16 != r4) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f70978Y.setContentDescription(str);
                this.f70981b0.setContentDescription(str2);
            }
            e.a(this.f70978Y, str);
            this.f70981b0.setQueryHint(str2);
        }
        if (j15 != r4) {
            f.f(this.f70980a0, i10);
        }
    }

    @Override // p338q8.R1
    public final void o0(boolean z10) {
        this.f70982c0 = z10;
        synchronized (this) {
            this.f71066f0 |= 2;
        }
        notifyPropertyChanged(BR.isInUberHeader);
        b0();
    }

    @Override // p338q8.R1
    public final void p0(int i10) {
        this.f70983d0 = i10;
        synchronized (this) {
            this.f71066f0 |= 4;
        }
        notifyPropertyChanged(BR.marginTop);
        b0();
    }

    @Override // p338q8.R1
    public final void q0(String str) {
        this.f70984e0 = str;
        synchronized (this) {
            this.f71066f0 |= 1;
        }
        notifyPropertyChanged(BR.searchHint);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71066f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71066f0 = 8L;
        }
        b0();
    }
}
