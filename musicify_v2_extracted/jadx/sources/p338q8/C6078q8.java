package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CommonHeaderCollectionItem;

/* JADX INFO: renamed from: q8.q8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6078q8 extends E1 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final ViewDataBinding.f f73279e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final SparseIntArray f73280f0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final AbstractC6054p1 f73281c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73282d0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(3);
        f73279e0 = fVar;
        fVar.a(0, new String[]{"button_group_play_shuffle"}, new int[]{1}, new int[]{R.layout.button_group_play_shuffle});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73280f0 = sparseIntArray;
        sparseIntArray.put(R.id.page_header_divider, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6078q8(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, f73279e0, f73280f0);
        super(fVar, view, (LinearLayout) objArrC[0], (View) objArrC[2]);
        this.f73282d0 = -1L;
        ((LinearLayout) this.f69831X).setTag(null);
        AbstractC6054p1 abstractC6054p1 = (AbstractC6054p1) objArrC[1];
        this.f73281c0 = abstractC6054p1;
        if (abstractC6054p1 != null) {
            abstractC6054p1.l = this;
        }
        view.setTag(R.id.dataBinding, this);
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
            this.f73282d0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f69832Y = (R0) obj;
            synchronized (this) {
                this.f73282d0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (336 != i10) {
            if (92 != i10) {
                return false;
            }
            this.f69835b0 = (CommonHeaderCollectionItem) obj;
            return true;
        }
        this.f69833Z = ((Integer) obj).intValue();
        synchronized (this) {
            this.f73282d0 |= 4;
        }
        notifyPropertyChanged(336);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73282d0;
            this.f73282d0 = 0L;
        }
        R0 r10 = (R0) this.f69832Y;
        int i10 = this.f69833Z;
        long j11 = 10 & j10;
        long j12 = j10 & 12;
        if (j11 != 0) {
            this.f73281c0.o0(r10);
        }
        if (j12 != 0) {
            this.f73281c0.setPosition(i10);
        }
        this.f73281c0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73282d0 != 0) {
                    return true;
                }
                return this.f73281c0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73282d0 = 8L;
        }
        this.f73281c0.x();
        b0();
    }
}
