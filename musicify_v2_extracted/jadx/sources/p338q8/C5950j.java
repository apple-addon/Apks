package p338q8;

import U8.b;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5950j extends AbstractC5934i implements b.a {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final SparseIntArray f72665m0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final RelativeLayout f72666b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomImageView f72667c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Monogram f72668d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final ImageView f72669e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CustomTextView f72670f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final CustomTextView f72671g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final CustomTextView f72672h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final b f72673i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final b f72674j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final b f72675k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f72676l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72665m0 = sparseIntArray;
        sparseIntArray.put(R.id.artwork_area, 8);
        sparseIntArray.put(R.id.text_area, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5950j(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 10, null, f72665m0);
        CustomImageView customImageView = (CustomImageView) objArrC[7];
        super(fVar, view, customImageView);
        this.f72676l0 = -1L;
        k(InterfaceC6171w0.class);
        this.f72570X.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrC[0];
        this.f72666b0 = relativeLayout;
        relativeLayout.setTag(null);
        CustomImageView customImageView2 = (CustomImageView) objArrC[1];
        this.f72667c0 = customImageView2;
        customImageView2.setTag(null);
        Monogram monogram = (Monogram) objArrC[2];
        this.f72668d0 = monogram;
        monogram.setTag(null);
        ImageView imageView = (ImageView) objArrC[3];
        this.f72669e0 = imageView;
        imageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[4];
        this.f72670f0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[5];
        this.f72671g0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrC[6];
        this.f72672h0 = customTextView3;
        customTextView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72673i0 = new b(this, 3);
        this.f72674j0 = new b(this, 1);
        this.f72675k0 = new b(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72676l0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72676l0 |= 8;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72676l0 |= 16;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f72676l0 |= 32;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f72676l0 |= 64;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f72676l0 |= 128;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f72572Z;
            int i11 = this.f72573a0;
            CollectionItemView collectionItemView = this.f72571Y;
            if (r10 != null) {
                r10.z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 == 2) {
            R0 r11 = this.f72572Z;
            CollectionItemView collectionItemView2 = this.f72571Y;
            if (r11 != null) {
                r11.b(view, collectionItemView2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        R0 r12 = this.f72572Z;
        CollectionItemView collectionItemView3 = this.f72571Y;
        if (r12 != null) {
            r12.x(view, collectionItemView3);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f72571Y = collectionItemView;
            synchronized (this) {
                this.f72676l0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f72573a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72676l0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72572Z = (R0) obj;
        synchronized (this) {
            this.f72676l0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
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
    public final void l() {
        /*
            Method dump skipped, instruction units count: 944
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p338q8.C5950j.l():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72676l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72676l0 = 256L;
        }
        b0();
    }
}
