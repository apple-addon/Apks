package p829q8;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import p000A.C0002c;
import p041Bj.C0433a;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.L7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22064L7 extends AbstractC22047K7 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: g0 */
    public static final SparseIntArray f72141g0;

    /* JADX INFO: renamed from: b0 */
    public final CustomImageView f72142b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f72143c0;

    /* JADX INFO: renamed from: d0 */
    public final TintableImageView f72144d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnClickListenerC6669b f72145e0;

    /* JADX INFO: renamed from: f0 */
    public long f72146f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72141g0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22064L7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, f72141g0);
        super(interfaceC8877f, view, (View) objArrM11671C[4]);
        this.f72146f0 = -1L;
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f72142b0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f72143c0 = customTextView;
        customTextView.setTag(null);
        TintableImageView tintableImageView = (TintableImageView) objArrM11671C[3];
        this.f72144d0 = tintableImageView;
        tintableImageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72145e0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f72146f0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72146f0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72146f0 |= 16;
            }
            return true;
        }
        if (i11 != 144) {
            return false;
        }
        synchronized (this) {
            this.f72146f0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72051Z;
        int i11 = this.f72052a0;
        CollectionItemView collectionItemView = this.f72050Y;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f72052a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72146f0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f72051Z = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f72146f0 |= 4;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f72050Y = collectionItemView;
        synchronized (this) {
            this.f72146f0 |= 1;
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
        long j11;
        String str;
        String strM10d;
        Drawable drawable;
        String title;
        boolean zIsFollowing;
        synchronized (this) {
            j10 = this.f72146f0;
            this.f72146f0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72050Y;
        String str2 = null;
        Drawable drawableM810f = null;
        String str3 = null;
        float imageAspectRatio = 0.0f;
        if ((121 & j10) != 0) {
            String imageUrl = ((j10 & 73) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            if ((j10 & 113) != 0) {
                if (collectionItemView != null) {
                    zIsFollowing = collectionItemView.isFollowing();
                    title = collectionItemView.getTitle();
                } else {
                    title = null;
                    zIsFollowing = false;
                }
                j11 = 0;
                boolean z10 = zIsFollowing;
                if ((j10 & 97) != 0) {
                    j10 |= z10 ? 256L : 128L;
                }
                if ((j10 & 113) != 0) {
                    j10 |= z10 ? 1024L : 512L;
                }
                if ((j10 & 97) != 0) {
                    drawableM810f = C0433a.m810f(this.f72144d0.getContext(), z10 ? R.drawable.action_sheet_unfollow : R.drawable.action_sheet_follow);
                }
                strM10d = C0002c.m10d(this.f72144d0.getResources().getString(z10 ? R.string.following : R.string.not_following), title);
                drawable = drawableM810f;
                str3 = title;
            } else {
                j11 = 0;
                strM10d = null;
                drawable = null;
            }
            if ((j10 & 65) != j11 && collectionItemView != null) {
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
            String str4 = str3;
            str2 = imageUrl;
            str = str4;
        } else {
            j11 = 0;
            str = null;
            strM10d = null;
            drawable = null;
        }
        if ((65 & j10) != j11) {
            this.f72142b0.setAspectRatio(imageAspectRatio);
        }
        if ((j10 & 73) != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f72142b0, str2, collectionItemView, null, null, null, null, null, 0.0f, null);
        }
        if ((81 & j10) != j11) {
            C2177e.m3548a(this.f72143c0, str);
        }
        if ((64 & j10) != j11) {
            this.f72144d0.setOnClickListener(this.f72145e0);
        }
        if ((j10 & 113) != j11 && ViewDataBinding.f31006L >= 4) {
            this.f72144d0.setContentDescription(strM10d);
        }
        if ((j10 & 97) != j11) {
            this.f72144d0.setImageDrawable(drawable);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72146f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72146f0 = 64L;
        }
        m11684b0();
    }
}
