package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.databinding.p;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Od extends Nd implements b.a, c.a {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final SparseIntArray f70760m0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final FrameLayout f70761h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final CustomTextView f70762i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final b f70763j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final c f70764k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f70765l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70760m0 = sparseIntArray;
        sparseIntArray.put(R.id.list_checkbox, 1);
        sparseIntArray.put(R.id.divider, 4);
        sparseIntArray.put(R.id.text_layout, 5);
    }

    public Od(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, f70760m0);
        View view2 = (View) objArrC[4];
        p pVar = new p((ViewStub) objArrC[1]);
        CustomTextView customTextView = (CustomTextView) objArrC[3];
        super(fVar, view, view2, pVar, customTextView);
        this.f70765l0 = -1L;
        k(InterfaceC6171w0.class);
        this.f70664Y.f30598e = this;
        this.f70665Z.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f70761h0 = frameLayout;
        frameLayout.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[2];
        this.f70762i0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70763j0 = new b(this, 2);
        this.f70764k0 = new c(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70765l0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f70765l0 |= 128;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f70765l0 |= 256;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f70765l0 |= 512;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f70667b0;
        int i11 = this.f70668c0;
        CollectionItemView collectionItemView = this.f70666a0;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f70667b0;
        int i10 = this.f70668c0;
        CollectionItemView collectionItemView = this.f70666a0;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f70670e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70765l0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f70668c0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70765l0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (45 == i10) {
            this.f70671f0 = (InterfaceC6171w0) obj;
            return true;
        }
        if (233 == i10) {
            this.f70669d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70765l0 |= 16;
            }
            notifyPropertyChanged(BR.isItemSelected);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f70666a0 = collectionItemView;
            synchronized (this) {
                this.f70765l0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (206 == i10) {
            this.f70672g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70765l0 |= 32;
            }
            notifyPropertyChanged(BR.isAvailable);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f70667b0 = (R0) obj;
        synchronized (this) {
            this.f70765l0 |= 64;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030 A[PHI: r2
      0x0030: PHI (r2v1 long) = (r2v0 long), (r2v58 long) binds: [B:7:0x001d, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int i10;
        long j12;
        boolean z10;
        boolean zJ;
        String str;
        Drawable drawable;
        String str2;
        int I10;
        Drawable drawableH;
        synchronized (this) {
            j10 = this.f70765l0;
            j11 = 0;
            this.f70765l0 = 0L;
        }
        boolean z11 = this.f70670e0;
        int i11 = this.f70668c0;
        boolean z12 = this.f70669d0;
        CollectionItemView collectionItemView = this.f70666a0;
        boolean z13 = this.f70672g0;
        R0 r10 = this.f70667b0;
        long j13 = j10 & 1026;
        int i12 = 0;
        zIsExplicit = false;
        boolean zIsExplicit = false;
        if (j13 == 0) {
            i10 = 0;
        } else {
            if (j13 != 0) {
                j10 |= z11 ? 4096L : 2048L;
            }
            if (z11) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j14 = 1028 & j10;
        long j15 = j10 & 1040;
        String title = null;
        if ((j10 & 1921) != 0) {
            if ((j10 & 1025) != 0) {
                I10 = I8.I(collectionItemView);
                drawableH = I8.H(this.f30564d.getContext(), collectionItemView);
                zJ = I8.J(collectionItemView);
            } else {
                zJ = false;
                I10 = 0;
                drawableH = null;
            }
            String secondarySubTitle = ((j10 & 1537) == j11 || collectionItemView == null) ? null : collectionItemView.getSecondarySubTitle();
            if ((j10 & 1409) != j11 && collectionItemView != null) {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            str2 = secondarySubTitle;
            j12 = 1026;
            drawable = drawableH;
            z10 = zIsExplicit;
            i12 = I10;
            str = title;
        } else {
            j11 = 0;
            j12 = 1026;
            z10 = false;
            zJ = false;
            str = null;
            drawable = null;
            str2 = null;
        }
        long j16 = j10 & 1056;
        long j17 = j10 & 1088;
        if ((j10 & 1025) != j11) {
            if (this.f70664Y.a()) {
                this.f70664Y.f30595b.j0(75, collectionItemView);
            }
            this.f70761h0.setForeground(drawable);
            I2.f.b(this.f70761h0, this.f70763j0, zJ);
            this.f70762i0.setMaxLines(i12);
            G0.w(this.f70762i0, collectionItemView);
            this.f70671f0.p().s(this.f70762i0, collectionItemView);
            G0.t(this.f70762i0, collectionItemView);
        }
        if (j17 != j11 && this.f70664Y.a()) {
            this.f70664Y.f30595b.j0(95, r10);
        }
        if ((j10 & j12) != j11) {
            if (this.f70664Y.a()) {
                this.f70664Y.f30595b.j0(219, Boolean.valueOf(z11));
            }
            if (this.f70664Y.a()) {
                this.f70664Y.f30595b.j0(77, Integer.valueOf(i10));
            }
            if (!this.f70664Y.a()) {
                this.f70664Y.f30594a.setVisibility(i10);
            }
        }
        if (j14 != 0 && this.f70664Y.a()) {
            this.f70664Y.f30595b.j0(76, Integer.valueOf(i11));
        }
        if (j16 != j11 && this.f70664Y.a()) {
            this.f70664Y.f30595b.j0(BR.isAvailable, Boolean.valueOf(z13));
        }
        if (j15 != 0 && this.f70664Y.a()) {
            this.f70664Y.f30595b.j0(BR.isItemSelected, Boolean.valueOf(z12));
        }
        if ((j10 & 1537) != j11) {
            e.a(this.f70665Z, str2);
        }
        if ((j10 & 1024) != j11) {
            this.f70761h0.setOnLongClickListener(this.f70764k0);
        }
        if ((j10 & 1153) != j11) {
            e.a(this.f70762i0, str);
        }
        if ((j10 & 1409) != j11) {
            T1.b(this.f70762i0, z10, str);
        }
        ViewDataBinding viewDataBinding = this.f70664Y.f30595b;
        if (viewDataBinding != null) {
            viewDataBinding.m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70765l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70765l0 = 1024L;
        }
        b0();
    }
}
