package p829q8;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.C8889p;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.Od */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22121Od extends AbstractC22104Nd implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: m0 */
    public static final SparseIntArray f72468m0;

    /* JADX INFO: renamed from: h0 */
    public final FrameLayout f72469h0;

    /* JADX INFO: renamed from: i0 */
    public final CustomTextView f72470i0;

    /* JADX INFO: renamed from: j0 */
    public final ViewOnClickListenerC6669b f72471j0;

    /* JADX INFO: renamed from: k0 */
    public final ViewOnLongClickListenerC6670c f72472k0;

    /* JADX INFO: renamed from: l0 */
    public long f72473l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72468m0 = sparseIntArray;
        sparseIntArray.put(R.id.list_checkbox, 1);
        sparseIntArray.put(R.id.divider, 4);
        sparseIntArray.put(R.id.text_layout, 5);
    }

    public C22121Od(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, f72468m0);
        View view2 = (View) objArrM11671C[4];
        C8889p c8889p = new C8889p((ViewStub) objArrM11671C[1]);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[3];
        super(interfaceC8877f, view, view2, c8889p, customTextView);
        this.f72473l0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f72372Y.f31052e = this;
        this.f72373Z.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f72469h0 = frameLayout;
        frameLayout.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[2];
        this.f72470i0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72471j0 = new ViewOnClickListenerC6669b(this, 2);
        this.f72472k0 = new ViewOnLongClickListenerC6670c(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72473l0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72473l0 |= 128;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f72473l0 |= 256;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f72473l0 |= 512;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72375b0;
        int i11 = this.f72376c0;
        CollectionItemView collectionItemView = this.f72374a0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72375b0;
        int i10 = this.f72376c0;
        CollectionItemView collectionItemView = this.f72374a0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f72378e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72473l0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f72376c0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72473l0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (45 == i10) {
            this.f72379f0 = (InterfaceC22696w0) obj;
            return true;
        }
        if (233 == i10) {
            this.f72377d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72473l0 |= 16;
            }
            notifyPropertyChanged(C13449BR.isItemSelected);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f72374a0 = collectionItemView;
            synchronized (this) {
                this.f72473l0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (206 == i10) {
            this.f72380g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72473l0 |= 32;
            }
            notifyPropertyChanged(C13449BR.isAvailable);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72375b0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f72473l0 |= 64;
        }
        notifyPropertyChanged(95);
        m11684b0();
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
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        int i10;
        long j12;
        boolean z10;
        boolean zM28654J;
        String str;
        Drawable drawable;
        String str2;
        int iM28653I;
        Drawable drawableM28652H;
        synchronized (this) {
            j10 = this.f72473l0;
            j11 = 0;
            this.f72473l0 = 0L;
        }
        boolean z11 = this.f72378e0;
        int i11 = this.f72376c0;
        boolean z12 = this.f72377d0;
        CollectionItemView collectionItemView = this.f72374a0;
        boolean z13 = this.f72380g0;
        InterfaceC11571R0 interfaceC11571R0 = this.f72375b0;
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
                iM28653I = C22014I8.m28653I(collectionItemView);
                drawableM28652H = C22014I8.m28652H(this.f31017d.getContext(), collectionItemView);
                zM28654J = C22014I8.m28654J(collectionItemView);
            } else {
                zM28654J = false;
                iM28653I = 0;
                drawableM28652H = null;
            }
            String secondarySubTitle = ((j10 & 1537) == j11 || collectionItemView == null) ? null : collectionItemView.getSecondarySubTitle();
            if ((j10 & 1409) != j11 && collectionItemView != null) {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            str2 = secondarySubTitle;
            j12 = 1026;
            drawable = drawableM28652H;
            z10 = zIsExplicit;
            i12 = iM28653I;
            str = title;
        } else {
            j11 = 0;
            j12 = 1026;
            z10 = false;
            zM28654J = false;
            str = null;
            drawable = null;
            str2 = null;
        }
        long j16 = j10 & 1056;
        long j17 = j10 & 1088;
        if ((j10 & 1025) != j11) {
            if (this.f72372Y.m11719a()) {
                this.f72372Y.f31049b.mo11688j0(75, collectionItemView);
            }
            this.f72469h0.setForeground(drawable);
            C2178f.m3550b(this.f72469h0, this.f72471j0, zM28654J);
            this.f72470i0.setMaxLines(i12);
            C21972G0.m28632w(this.f72470i0, collectionItemView);
            this.f72379f0.mo11711p().mo15909s(this.f72470i0, collectionItemView);
            C21972G0.m28629t(this.f72470i0, collectionItemView);
        }
        if (j17 != j11 && this.f72372Y.m11719a()) {
            this.f72372Y.f31049b.mo11688j0(95, interfaceC11571R0);
        }
        if ((j10 & j12) != j11) {
            if (this.f72372Y.m11719a()) {
                this.f72372Y.f31049b.mo11688j0(219, Boolean.valueOf(z11));
            }
            if (this.f72372Y.m11719a()) {
                this.f72372Y.f31049b.mo11688j0(77, Integer.valueOf(i10));
            }
            if (!this.f72372Y.m11719a()) {
                this.f72372Y.f31048a.setVisibility(i10);
            }
        }
        if (j14 != 0 && this.f72372Y.m11719a()) {
            this.f72372Y.f31049b.mo11688j0(76, Integer.valueOf(i11));
        }
        if (j16 != j11 && this.f72372Y.m11719a()) {
            this.f72372Y.f31049b.mo11688j0(C13449BR.isAvailable, Boolean.valueOf(z13));
        }
        if (j15 != 0 && this.f72372Y.m11719a()) {
            this.f72372Y.f31049b.mo11688j0(C13449BR.isItemSelected, Boolean.valueOf(z12));
        }
        if ((j10 & 1537) != j11) {
            C2177e.m3548a(this.f72373Z, str2);
        }
        if ((j10 & 1024) != j11) {
            this.f72469h0.setOnLongClickListener(this.f72472k0);
        }
        if ((j10 & 1153) != j11) {
            C2177e.m3548a(this.f72470i0, str);
        }
        if ((j10 & 1409) != j11) {
            C22193T1.m28764b(this.f72470i0, z10, str);
        }
        ViewDataBinding viewDataBinding = this.f72372Y.f31049b;
        if (viewDataBinding != null) {
            viewDataBinding.m11692m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72473l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72473l0 = 1024L;
        }
        m11684b0();
    }
}
