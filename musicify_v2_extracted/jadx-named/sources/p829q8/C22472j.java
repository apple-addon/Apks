package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.CollectionItemView;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22472j extends AbstractC22454i implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: m0 */
    public static final SparseIntArray f74373m0;

    /* JADX INFO: renamed from: b0 */
    public final RelativeLayout f74374b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomImageView f74375c0;

    /* JADX INFO: renamed from: d0 */
    public final Monogram f74376d0;

    /* JADX INFO: renamed from: e0 */
    public final ImageView f74377e0;

    /* JADX INFO: renamed from: f0 */
    public final CustomTextView f74378f0;

    /* JADX INFO: renamed from: g0 */
    public final CustomTextView f74379g0;

    /* JADX INFO: renamed from: h0 */
    public final CustomTextView f74380h0;

    /* JADX INFO: renamed from: i0 */
    public final ViewOnClickListenerC6669b f74381i0;

    /* JADX INFO: renamed from: j0 */
    public final ViewOnClickListenerC6669b f74382j0;

    /* JADX INFO: renamed from: k0 */
    public final ViewOnClickListenerC6669b f74383k0;

    /* JADX INFO: renamed from: l0 */
    public long f74384l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74373m0 = sparseIntArray;
        sparseIntArray.put(R.id.artwork_area, 8);
        sparseIntArray.put(R.id.text_area, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22472j(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 10, null, f74373m0);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[7];
        super(interfaceC8877f, view, customImageView);
        this.f74384l0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f74278X.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[0];
        this.f74374b0 = relativeLayout;
        relativeLayout.setTag(null);
        CustomImageView customImageView2 = (CustomImageView) objArrM11671C[1];
        this.f74375c0 = customImageView2;
        customImageView2.setTag(null);
        Monogram monogram = (Monogram) objArrM11671C[2];
        this.f74376d0 = monogram;
        monogram.setTag(null);
        ImageView imageView = (ImageView) objArrM11671C[3];
        this.f74377e0 = imageView;
        imageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[4];
        this.f74378f0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[5];
        this.f74379g0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[6];
        this.f74380h0 = customTextView3;
        customTextView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74381i0 = new ViewOnClickListenerC6669b(this, 3);
        this.f74382j0 = new ViewOnClickListenerC6669b(this, 1);
        this.f74383k0 = new ViewOnClickListenerC6669b(this, 2);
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
                this.f74384l0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f74384l0 |= 8;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f74384l0 |= 16;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f74384l0 |= 32;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f74384l0 |= 64;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f74384l0 |= 128;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f74280Z;
            int i11 = this.f74281a0;
            CollectionItemView collectionItemView = this.f74279Y;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 == 2) {
            InterfaceC11571R0 interfaceC11571R1 = this.f74280Z;
            CollectionItemView collectionItemView2 = this.f74279Y;
            if (interfaceC11571R1 != null) {
                interfaceC11571R1.mo15840b(view, collectionItemView2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R2 = this.f74280Z;
        CollectionItemView collectionItemView3 = this.f74279Y;
        if (interfaceC11571R2 != null) {
            interfaceC11571R2.mo2734x(view, collectionItemView3);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f74279Y = collectionItemView;
            synchronized (this) {
                this.f74384l0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f74281a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74384l0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f74280Z = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f74384l0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Failed to calculate best type for var: r28v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r28v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r28v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r28v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r28v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r28v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r28v0 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        /*
            Method dump skipped, instruction units count: 944
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p829q8.C22472j.mo11691l():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74384l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74384l0 = 256L;
        }
        m11684b0();
    }
}
