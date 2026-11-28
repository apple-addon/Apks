package p338q8;

import I2.e;
import U8.b;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ag extends AbstractC6043o7 implements b.a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f71873b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f71874c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomTextView f71875d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomTextButton f71876e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f71877f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71878g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public ag(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, null);
        super(fVar, view, (FrameLayout) objArrC[0]);
        this.f71878g0 = -1L;
        k(InterfaceC6171w0.class);
        CustomTextView customTextView = (CustomTextView) objArrC[1];
        this.f71873b0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[2];
        this.f71874c0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrC[3];
        this.f71875d0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextButton customTextButton = (CustomTextButton) objArrC[4];
        this.f71876e0 = customTextButton;
        customTextButton.setTag(null);
        ((FrameLayout) this.f73125a0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71877f0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71878g0 |= 1;
            }
            return true;
        }
        if (i11 != 121) {
            return false;
        }
        synchronized (this) {
            this.f71878g0 |= 16;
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

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f73124Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71878g0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f73123Y = (R0) obj;
            synchronized (this) {
                this.f71878g0 |= 4;
            }
            notifyPropertyChanged(95);
            b0();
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
        n0(0, collectionItemView);
        this.f73122X = collectionItemView;
        synchronized (this) {
            this.f71878g0 |= 1;
        }
        notifyPropertyChanged(92);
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
        boolean z10;
        String str;
        String subTitle;
        String contentTitle1;
        synchronized (this) {
            j10 = this.f71878g0;
            this.f71878g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73122X;
        long j11 = j10 & 49;
        int iP = 0;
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
            iP = ViewDataBinding.p(this.f71873b0, zIsEditable ? R.color.color_primary : R.color.system_gray);
            z10 = z11;
            str = title;
            title = contentTitle1;
        } else {
            z10 = false;
            str = null;
            subTitle = null;
        }
        if ((33 & j10) != 0) {
            e.a(this.f71873b0, title);
            e.a(this.f71874c0, str);
            e.a(this.f71875d0, subTitle);
        }
        if ((49 & j10) != 0) {
            this.f71873b0.setTextColor(iP);
            this.f71876e0.setEnabled(z10);
        }
        if ((j10 & 32) != 0) {
            this.f71876e0.setOnClickListener(this.f71877f0);
            W2 w2P = this.f30570k.p();
            FrameLayout frameLayout = (FrameLayout) this.f73125a0;
            w2P.u(frameLayout, frameLayout.getResources().getDimension(R.dimen.endMargin), ((FrameLayout) this.f73125a0).getResources().getDimension(R.dimen.endMargin), null, 0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71878g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71878g0 = 32L;
        }
        b0();
    }
}
