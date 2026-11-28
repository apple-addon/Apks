package p338q8;

import I2.e;
import android.view.View;
import android.view.ViewManager;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: q8.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6103s0 extends AbstractC6086r0 {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final ViewDataBinding.f f73411k0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f73412j0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(4);
        f73411k0 = fVar;
        fVar.a(0, new String[]{"epoxy_layout_collection_page_footer"}, new int[]{3}, new int[]{R.layout.epoxy_layout_collection_page_footer});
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
            this.f73412j0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (268 == i10) {
            this.f73345i0 = (List) obj;
            synchronized (this) {
                this.f73412j0 |= 2;
            }
            notifyPropertyChanged(BR.labelViews);
            b0();
            return true;
        }
        if (216 == i10) {
            this.f73338b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73412j0 |= 4;
            }
            notifyPropertyChanged(BR.isDigitalMaster);
            b0();
            return true;
        }
        if (96 == i10) {
            this.f73343g0 = (String) obj;
            synchronized (this) {
                this.f73412j0 |= 8;
            }
            notifyPropertyChanged(96);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f73340d0 = (Integer) obj;
            synchronized (this) {
                this.f73412j0 |= 16;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (119 == i10) {
            this.f73341e0 = (String) obj;
            synchronized (this) {
                this.f73412j0 |= 32;
            }
            notifyPropertyChanged(BR.duration);
            b0();
            return true;
        }
        if (211 == i10) {
            this.f73339c0 = (Boolean) obj;
            synchronized (this) {
                this.f73412j0 |= 64;
            }
            notifyPropertyChanged(BR.isDarkArtwork);
            b0();
            return true;
        }
        if (358 == i10) {
            this.f73342f0 = (String) obj;
            synchronized (this) {
                this.f73412j0 |= 128;
            }
            notifyPropertyChanged(BR.releaseDate);
            b0();
            return true;
        }
        if (308 != i10) {
            return false;
        }
        this.f73344h0 = (Integer) obj;
        synchronized (this) {
            this.f73412j0 |= 256;
        }
        notifyPropertyChanged(BR.numOfItems);
        b0();
        return true;
    }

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
        int i11;
        boolean z10;
        synchronized (this) {
            j10 = this.f73412j0;
            this.f73412j0 = 0L;
        }
        List<View> list = this.f73345i0;
        boolean z11 = this.f73338b0;
        String str = this.f73343g0;
        Integer num = this.f73340d0;
        String str2 = this.f73341e0;
        Boolean bool = this.f73339c0;
        String str3 = this.f73342f0;
        Integer num2 = this.f73344h0;
        long j12 = j10 & 768;
        if (j12 != 0) {
            int iE0 = ViewDataBinding.e0(num2);
            boolean z12 = num2 == null;
            if (j12 != 0) {
                j10 = z12 ? j10 | 32768 : j10 | 16384;
            }
            boolean z13 = iE0 > 0;
            if ((j10 & 768) != 0) {
                j10 |= z13 ? 2048L : 1024L;
            }
            i10 = z13 ? 0 : 8;
            i11 = iE0;
            z10 = z12;
            j11 = 768;
        } else {
            j11 = 768;
            i10 = 0;
            i11 = 0;
            z10 = false;
        }
        boolean z14 = (j10 & 16384) != 0 && i11 == 0;
        long j13 = j10 & j11;
        if (j13 != 0) {
            if (z10) {
                z14 = true;
            }
            if (j13 != 0) {
                j10 = z14 ? j10 | 8192 : j10 | 4096;
            }
        } else {
            z14 = false;
        }
        String quantityString = (j10 & 4096) != 0 ? this.f73335Y.getResources().getQuantityString(R.plurals.recordlabel, num2.intValue()) : null;
        long j14 = j10 & j11;
        if (j14 == 0 || z14) {
            quantityString = null;
        }
        if (j14 != 0) {
            e.a(this.f73335Y, quantityString);
            this.f73335Y.setVisibility(i10);
            this.f73337a0.setVisibility(i10);
        }
        if ((592 & j10) != 0) {
            T1.k(this.f73335Y, bool, num);
            ConstraintLayout constraintLayout = this.f73337a0;
            l.g(constraintLayout, "constraintLayout");
            int childCount = constraintLayout.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = constraintLayout.getChildAt(i12);
                DataBinderMapperImpl dataBinderMapperImpl = g.f30584a;
                ViewDataBinding viewDataBindingO = ViewDataBinding.o(childAt);
                if (viewDataBindingO != null) {
                    viewDataBindingO.j0(BR.isDarkArtwork, bool);
                    viewDataBindingO.j0(26, num);
                    viewDataBindingO.n();
                }
            }
        }
        if ((516 & j10) != 0) {
            this.f73336Z.r0(z11);
        }
        if ((576 & j10) != 0) {
            this.f73336Z.q0(bool);
        }
        if ((528 & j10) != 0) {
            this.f73336Z.o0(num);
        }
        if ((544 & j10) != 0) {
            this.f73336Z.p0(str2);
        }
        if ((640 & j10) != 0) {
            this.f73336Z.s0(str3);
        }
        if ((520 & j10) != 0) {
            this.f73336Z.setCopyright(str);
        }
        if ((j10 & 514) != 0) {
            ConstraintLayout constraintLayout2 = this.f73337a0;
            PathInterpolator pathInterpolator = T1.f71163a;
            l.g(constraintLayout2, "constraintLayout");
            if (list != null) {
                constraintLayout2.removeAllViews();
                Flow flow = new Flow(constraintLayout2.getContext());
                flow.setId(View.generateViewId());
                flow.setWrapMode(1);
                flow.setHorizontalStyle(2);
                flow.setHorizontalAlign(0);
                flow.setHorizontalBias(0.0f);
                flow.setOrientation(0);
                ConstraintLayout.b bVar = new ConstraintLayout.b(0);
                bVar.f30238i = 0;
                bVar.l = 0;
                bVar.f30257t = 0;
                bVar.f30259v = 0;
                flow.setLayoutParams(bVar);
                constraintLayout2.addView(flow);
                int size = list.size();
                int[] iArr = new int[size];
                for (int i13 = 0; i13 < size; i13++) {
                    View view = list.get(i13);
                    ViewParent parent = view.getParent();
                    ViewManager viewManager = parent instanceof ViewManager ? (ViewManager) parent : null;
                    if (viewManager != null) {
                        viewManager.removeView(view);
                    }
                    view.setId(View.generateViewId());
                    constraintLayout2.addView(view);
                    Unit unit = Unit.f62964a;
                    iArr[i13] = view.getId();
                }
                flow.setReferencedIds(iArr);
                constraintLayout2.setVisibility(0);
            } else {
                constraintLayout2.setVisibility(8);
            }
        }
        this.f73336Z.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73412j0 != 0) {
                    return true;
                }
                return this.f73336Z.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73412j0 = 512L;
        }
        this.f73336Z.x();
        b0();
    }
}
