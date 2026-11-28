package p338q8;

import U8.b;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5953j2 extends AbstractC5817b1 implements b.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final FrameLayout f72689a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final b f72690b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f72691c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5953j2(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 1, null, null);
        this.f72691c0 = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f72689a0 = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72690b0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72691c0 |= 1;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f71885Y;
        int i11 = this.f71886Z;
        CollectionItemView collectionItemView = this.f71884X;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f71885Y = (R0) obj;
            synchronized (this) {
                this.f72691c0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f71886Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72691c0 |= 4;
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
        this.f71884X = collectionItemView;
        synchronized (this) {
            this.f72691c0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72691c0;
            this.f72691c0 = 0L;
        }
        if ((j10 & 8) != 0) {
            this.f72689a0.setOnClickListener(this.f72690b0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72691c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72691c0 = 8L;
        }
        b0();
    }
}
