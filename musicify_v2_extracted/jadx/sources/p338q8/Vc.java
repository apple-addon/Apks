package p338q8;

import U8.b;
import U8.c;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Vc extends K7 implements b.a, c.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final SparseIntArray f71381f0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final LinearLayout f71382b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final b f71383c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final c f71384d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f71385e0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71381f0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Vc(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, f71381f0);
        super(fVar, view, (View) objArrC[2]);
        this.f71385e0 = -1L;
        ((FrameLayout) objArrC[0]).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrC[1];
        this.f71382b0 = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71383c0 = new b(this, 1);
        this.f71384d0 = new c(this, 2);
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
            this.f71385e0 |= 1;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f70343Z;
        int i11 = this.f70344a0;
        CollectionItemView collectionItemView = this.f70342Y;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f70343Z;
        int i10 = this.f70344a0;
        CollectionItemView collectionItemView = this.f70342Y;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f70343Z = (R0) obj;
            synchronized (this) {
                this.f71385e0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f70344a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71385e0 |= 4;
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
        this.f70342Y = collectionItemView;
        synchronized (this) {
            this.f71385e0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71385e0;
            this.f71385e0 = 0L;
        }
        if ((j10 & 8) != 0) {
            this.f71382b0.setOnClickListener(this.f71383c0);
            this.f71382b0.setOnLongClickListener(this.f71384d0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71385e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71385e0 = 8L;
        }
        b0();
    }
}
