package p338q8;

import U8.b;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.C3413e;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B9 extends A9 implements b.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final b f69620a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f69621b0;

    public B9(f fVar, View view) {
        super(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
        this.f69621b0 = -1L;
        this.f69556X.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f69620a0 = new b(this, 1);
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
            this.f69621b0 |= 1;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        C3413e c3413e = this.f69558Z;
        CollectionItemView collectionItemView = this.f69557Y;
        if (c3413e != null) {
            c3413e.A0(view, collectionItemView, Boolean.FALSE);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f69558Z = (C3413e) obj;
            synchronized (this) {
                this.f69621b0 |= 2;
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
        this.f69557Y = collectionItemView;
        synchronized (this) {
            this.f69621b0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f69621b0;
            this.f69621b0 = 0L;
        }
        if ((j10 & 4) != 0) {
            this.f69556X.setOnClickListener(this.f69620a0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69621b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69621b0 = 4L;
        }
        b0();
    }
}
