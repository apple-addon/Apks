package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.p7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6060p7 extends AbstractC6043o7 implements c.a, b.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final SparseIntArray f73187i0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final RelativeLayout f73188b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomImageView f73189c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomTextView f73190d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomTextView f73191e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final c f73192f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f73193g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f73194h0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73187i0 = sparseIntArray;
        sparseIntArray.put(R.id.list_profile_icon, 4);
        sparseIntArray.put(R.id.list_titlelayout, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6060p7(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, f73187i0);
        this.f73194h0 = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArrC[0];
        this.f73188b0 = relativeLayout;
        relativeLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        this.f73189c0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f73190d0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        this.f73191e0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73192f0 = new c(this, 2);
        this.f73193g0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73194h0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73194h0 |= 16;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73194h0 |= 32;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f73194h0 |= 64;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f73123Y;
        int i11 = this.f73124Z;
        CollectionItemView collectionItemView = this.f73122X;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f73123Y;
        int i10 = this.f73124Z;
        CollectionItemView collectionItemView = this.f73122X;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f73124Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73194h0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f73123Y = (R0) obj;
            synchronized (this) {
                this.f73194h0 |= 4;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (45 == i10) {
            this.f73125a0 = (InterfaceC6171w0) obj;
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f73122X = collectionItemView;
        synchronized (this) {
            this.f73194h0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String str;
        boolean z10;
        synchronized (this) {
            j10 = this.f73194h0;
            this.f73194h0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73122X;
        String title = null;
        boolean zIsExplicit = false;
        if ((241 & j10) != 0) {
            String imageUrl = ((j10 & 145) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            if ((j10 & 225) != 0 && collectionItemView != null) {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            String str2 = title;
            title = imageUrl;
            str = str2;
        } else {
            str = null;
        }
        if ((128 & j10) != 0) {
            this.f73188b0.setOnClickListener(this.f73193g0);
            this.f73188b0.setOnLongClickListener(this.f73192f0);
        }
        if ((145 & j10) != 0) {
            z10 = zIsExplicit;
            G0.m((InterfaceC6171w0) this.f73125a0, this.f73189c0, title, collectionItemView, null, EnumC3607i0.CIRCLE, null, null, null, 0.0f, null);
        } else {
            z10 = zIsExplicit;
        }
        if ((161 & j10) != r4) {
            e.a(this.f73190d0, str);
        }
        if ((129 & j10) != r4) {
            G0.w(this.f73190d0, collectionItemView);
            G0.t(this.f73190d0, collectionItemView);
            G0.t(this.f73191e0, collectionItemView);
        }
        if ((j10 & 225) != 0) {
            T1.b(this.f73190d0, z10, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73194h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73194h0 = 128L;
        }
        b0();
    }
}
