package p829q8;

import android.view.View;
import android.view.ViewManager;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.C8878g;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22628s0 extends AbstractC22611r0 {

    /* JADX INFO: renamed from: k0 */
    public static final ViewDataBinding.C8869f f75119k0;

    /* JADX INFO: renamed from: j0 */
    public long f75120j0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(4);
        f75119k0 = c8869f;
        c8869f.m11700a(0, new String[]{"epoxy_layout_collection_page_footer"}, new int[]{3}, new int[]{R.layout.epoxy_layout_collection_page_footer});
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f75120j0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (268 == i10) {
            this.f75053i0 = (List) obj;
            synchronized (this) {
                this.f75120j0 |= 2;
            }
            notifyPropertyChanged(C13449BR.labelViews);
            m11684b0();
            return true;
        }
        if (216 == i10) {
            this.f75046b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75120j0 |= 4;
            }
            notifyPropertyChanged(C13449BR.isDigitalMaster);
            m11684b0();
            return true;
        }
        if (96 == i10) {
            this.f75051g0 = (String) obj;
            synchronized (this) {
                this.f75120j0 |= 8;
            }
            notifyPropertyChanged(96);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f75048d0 = (Integer) obj;
            synchronized (this) {
                this.f75120j0 |= 16;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (119 == i10) {
            this.f75049e0 = (String) obj;
            synchronized (this) {
                this.f75120j0 |= 32;
            }
            notifyPropertyChanged(C13449BR.duration);
            m11684b0();
            return true;
        }
        if (211 == i10) {
            this.f75047c0 = (Boolean) obj;
            synchronized (this) {
                this.f75120j0 |= 64;
            }
            notifyPropertyChanged(C13449BR.isDarkArtwork);
            m11684b0();
            return true;
        }
        if (358 == i10) {
            this.f75050f0 = (String) obj;
            synchronized (this) {
                this.f75120j0 |= 128;
            }
            notifyPropertyChanged(C13449BR.releaseDate);
            m11684b0();
            return true;
        }
        if (308 != i10) {
            return false;
        }
        this.f75052h0 = (Integer) obj;
        synchronized (this) {
            this.f75120j0 |= 256;
        }
        notifyPropertyChanged(C13449BR.numOfItems);
        m11684b0();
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
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        int i10;
        int i11;
        boolean z10;
        synchronized (this) {
            j10 = this.f75120j0;
            this.f75120j0 = 0L;
        }
        List<View> list = this.f75053i0;
        boolean z11 = this.f75046b0;
        String str = this.f75051g0;
        Integer num = this.f75048d0;
        String str2 = this.f75049e0;
        Boolean bool = this.f75047c0;
        String str3 = this.f75050f0;
        Integer num2 = this.f75052h0;
        long j12 = j10 & 768;
        if (j12 != 0) {
            int iM11674e0 = ViewDataBinding.m11674e0(num2);
            boolean z12 = num2 == null;
            if (j12 != 0) {
                j10 = z12 ? j10 | 32768 : j10 | 16384;
            }
            boolean z13 = iM11674e0 > 0;
            if ((j10 & 768) != 0) {
                j10 |= z13 ? 2048L : 1024L;
            }
            i10 = z13 ? 0 : 8;
            i11 = iM11674e0;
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
        String quantityString = (j10 & 4096) != 0 ? this.f75043Y.getResources().getQuantityString(R.plurals.recordlabel, num2.intValue()) : null;
        long j14 = j10 & j11;
        if (j14 == 0 || z14) {
            quantityString = null;
        }
        if (j14 != 0) {
            C2177e.m3548a(this.f75043Y, quantityString);
            this.f75043Y.setVisibility(i10);
            this.f75045a0.setVisibility(i10);
        }
        if ((592 & j10) != 0) {
            C22193T1.m28773k(this.f75043Y, bool, num);
            ConstraintLayout constraintLayout = this.f75045a0;
            C19981l.m26525g(constraintLayout, "constraintLayout");
            int childCount = constraintLayout.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = constraintLayout.getChildAt(i12);
                DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
                ViewDataBinding viewDataBindingM11676o = ViewDataBinding.m11676o(childAt);
                if (viewDataBindingM11676o != null) {
                    viewDataBindingM11676o.mo11688j0(C13449BR.isDarkArtwork, bool);
                    viewDataBindingM11676o.mo11688j0(26, num);
                    viewDataBindingM11676o.m11694n();
                }
            }
        }
        if ((516 & j10) != 0) {
            this.f75044Z.mo28642r0(z11);
        }
        if ((576 & j10) != 0) {
            this.f75044Z.mo28641q0(bool);
        }
        if ((528 & j10) != 0) {
            this.f75044Z.mo28639o0(num);
        }
        if ((544 & j10) != 0) {
            this.f75044Z.mo28640p0(str2);
        }
        if ((640 & j10) != 0) {
            this.f75044Z.mo28643s0(str3);
        }
        if ((520 & j10) != 0) {
            this.f75044Z.setCopyright(str);
        }
        if ((j10 & 514) != 0) {
            ConstraintLayout constraintLayout2 = this.f75045a0;
            PathInterpolator pathInterpolator = C22193T1.f72871a;
            C19981l.m26525g(constraintLayout2, "constraintLayout");
            if (list != null) {
                constraintLayout2.removeAllViews();
                Flow flow = new Flow(constraintLayout2.getContext());
                flow.setId(View.generateViewId());
                flow.setWrapMode(1);
                flow.setHorizontalStyle(2);
                flow.setHorizontalAlign(0);
                flow.setHorizontalBias(0.0f);
                flow.setOrientation(0);
                ConstraintLayout.C8835b c8835b = new ConstraintLayout.C8835b(0);
                c8835b.f30681i = 0;
                c8835b.f30687l = 0;
                c8835b.f30701t = 0;
                c8835b.f30703v = 0;
                flow.setLayoutParams(c8835b);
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
                    Unit unit = Unit.f64582a;
                    iArr[i13] = view.getId();
                }
                flow.setReferencedIds(iArr);
                constraintLayout2.setVisibility(0);
            } else {
                constraintLayout2.setVisibility(8);
            }
        }
        this.f75044Z.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75120j0 != 0) {
                    return true;
                }
                return this.f75044Z.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75120j0 = 512L;
        }
        this.f75044Z.mo11697x();
        m11684b0();
    }
}
