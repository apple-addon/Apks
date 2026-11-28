package p338q8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.F;
import kotlin.jvm.internal.l;
import p258m7.d;

/* JADX INFO: renamed from: q8.qe, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6084qe extends AbstractC6067pe {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final SparseIntArray f73314e0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73315d0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73314e0 = sparseIntArray;
        sparseIntArray.put(R.id.end_barrier, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (26 == i10) {
            this.f73224c0 = (Integer) obj;
            synchronized (this) {
                this.f73315d0 |= 1;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f73223b0 = (Boolean) obj;
        synchronized (this) {
            this.f73315d0 |= 2;
        }
        notifyPropertyChanged(BR.isDarkArtwork);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int iA;
        synchronized (this) {
            j10 = this.f73315d0;
            this.f73315d0 = 0L;
        }
        Integer num = this.f73224c0;
        Boolean bool = this.f73223b0;
        if ((7 & j10) != 0) {
            T1.f(this.f73219X, bool, num);
            T1.k(this.f73220Y, bool, num);
            TintableImageView view = this.f73222a0;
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
        if ((j10 & 6) != 0) {
            T1.j(this.f73221Z, bool);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73315d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73315d0 = 4L;
        }
        b0();
    }
}
