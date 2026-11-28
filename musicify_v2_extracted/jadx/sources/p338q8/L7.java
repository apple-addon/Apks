package p338q8;

import A.c;
import Bj.a;
import I2.e;
import U8.b;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L7 extends K7 implements b.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final SparseIntArray f70433g0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomImageView f70434b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f70435c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final TintableImageView f70436d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final b f70437e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f70438f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70433g0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public L7(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, f70433g0);
        super(fVar, view, (View) objArrC[4]);
        this.f70438f0 = -1L;
        ((LinearLayout) objArrC[0]).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        this.f70434b0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f70435c0 = customTextView;
        customTextView.setTag(null);
        TintableImageView tintableImageView = (TintableImageView) objArrC[3];
        this.f70436d0 = tintableImageView;
        tintableImageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70437e0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70438f0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f70438f0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f70438f0 |= 16;
            }
            return true;
        }
        if (i11 != 144) {
            return false;
        }
        synchronized (this) {
            this.f70438f0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f70343Z;
        int i11 = this.f70344a0;
        CollectionItemView collectionItemView = this.f70342Y;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f70344a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70438f0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f70343Z = (R0) obj;
            synchronized (this) {
                this.f70438f0 |= 4;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f70342Y = collectionItemView;
        synchronized (this) {
            this.f70438f0 |= 1;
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
        long j11;
        String str;
        String strD;
        Drawable drawable;
        String title;
        boolean zIsFollowing;
        synchronized (this) {
            j10 = this.f70438f0;
            this.f70438f0 = 0L;
        }
        CollectionItemView collectionItemView = this.f70342Y;
        String str2 = null;
        Drawable drawableF = null;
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
                    drawableF = a.f(this.f70436d0.getContext(), z10 ? R.drawable.action_sheet_unfollow : R.drawable.action_sheet_follow);
                }
                strD = c.d(this.f70436d0.getResources().getString(z10 ? R.string.following : R.string.not_following), title);
                drawable = drawableF;
                str3 = title;
            } else {
                j11 = 0;
                strD = null;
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
            strD = null;
            drawable = null;
        }
        if ((65 & j10) != j11) {
            this.f70434b0.setAspectRatio(imageAspectRatio);
        }
        if ((j10 & 73) != j11) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f70434b0, str2, collectionItemView, null, null, null, null, null, 0.0f, null);
        }
        if ((81 & j10) != j11) {
            e.a(this.f70435c0, str);
        }
        if ((64 & j10) != j11) {
            this.f70436d0.setOnClickListener(this.f70437e0);
        }
        if ((j10 & 113) != j11 && ViewDataBinding.f30553L >= 4) {
            this.f70436d0.setContentDescription(strD);
        }
        if ((j10 & 97) != j11) {
            this.f70436d0.setImageDrawable(drawable);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70438f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70438f0 = 64L;
        }
        b0();
    }
}
