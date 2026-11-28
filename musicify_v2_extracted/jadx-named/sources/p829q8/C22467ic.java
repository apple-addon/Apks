package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.util.List;

/* JADX INFO: renamed from: q8.ic */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22467ic extends AbstractC22449hc {

    /* JADX INFO: renamed from: a0 */
    public final LinearLayout f74346a0;

    /* JADX INFO: renamed from: b0 */
    public long f74347b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22467ic(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null);
        this.f74347b0 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f74346a0 = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (281 == i10) {
            this.f74262Z = ((Float) obj).floatValue();
            synchronized (this) {
                this.f74347b0 |= 1;
            }
            notifyPropertyChanged(C13449BR.marginTop);
            m11684b0();
            return true;
        }
        if (194 == i10) {
            this.f74261Y = (List) obj;
            return true;
        }
        if (367 != i10) {
            return false;
        }
        this.f74260X = (List) obj;
        synchronized (this) {
            this.f74347b0 |= 4;
        }
        notifyPropertyChanged(367);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74347b0;
            this.f74347b0 = 0L;
        }
        float f10 = this.f74262Z;
        List<View> list = this.f74260X;
        long j11 = 9 & j10;
        if ((j10 & 12) != 0) {
            C22193T1.m28781s(this.f74346a0, list);
        }
        if (j11 != 0) {
            LinearLayout linearLayout = this.f74346a0;
            C21972G0.m28603A(linearLayout, f10, linearLayout.getResources().getDimension(R.dimen.dynamic_grid_item_spacing_gutter));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74347b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74347b0 = 8L;
        }
        m11684b0();
    }
}
