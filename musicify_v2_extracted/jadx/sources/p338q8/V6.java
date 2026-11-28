package p338q8;

import I2.e;
import U8.b;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V6 extends U6 implements b.a {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final LinearLayout f71336e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f71337f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71338g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public V6(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, null);
        super(fVar, view, (View) objArrC[4], (CustomTextView) objArrC[3], (CustomTextView) objArrC[2], (LinearLayout) objArrC[0]);
        this.f71338g0 = -1L;
        k(InterfaceC6171w0.class);
        this.f71236X.setTag(null);
        this.f71237Y.setTag(null);
        this.f71238Z.setTag(null);
        this.f71239a0.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrC[1];
        this.f71336e0 = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71337f0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71338g0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f71338g0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f71241c0;
        CollectionItemView collectionItemView = this.f71240b0;
        if (r10 != null) {
            r10.x(view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f71242d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71338g0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (250 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        p0((R0) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int i10;
        int i11;
        String str;
        int i12;
        synchronized (this) {
            j10 = this.f71338g0;
            this.f71338g0 = 0L;
        }
        int i13 = this.f71242d0;
        CollectionItemView collectionItemView = this.f71240b0;
        int i14 = 0;
        String title = null;
        if ((j10 & 49) != 0) {
            long j12 = j10 & 33;
            if (j12 != 0) {
                int i15 = I8.f70159b;
                i11 = (collectionItemView == null || collectionItemView.getSubTitle() != null) ? 0 : 8;
                boolean zIsDividerVisible = collectionItemView != null ? collectionItemView.isDividerVisible() : false;
                if (j12 != 0) {
                    j10 |= zIsDividerVisible ? 128L : 64L;
                }
                i12 = zIsDividerVisible ? 0 : 8;
            } else {
                i12 = 0;
                i11 = 0;
            }
            title = collectionItemView != null ? collectionItemView.getTitle() : null;
            j11 = 0;
            String string = this.f71238Z.getResources().getString(R.string.ax_section_title_heading, title);
            boolean z10 = title == null;
            if ((j10 & 49) != 0) {
                j10 |= z10 ? 512L : 256L;
            }
            i14 = z10 ? 8 : 0;
            str = title;
            title = string;
            i10 = i14;
            i14 = i12;
        } else {
            j11 = 0;
            i10 = 0;
            i11 = 0;
            str = null;
        }
        if ((33 & j10) != j11) {
            this.f71236X.setVisibility(i14);
            this.f71237Y.setVisibility(i11);
        }
        if ((32 & j10) != j11) {
            this.f71237Y.setOnClickListener(this.f71337f0);
        }
        if ((j10 & 49) != j11) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f71238Z.setContentDescription(title);
            }
            e.a(this.f71238Z, str);
            this.f71336e0.setVisibility(i10);
        }
        if ((j10 & 34) != j11) {
            W2 w2P = this.f30570k.p();
            LinearLayout linearLayout = this.f71239a0;
            w2P.u(linearLayout, linearLayout.getResources().getDimension(R.dimen.endMargin), this.f71239a0.getResources().getDimension(R.dimen.endMargin), null, i13);
        }
    }

    @Override // p338q8.U6
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f71240b0 = collectionItemView;
        synchronized (this) {
            this.f71338g0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.U6
    public final void p0(R0 r10) {
        this.f71241c0 = r10;
        synchronized (this) {
            this.f71338g0 |= 8;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71338g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71338g0 = 32L;
        }
        b0();
    }
}
