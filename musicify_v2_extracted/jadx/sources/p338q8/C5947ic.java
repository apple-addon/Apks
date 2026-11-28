package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.util.List;

/* JADX INFO: renamed from: q8.ic, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5947ic extends AbstractC5930hc {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final LinearLayout f72638a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f72639b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5947ic(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 1, null, null);
        this.f72639b0 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f72638a0 = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (281 == i10) {
            this.f72554Z = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72639b0 |= 1;
            }
            notifyPropertyChanged(BR.marginTop);
            b0();
            return true;
        }
        if (194 == i10) {
            this.f72553Y = (List) obj;
            return true;
        }
        if (367 != i10) {
            return false;
        }
        this.f72552X = (List) obj;
        synchronized (this) {
            this.f72639b0 |= 4;
        }
        notifyPropertyChanged(367);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72639b0;
            this.f72639b0 = 0L;
        }
        float f10 = this.f72554Z;
        List<View> list = this.f72552X;
        long j11 = 9 & j10;
        if ((j10 & 12) != 0) {
            T1.s(this.f72638a0, list);
        }
        if (j11 != 0) {
            LinearLayout linearLayout = this.f72638a0;
            G0.A(linearLayout, f10, linearLayout.getResources().getDimension(R.dimen.dynamic_grid_item_spacing_gutter));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72639b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72639b0 = 8L;
        }
        b0();
    }
}
