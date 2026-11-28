package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.ag */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22327ag extends AbstractC22567o7 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f73581b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f73582c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f73583d0;

    /* JADX INFO: renamed from: e0 */
    public final CustomTextButton f73584e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f73585f0;

    /* JADX INFO: renamed from: g0 */
    public long f73586g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22327ag(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
        super(interfaceC8877f, view, (FrameLayout) objArrM11671C[0]);
        this.f73586g0 = -1L;
        m11689k(InterfaceC22696w0.class);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[1];
        this.f73581b0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[2];
        this.f73582c0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[3];
        this.f73583d0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextButton customTextButton = (CustomTextButton) objArrM11671C[4];
        this.f73584e0 = customTextButton;
        customTextButton.setTag(null);
        ((FrameLayout) this.f74833a0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73585f0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f73586g0 |= 1;
            }
            return true;
        }
        if (i11 != 121) {
            return false;
        }
        synchronized (this) {
            this.f73586g0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74831Y;
        int i11 = this.f74832Z;
        CollectionItemView collectionItemView = this.f74830X;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f74832Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73586g0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f74831Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f73586g0 |= 4;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (400 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f74830X = collectionItemView;
        synchronized (this) {
            this.f73586g0 |= 1;
        }
        notifyPropertyChanged(92);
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
        boolean z10;
        String str;
        String subTitle;
        String contentTitle1;
        synchronized (this) {
            j10 = this.f73586g0;
            this.f73586g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f74830X;
        long j11 = j10 & 49;
        int iM11677p = 0;
        String title = null;
        if (j11 != 0) {
            if ((j10 & 33) == 0 || collectionItemView == null) {
                contentTitle1 = null;
                subTitle = null;
            } else {
                title = collectionItemView.getTitle();
                contentTitle1 = collectionItemView.getContentTitle1();
                subTitle = collectionItemView.getSubTitle();
            }
            boolean zIsEditable = collectionItemView != null ? collectionItemView.isEditable() : false;
            if (j11 != 0) {
                j10 |= zIsEditable ? 128L : 64L;
            }
            boolean z11 = zIsEditable;
            iM11677p = ViewDataBinding.m11677p(this.f73581b0, zIsEditable ? R.color.color_primary : R.color.system_gray);
            z10 = z11;
            str = title;
            title = contentTitle1;
        } else {
            z10 = false;
            str = null;
            subTitle = null;
        }
        if ((33 & j10) != 0) {
            C2177e.m3548a(this.f73581b0, title);
            C2177e.m3548a(this.f73582c0, str);
            C2177e.m3548a(this.f73583d0, subTitle);
        }
        if ((49 & j10) != 0) {
            this.f73581b0.setTextColor(iM11677p);
            this.f73584e0.setEnabled(z10);
        }
        if ((j10 & 32) != 0) {
            this.f73584e0.setOnClickListener(this.f73585f0);
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            FrameLayout frameLayout = (FrameLayout) this.f74833a0;
            c22245w2Mo11711p.mo17205u(frameLayout, frameLayout.getResources().getDimension(R.dimen.endMargin), ((FrameLayout) this.f74833a0).getResources().getDimension(R.dimen.endMargin), null, 0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73586g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73586g0 = 32L;
        }
        m11684b0();
    }
}
