package p829q8;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p041Bj.C0433a;
import p173I2.C2177e;
import p173I2.C2178f;

/* JADX INFO: renamed from: q8.S1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22176S1 extends AbstractC22159R1 {

    /* JADX INFO: renamed from: f0 */
    public long f72774f0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (366 == i10) {
            mo28723q0((String) obj);
            return true;
        }
        if (231 == i10) {
            mo28721o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (281 != i10) {
            return false;
        }
        mo28722p0(((Integer) obj).intValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean z10;
        int iM11677p;
        float dimension;
        Drawable drawableMutate;
        String str;
        String str2;
        synchronized (this) {
            j10 = this.f72774f0;
            this.f72774f0 = 0L;
        }
        String string = this.f72692e0;
        boolean z11 = this.f72690c0;
        int i10 = this.f72691d0;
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
            dimension = this.f72688a0.getResources().getDimension(z11 ? R.dimen.default_padding : R.dimen.search_filter_margin_bottom);
            ImageView imageView = this.f72687Z;
            int iM11677p2 = z11 ? ViewDataBinding.m11677p(imageView, R.color.white) : ViewDataBinding.m11677p(imageView, R.color.label_color);
            drawableMutate = z11 ? C0433a.m810f(this.f72685X.getContext(), R.drawable.collection_search_filter_bg_dark).getConstantState().newDrawable().mutate() : C0433a.m810f(this.f72685X.getContext(), R.drawable.collection_search_filter_bg);
            i11 = iM11677p2;
            iM11677p = z11 ? ViewDataBinding.m11677p(this.f72686Y, R.color.white) : ViewDataBinding.m11677p(this.f72686Y, R.color.tertiary_label_color);
        } else {
            j11 = 9;
            iM11677p = 0;
            dimension = 0.0f;
            drawableMutate = null;
        }
        long j15 = 12 & j10;
        long j16 = j10 & j11;
        if (j16 != r4) {
            String string2 = z10 ? string : this.f72686Y.getResources().getString(R.string.search);
            if (!z10) {
                string = this.f72689b0.getResources().getString(R.string.search);
            }
            str2 = string;
            str = string2;
        } else {
            j13 = 10;
            str = null;
            str2 = null;
        }
        if ((j10 & j13) != 0) {
            this.f72685X.setBackground(drawableMutate);
            this.f72686Y.setTextColor(iM11677p);
            C21972G0.m28603A(this.f72688a0, 0.0f, dimension);
            if (ViewDataBinding.f31006L >= 21) {
                this.f72687Z.setImageTintList(ColorStateList.valueOf(i11));
            }
        }
        if (j16 != r4) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f72686Y.setContentDescription(str);
                this.f72689b0.setContentDescription(str2);
            }
            C2177e.m3548a(this.f72686Y, str);
            this.f72689b0.setQueryHint(str2);
        }
        if (j15 != r4) {
            C2178f.m3554f(this.f72688a0, i10);
        }
    }

    @Override // p829q8.AbstractC22159R1
    /* JADX INFO: renamed from: o0 */
    public final void mo28721o0(boolean z10) {
        this.f72690c0 = z10;
        synchronized (this) {
            this.f72774f0 |= 2;
        }
        notifyPropertyChanged(C13449BR.isInUberHeader);
        m11684b0();
    }

    @Override // p829q8.AbstractC22159R1
    /* JADX INFO: renamed from: p0 */
    public final void mo28722p0(int i10) {
        this.f72691d0 = i10;
        synchronized (this) {
            this.f72774f0 |= 4;
        }
        notifyPropertyChanged(C13449BR.marginTop);
        m11684b0();
    }

    @Override // p829q8.AbstractC22159R1
    /* JADX INFO: renamed from: q0 */
    public final void mo28723q0(String str) {
        this.f72692e0 = str;
        synchronized (this) {
            this.f72774f0 |= 1;
        }
        notifyPropertyChanged(C13449BR.searchHint);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72774f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72774f0 = 8L;
        }
        m11684b0();
    }
}
