package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Hd extends F7 implements c.a, b.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final c f70119g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final b f70120h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final b f70121i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f70122j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Hd(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(fVar, view, (View) objArrC[1], (ImageView) objArrC[2], (CustomTextView) objArrC[3], (FrameLayout) objArrC[0]);
        this.f70122j0 = -1L;
        k(InterfaceC6171w0.class);
        this.f69924X.setTag(null);
        this.f69925Y.setTag(null);
        ((CustomTextView) this.f69931e0).setTag(null);
        ((FrameLayout) this.f69932f0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70119g0 = new c(this, 3);
        this.f70120h0 = new b(this, 1);
        this.f70121i0 = new b(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70122j0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f70122j0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f69927a0;
            int i11 = this.f69928b0;
            CollectionItemView collectionItemView = this.f69926Z;
            if (r10 != null) {
                r10.z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        R0 r11 = this.f69927a0;
        int i12 = this.f69928b0;
        CollectionItemView collectionItemView2 = this.f69926Z;
        if (r11 != null) {
            r11.z(i12, view, collectionItemView2);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f69927a0;
        int i10 = this.f69928b0;
        CollectionItemView collectionItemView = this.f69926Z;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f69929c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70122j0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f69928b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70122j0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f69927a0 = (R0) obj;
            synchronized (this) {
                this.f70122j0 |= 8;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f69926Z = collectionItemView;
            synchronized (this) {
                this.f70122j0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f69930d0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f70122j0 |= 16;
        }
        notifyPropertyChanged(BR.hideSeparatorItemAtPosition);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d A[PHI: r2
      0x002d: PHI (r2v1 long) = (r2v0 long), (r2v8 long) binds: [B:7:0x001b, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x004a A[PHI: r2
      0x004a: PHI (r2v3 long) = (r2v2 long), (r2v6 long) binds: [B:18:0x0034, B:27:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int i11;
        synchronized (this) {
            j10 = this.f70122j0;
            this.f70122j0 = 0L;
        }
        boolean z10 = this.f69929c0;
        int i12 = this.f69928b0;
        CollectionItemView collectionItemView = this.f69926Z;
        int i13 = this.f69930d0;
        long j11 = j10 & 66;
        int color = 0;
        if (j11 == 0) {
            i10 = 0;
        } else {
            if (j11 != 0) {
                j10 |= z10 ? 1024L : 512L;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j12 = j10 & 84;
        if (j12 != 0) {
            boolean z11 = i12 == i13;
            if (j12 != 0) {
                j10 |= z11 ? 256L : 128L;
            }
            i11 = z11 ? 8 : 0;
        }
        long j13 = j10 & 97;
        String title = null;
        if (j13 != 0) {
            title = collectionItemView != null ? collectionItemView.getTitle() : null;
            if ((j10 & 65) != 0) {
                Context context = this.f30564d.getContext();
                int i14 = I8.f70159b;
                color = context.getColor(R.color.label_color);
            }
        }
        if ((84 & j10) != 0) {
            this.f69924X.setVisibility(i11);
        }
        if ((64 & j10) != 0) {
            this.f69925Y.setOnClickListener(this.f70120h0);
            ((CustomTextView) this.f69931e0).setOnClickListener(this.f70121i0);
            ((CustomTextView) this.f69931e0).setOnLongClickListener(this.f70119g0);
            W2 w2P = this.f30570k.p();
            FrameLayout frameLayout = (FrameLayout) this.f69932f0;
            w2P.u(frameLayout, frameLayout.getResources().getDimension(R.dimen.endMargin), ((FrameLayout) this.f69932f0).getResources().getDimension(R.dimen.endMargin), null, 0);
        }
        if ((66 & j10) != 0) {
            this.f69925Y.setVisibility(i10);
        }
        if (j13 != 0) {
            e.a((CustomTextView) this.f69931e0, title);
        }
        if ((j10 & 65) != 0) {
            ((CustomTextView) this.f69931e0).setTextColor(color);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70122j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70122j0 = 64L;
        }
        b0();
    }
}
