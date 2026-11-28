package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Md extends Ld implements b.a, c.a {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final b f70578d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final c f70579e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f70580f0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Md(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        super(fVar, view, (LinearLayout) objArrC[0], (TintableImageView) objArrC[1], (AutosizeTextView) objArrC[2]);
        this.f70580f0 = -1L;
        this.f70448X.setTag(null);
        this.f70449Y.setTag(null);
        this.f70450Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70578d0 = new b(this, 1);
        this.f70579e0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70580f0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f70580f0 |= 8;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f70452b0;
        int i11 = this.f70453c0;
        CollectionItemView collectionItemView = this.f70451a0;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f70452b0;
        int i10 = this.f70453c0;
        CollectionItemView collectionItemView = this.f70451a0;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (95 == i10) {
            p0((R0) obj);
            return true;
        }
        if (92 != i10) {
            return false;
        }
        o0((CollectionItemView) obj);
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
        String title;
        synchronized (this) {
            j10 = this.f70580f0;
            this.f70580f0 = 0L;
        }
        CollectionItemView collectionItemView = this.f70451a0;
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
            this.f70448X.setOnClickListener(this.f70578d0);
            this.f70448X.setOnLongClickListener(this.f70579e0);
        }
        if ((j10 & 17) != 0) {
            this.f70449Y.setImageDrawable(drawable);
        }
        if (j11 != 0) {
            e.a(this.f70450Z, title);
        }
    }

    @Override // p338q8.Ld
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f70451a0 = collectionItemView;
        synchronized (this) {
            this.f70580f0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.Ld
    public final void p0(R0 r10) {
        this.f70452b0 = r10;
        synchronized (this) {
            this.f70580f0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.Ld
    public final void setPosition(int i10) {
        this.f70453c0 = i10;
        synchronized (this) {
            this.f70580f0 |= 2;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70580f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70580f0 = 16L;
        }
        b0();
    }
}
