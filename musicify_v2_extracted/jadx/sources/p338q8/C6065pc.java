package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.pc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6065pc extends E1 implements c.a, b.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final c f73213c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final b f73214d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final b f73215e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f73216f0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6065pc(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        super(fVar, view, (View) objArrC[1], (CustomTextView) objArrC[2]);
        this.f73216f0 = -1L;
        ((ImageView) this.f69834a0).setTag(null);
        ((CustomTextView) this.f69831X).setTag(null);
        ((LinearLayout) objArrC[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73213c0 = new c(this, 3);
        this.f73214d0 = new b(this, 1);
        this.f73215e0 = new b(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73216f0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f73216f0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = (R0) this.f69832Y;
            int i11 = this.f69833Z;
            CollectionItemView collectionItemView = (CollectionItemView) this.f69835b0;
            if (r10 != null) {
                r10.z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        R0 r11 = (R0) this.f69832Y;
        int i12 = this.f69833Z;
        CollectionItemView collectionItemView2 = (CollectionItemView) this.f69835b0;
        if (r11 != null) {
            r11.z(i12, view, collectionItemView2);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = (R0) this.f69832Y;
        int i10 = this.f69833Z;
        CollectionItemView collectionItemView = (CollectionItemView) this.f69835b0;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (336 == i10) {
            this.f69833Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73216f0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f69832Y = (R0) obj;
            synchronized (this) {
                this.f73216f0 |= 8;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f69835b0 = collectionItemView;
        synchronized (this) {
            this.f73216f0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73216f0;
            this.f73216f0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f69835b0;
        long j11 = 49 & j10;
        String title = null;
        int color = 0;
        if (j11 != 0) {
            title = collectionItemView != null ? collectionItemView.getTitle() : null;
            if ((j10 & 33) != 0) {
                Context context = this.f30564d.getContext();
                int i10 = I8.f70159b;
                color = context.getColor(R.color.label_color);
            }
        }
        if ((32 & j10) != 0) {
            ((ImageView) this.f69834a0).setOnClickListener(this.f73214d0);
            ((CustomTextView) this.f69831X).setOnClickListener(this.f73215e0);
            ((CustomTextView) this.f69831X).setOnLongClickListener(this.f73213c0);
        }
        if (j11 != 0) {
            e.a((CustomTextView) this.f69831X, title);
        }
        if ((j10 & 33) != 0) {
            ((CustomTextView) this.f69831X).setTextColor(color);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73216f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73216f0 = 32L;
        }
        b0();
    }
}
