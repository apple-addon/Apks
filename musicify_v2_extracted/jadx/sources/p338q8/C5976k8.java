package p338q8;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.f1;
import java.text.DateFormat;

/* JADX INFO: renamed from: q8.k8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5976k8 extends AbstractC5959j8 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final ViewDataBinding.f f72793e0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final AbstractC5878eb f72794c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72795d0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(3);
        f72793e0 = fVar;
        fVar.a(0, new String[]{"paragraph_b2_layout", "button_a"}, new int[]{1, 2}, new int[]{R.layout.paragraph_b2_layout, R.layout.button_a});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5976k8(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, f72793e0, null);
        super(fVar, view, (V0) objArrC[2]);
        this.f72795d0 = -1L;
        V0 v9 = this.f72717X;
        if (v9 != null) {
            v9.l = this;
        }
        AbstractC5878eb abstractC5878eb = (AbstractC5878eb) objArrC[1];
        this.f72794c0 = abstractC5878eb;
        if (abstractC5878eb != null) {
            abstractC5878eb.l = this;
        }
        ((LinearLayout) objArrC[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72795d0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72795d0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f72719Z = (R0) obj;
            synchronized (this) {
                this.f72795d0 |= 4;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (266 == i10) {
            this.f72721b0 = (String) obj;
            synchronized (this) {
                this.f72795d0 |= 8;
            }
            notifyPropertyChanged(BR.label);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f72720a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72795d0 |= 16;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f72718Y = collectionItemView;
        synchronized (this) {
            this.f72795d0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72795d0;
            this.f72795d0 = 0L;
        }
        R0 r10 = this.f72719Z;
        String str = this.f72721b0;
        int i10 = this.f72720a0;
        CollectionItemView collectionItemView = this.f72718Y;
        long j11 = 36 & j10;
        long j12 = 40 & j10;
        long j13 = 48 & j10;
        long j14 = 33 & j10;
        if ((j10 & 32) != 0) {
            V0 v9 = this.f72717X;
            Context context = this.f30564d.getContext();
            DateFormat dateFormat = G0.f69971a;
            v9.q0(f1.j(context) ? context.getResources().getDisplayMetrics().widthPixels / 4 : context.getResources().getDimensionPixelSize(R.dimen.endMargin));
            this.f72794c0.p0(this.f30564d.getResources().getDimension(R.dimen.smaller_margin_4));
        }
        if (j14 != 0) {
            this.f72717X.o0(collectionItemView);
            this.f72794c0.o0(collectionItemView);
        }
        if (j12 != 0) {
            this.f72717X.setLabel(str);
        }
        if (j11 != 0) {
            this.f72717X.p0(r10);
        }
        if (j13 != 0) {
            this.f72717X.setPosition(i10);
        }
        this.f72794c0.m();
        this.f72717X.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72795d0 != 0) {
                    return true;
                }
                return this.f72794c0.v() || this.f72717X.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72795d0 = 32L;
        }
        this.f72794c0.x();
        this.f72717X.x();
        b0();
    }
}
