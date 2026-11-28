package p829q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.Md */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22087Md extends AbstractC22070Ld implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: d0 */
    public final ViewOnClickListenerC6669b f72286d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnLongClickListenerC6670c f72287e0;

    /* JADX INFO: renamed from: f0 */
    public long f72288f0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22087Md(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        super(interfaceC8877f, view, (LinearLayout) objArrM11671C[0], (TintableImageView) objArrM11671C[1], (AutosizeTextView) objArrM11671C[2]);
        this.f72288f0 = -1L;
        this.f72156X.setTag(null);
        this.f72157Y.setTag(null);
        this.f72158Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72286d0 = new ViewOnClickListenerC6669b(this, 1);
        this.f72287e0 = new ViewOnLongClickListenerC6670c(this, 2);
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
                this.f72288f0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f72288f0 |= 8;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72160b0;
        int i11 = this.f72161c0;
        CollectionItemView collectionItemView = this.f72159a0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72160b0;
        int i10 = this.f72161c0;
        CollectionItemView collectionItemView = this.f72159a0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (95 == i10) {
            mo28672p0((InterfaceC11571R0) obj);
            return true;
        }
        if (92 != i10) {
            return false;
        }
        mo28671o0((CollectionItemView) obj);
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
        String title;
        synchronized (this) {
            j10 = this.f72288f0;
            this.f72288f0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72159a0;
        long j11 = 25 & j10;
        Drawable drawable = null;
        if (j11 != 0) {
            Drawable iconDrawable = ((j10 & 17) == 0 || collectionItemView == null) ? null : collectionItemView.getIconDrawable();
            title = collectionItemView != null ? collectionItemView.getTitle() : null;
            drawable = iconDrawable;
        } else {
            title = null;
        }
        if ((16 & j10) != 0) {
            this.f72156X.setOnClickListener(this.f72286d0);
            this.f72156X.setOnLongClickListener(this.f72287e0);
        }
        if ((j10 & 17) != 0) {
            this.f72157Y.setImageDrawable(drawable);
        }
        if (j11 != 0) {
            C2177e.m3548a(this.f72158Z, title);
        }
    }

    @Override // p829q8.AbstractC22070Ld
    /* JADX INFO: renamed from: o0 */
    public final void mo28671o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f72159a0 = collectionItemView;
        synchronized (this) {
            this.f72288f0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22070Ld
    /* JADX INFO: renamed from: p0 */
    public final void mo28672p0(InterfaceC11571R0 interfaceC11571R0) {
        this.f72160b0 = interfaceC11571R0;
        synchronized (this) {
            this.f72288f0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22070Ld
    public final void setPosition(int i10) {
        this.f72161c0 = i10;
        synchronized (this) {
            this.f72288f0 |= 2;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72288f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72288f0 = 16L;
        }
        m11684b0();
    }
}
