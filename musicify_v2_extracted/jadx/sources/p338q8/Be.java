package p338q8;

import android.content.Context;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.SwipingTrackActionButton;
import com.apple.android.music.download.views.SwipingDownloadProgressButton;
import com.apple.android.music.playback.BR;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Be extends Ae {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final SwipingDownloadProgressButton f69675b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f69676c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Be(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 1, null, null);
        this.f69676c0 = -1L;
        SwipingDownloadProgressButton swipingDownloadProgressButton = (SwipingDownloadProgressButton) objArrC[0];
        this.f69675b0 = swipingDownloadProgressButton;
        swipingDownloadProgressButton.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (343 == i10) {
            setProgress(((Float) obj).floatValue());
            return true;
        }
        if (56 != i10) {
            return false;
        }
        p0(((Integer) obj).intValue());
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
    public final void l() {
        long j10;
        long j11;
        boolean z10;
        String string;
        synchronized (this) {
            j10 = this.f69676c0;
            j11 = 0;
            this.f69676c0 = 0L;
        }
        boolean z11 = this.f69575X;
        boolean z12 = this.f69576Y;
        float f10 = this.f69577Z;
        int i10 = this.f69578a0;
        long j12 = 31;
        long j13 = j10 & 31;
        int i11 = 0;
        String str = null;
        if (j13 != 0) {
            if ((j10 & 20) != 0) {
                Context context = this.f30564d.getContext();
                int i12 = SwipingTrackActionButton.f40699Q;
                l.g(context, "context");
                if (f10 == -1.0f) {
                    string = context.getString(R.string.starting_download);
                    l.d(string);
                } else {
                    string = context.getString(R.string.percentage_downloaded, Integer.valueOf((int) (100 * f10)));
                    l.d(string);
                }
                str = string;
            } else {
                j12 = 31;
            }
            int i13 = SwipingTrackActionButton.f40699Q;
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
            if (ViewDataBinding.f30553L >= 4) {
                this.f69675b0.setContentDescription(str2);
            }
            this.f69675b0.setDownloadProgress(f10);
        }
        if ((j10 & j12) != j11) {
            this.f69675b0.setVisibility(i11);
        }
        if ((j10 & 24) != j11) {
            this.f69675b0.setLoading(z10);
        }
    }

    @Override // p338q8.Ae
    public final void o0(boolean z10) {
        this.f69576Y = z10;
        synchronized (this) {
            this.f69676c0 |= 2;
        }
        notifyPropertyChanged(13);
        b0();
    }

    @Override // p338q8.Ae
    public final void p0(int i10) {
        this.f69578a0 = i10;
        synchronized (this) {
            this.f69676c0 |= 8;
        }
        notifyPropertyChanged(56);
        b0();
    }

    @Override // p338q8.Ae
    public final void q0(boolean z10) {
        this.f69575X = z10;
        synchronized (this) {
            this.f69676c0 |= 1;
        }
        notifyPropertyChanged(219);
        b0();
    }

    @Override // p338q8.Ae
    public final void setProgress(float f10) {
        this.f69577Z = f10;
        synchronized (this) {
            this.f69676c0 |= 4;
        }
        notifyPropertyChanged(BR.progress);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69676c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69676c0 = 16L;
        }
        b0();
    }
}
