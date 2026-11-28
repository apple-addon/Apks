package p829q8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import kotlin.jvm.internal.C19981l;
import p763m7.C20585d;

/* JADX INFO: renamed from: q8.qe */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22608qe extends AbstractC22591pe {

    /* JADX INFO: renamed from: e0 */
    public static final SparseIntArray f75022e0;

    /* JADX INFO: renamed from: d0 */
    public long f75023d0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75022e0 = sparseIntArray;
        sparseIntArray.put(R.id.end_barrier, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (26 == i10) {
            this.f74932c0 = (Integer) obj;
            synchronized (this) {
                this.f75023d0 |= 1;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f74931b0 = (Boolean) obj;
        synchronized (this) {
            this.f75023d0 |= 2;
        }
        notifyPropertyChanged(C13449BR.isDarkArtwork);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int iM19321a;
        synchronized (this) {
            j10 = this.f75023d0;
            this.f75023d0 = 0L;
        }
        Integer num = this.f74932c0;
        Boolean bool = this.f74931b0;
        if ((7 & j10) != 0) {
            C22193T1.m28768f(this.f74927X, bool, num);
            C22193T1.m28773k(this.f74928Y, bool, num);
            TintableImageView view = this.f74930a0;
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
        if ((j10 & 6) != 0) {
            C22193T1.m28772j(this.f74929Z, bool);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75023d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75023d0 = 4L;
        }
        m11684b0();
    }
}
