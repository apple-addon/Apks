package p829q8;

import android.content.Context;
import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.SwipingTrackActionButton;
import com.apple.android.music.download.views.SwipingDownloadProgressButton;
import com.apple.android.music.playback.C13449BR;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: q8.Be */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21901Be extends AbstractC21884Ae {

    /* JADX INFO: renamed from: b0 */
    public final SwipingDownloadProgressButton f71383b0;

    /* JADX INFO: renamed from: c0 */
    public long f71384c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21901Be(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null);
        this.f71384c0 = -1L;
        SwipingDownloadProgressButton swipingDownloadProgressButton = (SwipingDownloadProgressButton) objArrM11671C[0];
        this.f71383b0 = swipingDownloadProgressButton;
        swipingDownloadProgressButton.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            mo28574q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            mo28572o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (343 == i10) {
            setProgress(((Float) obj).floatValue());
            return true;
        }
        if (56 != i10) {
            return false;
        }
        mo28573p0(((Integer) obj).intValue());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        boolean z10;
        String string;
        synchronized (this) {
            j10 = this.f71384c0;
            j11 = 0;
            this.f71384c0 = 0L;
        }
        boolean z11 = this.f71283X;
        boolean z12 = this.f71284Y;
        float f10 = this.f71285Z;
        int i10 = this.f71286a0;
        long j12 = 31;
        long j13 = j10 & 31;
        int i11 = 0;
        String str = null;
        if (j13 != 0) {
            if ((j10 & 20) != 0) {
                Context context = this.f31017d.getContext();
                int i12 = SwipingTrackActionButton.f41887Q;
                C19981l.m26525g(context, "context");
                if (f10 == -1.0f) {
                    string = context.getString(R.string.starting_download);
                    C19981l.m26522d(string);
                } else {
                    string = context.getString(R.string.percentage_downloaded, Integer.valueOf((int) (100 * f10)));
                    C19981l.m26522d(string);
                }
                str = string;
            } else {
                j12 = 31;
            }
            int i13 = SwipingTrackActionButton.f41887Q;
            boolean z13 = (z11 || z12 || (i10 != 4 && (i10 == 3 || f10 <= 0.0f))) ? false : true;
            if (j13 != 0) {
                j10 |= z13 ? 64L : 32L;
            }
            int i14 = z13 ? 0 : 8;
            if ((j10 & 24) != j11 && i10 == 4) {
                i11 = 1;
            }
            int i15 = i11;
            i11 = i14;
            z10 = i15;
        } else {
            j11 = 0;
            j12 = 31;
            z10 = 0;
        }
        String str2 = str;
        if ((j10 & 20) != j11) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f71383b0.setContentDescription(str2);
            }
            this.f71383b0.setDownloadProgress(f10);
        }
        if ((j10 & j12) != j11) {
            this.f71383b0.setVisibility(i11);
        }
        if ((j10 & 24) != j11) {
            this.f71383b0.setLoading(z10);
        }
    }

    @Override // p829q8.AbstractC21884Ae
    /* JADX INFO: renamed from: o0 */
    public final void mo28572o0(boolean z10) {
        this.f71284Y = z10;
        synchronized (this) {
            this.f71384c0 |= 2;
        }
        notifyPropertyChanged(13);
        m11684b0();
    }

    @Override // p829q8.AbstractC21884Ae
    /* JADX INFO: renamed from: p0 */
    public final void mo28573p0(int i10) {
        this.f71286a0 = i10;
        synchronized (this) {
            this.f71384c0 |= 8;
        }
        notifyPropertyChanged(56);
        m11684b0();
    }

    @Override // p829q8.AbstractC21884Ae
    /* JADX INFO: renamed from: q0 */
    public final void mo28574q0(boolean z10) {
        this.f71283X = z10;
        synchronized (this) {
            this.f71384c0 |= 1;
        }
        notifyPropertyChanged(219);
        m11684b0();
    }

    @Override // p829q8.AbstractC21884Ae
    public final void setProgress(float f10) {
        this.f71285Z = f10;
        synchronized (this) {
            this.f71384c0 |= 4;
        }
        notifyPropertyChanged(C13449BR.progress);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71384c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71384c0 = 16L;
        }
        m11684b0();
    }
}
